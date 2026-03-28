package regnonize_numbers.regnonizenumbers.helper;

import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class CalculatorNumbersConverter implements jakarta.persistence.AttributeConverter<CalculatorNumbers, Integer> {

    @Override
    public Integer convertToDatabaseColumn(CalculatorNumbers attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCode();
    }

    @Override
    public CalculatorNumbers convertToEntityAttribute(Integer dbData) {
        if (dbData == null) {
            return null;
        }
        return CalculatorNumbers.fromCode(dbData);
    }
    
}
