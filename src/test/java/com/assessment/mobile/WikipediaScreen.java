package com.assessment.mobile;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class WikipediaScreen extends BaseScreen {
    private static final By SKIP = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private static final By SEARCH_CONTAINER = AppiumBy.id("org.wikipedia:id/search_container");
    private static final By SEARCH_INPUT = AppiumBy.id("org.wikipedia:id/search_src_text");
    private static final By FIRST_RESULT = AppiumBy.id("org.wikipedia:id/page_list_item_title");
    private static final By SAVE = AppiumBy.accessibilityId("Save");
    private static final By ADD_TO_LIST = AppiumBy.id("org.wikipedia:id/snackbar_action");
    private static final By CREATE_NEW = AppiumBy.id("org.wikipedia:id/create_button");
    private static final By LIST_NAME = AppiumBy.id("org.wikipedia:id/text_input");
    private static final By CREATE = AppiumBy.id("org.wikipedia:id/create_button");
    private static final By SAVED_TAB = AppiumBy.accessibilityId("Saved");
    private static final By LIST_ITEM_TITLE = AppiumBy.id("org.wikipedia:id/item_title");
    private static final By ARTICLE_TITLE = AppiumBy.id("org.wikipedia:id/page_list_item_title");
    private static final By ITEM_MENU = AppiumBy.id("org.wikipedia:id/page_list_item_action");

    public void dismissOnboardingIfPresent() {
        List<WebElement> skipButtons = all(SKIP);
        if (!skipButtons.isEmpty()) skipButtons.get(0).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(SEARCH_CONTAINER),
                ExpectedConditions.visibilityOfElementLocated(SAVED_TAB)));
    }

    public void search(String article) {
        click(SEARCH_CONTAINER);
        WebElement input = visible(SEARCH_INPUT);
        input.clear();
        input.sendKeys(article);
        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_RESULT));
    }

    public void openMatchingResult(String article) {
        By matchingTitle = AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\"org.wikipedia:id/page_list_item_title\").textContains(\"" + article + "\")");
        List<WebElement> matches = all(matchingTitle);
        (matches.isEmpty() ? visible(FIRST_RESULT) : matches.get(0)).click();
        visible(SAVE);
    }

    public void saveToNewList(String listName) {
        click(SAVE);
        click(ADD_TO_LIST);
        click(CREATE_NEW);
        WebElement name = visible(LIST_NAME);
        name.clear();
        name.sendKeys(listName);
        click(CREATE);
    }

    public void openReadingList(String listName) {
        click(SAVED_TAB);
        click(text(listName));
        visible(ARTICLE_TITLE);
    }

    public int articleCount(String article) {
        return all(AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\"org.wikipedia:id/page_list_item_title\").textContains(\"" + article + "\")")).size();
    }

    public void returnToArticleAndAttemptSaveAgain(String listName) {
        DriverManager.driver().navigate().back();
        DriverManager.driver().navigate().back();
        click(SAVE);
        List<WebElement> actions = all(ADD_TO_LIST);
        if (!actions.isEmpty()) actions.get(0).click();
        List<WebElement> targetLists = all(text(listName));
        if (!targetLists.isEmpty()) targetLists.get(0).click();
        openReadingList(listName);
    }

    public void removeArticle(String article) {
        click(ITEM_MENU);
        click(textContains("Remove from reading list"));
        wait.until(driver -> articleCount(article) == 0);
    }

    public void deleteListIfPresent(String listName) {
        DriverManager.driver().navigate().back();
        List<WebElement> list = all(text(listName));
        if (list.isEmpty()) return;
        list.get(0).click();
        List<WebElement> menus = all(AppiumBy.accessibilityId("More options"));
        if (!menus.isEmpty()) {
            menus.get(0).click();
            List<WebElement> delete = all(textContains("Delete list"));
            if (!delete.isEmpty()) delete.get(0).click();
        }
    }
}
