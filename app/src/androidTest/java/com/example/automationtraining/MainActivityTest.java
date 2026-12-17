package com.example.automationtraining;

import static androidx.test.espresso.Espresso.closeSoftKeyboard;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {
    @Rule
    public ActivityScenarioRule<MainActivity> activity = new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void emptyNameShowsValidation() {
        onView(withId(R.id.submit_button)).perform(click());
        onView(withId(R.id.result_text)).check(matches(withText(R.string.name_required)));
    }

    @Test
    public void invalidEmailShowsValidation() {
        onView(withId(R.id.name_input)).perform(typeText("Alex"));
        onView(withId(R.id.email_input)).perform(typeText("invalid"));
        closeSoftKeyboard();
        onView(withId(R.id.submit_button)).perform(click());
        onView(withId(R.id.result_text)).check(matches(withText(R.string.email_invalid)));
    }

    @Test
    public void validFormCanBeSubmittedAndReset() {
        onView(withId(R.id.name_input)).perform(typeText("Alex"));
        onView(withId(R.id.email_input)).perform(typeText("alex@example.com"));
        closeSoftKeyboard();
        onView(withId(R.id.submit_button)).perform(click());
        onView(withId(R.id.result_text)).check(matches(withText(R.string.submit_success)));
        onView(withId(R.id.reset_button)).perform(click());
        onView(withId(R.id.name_input)).check(matches(withText("")));
        onView(withId(R.id.email_input)).check(matches(withText("")));
        onView(withId(R.id.result_text)).check(matches(withText(R.string.initial_result)));
    }
}
