package com.bluewhale.financialcycle.financial.expected.model.converter;

import com.bluewhale.financialcycle.financial.expected.model.pattern.Pattern;
import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.AbstractPatternDetail;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.RequiredArgsConstructor;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Converter(autoApply = true)
@RequiredArgsConstructor
public class PatternConverter implements AttributeConverter<Pattern, String> {

    private final ObjectMapper objectMapper;

    @Override
    public String convertToDatabaseColumn(Pattern attribute) {
        String patternJson;
        try {
            patternJson = objectMapper.writeValueAsString(attribute);
        } catch (JacksonException e) {
            throw new IllegalStateException("Failed to serialize DoseFrequency", e);
        }
        return patternJson;
    }

    @Override
    public Pattern convertToEntityAttribute(String dbData) {
        Map<String, Object> patternMap;
        try {
            patternMap = objectMapper.readValue(dbData, Map.class);
        } catch (JacksonException e) {
            throw new IllegalStateException("Failed to deserialize DoseFrequency", e);
        }

        String typeStr = (String) patternMap.get("patternType");
        Map<String, Object> detailMap = (Map<String, Object>) patternMap.get("patternDetail");

        PatternType type = PatternType.valueOf(typeStr);
        AbstractPatternDetail detail = objectMapper.convertValue(detailMap, type.getDetailClass());

        return Pattern.of(type, detail);
    }
}
