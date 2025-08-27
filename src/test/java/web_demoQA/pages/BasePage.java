package web_demoQA.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public abstract class BasePage {

   protected final WebDriver driver;
   protected JavascriptExecutor js;

   public BasePage(WebDriver driver) {
       this.driver = driver;
       this.js =  (JavascriptExecutor) driver;
   }

   public void scrollToTheSection() {
       js.executeScript("window.scrollBy(0, 300);");
   }

   public void enterTheText(WebElement ele, String textValue) {
       ele.sendKeys(textValue);
   }

    public void enterTheTextWithEnter(WebElement ele, String textValue) {
       ele.sendKeys(textValue);
       ele.sendKeys(Keys.TAB);
    }

   public void clickElement(WebElement ele) {
      ele.click();
   }

    public void selectDropDownOptionByVisibleText(WebElement ele, String ddValue) {
        Select dd = new Select(ele);
        dd.selectByVisibleText(ddValue);
    }
    public void selectDropDownOptionByIndex( WebElement ele, int ddValue) {
        Select dd = new Select(ele);
        dd.selectByIndex(ddValue);
    }

    public void selectDropDownOptionByValue( WebElement ele, String ddValue) {
        Select dd = new Select(ele);
        dd.selectByValue(ddValue);
    }

    public String getTextValue(WebElement element) {
      return element.getText();}
}
