//package org.example.TestNGConcept;
//
////Logic Explaination:
////Get all the options of the dropdown using the select class.
////Determine the total number of options available.
////Select the 2nd last option by subtracting 2 from the total number of options(which is n-2)
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//
//import java.util.List;
//
//public class DynamicDropDown {
//    public static void main(String[] args){
//        //this code has just logic, can't execute
//        WebDriver driver = new ChromeDriver();
//        WebElement dropdownElement = driver.findElement(By.id("dropdown-id"));
//        Select dropdown = new Select(dropdownElement);
//        List<WebElement> options =dropdown.getOptions();
//        int totalOptions = options.size();
//        int secondLstIndex = totalOptions-2;
//        if(totalOptions>=2){
//            dropdown.selectByIndex(secondLstIndex);
//        }else{
//            System.out.println("Not enough options in the dropdown to select the 2nd last");
//        }
//    }
//}
