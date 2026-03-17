package com.acendly.app.entities.users;

import com.acendly.app.constants.OP_UserMuscleRankCON;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = OP_UserMuscleRankCON.TABLE_NAME)
@EntityListeners(AuditingEntityListener.class)
@Getter
@SuperBuilder
@NoArgsConstructor
public class OP_UserMuscleRankTBL {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = OP_UserMuscleRankCON.configKeys.ID, nullable = false, updatable = false)
    private UUID id;

    @Column(name = OP_UserMuscleRankCON.configKeys.USER_ID, nullable = false, updatable = false)
    private UUID userId;

    @Column(name = OP_UserMuscleRankCON.configKeys.UPPER_CHEST, nullable = false)
    private Integer upperChest;

    @Column(name = OP_UserMuscleRankCON.configKeys.MIDDLE_CHEST, nullable = false)
    private Integer middleChest;

    @Column(name = OP_UserMuscleRankCON.configKeys.LOWER_CHEST, nullable = false)
    private Integer lowerChest;

    @Column(name = OP_UserMuscleRankCON.configKeys.FRONT_DELT, nullable = false)
    private Integer frontDelt;

    @Column(name = OP_UserMuscleRankCON.configKeys.SIDE_DELT, nullable = false)
    private Integer sideDelt;

    @Column(name = OP_UserMuscleRankCON.configKeys.REAR_DELT, nullable = false)
    private Integer rearDelt;

    @Column(name = OP_UserMuscleRankCON.configKeys.BICEPS_LONG_HEAD, nullable = false)
    private Integer bicepsLongHead;

    @Column(name = OP_UserMuscleRankCON.configKeys.BICEPS_SHORT_HEAD, nullable = false)
    private Integer bicepsShortHead;

    @Column(name = OP_UserMuscleRankCON.configKeys.TRICEPS_LONG_HEAD, nullable = false)
    private Integer tricepsLongHead;

    @Column(name = OP_UserMuscleRankCON.configKeys.TRICEPS_LATERAL_HEAD, nullable = false)
    private Integer tricepsLateralHead;

    @Column(name = OP_UserMuscleRankCON.configKeys.TRICEPS_MEDIAL_HEAD, nullable = false)
    private Integer tricepsMedialHead;

    @Column(name = OP_UserMuscleRankCON.configKeys.FOREARMS, nullable = false)
    private Integer forearms;

    @Column(name = OP_UserMuscleRankCON.configKeys.LATS, nullable = false)
    private Integer lats;

    @Column(name = OP_UserMuscleRankCON.configKeys.MID_BACK, nullable = false)
    private Integer midBack;

    @Column(name = OP_UserMuscleRankCON.configKeys.LOWER_BACK, nullable = false)
    private Integer lowerBack;

    @Column(name = OP_UserMuscleRankCON.configKeys.TRAPS, nullable = false)
    private Integer traps;

    @Column(name = OP_UserMuscleRankCON.configKeys.ABS, nullable = false)
    private Integer abs;

    @Column(name = OP_UserMuscleRankCON.configKeys.OBLIQUES, nullable = false)
    private Integer obliques;

    @Column(name = OP_UserMuscleRankCON.configKeys.GLUTES, nullable = false)
    private Integer glutes;

    @Column(name = OP_UserMuscleRankCON.configKeys.QUADS, nullable = false)
    private Integer quads;

    @Column(name = OP_UserMuscleRankCON.configKeys.HAMSTRINGS, nullable = false)
    private Integer hamstrings;

    @Column(name = OP_UserMuscleRankCON.configKeys.CALVES, nullable = false)
    private Integer calves;

    @CreatedDate
    @Column(name = OP_UserMuscleRankCON.configKeys.CREATED_AT, nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = OP_UserMuscleRankCON.configKeys.UPDATED_AT)
    private LocalDateTime updatedAt;
}
