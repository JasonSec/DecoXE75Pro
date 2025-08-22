package io.netty.util.internal.shaded.org.jctools.util;

import sun.misc.Unsafe;

public final class UnsafeRefArrayAccess {
    public static final long REF_ARRAY_BASE;
    public static final int REF_ELEMENT_SHIFT;

    static {
        int i10;
        Unsafe unsafe = UnsafeAccess.UNSAFE;
        Class<Object[]> cls = Object[].class;
        int arrayIndexScale = unsafe.arrayIndexScale(cls);
        if (4 == arrayIndexScale) {
            i10 = 2;
        } else if (8 == arrayIndexScale) {
            i10 = 3;
        } else {
            throw new IllegalStateException("Unknown pointer size: " + arrayIndexScale);
        }
        REF_ELEMENT_SHIFT = i10;
        REF_ARRAY_BASE = (long) unsafe.arrayBaseOffset(cls);
    }

    public static <E> E[] allocateRefArray(int i10) {
        return new Object[i10];
    }

    public static long calcCircularRefElementOffset(long j10, long j11) {
        return REF_ARRAY_BASE + ((j10 & j11) << REF_ELEMENT_SHIFT);
    }

    public static long calcRefElementOffset(long j10) {
        return REF_ARRAY_BASE + (j10 << REF_ELEMENT_SHIFT);
    }

    public static <E> E lpRefElement(E[] eArr, long j10) {
        return UnsafeAccess.UNSAFE.getObject(eArr, j10);
    }

    public static <E> E lvRefElement(E[] eArr, long j10) {
        return UnsafeAccess.UNSAFE.getObjectVolatile(eArr, j10);
    }

    public static <E> void soRefElement(E[] eArr, long j10, E e10) {
        UnsafeAccess.UNSAFE.putOrderedObject(eArr, j10, e10);
    }

    public static <E> void spRefElement(E[] eArr, long j10, E e10) {
        UnsafeAccess.UNSAFE.putObject(eArr, j10, e10);
    }
}
