package main;

import java.util.Scanner;

import service.AuthenticationService;

public class LoginManager {

    private static Scanner sc =
            new Scanner(System.in);

    public static String start() {

        AuthenticationService auth =
                new AuthenticationService();

        while(true) {

            System.out.println(
                    "\n===== SKILLBRIDGE =====");

            System.out.println(
                    "1. Login");

            System.out.println(
                    "2. Register");

            System.out.println(
                    "3. Exit");

            System.out.print(
                    "Choice : ");

            int choice =
                    sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print(
                            "Username : ");

                    String username =
                            sc.next();

                    System.out.print(
                            "Password : ");

                    String password =
                            sc.next();

                    String role =
                            auth.login(
                                    username,
                                    password);

                    if(role != null) {

                        System.out.println(
                                "Login Successful");

                        return role;
                    }

                    System.out.println(
                            "Invalid Credentials");

                    break;

                case 2:

                    System.out.print(
                            "Username : ");

                    String newUser =
                            sc.next();

                    System.out.print(
                            "Password : ");

                    String newPass =
                            sc.next();

                    if(auth.register(
                            newUser,
                            newPass)) {

                        System.out.println(
                                "Registration Successful");
                    }
                    else {

                        System.out.println(
                                "Registration Failed");
                    }

                    break;

                case 3:

                    System.exit(0);
            }
        }
    }
}