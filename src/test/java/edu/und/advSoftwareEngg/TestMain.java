package edu.und.advSoftwareEngg;

import org.junit.jupiter.api.Test;
import edu.und.advSoftwareEngg.Main;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestMain {
    @Test
    public void testWeekStartsOnMonday_mondayStartingWeek_returnsError() {
        String inputFirstDayOfWeek = "Monday";
        String inputHoliday = "Saturday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("invalid scenario, this program is only for non standard work weeks", result);
    }

    @Test
    public void testWeekStartsOnTuesday_holidayFallsOnFirstDayOfWeekend_returnsNextSucceedingDay() {
        String inputFirstDayOfWeek = "Tuesday";
        String inputHoliday = "Sunday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Tuesday", result);
    }

    @Test
    public void testWeekStartsOnTuesday_holidayFallsOnSecondDayOfWeekend_returnsImmediatelyPrecedingDay() {
        String inputFirstDayOfWeek = "Tuesday";
        String inputHoliday = "Monday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Saturday", result);
    }

    @Test
    public void testWeekStartsOnWednesday_holidayFallsOnFirstDayOfWeekend_returnsNextSucceedingDay() {
        String inputFirstDayOfWeek = "Wednesday";
        String inputHoliday = "Monday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Wednesday", result);
    }

    @Test
    public void testWeekStartsOnWednesday_holidayFallsOnSecondDayOfWeekend_returnsImmediatelyPrecedingDay() {
        String inputFirstDayOfWeek = "Wednesday";
        String inputHoliday = "Tuesday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Sunday", result);
    }

    @Test
    public void testWeekStartsOnThursday_holidayFallsOnFirstDayOfWeekend_returnsNextSucceedingDay() {
        String inputFirstDayOfWeek = "Thursday";
        String inputHoliday = "Tuesday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Thursday", result);
    }

    @Test
    public void testWeekStartsOnThursday_holidayFallsOnSecondDayOfWeekend_returnsImmediatelyPrecedingDay() {
        String inputFirstDayOfWeek = "Thursday";
        String inputHoliday = "Wednesday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Monday", result);
    }

    @Test
    public void testWeekStartsOnFriday_holidayFallsOnFirstDayOfWeekend_returnsNextSucceedingDay() {
        String inputFirstDayOfWeek = "Friday";
        String inputHoliday = "Wednesday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Friday", result);
    }

    @Test
    public void testWeekStartsOnFriday_holidayFallsOnSecondDayOfWeekend_returnsImmediatelyPrecedingDay() {
        String inputFirstDayOfWeek = "Friday";
        String inputHoliday = "Thursday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Tuesday", result);
    }

    @Test
    public void testWeekStartsOnSaturday_holidayFallsOnFirstDayOfWeekend_returnsNextSucceedingDay() {
        String inputFirstDayOfWeek = "Saturday";
        String inputHoliday = "Thursday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Saturday", result);
    }

    @Test
    public void testWeekStartsOnSaturday_holidayFallsOnSecondDayOfWeekend_returnsImmediatelyPrecedingDay() {
        String inputFirstDayOfWeek = "Saturday";
        String inputHoliday = "Friday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Wednesday", result);
    }

    @Test
    public void testWeekStartsOnSunday_holidayFallsOnFirstDayOfWeekend_returnsNextSucceedingDay() {
        String inputFirstDayOfWeek = "Sunday";
        String inputHoliday = "Friday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Sunday", result);
    }

    @Test
    public void testWeekStartsOnSunday_holidayFallsOnSecondDayOfWeekend_returnsImmediatelyPrecedingDay() {
        String inputFirstDayOfWeek = "Sunday";
        String inputHoliday = "Saturday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, inputHoliday);

        assertEquals("Thursday", result);
    }

    @Test
    public void testWeekStartsOnSunday_laborDayFallsOnSecondDayOfWeekend_returnsImmediatelyPrecedingDay() {
        String inputFirstDayOfWeek = "Tuesday";
        String laborDay = "Monday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, laborDay);

        assertEquals("Saturday", result);
    }

    @Test
    public void testWeekStartsOnSunday_thanksgivingsDayFallsOnSecondDayOfWeekend_returnsImmediatelyPrecedingDay() {
        String inputFirstDayOfWeek = "Friday";
        String laborDay = "Thursday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, laborDay);

        assertEquals("Tuesday", result);
    }

    @Test
    public void testWeekStartsOnSunday_laborDayFallsOnWeekday_returnsNothing() {
        String inputFirstDayOfWeek = "Friday";
        String laborDay = "Monday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, laborDay);

        assertEquals("no action needed, holiday fell during the work week", result);
    }

    @Test
    public void testWeekStartsOnSunday_thanksgivingsDayFallsOnWeekday_returnsNothing() {
        String inputFirstDayOfWeek = "Tuesday";
        String laborDay = "Thursday";

        String result = Main.findOnWhichDayToObserveHoliday(inputFirstDayOfWeek, laborDay);

        assertEquals("no action needed, holiday fell during the work week", result);
    }

}
