package utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Numeric helper methods.
 */
public final class NumberUtils {

    private NumberUtils() {
    }

    /**
     * Rounds salary values to two decimals.
     *
     * @param value raw value
     * @return rounded value
     */
    public static double roundToTwoDecimals(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
