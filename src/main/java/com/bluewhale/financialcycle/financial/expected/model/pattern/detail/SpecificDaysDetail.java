package com.bluewhale.financialcycle.financial.expected.model.pattern.detail;

import com.bluewhale.financialcycle.financial.expected.model.pattern.Days;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.ToString;

import java.util.Set;

@Getter
@ToString
public class SpecificDaysDetail extends AbstractPatternDetail {

    private final Set<SpecificDaySet> specificDaySets;

    @JsonCreator
    public SpecificDaysDetail(@JsonProperty("specificDateSets") Set<SpecificDaySet> specificDaySets) {
        this.specificDaySets = specificDaySets;
    }

    public record SpecificDaySet(
            Set<Days> days
    ) {
        @JsonCreator
        public SpecificDaySet(
                @JsonProperty("days") Set<Days> days
        ) {
            this.days = days;
        }
    }
}
