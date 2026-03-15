package com.bluewhale.financialcycle.financial.expected.model.pattern.detail;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.ToString;

import java.util.Set;

@Getter
@ToString
public class SpecificDatesDetail extends AbstractPatternDetail {

    private final Set<SpecificDateSet> specificDateSets;

    @JsonCreator
    public SpecificDatesDetail(@JsonProperty("specificDateSets") Set<SpecificDateSet> specificDateSets) {
        this.specificDateSets = specificDateSets;
    }

    public record SpecificDateSet(
            Set<Integer> dates
    ) {

        @JsonCreator
        public SpecificDateSet(
                @JsonProperty("dates") Set<Integer> dates
        ) {
            this.dates = dates;
        }
    }
}
