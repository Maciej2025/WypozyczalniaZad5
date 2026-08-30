package org.example;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class User{
    private String id;
    private String login;
    private String passwordHash;
    private Role role;
}