package cp;

import java.security.InvalidParameterException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.pqc.math.linearalgebra.z;

public class f implements AlgorithmParameterSpec {

    /* renamed from: e  reason: collision with root package name */
    public static final int f98658e = 11;

    /* renamed from: f  reason: collision with root package name */
    public static final int f98659f = 50;

    /* renamed from: a  reason: collision with root package name */
    private int f98660a;

    /* renamed from: b  reason: collision with root package name */
    private int f98661b;

    /* renamed from: c  reason: collision with root package name */
    private int f98662c;

    /* renamed from: d  reason: collision with root package name */
    private int f98663d;

    public f() {
        this(11, 50);
    }

    public f(int i10) {
        if (i10 >= 1) {
            this.f98660a = 0;
            this.f98662c = 1;
            while (true) {
                int i11 = this.f98662c;
                if (i11 < i10) {
                    this.f98662c = i11 << 1;
                    this.f98660a++;
                } else {
                    int i12 = i11 >>> 1;
                    this.f98661b = i12;
                    int i13 = this.f98660a;
                    this.f98661b = i12 / i13;
                    this.f98663d = z.e(i13);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("key size must be positive");
        }
    }

    public f(int i10, int i11) throws InvalidParameterException {
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        } else if (i10 <= 32) {
            this.f98660a = i10;
            int i12 = 1 << i10;
            this.f98662c = i12;
            if (i11 < 0) {
                throw new IllegalArgumentException("t must be positive");
            } else if (i11 <= i12) {
                this.f98661b = i11;
                this.f98663d = z.e(i10);
            } else {
                throw new IllegalArgumentException("t must be less than n = 2^m");
            }
        } else {
            throw new IllegalArgumentException("m is too large");
        }
    }

    public f(int i10, int i11, int i12) {
        this.f98660a = i10;
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        } else if (i10 <= 32) {
            int i13 = 1 << i10;
            this.f98662c = i13;
            this.f98661b = i11;
            if (i11 < 0) {
                throw new IllegalArgumentException("t must be positive");
            } else if (i11 > i13) {
                throw new IllegalArgumentException("t must be less than n = 2^m");
            } else if (z.b(i12) != i10 || !z.f(i12)) {
                throw new IllegalArgumentException("polynomial is not a field polynomial for GF(2^m)");
            } else {
                this.f98663d = i12;
            }
        } else {
            throw new IllegalArgumentException(" m is too large");
        }
    }

    public int a() {
        return this.f98663d;
    }

    public int b() {
        return this.f98660a;
    }

    public int c() {
        return this.f98662c;
    }

    public int d() {
        return this.f98661b;
    }
}
