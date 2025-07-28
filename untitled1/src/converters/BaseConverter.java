package converters;

import exceptions.ConversionException;

public interface BaseConverter<T extends Enum<T>> {
    double convert(double value, T from, T to) throws ConversionException;
}
