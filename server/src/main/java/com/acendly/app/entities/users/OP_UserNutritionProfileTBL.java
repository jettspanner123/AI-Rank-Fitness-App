package com.acendly.app.entities.users;

import com.acendly.app.constants.OP_UserNutritionProfileCON;
import com.acendly.app.shared.enums.Allergy;
import com.acendly.app.shared.enums.DietType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = OP_UserNutritionProfileCON.TABLE_NAME)
@EntityListeners(AuditingEntityListener.class)
@Getter
@SuperBuilder
@NoArgsConstructor
public class OP_UserNutritionProfileTBL {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = OP_UserNutritionProfileCON.configKeys.ID, nullable = false, updatable = false)
    private UUID id;

    @Column(name = OP_UserNutritionProfileCON.configKeys.USER_ID, nullable = false, updatable = false)
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(name = OP_UserNutritionProfileCON.configKeys.DIET_TYPE, nullable = false)
    private DietType dietType;

    @Column(name = OP_UserNutritionProfileCON.configKeys.CALORIE_TARGET, nullable = false)
    private Integer calorieTarget;

    @Column(name = OP_UserNutritionProfileCON.configKeys.PROTEIN_TARGET, nullable = false)
    private Integer proteinTarget;

    @Column(name = OP_UserNutritionProfileCON.configKeys.CARBS_TARGET, nullable = false)
    private Integer carbsTarget;

    @Column(name = OP_UserNutritionProfileCON.configKeys.FATS_TARGET, nullable = false)
    private Integer fatsTarget;

    @Column(name = OP_UserNutritionProfileCON.configKeys.MEALS_PER_DAY, nullable = false)
    private Integer mealsPerDay;

    @ElementCollection(targetClass = Allergy.class)
    @CollectionTable(
            name = OP_UserNutritionProfileCON.ALLERGIES_TABLE,
            joinColumns = @JoinColumn(name = OP_UserNutritionProfileCON.configKeys.PROFILE_ID)
    )
    @Enumerated(EnumType.STRING)
    @Column(name = OP_UserNutritionProfileCON.configKeys.ALLERGY, nullable = false)
    private Set<Allergy> allergies;

    @ElementCollection
    @CollectionTable(
            name = OP_UserNutritionProfileCON.DISLIKED_FOODS_TABLE,
            joinColumns = @JoinColumn(name = OP_UserNutritionProfileCON.configKeys.PROFILE_ID)
    )
    @Column(name = OP_UserNutritionProfileCON.configKeys.FOOD, nullable = false)
    private List<String> dislikedFoods;

    @CreatedDate
    @Column(name = OP_UserNutritionProfileCON.configKeys.CREATED_AT, nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = OP_UserNutritionProfileCON.configKeys.UPDATED_AT)
    private LocalDateTime updatedAt;
}
