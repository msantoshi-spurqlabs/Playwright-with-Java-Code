package Step_def;
import com.microsoft.playwright.options.SelectOption;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.microsoft.playwright.*;
import com.microsoft.playwright.Page;
import org.junit.Test;
import utils.JsonUtils;


public class Step_def
{
    Playwright playwright = Playwright.create();

    Browser b = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
  /*  BrowserContext bc = b.newContext(); */
    Page page = b.newPage();



      @Test
    @Given("^User is on Rediff Home Page$")
        public void Home_page() throws Throwable
        {
            page.setDefaultTimeout(60000);

            page.navigate("https://www.rediff.com/");
        }
        @When("^User clicks on Create Account link$")
        public void Create_account_link() throws Throwable
        {
            page.locator("//*[@id=\"signin_info\"]/a[2]").click();
            page.waitForTimeout(1000);
        }

        @Then("^User should be navigate to Registration Page$")
        public void Registration_page_should_be_successfull() throws Throwable
        {
             System.out.println("User should be navigate to Registration Page");
        }

        @When("^User enter full name$")
        public void Full_Name()
        {
            page.locator("xpath=/html/body/div[2]/div[2]/form/div/div[2]/input").fill(JsonUtils.getRegisterData("fullName"));
            page.waitForTimeout(1000);

        }

    @When("User enter Rediffmail id")
    public void userEnterRediffmailId()
    {
        page.locator("div.emailCnt input[type='text']")
                .fill(JsonUtils.getRegisterData("rediffId"));
        page.waitForTimeout(1000);

    }

    @When("User click on Check Availability button")
    public void userClickOnCheckAvailabilityButton() {
        page.locator("//input[contains(@value,'Check availability')]").click();
        page.waitForTimeout(1000);


    }

    @When("User enter password")
    public void userEnterPassword() {
        page.locator("xpath=//*[@id=\"newpasswd\"]").click();
        page.keyboard().type(JsonUtils.getRegisterData("password"),new Keyboard.TypeOptions().setDelay(100));

    }

    @When("User enter Retype password")
    public void userEnterRetypePassword() {
        page.locator("xpath=//*[@id=\"newpasswd1\"]").fill(JsonUtils.getRegisterData("retypepassword"));
        page.waitForTimeout(1000);

    }

    @When("User select day from Date of Birth dropdown")
    public void userSelectDayFromDateOfBirthDropdown() {
          String day = JsonUtils.getRegisterData("day");
        page.locator("select[class='day']").selectOption(new SelectOption().setLabel(day));
        page.waitForTimeout(1000);

    }

    @When("User select month from Date of Birth dropdown")
    public void userSelectMonthFromDateOfBirthDropdown() {
          String mnth = JsonUtils.getRegisterData("month");
        page.locator("select.middle.month")
                .selectOption(new SelectOption().setValue(mnth));
        page.waitForTimeout(1000);

    }

    @When("User select year from Date of Birth dropdown")
    public void userSelectYearFromDateOfBirthDropdown() {
          String yer = JsonUtils.getRegisterData("year");
        page.locator("select[class='year']").selectOption(new SelectOption().setLabel(yer));
        page.waitForTimeout(1000);
    }

    @When("User select female radio button")
    public void userSelectFemaleRadioButton() {
          String Gender = JsonUtils.getRegisterData("gender");
        page.getByLabel(Gender).check();
        page.waitForTimeout(1000);

    }

    @When("User select country from Country dropdown")
    public void userSelectCountryFromCountryDropdown() {
          String ctry = JsonUtils.getRegisterData("country");
        page.locator("xpath=//*[@id=\"country\"]").selectOption(new SelectOption().setLabel(ctry));
        page.waitForTimeout(1000);
    }
    @When("User enter recovery email id")
    public void userEnterRecoveryEmailId() {
        page.locator("input[type='email'][placeholder='Enter recovery email']")
                .fill(JsonUtils.getRegisterData("recoveryEmail"));
        page.waitForTimeout(1000);
    }

    @When("User enter mobile number")
    public void userEnterMobileNumber() {
        page.locator("xpath=//*[@id=\"mobno\"]").fill(JsonUtils.getRegisterData("mobile"));
        page.waitForTimeout(1000);
        page.setDefaultTimeout(60000);
    }
    @When("User click on Create my account button")
    public void userClickOnCreateMyAccountButton()
    {
        page.locator("//input[contains(@value,'Create my account')]").click();
        page.waitForTimeout(1000);



    }



    @Then("All details should be entered successfully")
    public void allDetailsShouldBeEnteredSuccessfully() {
        System.out.println("Test Case are Passed");

    }


}
