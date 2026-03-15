package com.bluewhale.financialcycle.financial.expected.model.pattern.detail;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.ToString;


@Getter
@ToString
public class IntervalDetail extends AbstractPatternDetail {

    private final Integer interval;

    @JsonCreator
    public IntervalDetail(
            @JsonProperty("interval") Integer interval
    ) {
        this.interval = interval;
    }
}
