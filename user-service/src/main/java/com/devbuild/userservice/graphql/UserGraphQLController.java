package com.devbuild.userservice.graphql;

import com.devbuild.userservice.dto.CreateUserRequest;
import com.devbuild.userservice.dto.UserDTO;
import com.devbuild.userservice.enums.UserRole;
import com.devbuild.userservice.services.UserService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserGraphQLController {

    private final UserService userService;

    public UserGraphQLController(UserService userService) {
        this.userService = userService;
    }

    // ---------- QUERIES ----------

    @QueryMapping
    public List<UserDTO> users() {
        // adapte si ta méthode s'appelle autrement
        return userService.getAllUsers();
    }

    @QueryMapping
    public UserDTO userById(@Argument String id) {
        return userService.getUserById(id);
    }

    // ---------- MUTATIONS ----------

    @MutationMapping
    public UserDTO createUser(@Argument CreateUserInput input) {
        // On mappe l'input GraphQL vers ton DTO de création
        CreateUserRequest request = CreateUserRequest.builder()
                .email(input.getEmail())
                .firstName(input.getFirstName())
                .lastName(input.getLastName())
                .phone(input.getPhone())
                .role(UserRole.valueOf(input.getRole())) // adapte à ton enum
                .build();

        return userService.createUser(request);
    }

    // Classe interne correspondant à CreateUserInput du schema.graphqls
    public static class CreateUserInput {
        private String email;
        private String firstName;
        private String lastName;
        private String phone;
        private String role;

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }

        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }

        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
}
