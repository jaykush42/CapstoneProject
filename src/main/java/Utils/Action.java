package Utils;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import static Base.Browser.driver;

public class Action {
    static Actions actions = new Actions(driver);

    public static void mouseHover(WebElement element) {
        actions.moveToElement(element).perform();
    }

    public static void clickElement(WebElement element) {
        actions.click(element).perform();
    }

    public static void doubleClickElement(WebElement element) {
        actions.doubleClick(element).perform();
    }

    public static void rightClickElement(WebElement element) {
        actions.contextClick(element).perform();
    }

    public static void sendKeysToElement(WebElement element, String keys) {
        actions.sendKeys(element, keys).perform();
    }

    public static void sendEnterKey() {
        actions.sendKeys(Keys.ENTER).perform();
    }

    public static void dragAndDrop(WebElement source, WebElement target) {
        actions.dragAndDrop(source, target).perform();
    }

    public static void clickAndHold(WebElement element) {
        actions.clickAndHold(element).perform();
    }

    public static void releaseElement() {
        actions.release().perform();
    }

    public static void moveByOffset(int xOffset, int yOffset) {
        actions.moveByOffset(xOffset, yOffset).perform();
    }

    public static void keyCombination(Keys key1, String key2) {
        actions.keyDown(key1).sendKeys(key2).keyUp(key1).perform();
    }

}
