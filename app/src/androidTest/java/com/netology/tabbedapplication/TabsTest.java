package com.netology.tabbedapplication;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isSelected;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;

@RunWith(AndroidJUnit4.class)
public class TabsTest {
    @Rule
    public final ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void opensTabTwoFromTheDefaultTab() {
        onView(allOf(withText(R.string.tab_text_1), isDescendantOfA(withId(R.id.tabs))))
                .check(matches(allOf(isDisplayed(), isSelected())));
        onView(allOf(withId(R.id.section_label), withText("Page: 1")))
                .check(matches(isDisplayed()));

        onView(allOf(withText(R.string.tab_text_2), isDescendantOfA(withId(R.id.tabs))))
                .check(matches(isDisplayed()))
                .perform(click())
                .check(matches(isSelected()));
        onView(allOf(withId(R.id.section_label), withText("Page: 2")))
                .check(matches(isDisplayed()));
    }
}
