// This program is authored by Raman Bhati, 1st year Ph.D. student at University of North Dakota
// This program is generated for CSCI-565 homework 1

package edu.und.advSoftwareEngg;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Main {
    String THANKS_GIVING_DAY = "Thursday";
    String LABOR_DAY = "Monday";

    public static void main(String[] args) {
        String firstDayOfWeek = "Friday";
        String holiday = "Thursday";

        if (args.length == 2) {
            firstDayOfWeek = args[0];
            holiday = args[1];
        }

        System.out.println(
                findOnWhichDayToObserveHoliday(firstDayOfWeek, holiday)
        );

    }

    /*    Determines the appropriate day to observe a holiday based on whether it falls on a weekend or during the work week.
          Parameters:
              workWeek: A list of strings representing the days of the work week (e.g., ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday"]).
              holidayType: A string indicating the type of holiday (e.g.: Labor Day, Thanksgiving day).
              holiday: A string representing the day on which the holiday falls.

          Returns:
              A string indicating the day to observe the holiday or a message stating no action is needed.

          Behavior:
              If the holiday falls on the first weekend day, it suggests observing the holiday on the first day of the work week.
              If the holiday falls on the second weekend day, it suggests observing the holiday on the last day of the work week.
              If the holiday falls within the work week, it returns a message indicating no action is needed.
    */

    public static String findOnWhichDayToObserveHoliday(String firstDayOfWeek, String holiday) {
        if (firstDayOfWeek.equals("Monday")) {
            return "invalid scenario, this program is only for non standard work weeks";
        }

        List<String> workWeek = createWorkWeekGivenFirstDay(firstDayOfWeek);

        List<String> weekendDays = getWeekendBasedOnFirstDayOfWeek(workWeek.getFirst());

        if (Objects.equals(holiday, weekendDays.getFirst())) {
            System.out.println("Observe on the next succeeding day of the work week");
            return workWeek.getFirst();
        } else if (Objects.equals(holiday, weekendDays.getLast())) {
            System.out.println("Observe on the last preceding day of the work week");
            return workWeek.getLast();
        } else {
            System.out.println("No actions needed");
            return "no action needed, holiday fell during the work week";
        }
    }

    /* Returns the weekend days based on the last day of the work week.
        Parameters:
            lastDay: A string representing the last day of the work week.

        Returns:
            A list of two strings representing the weekend days following the given last day.

        Behavior:
            Uses a predefined mapping to determine the weekend days based on the last day of the work week.
            for example: If lastDay = "Sunday", the function returns ["Monday", "Tuesday"].
     */

    private static List<String> getWeekendBasedOnFirstDayOfWeek(String lastDay) {
        Map<String, List<String>> weekends = new HashMap<>();
        weekends.put("Tuesday", List.of("Sunday", "Monday"));
        weekends.put("Wednesday", List.of("Monday", "Tuesday"));
        weekends.put("Thursday", List.of("Tuesday", "Wednesday"));
        weekends.put("Friday", List.of("Wednesday", "Thursday"));
        weekends.put("Saturday", List.of("Thursday", "Friday"));
        weekends.put("Sunday", List.of("Friday", "Saturday"));
        return weekends.get(lastDay);
    }

    /* Generates a list of work week days starting from a given first day.
        Parameters:
            firstDay: A string representing the first day of the work week.

       Returns:
            A list of five consecutive days starting from the given first day.

       Behavior:
            Uses a predefined mapping to return the work week days.
            for example: If firstDay = "Sunday", the function returns ["Sunday", "Monday", "Tuesday", "Wednesday", "Thursday"]
     */

    private static List<String> createWorkWeekGivenFirstDay(String firstDay) {
        Map<String, List<String>> workWeek = new HashMap<>();
        workWeek.put("Saturday", List.of("Saturday", "Sunday", "Monday", "Tuesday", "Wednesday"));
        workWeek.put("Sunday", List.of("Sunday", "Monday", "Tuesday", "Wednesday", "Thursday"));
        workWeek.put("Tuesday", List.of("Tuesday", "Wednesday","Thursday", "Friday", "Saturday"));
        workWeek.put("Wednesday", List.of( "Wednesday","Thursday", "Friday", "Saturday", "Sunday"));
        workWeek.put("Thursday", List.of("Thursday", "Friday", "Saturday", "Sunday", "Monday"));
        workWeek.put("Friday", List.of( "Friday", "Saturday", "Sunday", "Monday", "Tuesday"));
        return workWeek.get(firstDay);
    }
}