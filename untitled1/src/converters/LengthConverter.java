package converters;

import enums.LengthEnum;
import exceptions.ConversionException;

public class LengthConverter implements BaseConverter<LengthEnum> {
    @Override
    public double convert(double value, LengthEnum from, LengthEnum to) throws ConversionException {
        if (from == to) {
            return value;
        }

        double valueInMeters;
        switch (from) {
            case METER:
                valueInMeters = value;
                break;
            case KILOMETER:
                valueInMeters = value * 1000.0;
                break;
            case MILE:
                valueInMeters = value * 1609.34;
                break;
            default:
                throw new ConversionException("Unknown length unit: " + from);
        }

        switch (to) {
            case METER:
                return valueInMeters;
            case KILOMETER:
                return valueInMeters / 1000.0;
            case MILE:
                return valueInMeters / 1609.34;
            default:
                throw new ConversionException("Unknown length unit: " + to);
        }
    }
}