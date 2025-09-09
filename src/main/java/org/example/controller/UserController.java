package org.example.controller;

import lombok.SneakyThrows;
import org.example.dto.UserDTO;
import org.example.entity.Chat;
import org.example.entity.User;
import org.example.service.UserService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import static org.example.utils.Mailing.sendMessage;
import static org.example.utils.Utils.*;

public class UserController {
    UserService service = new UserService();

    public void start() {
        while (true) {
            System.out.println("""
                    1. Sign in
                    2. Sign up
                    0. Exit
                    """);

            Integer option = getNumeric("Choose an option");

            switch (option) {
                case 1 -> signIn();
                case 2 -> signUp();
                case 0 -> {
                    System.out.println("Good bye! See you soon!");
                    return;
                }
            }

        }
    }

    @SneakyThrows
    private void signUp() {
        String fullName = getText("Enter your full name");
        String gmail = getText("Enter your gmail");
        String userName = getText("Enter your username");
        String password = getText("Enter your password");

        int code = new Random().nextInt(100000, 1000000);

        sendMessage(fullName, gmail, code);

        LocalDateTime time = LocalDateTime.now().plusMinutes(2);
        System.out.println("You have 2 minute for typing code");

        int userCode = getNumeric("Enter your verification code here");

        if (LocalDateTime.now().isBefore(time)) {
            if (code == userCode) {
                User user = User.builder()
                        .id(UUID.randomUUID().toString())
                        .fullName(fullName)
                        .gmail(gmail)
                        .userName(userName)
                        .password(password)
                        .build();

                boolean registration = service.registration(user);

                if (registration) {
                    UserMenu();
                }else {
                    System.out.println("User is already registered!");
                }

            }else {
                System.out.println("Incorrect code");
            }
        }else {
            System.out.println("Time for verification is expired!");
        }
    }

    private void UserMenu() {
        while (true) {
            System.out.println("""
                1. My chats
                2. All users
                3. Search
                0. Log out
                """);

            Integer option = getNumeric("Choose an option");

            switch (option) {
                case 1 -> myChats();
                case 2 -> getAllUsers();
                case 3 -> {}
                case 0 -> {
                    System.out.println("Good bye!");
                    return;
                }
            }
        }
    }

    private void signIn() {
        String userName = getText("Enter your username");
        String password = getText("Enter your password");

        boolean response = service.login(userName, password);

        if (response) {
            UserMenu();
        }else {
            System.out.println("User is not found!");
        }
    }

    private void myChats() {
        List<UserDTO> allUsers = service.getAllUsers();

        for (UserDTO user : allUsers) {
            System.out.println(" - " + user.userName());
        }

        Optional<ArrayList<Chat>> chats = service.getChats(currentUserId);

        if (chats.isPresent()) {
            for (Chat userDTO : chats.get()) {
                System.out.println(" -- " + userDTO.getToId() + " -- ");
            }
        }

        createChat();
    }

    private void getAllUsers() {
        List<UserDTO> allUsers = service.getAllUsers();

        for (UserDTO user : allUsers) {
            System.out.println("#" + user.id() + " -> " + user.userName());
        }

    }

    private void createChat() {
        String userName = getText("Enter username");

        Optional<ArrayList<Chat>> chatList = service.getChats(userName);

        if (chatList.isEmpty()) {
            return;
        }

        System.out.println("---------- " + userName + " ----------");

        LocalDate localDate1;
        LocalDate localDate2 = LocalDate.now();

        boolean b = true;

        for (Chat chat : chatList.get()) {
            localDate1 = LocalDate.parse(chat.getLocalDate().toString());

            if (localDate1.isAfter(localDate2) || b) {
                System.out.println(" -- " + localDate1 + " -- ");
                b = false;
            }

            localDate2 = LocalDate.parse(chat.getLocalDate().toString());

            if (chat.getFromId().equals(currentUserId)) {
                System.out.println("\t\t\t" + chat.getMessage() + "   (" + chat.getLocalTime().toString().substring(0, 5) + ")");
            } else {
                System.out.println(chat.getMessage() + "   (" + chat.getLocalTime().toString().substring(0, 5) + ")");
            }
        }

        while (true) {
            String message = getText("Enter your message or to go back enter 0");

            if (message.equals("0")) break;

            Optional<Chat> chat = service.createChat(userName, message);

            chat.ifPresent(value -> System.out.println("\t\t" + value.getMessage() + "   (" + value.getLocalDate() + "||" + value.getLocalTime().toString().substring(0, 5) + ")"));
        }
    }
}
