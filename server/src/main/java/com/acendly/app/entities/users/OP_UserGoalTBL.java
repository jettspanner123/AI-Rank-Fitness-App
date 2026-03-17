package com.acendly.app.entities.users;

import com.acendly.app.constants.OP_UserGoalCON;
import com.acendly.app.shared.enums.PrimaryGoal;
import com.acendly.app.shared.enums.Priority;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = OP_UserGoalCON.TABLE_NAME)
@EntityListeners(AuditingEntityListener.class)
@Getter
@SuperBuilder
@NoArgsConstructor
public class OP_UserGoalTBL {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = OP_UserGoalCON.configKeys.ID, nullable = false, updatable = false)
    private UUID id;

    @Column(name = OP_UserGoalCON.configKeys.USER_ID, nullable = false, updatable = false)
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(name = OP_UserGoalCON.configKeys.PRIMARY_GOAL, nullable = false)
    private PrimaryGoal primaryGoal;

    @Column(name = OP_UserGoalCON.configKeys.TARGET_WEIGHT, nullable = false)
    private Double targetWeight;

    @Column(name = OP_UserGoalCON.configKeys.TARGET_BODY_FAT, nullable = false)
    private Double targetBodyFat;

    @Column(name = OP_UserGoalCON.configKeys.TARGET_MUSCLE_MASS, nullable = false)
    private Double targetMuscleMass;

    @Column(name = OP_UserGoalCON.configKeys.WEEKLY_WEIGHT_CHANGE_GOAL, nullable = false)
    private Double weeklyWeightChangeGoal;

    @Column(name = OP_UserGoalCON.configKeys.DEADLINE_DATE, nullable = false)
    private LocalDate deadlineDate;

    @Enumerated(EnumType.STRING)
    @Column(name = OP_UserGoalCON.configKeys.PRIORITY, nullable = false)
    private Priority priority;

    @CreatedDate
    @Column(name = OP_UserGoalCON.configKeys.CREATED_AT, nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = OP_UserGoalCON.configKeys.UPDATED_AT)
    private LocalDateTime updatedAt;
}
