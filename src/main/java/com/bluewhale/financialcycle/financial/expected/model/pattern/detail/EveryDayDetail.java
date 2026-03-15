package com.bluewhale.financialcycle.financial.expected.model.pattern.detail;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class EveryDayDetail extends AbstractPatternDetail {

    @JsonCreator
    public EveryDayDetail() {}
}
