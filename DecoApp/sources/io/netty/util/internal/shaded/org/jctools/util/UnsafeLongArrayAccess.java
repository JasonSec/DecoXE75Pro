package io.netty.util.internal.shaded.org.jctools.util;

import sun.misc.Unsafe;

public final class UnsafeLongArrayAccess {
    public static final long LONG_ARRAY_BASE;
    public static final int LONG_ELEMENT_SHIFT = 3;

    static {
        Unsafe unsafe = UnsafeAccess.UNSAFE;
        Class<long[]> cls = long[].class;
        int arrayIndexScale = unsafe.arrayIndexScale(cls);
        if (8 == arrayIndexScale) {
            LONG_ARRAY_BASE = (long) unsafe.arrayBaseOffset(cls);
            return;
        }
        throw new IllegalStateException("Unknown pointer size: " + arrayIndexScale);
    }

    public static long[] allocateLongArray(int i10) {
        return new long[i10];
    }

    public static long calcCircularLongElementOffset(long j10, long j11) {
        return LONG_ARRAY_BASE + ((j10 & j11) << LONG_ELEMENT_SHIFT);
    }

    public static long calcLongElementOffset(long j10) {
        return LONG_ARRAY_BASE + (j10 << LONG_ELEMENT_SHIFT);
    }

    public static long lpLongElement(long[] jArr, long j10) {
        return UnsafeAccess.UNSAFE.getLong(jArr, j10);
    }

    public static long lvLongElement(long[] jArr, long j10) {
        return UnsafeAccess.UNSAFE.getLongVolatile(jArr, j10);
    }

    public static void soLongElement(long[] jArr, long j10, long j11) {
        UnsafeAccess.UNSAFE.putOrderedLong(jArr, j10, j11);
    }

    public static void spLongElement(long[] jArr, long j10, long j11) {
        UnsafeAccess.UNSAFE.putLong(jArr, j10, j11);
    }
}
