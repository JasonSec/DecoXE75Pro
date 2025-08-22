package junit.framework;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public abstract class TestCase extends Assert implements Test {
    private String fName;

    public TestCase() {
        this.fName = null;
    }

    public TestCase(String str) {
        this.fName = str;
    }

    public static void assertEquals(byte b10, byte b11) {
        Assert.assertEquals(b10, b11);
    }

    public static void assertEquals(char c10, char c11) {
        Assert.assertEquals(c10, c11);
    }

    public static void assertEquals(double d10, double d11, double d12) {
        Assert.assertEquals(d10, d11, d12);
    }

    public static void assertEquals(float f10, float f11, float f12) {
        Assert.assertEquals(f10, f11, f12);
    }

    public static void assertEquals(int i10, int i11) {
        Assert.assertEquals(i10, i11);
    }

    public static void assertEquals(long j10, long j11) {
        Assert.assertEquals(j10, j11);
    }

    public static void assertEquals(Object obj, Object obj2) {
        Assert.assertEquals(obj, obj2);
    }

    public static void assertEquals(String str, byte b10, byte b11) {
        Assert.assertEquals(str, b10, b11);
    }

    public static void assertEquals(String str, char c10, char c11) {
        Assert.assertEquals(str, c10, c11);
    }

    public static void assertEquals(String str, double d10, double d11, double d12) {
        Assert.assertEquals(str, d10, d11, d12);
    }

    public static void assertEquals(String str, float f10, float f11, float f12) {
        Assert.assertEquals(str, f10, f11, f12);
    }

    public static void assertEquals(String str, int i10, int i11) {
        Assert.assertEquals(str, i10, i11);
    }

    public static void assertEquals(String str, long j10, long j11) {
        Assert.assertEquals(str, j10, j11);
    }

    public static void assertEquals(String str, Object obj, Object obj2) {
        Assert.assertEquals(str, obj, obj2);
    }

    public static void assertEquals(String str, String str2) {
        Assert.assertEquals(str, str2);
    }

    public static void assertEquals(String str, String str2, String str3) {
        Assert.assertEquals(str, str2, str3);
    }

    public static void assertEquals(String str, short s10, short s11) {
        Assert.assertEquals(str, s10, s11);
    }

    public static void assertEquals(String str, boolean z10, boolean z11) {
        Assert.assertEquals(str, z10, z11);
    }

    public static void assertEquals(short s10, short s11) {
        Assert.assertEquals(s10, s11);
    }

    public static void assertEquals(boolean z10, boolean z11) {
        Assert.assertEquals(z10, z11);
    }

    public static void assertFalse(String str, boolean z10) {
        Assert.assertFalse(str, z10);
    }

    public static void assertFalse(boolean z10) {
        Assert.assertFalse(z10);
    }

    public static void assertNotNull(Object obj) {
        Assert.assertNotNull(obj);
    }

    public static void assertNotNull(String str, Object obj) {
        Assert.assertNotNull(str, obj);
    }

    public static void assertNotSame(Object obj, Object obj2) {
        Assert.assertNotSame(obj, obj2);
    }

    public static void assertNotSame(String str, Object obj, Object obj2) {
        Assert.assertNotSame(str, obj, obj2);
    }

    public static void assertNull(Object obj) {
        Assert.assertNull(obj);
    }

    public static void assertNull(String str, Object obj) {
        Assert.assertNull(str, obj);
    }

    public static void assertSame(Object obj, Object obj2) {
        Assert.assertSame(obj, obj2);
    }

    public static void assertSame(String str, Object obj, Object obj2) {
        Assert.assertSame(str, obj, obj2);
    }

    public static void assertTrue(String str, boolean z10) {
        Assert.assertTrue(str, z10);
    }

    public static void assertTrue(boolean z10) {
        Assert.assertTrue(z10);
    }

    public static void fail() {
        Assert.fail();
    }

    public static void fail(String str) {
        Assert.fail(str);
    }

    public static void failNotEquals(String str, Object obj, Object obj2) {
        Assert.failNotEquals(str, obj, obj2);
    }

    public static void failNotSame(String str, Object obj, Object obj2) {
        Assert.failNotSame(str, obj, obj2);
    }

    public static void failSame(String str) {
        Assert.failSame(str);
    }

    public static String format(String str, Object obj, Object obj2) {
        return Assert.format(str, obj, obj2);
    }

    public int countTestCases() {
        return 1;
    }

    /* access modifiers changed from: protected */
    public g createResult() {
        return new g();
    }

    public String getName() {
        return this.fName;
    }

    public g run() {
        g createResult = createResult();
        run(createResult);
        return createResult;
    }

    public void run(g gVar) {
        gVar.k(this);
    }

    public void runBare() throws Throwable {
        setUp();
        try {
            runTest();
            try {
                tearDown();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable unused) {
        }
        if (th != null) {
            throw th;
        }
    }

    /* access modifiers changed from: protected */
    public void runTest() throws Throwable {
        assertNotNull("TestCase.fName cannot be null", this.fName);
        Method method = null;
        try {
            method = getClass().getMethod(this.fName, (Class[]) null);
        } catch (NoSuchMethodException unused) {
            fail("Method \"" + this.fName + "\" not found");
        }
        if (!Modifier.isPublic(method.getModifiers())) {
            fail("Method \"" + this.fName + "\" should be public");
        }
        try {
            method.invoke(this, new Object[0]);
        } catch (InvocationTargetException e10) {
            e10.fillInStackTrace();
            throw e10.getTargetException();
        } catch (IllegalAccessException e11) {
            e11.fillInStackTrace();
            throw e11;
        }
    }

    public void setName(String str) {
        this.fName = str;
    }

    /* access modifiers changed from: protected */
    public void setUp() throws Exception {
    }

    /* access modifiers changed from: protected */
    public void tearDown() throws Exception {
    }

    public String toString() {
        return getName() + "(" + getClass().getName() + ")";
    }
}
