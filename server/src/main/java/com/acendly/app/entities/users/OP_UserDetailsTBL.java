package com.acendly.app.entities.users;

import com.acendly.app.constants.OP_UserDetailsCON;
import com.acendly.app.shared.enums.BodyType;
import com.acendly.app.shared.enums.Ethnicity;
import com.acendly.app.shared.enums.Gender;
import com.acendly.app.shared.enums.StrengthLevel;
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
@Table(name = OP_UserDetailsCON.TABLE_NAME)
@EntityListeners(AuditingEntityListener.class)
@Getter
@SuperBuilder
@NoArgsConstructor
public class OP_UserDetailsTBL {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = OP_UserDetailsCON.configKeys.ID, nullable = false, updatable = false)
    private UUID id;

    @Column(name = OP_UserDetailsCON.configKeys.USER_ID, nullable = false, updatable = false)
    private UUID userId;

    @Column(name = OP_UserDetailsCON.configKeys.WEIGHT_KG, nullable = false)
    private Double weightKg;

    @Column(name = OP_UserDetailsCON.configKeys.HEIGHT_CM, nullable = false)
    private Double heightCm;

    @Enumerated(EnumType.STRING)
    @Column(name = OP_UserDetailsCON.configKeys.BODY_TYPE, nullable = false)
    private BodyType bodyType;

    @Enumerated(EnumType.STRING)
    @Column(name = OP_UserDetailsCON.configKeys.STRENGTH_LEVEL, nullable = false)
    private StrengthLevel strengthLevel;

    @Column(name = OP_UserDetailsCON.configKeys.AGE, nullable = false)
    private Integer age;

    @Enumerated(EnumType.STRING)
    @Column(name = OP_UserDetailsCON.configKeys.ETHNICITY, nullable = false)
    private Ethnicity ethnicity;

    @Enumerated(EnumType.STRING)
    @Column(name = OP_UserDetailsCON.configKeys.GENDER, nullable = false)
    private Gender gender;

    @CreatedDate
    @Column(name = OP_UserDetailsCON.configKeys.CREATED_AT, nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = OP_UserDetailsCON.configKeys.UPDATED_AT)
    private LocalDateTime updatedAt;
}
