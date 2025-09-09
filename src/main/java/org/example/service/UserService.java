package org.example.service;

import lombok.SneakyThrows;

import org.example.dto.UserDTO;
import org.example.entity.Chat;
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.example.utils.Utils;

import java.time.LocalDate;
import java.time.LocalTime;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService {
    UserRepository repository = new UserRepository();

    @SneakyThrows
    public boolean registration(User user) {
        Optional<User> userByUsername = repository.getUserByUsername(user.getUserName());

        if (userByUsername.isPresent()) return false;

        repository.saveUser(user);
        Utils.currentUserId = user.getId();

        return true;
    }


    public boolean login(String userName, String password) {
        Optional<User> userByUsername = repository.getUserByUsername(userName);

        if (userByUsername.isEmpty()) return false;

        User user = userByUsername.get();

        if (!user.getPassword().equals(password)) {
            return false;
        }

        Utils.currentUserId = user.getId();

        return true;
    }

    public Optional<ArrayList<Chat>> getChats(String userName) {
        Optional<User> userByUsername = repository.getUserByUsername(userName);

        if (userByUsername.isPresent()) {
            User toUser = userByUsername.get();

            List<String> allChats = repository.getAllChats();
            ArrayList<Chat> chats = new ArrayList<>();

            for (String chat : allChats) {
                String[] chatData = chat.split("#");

                if (chatData[0].equals(Utils.currentUserId)
                        && chatData[1].equals(toUser.getId())
                ) {
                    chats.add(Chat.builder()
                            .fromId(chatData[0])
                            .toId(chatData[1])
                            .message(chatData[2])
                            .localDate(LocalDate.now())
                            .localTime(LocalTime.now())
                            .build());
                }
            }
            return Optional.of(chats);
        }

        return Optional.empty();
    }

    public List<UserDTO> getAllUsers() {
        List<String> allUsers = repository.getAllUsers();

        ArrayList<UserDTO> userList = new ArrayList<>();

        for (String user : allUsers) {
            String[] userData = user.split("#");

            if (!Utils.currentUserId.equals(userData[0])) {
                userList.add(new UserDTO(userData[0], userData[3]));
            }
        }


        return userList;
    }

    public Optional<Chat> createChat(String userName, String message) {
        Optional<User> userByUsername = repository.getUserByUsername(userName);

        if (userByUsername.isEmpty()) return Optional.empty();

        User toUser = userByUsername.get();

        Chat chat = Chat.builder()
                .fromId(Utils.currentUserId)
                .toId(toUser.getId())
                .message(message)
                .localDate(LocalDate.now())
                .localTime(LocalTime.now())

                .build();

        repository.saveChat(chat);

        return Optional.of(chat);
    }
}
