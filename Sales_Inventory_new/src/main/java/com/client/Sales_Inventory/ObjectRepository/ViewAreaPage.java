package com.client.Sales_Inventory.ObjectRepository;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewAreaPage {

	WebDriver driver;
	public ViewAreaPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//input[@value='+ Add Area']")
	private WebElement addAreaBtn;
	
	@FindBy(xpath = "//input[@value='Delete']")
	private WebElement deleteBtn;
	
	@FindBy(name="chkId[]")
	private List<WebElement> checkBoxes;
	
	@FindBy(xpath = "//a[contains(@href,'edit')]")
	private List<WebElement> allEditBtns;
	
	@FindBy(xpath = "//table[@class='table_displayData']//tr")
	private List<WebElement> allAreas;
	
	public WebElement getEditBtn(String areaName) {
		WebElement editBtn=driver.findElement(By.xpath("//td[text()=' "+areaName+" ']//following-sibling::td/a"));
		return editBtn;
	}
	
	public List<WebElement> getAllAreas() {
		return allAreas;
	}
	public WebElement getArea(String areaName) {
		WebElement area=driver.findElement(By.xpath("//table[@class='table_displayData']//td[text()=' "+areaName+" ']"));
		return area;
	}
	public WebElement getCheckbox(String areaName) {
		WebElement checkbox=driver.findElement(By.xpath("//td[text()=' "+areaName+" ']/parent::tr/td/input"));
		return checkbox;
	}
	public WebElement getAddAreaBtn() {
		return addAreaBtn;
	}

	public WebElement getDeleteBtn() {
		return deleteBtn;
	}

	public List<WebElement> getCheckBoxes() {
		return checkBoxes;
	}

	public List<WebElement> getAllEditBtns() {
		return allEditBtns;
	}
	
	
}
