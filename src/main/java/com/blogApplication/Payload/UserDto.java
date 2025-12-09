package com.blogApplication.Payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class UserDto {

    private Integer id;

    @NotEmpty(message = "Name should not be empty")
    @Size(min = 4)
    private String name;

    @NotEmpty(message = "Email should not be empty")
    @Email
    private String email;

    @NotEmpty(message = "Password should not be empty")
    @Size(min = 3, max = 10)
    private String password;

    @NotEmpty(message = "gender should not be empty")
    private String gender;

    @NotNull(message = "Age should not be null")
    private int age;
}
