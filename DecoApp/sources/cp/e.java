package cp;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.pqc.math.linearalgebra.z;

public class e implements AlgorithmParameterSpec {

    /* renamed from: f  reason: collision with root package name */
    public static final String f98646f = "SHA-1";

    /* renamed from: g  reason: collision with root package name */
    public static final String f98647g = "SHA-224";

    /* renamed from: h  reason: collision with root package name */
    public static final String f98648h = "SHA-256";

    /* renamed from: i  reason: collision with root package name */
    public static final String f98649i = "SHA-384";

    /* renamed from: j  reason: collision with root package name */
    public static final String f98650j = "SHA-512";

    /* renamed from: k  reason: collision with root package name */
    public static final int f98651k = 11;

    /* renamed from: l  reason: collision with root package name */
    public static final int f98652l = 50;

    /* renamed from: a  reason: collision with root package name */
    private final int f98653a;

    /* renamed from: b  reason: collision with root package name */
    private final int f98654b;

    /* renamed from: c  reason: collision with root package name */
    private final int f98655c;

    /* renamed from: d  reason: collision with root package name */
    private int f98656d;

    /* renamed from: e  reason: collision with root package name */
    private final String f98657e;

    public e() {
        this(11, 50, "SHA-256");
    }

    public e(int i10) {
        this(i10, "SHA-256");
    }

    public e(int i10, int i11) {
        this(i10, i11, "SHA-256");
    }

    public e(int i10, int i11, int i12) {
        this(i10, i11, i12, "SHA-256");
    }

    public e(int i10, int i11, int i12, String str) {
        this.f98653a = i10;
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        } else if (i10 <= 32) {
            int i13 = 1 << i10;
            this.f98655c = i13;
            this.f98654b = i11;
            if (i11 < 0) {
                throw new IllegalArgumentException("t must be positive");
            } else if (i11 > i13) {
                throw new IllegalArgumentException("t must be less than n = 2^m");
            } else if (z.b(i12) != i10 || !z.f(i12)) {
                throw new IllegalArgumentException("polynomial is not a field polynomial for GF(2^m)");
            } else {
                this.f98656d = i12;
                this.f98657e = str;
            }
        } else {
            throw new IllegalArgumentException(" m is too large");
        }
    }

    public e(int i10, int i11, String str) {
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        } else if (i10 <= 32) {
            this.f98653a = i10;
            int i12 = 1 << i10;
            this.f98655c = i12;
            if (i11 < 0) {
                throw new IllegalArgumentException("t must be positive");
            } else if (i11 <= i12) {
                this.f98654b = i11;
                this.f98656d = z.e(i10);
                this.f98657e = str;
            } else {
                throw new IllegalArgumentException("t must be less than n = 2^m");
            }
        } else {
            throw new IllegalArgumentException("m is too large");
        }
    }

    public e(int i10, String str) {
        int i11 = 1;
        if (i10 >= 1) {
            int i12 = 0;
            while (i11 < i10) {
                i11 <<= 1;
                i12++;
            }
            this.f98654b = (i11 >>> 1) / i12;
            this.f98653a = i12;
            this.f98655c = i11;
            this.f98656d = z.e(i12);
            this.f98657e = str;
            return;
        }
        throw new IllegalArgumentException("key size must be positive");
    }

    public String a() {
        return this.f98657e;
    }

    public int b() {
        return this.f98656d;
    }

    public int c() {
        return this.f98653a;
    }

    public int d() {
        return this.f98655c;
    }

    public int e() {
        return this.f98654b;
    }
}
