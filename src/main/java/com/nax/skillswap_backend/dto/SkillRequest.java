package com.nax.skillswap_backend.dto;

import com.nax.skillswap_backend.model.SkillType;
import jakarta.validation.constraints.NotNull;

public class SkillRequest {

    @NotNull(message = "Skill ID Cannot be Null")
    private Long skillId;

    @NotNull(message = "Skill Type Cannot be Null ")
    private SkillType type;


    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    public SkillType getType() {
        return type;
    }

    public void setType(SkillType type) {
        this.type = type;
    }
}
