package org.example.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class User {
    private String id;
    private String fullName;
    private String gmail;
    private String userName;
    private String password;

    @Override
    public String toString() {
        return "%s#%s#%s#%s#%s".formatted(id, fullName, gmail, userName, password);
    }
}
