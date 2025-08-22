package io.netty.handler.codec;

public final class UnsupportedValueConverter<V> implements ValueConverter<V> {
    private static final UnsupportedValueConverter INSTANCE = new UnsupportedValueConverter();

    private UnsupportedValueConverter() {
    }

    public static <V> UnsupportedValueConverter<V> instance() {
        return INSTANCE;
    }

    public V convertBoolean(boolean z10) {
        throw new UnsupportedOperationException();
    }

    public V convertByte(byte b10) {
        throw new UnsupportedOperationException();
    }

    public V convertChar(char c10) {
        throw new UnsupportedOperationException();
    }

    public V convertDouble(double d10) {
        throw new UnsupportedOperationException();
    }

    public V convertFloat(float f10) {
        throw new UnsupportedOperationException();
    }

    public V convertInt(int i10) {
        throw new UnsupportedOperationException();
    }

    public V convertLong(long j10) {
        throw new UnsupportedOperationException();
    }

    public V convertObject(Object obj) {
        throw new UnsupportedOperationException();
    }

    public V convertShort(short s10) {
        throw new UnsupportedOperationException();
    }

    public V convertTimeMillis(long j10) {
        throw new UnsupportedOperationException();
    }

    public boolean convertToBoolean(V v10) {
        throw new UnsupportedOperationException();
    }

    public byte convertToByte(V v10) {
        throw new UnsupportedOperationException();
    }

    public char convertToChar(V v10) {
        throw new UnsupportedOperationException();
    }

    public double convertToDouble(V v10) {
        throw new UnsupportedOperationException();
    }

    public float convertToFloat(V v10) {
        throw new UnsupportedOperationException();
    }

    public int convertToInt(V v10) {
        throw new UnsupportedOperationException();
    }

    public long convertToLong(V v10) {
        throw new UnsupportedOperationException();
    }

    public short convertToShort(V v10) {
        throw new UnsupportedOperationException();
    }

    public long convertToTimeMillis(V v10) {
        throw new UnsupportedOperationException();
    }
}
