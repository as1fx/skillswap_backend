package com.nax.skillswap_backend.dto;

import com.nax.skillswap_backend.model.SkillType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SkillRequest {

    @NotNull(message = "Skill ID Cannot be Null")
    private Long skillId;

    @NotNull(message = "Skill Type Cannot be Null ")
    private SkillType type;

}
