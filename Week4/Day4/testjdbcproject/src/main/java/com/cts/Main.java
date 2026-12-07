package com.cts;

import java.util.Scanner;

import com.cts.models.*;

public class Main {
    public static void main(String[] args) {
        JavaUtil util = new JavaUtil();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("User database REPL (list, get, add, update, delete, exit)");
            while (true) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }

                String command = scanner.nextLine().trim().toLowerCase();
                switch (command) {
                    case "list" -> util.getAllUsers().forEach(System.out::println);
                    case "get" -> {
                        Long id = readId(scanner);
                        if (id != null) {
                            UserDTO user = util.getUserById(id);
                            System.out.println(user == null ? "User not found." : user);
                        }
                    }
                    case "add" -> {
                        UserDTO user = readUser(scanner);
                        if (user != null) {
                            util.insertUser(user);
                            System.out.println("User added.");
                        }
                    }
                    case "update" -> {
                        UserDTO user = readUser(scanner);
                        if (user != null) {
                            util.updateRecord(user);
                            System.out.println("User updated.");
                        }
                    }
                    case "delete" -> {
                        Long id = readId(scanner);
                        if (id != null) {
                            util.deleteRecord(new UserDTO(id, null, null, null));
                            System.out.println("User deleted.");
                        }
                    }
                    case "exit" -> {
                        return;
                    }
                    case "" -> {
                    }
                    default -> System.out.println("Unknown command. Use list, get, add, update, delete, or exit.");
                }
            }
        }
    }

    private static Long readId(Scanner scanner) {
        while (true) {
            System.out.print("ID: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            try {
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid numeric ID.");
            }
        }
    }

    private static UserDTO readUser(Scanner scanner) {
        Long id = readId(scanner);
        if (id == null) {
            return null;
        }

        System.out.print("First name: ");
        if (!scanner.hasNextLine()) {
            return null;
        }
        String firstname = scanner.nextLine();

        System.out.print("Last name: ");
        if (!scanner.hasNextLine()) {
            return null;
        }
        String lastname = scanner.nextLine();

        System.out.print("Email: ");
        if (!scanner.hasNextLine()) {
            return null;
        }
        String email = scanner.nextLine();

        return new UserDTO(id, firstname, lastname, email);
    }
}