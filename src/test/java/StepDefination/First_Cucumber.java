package StepDefination;

import java.util.List;   // ✅ CORRECT

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class First_Cucumber {
	
	@Given ("User is on NetBanking Page")
	public void User_is_on_NetBanking_Page()
	{
		System.out.println("User is on NetBanking Page");
	}
	
	@When  ("user login to application with Username {string} and Password {string}")
	public void user_login_to_application_with_Username_and_Password(String username, String password)
	{
		System.out.println("user login to with"+username+ password );
	}
	
	@Then ("Home Page is Displayed")
	public void Home_Page_is_Displayed()
	{
		System.out.println("Home Page is Displayed");
	}
	
	@And ("Cards are displayed")
	public void Cards_are_displayed()
	{
		System.out.println("Cards are displayed");
	}
	
	@Given ("User is on pratice login page")
	public void User_is_on_pratice_login_page()
	{
		System.out.println("User is on pratice login page");
	}
	@When("user is signing on login page")
	public void user_is_signing_on_login_page(DataTable dataTable) {

	    List<String> data = dataTable.asList();

	    for(String value : data) {
	        System.out.println("user login to with " + value);
	    }
}
	@Given ("setup the entries from database")
	public void entries()
	{
		System.out.println("++++++++");
		System.out.println("setup the entries from database");
	}
	@When ("launch the browser")
	public void launch()
	{
		System.out.println("launch the browser");
	}
	@And ("hit the url for banking domain")
	public void bankdomain()
	{
		System.out.println("hit the url for banking domain");
	}
	@Given("User is on Mortgage login page")
	public void user_is_on_mortgage_login_page() {
		System.out.println("User is on Mortgage login page");
	}
	@When("user is signing on Mortgage page")
	public void user_is_signing_on_mortgage_page() {
		System.out.println("User is on Mortgage login page");
	}
	@Given("User is on NetBanking login page")
	public void user_is_on_NetBanking_login_page() {
		System.out.println("User is on NetBanking login page");
	}
	@When("user is signing on NetBanking page")
	public void user_is_signing_on_NetBanking_page() {
		System.out.println("User is on NetBanking login page");
	}
}
