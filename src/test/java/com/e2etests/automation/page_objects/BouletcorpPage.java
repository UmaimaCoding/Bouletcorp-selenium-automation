package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class BouletcorpPage {
	private ConfigFileReader configFileReader;

	/** @FindBy **/
	@FindBy(how = How.XPATH, using = "//a[@href='/about']")
	public static WebElement aproposElement;
	@FindBy(how = How.XPATH, using = "//footer//a[contains(@href,'twitch')]")
	public static WebElement twitch;
	@FindBy(how = How.XPATH, using = "//footer//a[contains(@href,'mastodon')]")
	public static WebElement masto;
	@FindBy(how = How.XPATH, using = "//footer//a[contains(@href,'instagram')]")
	public static WebElement instagram;

	public BouletcorpPage() {
		PageFactory.initElements(Setup.getDriver(), this);
		this.configFileReader = new ConfigFileReader();
	}

	/** Create Methods **/

	public void goToUrl() {

		Setup.getDriver().get(configFileReader.getProperties("home.url"));
	}

	public void clickOnApropos() {

		aproposElement.click();
	}

	public boolean isTwitchDisplayed() {
		return twitch.isDisplayed();
	}

	public boolean isMastoDisplayed() {
		return masto.isDisplayed();
	}

	public boolean isInstagramDisplayed() {
		return instagram.isDisplayed();
	}
}
