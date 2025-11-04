package com.client.Sales_Inventory.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdateAreaPage {
	
	WebDriver driver;
	public UpdateAreaPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//section//h1")
	private WebElement pageHeading;
	
	@FindBy(id="areaName")
	private WebElement areaNameEdt;
	
	@FindBy (id="areaCode")
	private WebElement areaCodeEdt;
	
	@FindBy(xpath="//input[@value='Update Area']")
	private WebElement updateAreaBtn;
	
	public WebElement getPageHeading() {
		return pageHeading;
	}

	public WebElement getAreaNameEdt() {
		return areaNameEdt;
	}

	public WebElement getAreaCodeEdt() {
		return areaCodeEdt;
	}

	public WebElement getUpdateAreaBtn() {
		return updateAreaBtn;
	}

}
