package QATesting_selenium.selectableItems;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class SelectablePage {
	private By showListButton = new By.ByXPath("//button[@id = 'demo-tab-list']");
	private By showGridButton = new By.ByXPath("//button[@id = 'demo-tab-grid']");

	private By itemsList = new By.ByCssSelector("div#demo-tabpane-list>ul.list-group>li");
	
	WebDriver driver = null;
	
	public SelectablePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void clickListButton() {
		driver.findElement(showListButton).click();
	}

	public boolean isListActive() {
		String classAttribute = driver.findElement(showListButton).getAttribute("class");
		return classAttribute != null && classAttribute.contains("active");
	}

	public void selectItemInList(String itemText) {
		List <WebElement> items  = driver.findElements(itemsList);

		for(WebElement item : items) {
			String currentElementText = item.getText().trim();
			if (itemText.equals(currentElementText)) {
				item.click();
				break;
			}
		}
	}

	public boolean isItemSelectedInList(String itemText) {
		List <WebElement> items  = driver.findElements(itemsList);

		for(WebElement item : items) {
			String currentElementText = item.getText().trim();
			if (itemText.equals(currentElementText)) {
				String classAttribute = item.getAttribute("class");
				return classAttribute != null && classAttribute.contains("active");
			}
		}
		return false;
	}

	public void clickGridButton() {
		driver.findElement(showGridButton).click();
	}

	public boolean isGridActive() {
		String classAttribute = driver.findElement(showGridButton).getAttribute("class");
		return classAttribute != null && classAttribute.contains("active");
	}

	private By getByForGridItem(String itemString) {
		String xpathExpression = String.format("//div[@id='gridContainer']//li[text()='%s']", itemString);
		return By.xpath(xpathExpression);
	}
	public void selectItemInGrid(String itemText) {
		driver.findElement(getByForGridItem(itemText)).click();
	}

	public boolean isItemActiveInGrid(String itemText) {
		WebElement item = driver.findElement(getByForGridItem(itemText));
		String classAttribute = item.getAttribute("class");
		return classAttribute != null && classAttribute.contains("active");
	}
}
