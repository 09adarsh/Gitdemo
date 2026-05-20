package StepDefination;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	@Before("@Netbanking")
	public void NetBankingSetup()
	{
		System.out.println("*************************");
		System.out.println("NetBanking login has been setup");
	}
	@Before("@mortgage")
	public void MortgageSetup()
	{
		System.out.println("Mortgage login has been setup");
	}
	@After
	public void clearSetup()
	{
		System.out.println("clearSetup thefrom databases");
	}
}
