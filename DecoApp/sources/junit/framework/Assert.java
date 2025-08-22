package junit.framework;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

@Deprecated
public class Assert {
    protected Assert() {
    }

    public static void assertEquals(byte b10, byte b11) {
        assertEquals((String) null, b10, b11);
    }

    public static void assertEquals(char c10, char c11) {
        assertEquals((String) null, c10, c11);
    }

    public static void assertEquals(double d10, double d11, double d12) {
        assertEquals((String) null, d10, d11, d12);
    }

    public static void assertEquals(float f10, float f11, float f12) {
        assertEquals((String) null, f10, f11, f12);
    }

    public static void assertEquals(int i10, int i11) {
        assertEquals((String) null, i10, i11);
    }

    public static void assertEquals(long j10, long j11) {
        assertEquals((String) null, j10, j11);
    }

    public static void assertEquals(Object obj, Object obj2) {
        assertEquals((String) null, obj, obj2);
    }

    public static void assertEquals(String str, byte b10, byte b11) {
        assertEquals(str, (Object) Byte.valueOf(b10), (Object) Byte.valueOf(b11));
    }

    public static void assertEquals(String str, char c10, char c11) {
        assertEquals(str, (Object) Character.valueOf(c10), (Object) Character.valueOf(c11));
    }

    public static void assertEquals(String str, double d10, double d11, double d12) {
        if (Double.compare(d10, d11) != 0 && Math.abs(d10 - d11) > d12) {
            failNotEquals(str, new Double(d10), new Double(d11));
        }
    }

    public static void assertEquals(String str, float f10, float f11, float f12) {
        if (Float.compare(f10, f11) != 0 && Math.abs(f10 - f11) > f12) {
            failNotEquals(str, new Float(f10), new Float(f11));
        }
    }

    public static void assertEquals(String str, int i10, int i11) {
        assertEquals(str, (Object) Integer.valueOf(i10), (Object) Integer.valueOf(i11));
    }

    public static void assertEquals(String str, long j10, long j11) {
        assertEquals(str, (Object) Long.valueOf(j10), (Object) Long.valueOf(j11));
    }

    public static void assertEquals(String str, Object obj, Object obj2) {
        if (obj != null || obj2 != null) {
            if (obj == null || !obj.equals(obj2)) {
                failNotEquals(str, obj, obj2);
            }
        }
    }

    public static void assertEquals(String str, String str2) {
        assertEquals((String) null, str, str2);
    }

    public static void assertEquals(String str, String str2, String str3) {
        if (str2 != null || str3 != null) {
            if (str2 == null || !str2.equals(str3)) {
                if (str == null) {
                    str = "";
                }
                throw new ComparisonFailure(str, str2, str3);
            }
        }
    }

    public static void assertEquals(String str, short s10, short s11) {
        assertEquals(str, (Object) Short.valueOf(s10), (Object) Short.valueOf(s11));
    }

    public static void assertEquals(String str, boolean z10, boolean z11) {
        assertEquals(str, (Object) Boolean.valueOf(z10), (Object) Boolean.valueOf(z11));
    }

    public static void assertEquals(short s10, short s11) {
        assertEquals((String) null, s10, s11);
    }

    public static void assertEquals(boolean z10, boolean z11) {
        assertEquals((String) null, z10, z11);
    }

    public static void assertFalse(String str, boolean z10) {
        assertTrue(str, !z10);
    }

    public static void assertFalse(boolean z10) {
        assertFalse((String) null, z10);
    }

    public static void assertNotNull(Object obj) {
        assertNotNull((String) null, obj);
    }

    public static void assertNotNull(String str, Object obj) {
        assertTrue(str, obj != null);
    }

    public static void assertNotSame(Object obj, Object obj2) {
        assertNotSame((String) null, obj, obj2);
    }

    public static void assertNotSame(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            failSame(str);
        }
    }

    public static void assertNull(Object obj) {
        if (obj != null) {
            assertNull("Expected: <null> but was: " + obj.toString(), obj);
        }
    }

    public static void assertNull(String str, Object obj) {
        assertTrue(str, obj == null);
    }

    public static void assertSame(Object obj, Object obj2) {
        assertSame((String) null, obj, obj2);
    }

    public static void assertSame(String str, Object obj, Object obj2) {
        if (obj != obj2) {
            failNotSame(str, obj, obj2);
        }
    }

    public static void assertTrue(String str, boolean z10) {
        if (!z10) {
            fail(str);
        }
    }

    public static void assertTrue(boolean z10) {
        assertTrue((String) null, z10);
    }

    public static void fail() {
        fail((String) null);
    }

    public static void fail(String str) {
        if (str == null) {
            throw new AssertionFailedError();
        }
        throw new AssertionFailedError(str);
    }

    public static void failNotEquals(String str, Object obj, Object obj2) {
        fail(format(str, obj, obj2));
    }

    public static void failNotSame(String str, Object obj, Object obj2) {
        String str2;
        if (str != null) {
            str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        } else {
            str2 = "";
        }
        fail(str2 + "expected same:<" + obj + "> was not:<" + obj2 + ">");
    }

    public static void failSame(String str) {
        String str2;
        if (str != null) {
            str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        } else {
            str2 = "";
        }
        fail(str2 + "expected not same");
    }

    public static String format(String str, Object obj, Object obj2) {
        String str2;
        if (str == null || str.length() <= 0) {
            str2 = "";
        } else {
            str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        return str2 + "expected:<" + obj + "> but was:<" + obj2 + ">";
    }
}
