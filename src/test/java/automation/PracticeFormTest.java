package automation;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.CommonMethods;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class PracticeFormTest extends BaseTest {

    private final String FILEPATH =
            "/Users/komaldewan/IdeaProjects/Framework-PracticeForm/src/main/resources/images/sample-bumblebee-400x300.png";

    private final String EXCEL_DATA =
            "/Users/komaldewan/IdeaProjects/Demoqa_trial/src/main/resources/TestData/practiceFormData.xlsx";

   // @DataProvider(name = "LinkText")
//    public Object[][] getTestData() {
//        return new Object[][]{
//                {"Joe", "Park", "test123@gmail.com", "Female", "0918765432", "July", "2025", "08",
//                        Arrays.asList("Maths","Physics"),
//                        Arrays.asList("Reading", "Music"), "Dexter Ave Seattle WA", "Uttar Pradesh", "Merrut"}
//        };
//    }

    @DataProvider(name = "LinkText")
    public Object[][] getTestDataFromExcel() throws IOException {
        CommonMethods excel = new CommonMethods();
        List<Object[]> testData = excel.getTestData(EXCEL_DATA);
        Object[][] data = new Object[testData.size()][12];
        for (int i=0; i<testData.size(); i++) {
            data[i] = testData.get(i);
        }
        return data;
    }

    @Test(dataProvider = "LinkText")
    public void fillTheForm(String firstName, String lastName, String emailId, String gender, String mobileNumber,
                            String monthDOB, String yearDOB,String dayDOB, List<String> subjects,
                            List<String> hobbies, String address, String state, String city) {
        getPracticeForm().scrollToTheSection();
        getPracticeForm().enterFirstName(firstName);
        getPracticeForm().enterLastName(lastName);
        getPracticeForm().enterEmailId(emailId);
        getPracticeForm().selectGender(gender);
        getPracticeForm().enterMobileNumber(mobileNumber);
        getPracticeForm().enterDOB();
        getPracticeForm().selectMonthForDateOFBirth(monthDOB);
        getPracticeForm().selectYearForDateOFBirth(yearDOB);
        getPracticeForm().selectDateForDateOFBirth(dayDOB);
        getPracticeForm().enterSubjects(subjects);
        getPracticeForm().selectHobbies(hobbies);
        getPracticeForm().setFileUploadPicture(FILEPATH);
        getPracticeForm().scrollToTheSection();
        getPracticeForm().enterAddress(address);
        getPracticeForm().enterState(state);
        getPracticeForm().enterCity(city);
        getPracticeForm().scrollToTheSection();
        getPracticeForm().clickSubmit();


//      Assertions
//        Assert.assertTrue(getPracticeForm().isCloseButtonDisplayed(),
//                "Close button is not displayed");
        Assert.assertEquals(getPracticeForm().getStudentNameFromPopUp(),
                firstName + " " + lastName, "Returned Student name displayed incorrect.");
        Assert.assertEquals(getPracticeForm().getStudentEmailIdFromPopUp(), emailId,
                "Email Id is incorrect");
        Assert.assertEquals(getPracticeForm().getStudentGenderFromPopUp(), gender,
                "Gender is incorrect");
        Assert.assertEquals(getPracticeForm().getStudentMobileFromPopUp(), mobileNumber,
                "Mobile Number displayed is incorrect");
        Assert.assertEquals(getPracticeForm().getStudentDOBFromPopUp(), dayDOB + " " + monthDOB + "," + yearDOB,
                "Date of Birth is incorrect");
        Assert.assertEquals(getPracticeForm().getStudentSubjectsFromPopUp(), String.join(", ", subjects),
                "Returned Subjects are incorrect");
        Assert.assertEquals(getPracticeForm().getStudentHobbiesFromPopUp(), String.join(", ", hobbies),
                "Returned Hobbies are incorrect");
        Assert.assertEquals(getPracticeForm().getPictureNameFromPopUp(), "sample-bumblebee-400x300.png",
                "Returned Picture name is incorrect");
        Assert.assertEquals(getPracticeForm().getStudentAddressFromPopUp(), address,
                "Returned Address is incorrect");
        Assert.assertEquals(getPracticeForm().getStudentStateFromPopUp(), state + " " + city,
                "Returned State and City is incorrect");
        System.out.println("All form fields validated successfully");
    }
}

