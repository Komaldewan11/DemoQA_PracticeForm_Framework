package web_demoQA.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import web_demoQA.Config.EnvironmentVariables;

import java.time.Duration;
import java.util.List;


public class PracticeForm extends BasePage {


    //OR
    @FindAll
    ({ @FindBy(id = "firstName"),
    @FindBy(name = "firstName") })
    private WebElement txtFirstname;

    //AND
    @FindBys({
            @FindBy(id = "firstName"),
            @FindBy(name = "firstName") })
    private WebElement txtFirstnameAnd;

    @FindBy(id = "lastName")
    private WebElement txtLastname;

    @FindBy(id = "userEmail")
    private WebElement txtLogin;

    @FindBy(xpath = "//label[@for='gender-radio-1']")
    private WebElement rdoMaleGender;

    @FindBy(xpath = "//label[@for='gender-radio-2']")
    private WebElement rdoFemaleGender;

    @FindBy(xpath = "//label[@for='gender-radio-3']")
    private WebElement rdoOtherGender;

    @FindBy(id = "userNumber")
    private WebElement txtMobile;

    @FindBy(id = "dateOfBirthInput")
    private WebElement txtDOB;

    @FindBy(className = "react-datepicker__month-select")
    private WebElement ddMonth;

    @FindBy(className = "react-datepicker__year-select")
    private WebElement ddYear;

    @FindBy(xpath = "//div[contains(@class,'react-datepicker__day') and (text()='11')]")
    private WebElement selectDate;

    @FindBy(id = "subjectsInput")
    private WebElement txtSubjects;

    @FindBy(xpath = "//label[@for='hobbies-checkbox-1']")
    private WebElement hobbiesSports;

    @FindBy(xpath = "//label[@for='hobbies-checkbox-2']")
    private WebElement hobbiesReading;

    @FindBy(xpath = "//label[@for='hobbies-checkbox-3']")
    private WebElement hobbiesMusic;

    @FindBy(id = "uploadPicture")
    private WebElement fileUploadPicture;

    @FindBy(id = "currentAddress")
    private WebElement taAddress;

    @FindBy(id = "react-select-3-input")
    private WebElement ddlState;

    @FindBy(id = "react-select-4-input")
    private WebElement ddlCity;

    @FindBy(xpath = "//button[@id='submit']")
    private WebElement btnSubmit;

    //Assertions

    @FindBy(id = "closeLargeModal")
    private WebElement getBtnClose;

    @FindBy(xpath = "//td[text()='Student Name']/following-sibling::td")
    private WebElement getStudentName;

    @FindBy(xpath = "//td[text()='Student Email']/following-sibling::td")
    private WebElement getStudentEmail;

    @FindBy(xpath = "//td[text()='Gender']/following-sibling::td")
    private WebElement getStudentGender;

    @FindBy(xpath = "//td[text()='Mobile']/following-sibling::td")
    private WebElement getStudentMobileNo;

    //DOB
    @FindBy(xpath = "//td[text()='Date of Birth']/following-sibling::td")
    private WebElement getDateOfBirth;

    @FindBy(xpath = "//td[text()='Subjects']/following-sibling::td")
    private WebElement getStudentSubjects;

    @FindBy(xpath = "//td[text()='Hobbies']/following-sibling::td")
    private WebElement getHobbies;

    @FindBy(xpath = "//td[text()='Picture']/following-sibling::td")
    private WebElement getUploadedPicture;

    @FindBy(xpath = "//td[text()='Address']/following-sibling::td")
    private WebElement getStudentAddress;

    @FindBy(xpath = "//td[text()='State and City']/following-sibling::td")
    private WebElement getStudentStateCity;

    public PracticeForm(WebDriver driver) {           // Call BasePage constructor with the WebDriver
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void enterFirstName(final String firstName) {
        enterTheText(txtFirstname, firstName);
    }

    public void enterLastName(final String lastName) { enterTheText(txtLastname, lastName); }

    public void enterEmailId(final String emailId) { enterTheText(txtLogin, emailId); }

    public void selectGender(final String gender) {
        switch(gender.toLowerCase()){
            case "male" -> clickElement(rdoMaleGender);
            case "female" -> clickElement(rdoFemaleGender);
            default -> clickElement(rdoOtherGender);
        }
    }
//    public void selectMaleGender() { clickElement(rdoMaleGender); }


    public void enterMobileNumber(final String mobileNumber) { enterTheText(txtMobile, mobileNumber); }

    public void enterDOB() { clickElement(txtDOB); }

    public void selectMonthForDateOFBirth(String monthName) {
        selectDropDownOptionByVisibleText(ddMonth, monthName);
    }

    public void selectYearForDateOFBirth(String yearName) {
        selectDropDownOptionByVisibleText(ddYear, yearName);
    }

    public void selectDateForDateOFBirth(String dayDOB) {

        int day = Integer.parseInt(dayDOB);                 //remove leading zeros ("07" becomes "7")
        // Create an XPath string to find the correct day on the calendar
        // Exclude days from previous/next months using 'not(contains(@class,'outside-month'))'
        // Find the date element on the calendar using the XPath
        WebElement dateElement = driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day') " +
                "and not(contains(@class,'outside-month')) " +
                "and text()='" + day + "']"));

        // Click the date element using your reusable method
        clickElement(dateElement);
    }
//    public void selectDateForDateOFBirth() { clickElement(selectDate); }

    public void enterSubjects(final List<String> multiSubjects) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EnvironmentVariables.WAIT_MAX));
        wait.until(ExpectedConditions.elementToBeClickable(txtSubjects));
        for (String subjects : multiSubjects) {
            enterTheTextWithEnter(txtSubjects, subjects);
        }
    }

    public void selectHobbies(final List<String> hobbies) {
        for (String hobby : hobbies) {
            switch (hobby.trim().toLowerCase()) {
                case "sports" -> clickElement(hobbiesSports);
                case "reading" -> clickElement(hobbiesReading);
                case "music" -> clickElement(hobbiesMusic);
                default-> System.out.println("Invalid Hobby");
            }
        }
    }

    public void setFileUploadPicture(final String filePath) {
       enterTheText(fileUploadPicture, filePath);
    }

    public void enterAddress(final String address) { enterTheText(taAddress, address); }

    public void enterState(final String state) { enterTheTextWithEnter(ddlState, state); }

    public void enterCity(final String city) { enterTheTextWithEnter(ddlCity, city); }

    public void clickSubmit() { clickElement(btnSubmit);}

    public void clickClose() { clickElement(getBtnClose);}

    //Assertions
    public boolean isCloseButtonDisplayed() { return getBtnClose.isDisplayed(); }

    public String getStudentNameFromPopUp() { return getTextValue(getStudentName); }

    public String getStudentEmailIdFromPopUp() { return getTextValue(getStudentEmail); }

    public String getStudentGenderFromPopUp() { return getTextValue(getStudentGender); }

    public String getStudentMobileFromPopUp() { return getTextValue(getStudentMobileNo); }

    public String getStudentDOBFromPopUp() { return getTextValue(getDateOfBirth); }

    public String getStudentSubjectsFromPopUp() { return getTextValue(getStudentSubjects); }

    public String getStudentHobbiesFromPopUp() { return getTextValue(getHobbies); }

    public String getPictureNameFromPopUp() { return getTextValue(getUploadedPicture); }

    public String getStudentAddressFromPopUp() { return getTextValue(getStudentAddress); }

    public String getStudentStateFromPopUp() { return getTextValue(getStudentStateCity); }
}
