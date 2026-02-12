package com.coforge.dropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
@Test
public class DropDown {
WebDriver driver;
public void dropdown() throws Exception  {
	driver = new ChromeDriver();
	driver.get("https://www.automationtesting.co.uk/dropdown.html");
	//1st method to select options from dropdown
	driver.findElement(By.xpath("//*[@id=\"cars\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"cars\"]/option[5]")).click();
    //2nd Method to select
	WebElement element = driver.findElement(By.id("cars"));
	Select car = new Select(element);
	car.selectByVisibleText("Mercedes");
	Thread.sleep(3000);
	//2nd way
	car.selectByIndex(1);
	//3rd way
	car.selectByValue("suzuki");
	//isMultiple() used to check that we can select multiple options or not and to store
	// all elements we use list
	if(car.isMultiple()) {
		System.out.println("Multiple options");
	}
	List<WebElement> list = car.getOptions();
	for(WebElement ele : list) {
		System.out.println(ele.getText());
	}
	
}
}
