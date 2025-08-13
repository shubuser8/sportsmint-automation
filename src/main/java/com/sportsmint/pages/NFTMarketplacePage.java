package com.sportsmint.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NFTMarketplacePage {
    WebDriver driver;

    // Locators
    private By nftCard = By.cssSelector(".nft-card");
    private By addToCartButton = By.id("addToCartBtn");

    // Constructor
    public NFTMarketplacePage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void selectFirstNFT() {
        driver.findElements(nftCard).get(0).click();
    }

    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }
}
