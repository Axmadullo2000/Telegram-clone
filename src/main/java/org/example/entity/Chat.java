package org.example.entity;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Builder
@Data
public class Chat {
    private String fromId;
    private String toId;

    private String message;
    private LocalDate localDate;
    private LocalTime localTime;

    @Override
    public String toString() {
        return "%s#%s#%s#%s#%s".formatted(fromId, toId, message, localDate, localTime);
    }

}
