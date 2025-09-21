package petstore.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import io.restassured.mapper.ObjectMapperType;
import static net.serenitybdd.rest.SerenityRest.given;
import net.serenitybdd.core.steps.UIInteractions;
import org.hamcrest.Matchers;
import petstore.models.Pet;


import static net.serenitybdd.rest.SerenityRest.*;

public class PetApiActions extends UIInteractions {

    private String expectedName;

    @Given("Kitty is available in the pet store")
    public Long givenKittyIsAvailableInPetStore() {

    // Use a unique name to avoid colliding with existing pets in the shared API
    this.expectedName = "Kitty-" + System.currentTimeMillis();
    Pet pet = new Pet(this.expectedName, "available");

    Long newId = given()
        .baseUri("https://petstore.swagger.io")
        .basePath("/v2/pet")
        .body(pet, ObjectMapperType.GSON)
        .accept(ContentType.JSON)
        .contentType(ContentType.JSON)
        .post()
        .getBody().as(Pet.class, ObjectMapperType.GSON).getId();

    return newId;
    }

    @When("I ask for a pet using Kitty's ID: {0}")
    public void whenIAskForAPetWithId(Long id) {
    given()
        .baseUri("https://petstore.swagger.io")
        .basePath("/v2/pet")
        .accept(ContentType.JSON)
        .get("/" + id);
    }

    @Then("I get Kitty as result")
    public void thenISeeKittyAsResult() {
        // Verify status and content. Use the expectedName created when the pet was posted.
        if (this.expectedName == null) {
            // Fallback to the static name if something else created the pet
            this.expectedName = "Kitty";
        }
        then().statusCode(200).and().body("name", Matchers.equalTo(this.expectedName));
    }
}