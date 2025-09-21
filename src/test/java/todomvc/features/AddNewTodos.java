package todomvc.features;

import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.extension.ExtendWith;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

@ExtendWith(SerenityJUnit5Extension.class)
public class AddNewTodos {

    final static EnvironmentSpecificConfiguration environmentVariables = EnvironmentSpecificConfiguration.from(SystemEnvironmentVariables.createEnvironmentVariables());
    Actor theActor;

    @BeforeEach
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        theActor = OnStage.theActorCalled("theActor");
    }

    @Test
    @DisplayName("Add a todo item to an empty list")
    public void addNewTodoToEmptyList() {

        theActor.attemptsTo(
                Open.url(environmentVariables.getProperty("serenity.todo.url")),
                Enter.theValue("Buy some milk").into(".new-todo").thenHit(Keys.ENTER)
        );
    }
}
