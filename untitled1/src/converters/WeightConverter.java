package converters;

import enums.WeightEnum;
import exceptions.ConversionException;

public class WeightConverter implements BaseConverter<WeightEnum> {
    @Override
    public double convert(double value, WeightEnum from, WeightEnum to) throws ConversionException {
        if (from == to) {
            return value;
        }

        double valueInKg;
        switch (from) {
            case KILOGRAM:
                valueInKg = value;
                break;
            case POUND:
                valueInKg = value * 0.453592;
                break;
            case OUNCE:
                valueInKg = value * 0.0283495;
                break;
            default:
                throw new ConversionException("Unknown weight unit: " + from);
        }

        switch (to) {
            case KILOGRAM:
                return valueInKg;
            case POUND:
                return valueInKg * 2.20462;
            case OUNCE:
                return valueInKg * 35.274;
            default:
                throw new ConversionException("Unknown weight unit: " + to);
        }
    }
}
