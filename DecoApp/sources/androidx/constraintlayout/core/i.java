package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintStream;
import java.util.Arrays;

public class i implements b.a {

    /* renamed from: n  reason: collision with root package name */
    private static final boolean f5647n = false;

    /* renamed from: o  reason: collision with root package name */
    private static final boolean f5648o = true;

    /* renamed from: p  reason: collision with root package name */
    private static float f5649p = 0.001f;

    /* renamed from: a  reason: collision with root package name */
    private final int f5650a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f5651b = 16;

    /* renamed from: c  reason: collision with root package name */
    private int f5652c = 16;

    /* renamed from: d  reason: collision with root package name */
    int[] f5653d = new int[16];

    /* renamed from: e  reason: collision with root package name */
    int[] f5654e = new int[16];

    /* renamed from: f  reason: collision with root package name */
    int[] f5655f = new int[16];

    /* renamed from: g  reason: collision with root package name */
    float[] f5656g = new float[16];

    /* renamed from: h  reason: collision with root package name */
    int[] f5657h = new int[16];

    /* renamed from: i  reason: collision with root package name */
    int[] f5658i = new int[16];

    /* renamed from: j  reason: collision with root package name */
    int f5659j = 0;

    /* renamed from: k  reason: collision with root package name */
    int f5660k = -1;

    /* renamed from: l  reason: collision with root package name */
    private final b f5661l;

    /* renamed from: m  reason: collision with root package name */
    protected final c f5662m;

    i(b bVar, c cVar) {
        this.f5661l = bVar;
        this.f5662m = cVar;
        clear();
    }

    private void b(SolverVariable solverVariable, int i10) {
        int[] iArr;
        int i11 = solverVariable.f5535c % this.f5652c;
        int[] iArr2 = this.f5653d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f5654e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                }
                i12 = i13;
            }
            iArr[i12] = i10;
        }
        this.f5654e[i10] = -1;
    }

    private void c(int i10, SolverVariable solverVariable, float f10) {
        this.f5655f[i10] = solverVariable.f5535c;
        this.f5656g[i10] = f10;
        this.f5657h[i10] = -1;
        this.f5658i[i10] = -1;
        solverVariable.a(this.f5661l);
        solverVariable.f5545m++;
        this.f5659j++;
    }

    private void q() {
        for (int i10 = 0; i10 < this.f5652c; i10++) {
            if (this.f5653d[i10] != -1) {
                String str = hashCode() + " hash [" + i10 + "] => ";
                int i11 = this.f5653d[i10];
                boolean z10 = false;
                while (!z10) {
                    str = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f5655f[i11];
                    int i12 = this.f5654e[i11];
                    if (i12 != -1) {
                        i11 = i12;
                    } else {
                        z10 = true;
                    }
                }
                System.out.println(str);
            }
        }
    }

    private int r() {
        for (int i10 = 0; i10 < this.f5651b; i10++) {
            if (this.f5655f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void s() {
        int i10 = this.f5651b * 2;
        this.f5655f = Arrays.copyOf(this.f5655f, i10);
        this.f5656g = Arrays.copyOf(this.f5656g, i10);
        this.f5657h = Arrays.copyOf(this.f5657h, i10);
        this.f5658i = Arrays.copyOf(this.f5658i, i10);
        this.f5654e = Arrays.copyOf(this.f5654e, i10);
        for (int i11 = this.f5651b; i11 < i10; i11++) {
            this.f5655f[i11] = -1;
            this.f5654e[i11] = -1;
        }
        this.f5651b = i10;
    }

    private void t(int i10, SolverVariable solverVariable, float f10) {
        int r10 = r();
        c(r10, solverVariable, f10);
        if (i10 != -1) {
            this.f5657h[r10] = i10;
            int[] iArr = this.f5658i;
            iArr[r10] = iArr[i10];
            iArr[i10] = r10;
        } else {
            this.f5657h[r10] = -1;
            if (this.f5659j > 0) {
                this.f5658i[r10] = this.f5660k;
                this.f5660k = r10;
            } else {
                this.f5658i[r10] = -1;
            }
        }
        int i11 = this.f5658i[r10];
        if (i11 != -1) {
            this.f5657h[i11] = r10;
        }
        b(solverVariable, r10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void u(androidx.constraintlayout.core.SolverVariable r6) {
        /*
            r5 = this;
            int r6 = r6.f5535c
            int r0 = r5.f5652c
            int r0 = r6 % r0
            int[] r1 = r5.f5653d
            r2 = r1[r0]
            r3 = -1
            if (r2 != r3) goto L_0x000e
            return
        L_0x000e:
            int[] r4 = r5.f5655f
            r4 = r4[r2]
            if (r4 != r6) goto L_0x001d
            int[] r6 = r5.f5654e
            r4 = r6[r2]
            r1[r0] = r4
            r6[r2] = r3
            goto L_0x0039
        L_0x001d:
            int[] r0 = r5.f5654e
            r1 = r0[r2]
            if (r1 == r3) goto L_0x002b
            int[] r4 = r5.f5655f
            r4 = r4[r1]
            if (r4 == r6) goto L_0x002b
            r2 = r1
            goto L_0x001d
        L_0x002b:
            if (r1 == r3) goto L_0x0039
            int[] r4 = r5.f5655f
            r4 = r4[r1]
            if (r4 != r6) goto L_0x0039
            r6 = r0[r1]
            r0[r2] = r6
            r0[r1] = r3
        L_0x0039:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.i.u(androidx.constraintlayout.core.SolverVariable):void");
    }

    public void a() {
        int i10 = this.f5659j;
        int i11 = this.f5660k;
        int i12 = 0;
        while (i12 < i10) {
            float[] fArr = this.f5656g;
            fArr[i11] = fArr[i11] * -1.0f;
            i11 = this.f5658i[i11];
            if (i11 != -1) {
                i12++;
            } else {
                return;
            }
        }
    }

    public void clear() {
        int i10 = this.f5659j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable g10 = g(i11);
            if (g10 != null) {
                g10.j(this.f5661l);
            }
        }
        for (int i12 = 0; i12 < this.f5651b; i12++) {
            this.f5655f[i12] = -1;
            this.f5654e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f5652c; i13++) {
            this.f5653d[i13] = -1;
        }
        this.f5659j = 0;
        this.f5660k = -1;
    }

    public int d() {
        return this.f5659j;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0032 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int e(androidx.constraintlayout.core.SolverVariable r4) {
        /*
            r3 = this;
            int r0 = r3.f5659j
            r1 = -1
            if (r0 == 0) goto L_0x0033
            if (r4 != 0) goto L_0x0008
            goto L_0x0033
        L_0x0008:
            int r4 = r4.f5535c
            int r0 = r3.f5652c
            int r0 = r4 % r0
            int[] r2 = r3.f5653d
            r0 = r2[r0]
            if (r0 != r1) goto L_0x0015
            return r1
        L_0x0015:
            int[] r2 = r3.f5655f
            r2 = r2[r0]
            if (r2 != r4) goto L_0x001c
            return r0
        L_0x001c:
            int[] r2 = r3.f5654e
            r0 = r2[r0]
            if (r0 == r1) goto L_0x0029
            int[] r2 = r3.f5655f
            r2 = r2[r0]
            if (r2 == r4) goto L_0x0029
            goto L_0x001c
        L_0x0029:
            if (r0 != r1) goto L_0x002c
            return r1
        L_0x002c:
            int[] r2 = r3.f5655f
            r2 = r2[r0]
            if (r2 != r4) goto L_0x0033
            return r0
        L_0x0033:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.i.e(androidx.constraintlayout.core.SolverVariable):int");
    }

    public boolean f(SolverVariable solverVariable) {
        return e(solverVariable) != -1;
    }

    public SolverVariable g(int i10) {
        int i11 = this.f5659j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f5660k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f5662m.f5577d[this.f5655f[i12]];
            }
            i12 = this.f5658i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    public void h(SolverVariable solverVariable, float f10, boolean z10) {
        float f11 = f5649p;
        if (f10 <= (-f11) || f10 >= f11) {
            int e10 = e(solverVariable);
            if (e10 == -1) {
                m(solverVariable, f10);
                return;
            }
            float[] fArr = this.f5656g;
            float f12 = fArr[e10] + f10;
            fArr[e10] = f12;
            float f13 = f5649p;
            if (f12 > (-f13) && f12 < f13) {
                fArr[e10] = 0.0f;
                i(solverVariable, z10);
            }
        }
    }

    public float i(SolverVariable solverVariable, boolean z10) {
        int e10 = e(solverVariable);
        if (e10 == -1) {
            return 0.0f;
        }
        u(solverVariable);
        float f10 = this.f5656g[e10];
        if (this.f5660k == e10) {
            this.f5660k = this.f5658i[e10];
        }
        this.f5655f[e10] = -1;
        int[] iArr = this.f5657h;
        int i10 = iArr[e10];
        if (i10 != -1) {
            int[] iArr2 = this.f5658i;
            iArr2[i10] = iArr2[e10];
        }
        int i11 = this.f5658i[e10];
        if (i11 != -1) {
            iArr[i11] = iArr[e10];
        }
        this.f5659j--;
        solverVariable.f5545m--;
        if (z10) {
            solverVariable.j(this.f5661l);
        }
        return f10;
    }

    public int j() {
        return 0;
    }

    public void k() {
        int i10 = this.f5659j;
        System.out.print("{ ");
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable g10 = g(i11);
            if (g10 != null) {
                PrintStream printStream = System.out;
                printStream.print(g10 + " = " + n(i11) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
        }
        System.out.println(" }");
    }

    public float l(b bVar, boolean z10) {
        float o10 = o(bVar.f5568a);
        i(bVar.f5568a, z10);
        i iVar = (i) bVar.f5572e;
        int d10 = iVar.d();
        int i10 = 0;
        int i11 = 0;
        while (i10 < d10) {
            int i12 = iVar.f5655f[i11];
            if (i12 != -1) {
                h(this.f5662m.f5577d[i12], iVar.f5656g[i11] * o10, z10);
                i10++;
            }
            i11++;
        }
        return o10;
    }

    public void m(SolverVariable solverVariable, float f10) {
        float f11 = f5649p;
        if (f10 <= (-f11) || f10 >= f11) {
            if (this.f5659j == 0) {
                c(0, solverVariable, f10);
                b(solverVariable, 0);
                this.f5660k = 0;
                return;
            }
            int e10 = e(solverVariable);
            if (e10 != -1) {
                this.f5656g[e10] = f10;
                return;
            }
            if (this.f5659j + 1 >= this.f5651b) {
                s();
            }
            int i10 = this.f5659j;
            int i11 = this.f5660k;
            int i12 = -1;
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = this.f5655f[i11];
                int i15 = solverVariable.f5535c;
                if (i14 == i15) {
                    this.f5656g[i11] = f10;
                    return;
                }
                if (i14 < i15) {
                    i12 = i11;
                }
                i11 = this.f5658i[i11];
                if (i11 == -1) {
                    break;
                }
            }
            t(i12, solverVariable, f10);
            return;
        }
        i(solverVariable, true);
    }

    public float n(int i10) {
        int i11 = this.f5659j;
        int i12 = this.f5660k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f5656g[i12];
            }
            i12 = this.f5658i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    public float o(SolverVariable solverVariable) {
        int e10 = e(solverVariable);
        if (e10 != -1) {
            return this.f5656g[e10];
        }
        return 0.0f;
    }

    public void p(float f10) {
        int i10 = this.f5659j;
        int i11 = this.f5660k;
        int i12 = 0;
        while (i12 < i10) {
            float[] fArr = this.f5656g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f5658i[i11];
            if (i11 != -1) {
                i12++;
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb2;
        String str;
        String str2 = hashCode() + " { ";
        int i10 = this.f5659j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable g10 = g(i11);
            if (g10 != null) {
                String str3 = str2 + g10 + " = " + n(i11) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
                int e10 = e(g10);
                String str4 = str3 + "[p: ";
                if (this.f5657h[e10] != -1) {
                    sb2 = new StringBuilder();
                    sb2.append(str4);
                    sb2.append(this.f5662m.f5577d[this.f5655f[this.f5657h[e10]]]);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str4);
                    sb2.append("none");
                }
                String str5 = sb2.toString() + ", n: ";
                if (this.f5658i[e10] != -1) {
                    str = str5 + this.f5662m.f5577d[this.f5655f[this.f5658i[e10]]];
                } else {
                    str = str5 + "none";
                }
                str2 = str + "]";
            }
        }
        return str2 + " }";
    }
}
