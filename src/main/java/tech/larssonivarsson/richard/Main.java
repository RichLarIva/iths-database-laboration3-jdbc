package tech.larssonivarsson.richard;

import tech.larssonivarsson.richard.dbconnection.DatabaseManager;
import tech.larssonivarsson.richard.model.Person;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static final String MENU = """
            ~~~~ Menu ~~~~
            1. Create a new person
            2. Show all people
            3.(q) Quit""";

    static void main() {
        boolean running = true;

        while(running)
        {
            IO.println(MENU);
            String choice = IO.readln("Choice: ");
            String normalizedChoice = (choice == null) ? "" : choice.trim().toLowerCase();

            switch(normalizedChoice)
            {
                case "1":
                    createPerson();
                    break;
                case "2":
                    showAllPeople();
                    break;
                case "q":
                case "3":
                    running = false;
                    IO.println("Quiting application: ");
                    break;
                default:
                    IO.println("Invalid option...\nTry again.");
            }
        }
    }

    //region Menu Actions
    private static void createPerson() {
        String firstName = readRequiredString("First name: ");
        String lastName = readRequiredString("Last name: ");
        LocalDate dob = readLocalDate("Date of birth (YYYY-MM-DD): ");
        Double income = readDouble("Income: ");

        savePerson(firstName, lastName, income, dob);
        IO.println("Person saved!");
    }

    private static void showAllPeople() {
        List<Person> people = getAllPersons();
        if (people.isEmpty()) {
            IO.println("No people found.");
            return;
        }
        for (Person person : people) {
            IO.println(person);
        }
    }
    //endregion

    //region INPUT HELPERS
    private static String readRequiredString(String prompt) {
        while (true) {
            String input = IO.readln(prompt);
            if (input != null && !input.isBlank()) {
                return input.trim();
            }
            IO.println("Field cannot be empty. Try again.");
        }
    }

    private static LocalDate readLocalDate(String prompt) {
        while (true) {
            String input = IO.readln(prompt);
            if (input != null) {
                try {
                    return LocalDate.parse(input.trim());
                }
                catch (DateTimeParseException ignored) {
                }
            }
            IO.println("Invalid date format. Use YYYY-MM-DD.");
        }
    }

    private static Double readDouble(String prompt) {
        while (true) {
            String input = IO.readln(prompt);
            if (input != null) {
                try {
                    double value = Double.parseDouble(input.trim());
                    if (!Double.isNaN(value) && !Double.isInfinite(value)) {
                        return value;
                    }
                }
                catch (NumberFormatException ignored) {
                }
            }
            IO.println("Invalid number. Try again.");
        }
    }
    //endregion

    //region Database Operations

    private static List<Person> getAllPersons()
    {
        List<Person> personList = new ArrayList<>();
        String sqlQuery = "SELECT * FROM my_database.person";

        try(Connection conn = DatabaseManager.getInstance().getConnection();
            PreparedStatement preparedStatement = conn.prepareStatement(sqlQuery);
            ResultSet resultSet = preparedStatement.executeQuery();) {
            while(resultSet.next()){
                Integer id = resultSet.getInt("id");
                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name");
                Date sqlDob = resultSet.getDate("dob");
                LocalDate dob = (sqlDob != null) ? sqlDob.toLocalDate() : null;
                Double income = resultSet.getObject("income", Double.class);

                personList.add(new Person(id, firstName, lastName, dob, income));
            }
        }
        catch (SQLException e) {
            System.err.println("Error fetching people: " + e.getMessage());
        }

        return personList;
    }

    private static void savePerson(String firstName, String lastName, Double income, LocalDate dob){
        String sqlQuery = "INSERT INTO my_database.person (first_name, last_name, income, dob) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);
            preparedStatement.setDouble(3, income);
            preparedStatement.setDate(4, Date.valueOf(dob));

            preparedStatement.executeUpdate();
        }
        catch (SQLException e) {
            System.err.println("Error saving person: " + e.getMessage());
        }
    }

    //endregion
}
