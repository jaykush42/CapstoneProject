package StepDefinition;

import Base.Browser;
import Pages.HomePage;
import Pages.SearchedPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class CarBookStepDefinitions {

    // 1. User opens the browser
    @Given("User opens the browser")
    public void userOpensTheBrowser() throws Exception {
        // Code to initialize WebDriver and open the browser (e.g., Chrome, Firefox)
        System.out.println("Opening the browser...");
        Browser.openBrowser();
    }

    // 2. User enters the application URL
    @When("User enters the application URL")
    public void userEntersTheApplicationURL() throws Exception {
        // Code to navigate to the application URL
        System.out.println("Entering the application URL...");
        Browser.navigate();
    }


    // 13. User should be redirected to login page if not logged in
    @Then("User should be redirected to login page if not logged in")
    public void userShouldBeRedirectedToLoginPage() {
        // Code to check if user is redirected to the login page
        System.out.println("Verifying redirection to login page...");
        // Example:
        // assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // 14. User enters username and password
    @When("User enters username {string} and password {string}")
    public void userEntersUsernameAndPassword(String username, String password) {
        // Code to enter login credentials
        System.out.println("Entering username and password...");
        // Example:
        // driver.findElement(By.id("username")).sendKeys(username);
        // driver.findElement(By.id("password")).sendKeys(password);
    }

    // 15. User clicks on login button
    @When("User clicks on login button")
    public void userClicksOnLoginButton() {
        // Code to click the login button
        System.out.println("Clicking on login button...");
        // Example:
        // driver.findElement(By.id("loginButton")).click();
    }

    // 16. User should be logged in successfully
    @Then("User should be logged in successfully")
    public void userShouldBeLoggedInSuccessfully() {
        // Code to verify the login was successful
        System.out.println("Verifying successful login...");
        // Example:
        // assertTrue(driver.findElement(By.id("userProfile")).isDisplayed());
    }


    // 3. User verifies the application logo
    @Then("User verifies the application logo")
    public void userVerifiesTheApplicationLogo() {
        // Code to check that the logo is visible on the page
        System.out.println("Verifying the application logo...");
        HomePage homePage = new HomePage();

        homePage.verifyHomeLogo();
        homePage.clickOnCarsButton();
    }

    // 4. User enters search details with location, pickup date, and return date
    @When("User enters search details with location {string}, pickup date {string}, and return date {string}")
    public void userEntersSearchDetails(String location, String pickupDate, String returnDate) {
        // Code to fill the search form with the provided details
        System.out.println("Entering search details: " + location + ", " + pickupDate + ", " + returnDate);

    }

    // 5. User clicks on search
    @When("User clicks on search")
    public void userClicksOnSearch() {
        // Code to click the search button
        System.out.println("Clicking on search...");

    }

    // 6. User should see the car search results
    @Then("User selects the car {string}")
    public void userSelectsTheCar(String carName) {
        // Code to verify that search results are displayed
        System.out.println("User selecting the cars..."+ carName);
        SearchedPage searchedPage = new SearchedPage();
        searchedPage.selectCar(carName);
    }

    @When("User navigates to the car details page, verifies car {string}")
    public void userNavigatesToTheCarDetailsPageVerifiesCar(String carName) {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("Car Details Page...."+ carName);
    }

    // 10. User selects pickup date and return date
    @Then("User selects pickup date {string} and return date {string}")
    public void userSelectsPickupDateAndReturnDate(String pickupDate, String returnDate) {
        // Code to select dates on the booking page
        System.out.println("Selecting pickup date " + pickupDate + " and return date " + returnDate);

    }

    // 11. User selects additional options
    @When("User selects additional options {string}")
    public void userSelectsAdditionalOptions(String extraOptions) {
        // Code to select extra options (e.g., GPS, Child Seat)
        System.out.println("Selecting additional options: " + extraOptions);
        // Example:
        // driver.findElement(By.id("extraOptions")).sendKeys(extraOptions);
    }

    // 12. User clicks on book button
    @When("User clicks on book button")
    public void userClicksOnBookButton() {
        // Code to click the book button
        System.out.println("Clicking on the book button...");
        // Example:
        // driver.findElement(By.id("bookButton")).click();
    }


    // 17. User is on booking details page
    @Then("User is on booking details page")
    public void userIsOnBookingDetailsPage() {
        // Code to verify user is on booking details page
        System.out.println("Verifying booking details page...");
        // Example:
        // assertTrue(driver.getCurrentUrl().contains("booking-details"));
    }

    // 18. User enters booking details
    @When("User enters booking details with full name {string}, mobile number {string}, and address {string}")
    public void userEntersBookingDetails(String fullName, String mobileNumber, String address) {
        // Code to fill booking details
        System.out.println("Entering booking details: " + fullName + ", " + mobileNumber + ", " + address);
        // Example:
        // driver.findElement(By.id("fullName")).sendKeys(fullName);
        // driver.findElement(By.id("mobileNumber")).sendKeys(mobileNumber);
        // driver.findElement(By.id("address")).sendKeys(address);
    }

    // 19. User places the order
    @When("User places the order")
    public void userPlacesTheOrder() {
        // Code to click on the "Place Order" button
        System.out.println("Placing the order...");
        // Example:
        // driver.findElement(By.id("placeOrderButton")).click();
    }

    // 20. User should see booking confirmation message
    @Then("User should see booking confirmation message")
    public void userShouldSeeBookingConfirmationMessage() {
        // Code to verify booking confirmation message
        System.out.println("Verifying booking confirmation...");
        // Example:
        // assertTrue(driver.findElement(By.id("confirmationMessage")).isDisplayed());
    }


}
