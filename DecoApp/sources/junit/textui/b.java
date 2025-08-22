package junit.textui;

import java.io.PrintStream;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.g;
import junit.framework.h;
import junit.runner.a;
import junit.runner.c;

public class b extends a {

    /* renamed from: g  reason: collision with root package name */
    public static final int f92207g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final int f92208h = 1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f92209i = 2;

    /* renamed from: f  reason: collision with root package name */
    private a f92210f;

    public b() {
        this(System.out);
    }

    public b(PrintStream printStream) {
        this(new a(printStream));
    }

    public b(a aVar) {
        this.f92210f = aVar;
    }

    public static void G(String[] strArr) {
        try {
            if (!new b().N(strArr).q()) {
                System.exit(1);
            }
            System.exit(0);
        } catch (Exception e10) {
            System.err.println(e10.getMessage());
            System.exit(2);
        }
    }

    public static g I(Test test) {
        return new b().E(test);
    }

    public static void J(Class<? extends TestCase> cls) {
        I(new h((Class<?>) cls));
    }

    public static void K(Test test) {
        new b().F(test, true);
    }

    public void A(String str) {
    }

    /* access modifiers changed from: protected */
    public g D() {
        return new g();
    }

    public g E(Test test) {
        return F(test, false);
    }

    public g F(Test test, boolean z10) {
        g D = D();
        D.c(this.f92210f);
        long currentTimeMillis = System.currentTimeMillis();
        test.run(D);
        this.f92210f.g(D, System.currentTimeMillis() - currentTimeMillis);
        H(z10);
        return D;
    }

    /* access modifiers changed from: protected */
    public void H(boolean z10) {
        if (z10) {
            this.f92210f.p();
            try {
                System.in.read();
            } catch (Exception unused) {
            }
        }
    }

    /* access modifiers changed from: protected */
    public g L(String str, String str2, boolean z10) throws Exception {
        return F(h.e(p(str).asSubclass(TestCase.class), str2), z10);
    }

    public void M(a aVar) {
        this.f92210f = aVar;
    }

    public g N(String[] strArr) throws Exception {
        String str = "";
        String str2 = str;
        int i10 = 0;
        boolean z10 = false;
        while (i10 < strArr.length) {
            if (strArr[i10].equals("-wait")) {
                z10 = true;
            } else if (strArr[i10].equals("-c")) {
                i10++;
                str = g(strArr[i10]);
            } else if (strArr[i10].equals("-m")) {
                i10++;
                String str3 = strArr[i10];
                int lastIndexOf = str3.lastIndexOf(46);
                String substring = str3.substring(0, lastIndexOf);
                str2 = str3.substring(lastIndexOf + 1);
                str = substring;
            } else if (strArr[i10].equals("-v")) {
                System.err.println("JUnit " + c.a() + " by Kent Beck and Erich Gamma");
            } else {
                str = strArr[i10];
            }
            i10++;
        }
        if (!str.equals("")) {
            try {
                return !str2.equals("") ? L(str, str2, z10) : F(o(str), z10);
            } catch (Exception e10) {
                throw new Exception("Could not create and run test suite: " + e10);
            }
        } else {
            throw new Exception("Usage: TestRunner [-wait] testCaseName, where name is the name of the TestCase class");
        }
    }

    /* access modifiers changed from: protected */
    public void s(String str) {
        System.err.println(str);
        System.exit(1);
    }

    public void y(String str) {
    }

    public void z(int i10, Test test, Throwable th2) {
    }
}
