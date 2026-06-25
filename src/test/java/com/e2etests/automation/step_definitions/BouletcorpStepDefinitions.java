package com.e2etests.automation.step_definitions;

import com.e2etests.automation.page_objects.BouletcorpPage;
import com.e2etests.automation.utils.Setup;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BouletcorpStepDefinitions {

	public BouletcorpPage bouletcorpPage;

	public BouletcorpStepDefinitions() {
		this.bouletcorpPage = new BouletcorpPage();
	}
	

	@Given("je suis sur le site Bouletcorp")
	public void jeSuisSurLeSiteBouletcorp() {
		
		bouletcorpPage.goToUrl();
	}
	
	@When("je clique sur le menu A propos")
	public void jeCliqueSurLeMenuAPropos() {
		
		bouletcorpPage.clickOnApropos();
	}
	
	@Then("la page A propos est affichee")
	public void laPageAProposEstAffichee() {
		
		WebDriverWait wait = new WebDriverWait(Setup.getDriver(),Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("about"));
		
		String currentUrl = Setup.getDriver().getCurrentUrl();
		assertTrue(currentUrl.contains("about"));
	}
	
	@Then("les widgets Twitch Mastodon et Instagram sont affiches")
	public void lesWidgetsTwitchMastodonEtInstagramSontAffiches() {
		
		assertTrue(bouletcorpPage.isTwitchDisplayed());
		assertTrue(bouletcorpPage.isMastoDisplayed());
		assertTrue(bouletcorpPage.isInstagramDisplayed());
	}



}
