package converters;

import enums.TemperatureEnum;
import exceptions.ConversionException;

public class TemperatureConverter implements BaseConverter<TemperatureEnum> {
    @Override
    public double convert(double value, TemperatureEnum from, TemperatureEnum to) throws ConversionException {
        if (from == to) {
            return value;
        }

        double valueInCelsius;

        switch (from) {
            case CELSIUS:
                valueInCelsius = value;
                break;
            case KELVIN:
                valueInCelsius = value - 273.15;
                break;
            case FAHRENHEIT:
                valueInCelsius = (value - 32) * 5.0 / 9.0;
                break;
            default:
                throw new ConversionException("Unknown temperature unit: " + from);
        }

        switch (to) {
            case CELSIUS:
                return valueInCelsius;
            case KELVIN:
                return valueInCelsius + 273.15;
            case FAHRENHEIT:
                return valueInCelsius * 9.0 / 5.0 + 32;
            default:
                throw new ConversionException("Unknown temperature unit: " + to);
        }
    }
}