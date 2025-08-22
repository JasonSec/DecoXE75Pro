package androidx.constraintlayout.core.parser;

import java.io.PrintStream;

public class c {

    /* renamed from: f  reason: collision with root package name */
    protected static int f6334f = 80;

    /* renamed from: g  reason: collision with root package name */
    protected static int f6335g = 2;

    /* renamed from: a  reason: collision with root package name */
    private final char[] f6336a;

    /* renamed from: b  reason: collision with root package name */
    protected long f6337b = -1;

    /* renamed from: c  reason: collision with root package name */
    protected long f6338c = Long.MAX_VALUE;

    /* renamed from: d  reason: collision with root package name */
    protected b f6339d;

    /* renamed from: e  reason: collision with root package name */
    private int f6340e;

    public c(char[] cArr) {
        this.f6336a = cArr;
    }

    public void E(int i10) {
        this.f6340e = i10;
    }

    public void G(long j10) {
        this.f6337b = j10;
    }

    /* access modifiers changed from: protected */
    public String H(int i10, int i11) {
        return "";
    }

    /* access modifiers changed from: protected */
    public String J() {
        return "";
    }

    /* access modifiers changed from: protected */
    public void b(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(' ');
        }
    }

    public String c() {
        int i10;
        String str = new String(this.f6336a);
        long j10 = this.f6338c;
        if (j10 != Long.MAX_VALUE) {
            long j11 = this.f6337b;
            if (j10 >= j11) {
                i10 = (int) j11;
                return str.substring(i10, ((int) j10) + 1);
            }
        }
        j10 = this.f6337b;
        i10 = (int) j10;
        return str.substring(i10, ((int) j10) + 1);
    }

    public c d() {
        return this.f6339d;
    }

    /* access modifiers changed from: protected */
    public String f() {
        if (!CLParser.f6322d) {
            return "";
        }
        return p() + " -> ";
    }

    public long i() {
        return this.f6338c;
    }

    public float k() {
        if (this instanceof e) {
            return ((e) this).k();
        }
        return Float.NaN;
    }

    public int m() {
        if (this instanceof e) {
            return ((e) this).m();
        }
        return 0;
    }

    public int n() {
        return this.f6340e;
    }

    public long o() {
        return this.f6337b;
    }

    /* access modifiers changed from: protected */
    public String p() {
        String cls = getClass().toString();
        return cls.substring(cls.lastIndexOf(46) + 1);
    }

    public boolean s() {
        return this.f6338c != Long.MAX_VALUE;
    }

    public boolean t() {
        return this.f6337b > -1;
    }

    public String toString() {
        long j10 = this.f6337b;
        long j11 = this.f6338c;
        if (j10 > j11 || j11 == Long.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.f6337b + "-" + this.f6338c + ")";
        }
        String substring = new String(this.f6336a).substring((int) this.f6337b, ((int) this.f6338c) + 1);
        return p() + " (" + this.f6337b + " : " + this.f6338c + ") <<" + substring + ">>";
    }

    public boolean u() {
        return this.f6337b == -1;
    }

    public void v(b bVar) {
        this.f6339d = bVar;
    }

    public void w(long j10) {
        if (this.f6338c == Long.MAX_VALUE) {
            this.f6338c = j10;
            if (CLParser.f6322d) {
                PrintStream printStream = System.out;
                printStream.println("closing " + hashCode() + " -> " + this);
            }
            b bVar = this.f6339d;
            if (bVar != null) {
                bVar.K(this);
            }
        }
    }
}
