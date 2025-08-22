package org.bouncycastle.util.test;

import java.io.PrintStream;
import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.util.a;

public abstract class b implements d {
    public static void q(d dVar) {
        r(dVar, System.out);
    }

    public static void r(d dVar, PrintStream printStream) {
        f a10 = dVar.a();
        if (a10.g() != null) {
            a10.g().printStackTrace(printStream);
        }
        printStream.println(a10);
    }

    public static void s(d[] dVarArr) {
        t(dVarArr, System.out);
    }

    public static void t(d[] dVarArr, PrintStream printStream) {
        Vector vector = new Vector();
        for (int i10 = 0; i10 != dVarArr.length; i10++) {
            f a10 = dVarArr[i10].a();
            if (!a10.a()) {
                vector.addElement(a10);
            }
            if (a10.g() != null) {
                a10.g().printStackTrace(printStream);
            }
            printStream.println(a10);
        }
        printStream.println("-----");
        if (vector.isEmpty()) {
            printStream.println("All tests successful.");
            return;
        }
        printStream.println("Completed with " + vector.size() + " FAILURES:");
        Enumeration elements = vector.elements();
        while (elements.hasMoreElements()) {
            PrintStream printStream2 = System.out;
            printStream2.println("=>  " + ((f) elements.nextElement()));
        }
    }

    private f u() {
        return c.f(this, "Okay");
    }

    public f a() {
        try {
            p();
            return u();
        } catch (TestFailedException e10) {
            return e10.getResult();
        } catch (Exception e11) {
            return c.d(this, "Exception: " + e11, e11);
        }
    }

    /* access modifiers changed from: protected */
    public boolean b(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        return a.f(bArr, i10, i11, bArr2, i12, i13);
    }

    /* access modifiers changed from: protected */
    public boolean c(byte[] bArr, byte[] bArr2) {
        return a.g(bArr, bArr2);
    }

    /* access modifiers changed from: protected */
    public boolean d(byte[][] bArr, byte[][] bArr2) {
        if (bArr == null && bArr2 == null) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (!c(bArr[i10], bArr2[i10])) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void e(String str) {
        throw new TestFailedException(c.b(this, str));
    }

    /* access modifiers changed from: protected */
    public void f(String str, Object obj, Object obj2) {
        throw new TestFailedException(c.c(this, str, obj, obj2));
    }

    /* access modifiers changed from: protected */
    public void g(String str, Throwable th2) {
        throw new TestFailedException(c.d(this, str, th2));
    }

    public abstract String getName();

    /* access modifiers changed from: protected */
    public void h(int i10, int i11) {
        if (i10 != i11) {
            throw new TestFailedException(c.b(this, "no message"));
        }
    }

    /* access modifiers changed from: protected */
    public void i(long j10, long j11) {
        if (j10 != j11) {
            throw new TestFailedException(c.b(this, "no message"));
        }
    }

    /* access modifiers changed from: protected */
    public void j(Object obj, Object obj2) {
        if (!obj.equals(obj2)) {
            throw new TestFailedException(c.b(this, "no message"));
        }
    }

    /* access modifiers changed from: protected */
    public void k(String str, long j10, long j11) {
        if (j10 != j11) {
            throw new TestFailedException(c.b(this, str));
        }
    }

    /* access modifiers changed from: protected */
    public void l(String str, Object obj, Object obj2) {
        if (obj != null || obj2 != null) {
            if (obj == null) {
                throw new TestFailedException(c.b(this, str));
            } else if (obj2 == null) {
                throw new TestFailedException(c.b(this, str));
            } else if (!obj.equals(obj2)) {
                throw new TestFailedException(c.b(this, str));
            }
        }
    }

    /* access modifiers changed from: protected */
    public void m(String str, boolean z10, boolean z11) {
        if (z10 != z11) {
            throw new TestFailedException(c.b(this, str));
        }
    }

    /* access modifiers changed from: protected */
    public void n(String str, boolean z10) {
        if (!z10) {
            throw new TestFailedException(c.b(this, str));
        }
    }

    /* access modifiers changed from: protected */
    public void o(boolean z10) {
        if (!z10) {
            throw new TestFailedException(c.b(this, "no message"));
        }
    }

    public abstract void p() throws Exception;
}
