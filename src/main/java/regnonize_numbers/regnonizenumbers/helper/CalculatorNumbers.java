package regnonize_numbers.regnonizenumbers.helper;

import java.util.HashMap;
import java.util.Map;

public enum CalculatorNumbers {
    NATURAL_NUMBERS(1) {
        @Override
        public boolean match(Object a, Object b) {
            if (a instanceof Integer && b instanceof Integer) {
                return (Integer) a > 0 && (Integer) b > 0;
            }
            return false;
        }
    };

    public abstract boolean match(Object a, Object b);

    private static final Map<Integer, CalculatorNumbers> VALUES = new HashMap<>();
    private final int code;

    CalculatorNumbers(int code) {
        this.code = code;
    }

    static {
        for (CalculatorNumbers matcher : values()) {
            VALUES.put(matcher.code, matcher);
        }
    }

    public static CalculatorNumbers fromCode(int code) {
        CalculatorNumbers matcher = VALUES.get(code);
        if (matcher == null) {
            throw new IllegalArgumentException("Invalid code: " + code);
        }
        return matcher;
    }

    public int getCode() {
        return code;
    }
}
