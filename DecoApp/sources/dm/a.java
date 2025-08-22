package dm;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\f\u001a\u0015\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\f\u001a\u0015\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\f\u001a\r\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\b\u001a\u0015\u0010\u0007\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0006H\f\u001a\u0015\u0010\b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0006H\f\u001a\u0015\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0006H\f\u001a\r\u0010\n\u001a\u00020\u0006*\u00020\u0006H\b¨\u0006\u000b"}, d2 = {"", "other", "a", "e", "g", "c", "", "b", "f", "h", "d", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class a {
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte a(byte b10, byte b11) {
        return (byte) (b10 & b11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short b(short s10, short s11) {
        return (short) (s10 & s11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte c(byte b10) {
        return (byte) (~b10);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short d(short s10) {
        return (short) (~s10);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte e(byte b10, byte b11) {
        return (byte) (b10 | b11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short f(short s10, short s11) {
        return (short) (s10 | s11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte g(byte b10, byte b11) {
        return (byte) (b10 ^ b11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short h(short s10, short s11) {
        return (short) (s10 ^ s11);
    }
}
