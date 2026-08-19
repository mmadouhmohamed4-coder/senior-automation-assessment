package com.assessment.mobile;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

public class WikipediaSteps {
    private final MobileWorld world = new MobileWorld();
    private WikipediaScreen wikipedia;

    @Given("the Wikipedia application is ready")
    public void applicationIsReady() {
        wikipedia = new WikipediaScreen();
        wikipedia.dismissOnboardingIfPresent();
    }

    @When("I search for the article {string}")
    public void search(String article) {
        world.article(article);
        wikipedia.search(article);
    }

    @When("I open the matching article")
    public void openArticle() { wikipedia.openMatchingResult(world.article()); }

    @When("I save it to a uniquely named new reading list")
    public void saveToList() {
        world.listName("AI Assessment " + Instant.now().toEpochMilli());
        wikipedia.saveToNewList(world.listName());
        wikipedia.openReadingList(world.listName());
    }

    @Then("the article {string} should appear exactly once in the reading list")
    public void articleAppearsOnce(String article) {
        assertThat(wikipedia.articleCount(article)).as("article count in %s", world.listName()).isEqualTo(1);
    }

    @When("I try to save the same article to that reading list again")
    public void attemptDuplicateSave() { wikipedia.returnToArticleAndAttemptSaveAgain(world.listName()); }

    @When("I remove the article {string} from the reading list")
    public void removeArticle(String article) { wikipedia.removeArticle(article); }

    @Then("the article {string} should no longer appear in the reading list")
    public void articleIsAbsent(String article) {
        assertThat(wikipedia.articleCount(article)).isZero();
        wikipedia.deleteListIfPresent(world.listName());
    }
}
