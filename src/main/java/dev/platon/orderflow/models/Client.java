package dev.platon.orderflow.models;

import dev.platon.orderflow.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.context.annotation.Conditional;

@Entity
@Table(name = "clients")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "client_id")
    Integer id;
    @Column(name="user_name", nullable = false,length = 100)
    String userName;
    @Column(name="user_pass", nullable = false, unique = true, check = @CheckConstraint(
            name = "check_len",
            constraint = "LENGTH(user_pass) >= 8 AND LENGTH(user_pass) <= 20"
        )
    )
    String userPass;
    @Column(name="email", nullable = false, unique = true, length = 255)
    String email;
    @Column(name="role", nullable = false)
    UserRole role;
}
