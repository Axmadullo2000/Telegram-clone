package org.example.repository;

import org.example.entity.Chat;
import org.example.entity.User;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Optional;

public class UserRepository {
    Path userPath = Path.of("src/main/resources/user.txt");
    Path chatPath = Path.of("src/main/resources/chat.txt");

    public void saveUser(User user) {
        try {
            Files.createDirectories(userPath.getParent());

            if (!Files.exists(userPath)) {
                Files.createFile(userPath);
            }

            Files.writeString(userPath, user + "\n", StandardOpenOption.APPEND);
        }catch (IOException e) {
            e.printStackTrace();
        }
    }


    public Optional<User> getUserByUsername(String userName) {
        try {
            List<String> userList = Files.readAllLines(userPath);

            for (String data : userList) {
                String[] userData = data.split("#");

                if (userData[3].equals(userName)) {
                    return Optional.of(User.builder()
                            .id(userData[0])
                            .fullName(userData[1])
                            .gmail(userData[2])
                            .userName(userData[3])
                            .password(userData[4])
                            .build());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    public List<String> getAllUsers() {
        List<String> list;

        try {
            list = Files.readAllLines(userPath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    public List<String> getAllChats() {
        try {
            if (!Files.exists(chatPath)) {
                Files.createFile(chatPath);
            }

            return Files.readAllLines(chatPath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveChat(Chat chat) {
        try {
            if (!Files.exists(chatPath)) {
                Files.createFile(chatPath);
            }

            Files.writeString(chatPath, chat + "\n", StandardOpenOption.APPEND);
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
