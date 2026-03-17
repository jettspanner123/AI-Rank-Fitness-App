package com.acendly.app.entities.users;

import com.acendly.app.constants.OP_UserEntityCON;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = OP_UserEntityCON.TABLE_NAME)
@EntityListeners(AuditingEntityListener.class)
@Getter
@SuperBuilder
@NoArgsConstructor
public class OP_UserEntityTBL {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = OP_UserEntityCON.configKeys.ID, nullable = false, updatable = false)
    private UUID id;

    @Column(name = OP_UserEntityCON.configKeys.FIRST_NAME, nullable = false)
    private String firstName;

    @Column(name = OP_UserEntityCON.configKeys.LAST_NAME, nullable = false)
    private String lastName;

    @Column(name = OP_UserEntityCON.configKeys.USERNAME, nullable = false, unique = true)
    private String username;

    @Column(name = OP_UserEntityCON.configKeys.EMAIL, nullable = false, unique = true)
    private String email;

    @Column(name = OP_UserEntityCON.configKeys.PASSWORD, nullable = false)
    private String password;

    @CreatedDate
    @Column(name = OP_UserEntityCON.configKeys.CREATED_AT, nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = OP_UserEntityCON.configKeys.UPDATED_AT)
    private LocalDateTime updatedAt;
}
