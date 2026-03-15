package com.bluewhale.financialcycle.financial.expected.model.pattern;

import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.AbstractPatternDetail;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@EqualsAndHashCode
public class Pattern {

    private final PatternType patternType;
    private final AbstractPatternDetail patternDetail;

    public static Pattern of(PatternType type, AbstractPatternDetail detail) {
        if (!type.supportsDetailClass(detail.getClass())) {
            throw new IllegalArgumentException("Type mismatch: " + type + " vs " + detail.getClass());
        }
        return new Pattern(type, detail);
    }

    @JsonCreator
    public Pattern(
            @JsonProperty("patternType") PatternType patternType,
            @JsonProperty("patternDetail") AbstractPatternDetail patternDetail
    ) {
        this.patternType = patternType;
        this.patternDetail = patternDetail;
    }
}
