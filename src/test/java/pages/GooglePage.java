package pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;

public class GooglePage extends PageObject {



    public String getPageTitle() {
        WebElement title = getDriver().findElement(By.tagName("title"));
//        return title.getText();
        return getDriver().getTitle();
    }
}
