package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintStream;
import java.util.Arrays;

public class a implements b.a {

    /* renamed from: l  reason: collision with root package name */
    private static final boolean f5551l = false;

    /* renamed from: m  reason: collision with root package name */
    static final int f5552m = -1;

    /* renamed from: n  reason: collision with root package name */
    private static final boolean f5553n = false;

    /* renamed from: o  reason: collision with root package name */
    private static float f5554o = 0.001f;

    /* renamed from: a  reason: collision with root package name */
    int f5555a = 0;

    /* renamed from: b  reason: collision with root package name */
    private final b f5556b;

    /* renamed from: c  reason: collision with root package name */
    protected final c f5557c;

    /* renamed from: d  reason: collision with root package name */
    private int f5558d = 8;

    /* renamed from: e  reason: collision with root package name */
    private SolverVariable f5559e = null;

    /* renamed from: f  reason: collision with root package name */
    private int[] f5560f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    private int[] f5561g = new int[8];

    /* renamed from: h  reason: collision with root package name */
    private float[] f5562h = new float[8];

    /* renamed from: i  reason: collision with root package name */
    private int f5563i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f5564j = -1;

    /* renamed from: k  reason: collision with root package name */
    private boolean f5565k = false;

    a(b bVar, c cVar) {
        this.f5556b = bVar;
        this.f5557c = cVar;
    }

    public void a() {
        int i10 = this.f5563i;
        int i11 = 0;
        while (i10 != -1 && i11 < this.f5555a) {
            float[] fArr = this.f5562h;
            fArr[i10] = fArr[i10] * -1.0f;
            i10 = this.f5561g[i10];
            i11++;
        }
    }

    public int b() {
        return this.f5563i;
    }

    public final int c(int i10) {
        return this.f5560f[i10];
    }

    public final void clear() {
        int i10 = this.f5563i;
        int i11 = 0;
        while (i10 != -1 && i11 < this.f5555a) {
            SolverVariable solverVariable = this.f5557c.f5577d[this.f5560f[i10]];
            if (solverVariable != null) {
                solverVariable.j(this.f5556b);
            }
            i10 = this.f5561g[i10];
            i11++;
        }
        this.f5563i = -1;
        this.f5564j = -1;
        this.f5565k = false;
        this.f5555a = 0;
    }

    public int d() {
        return this.f5555a;
    }

    public int e(SolverVariable solverVariable) {
        int i10 = this.f5563i;
        if (i10 == -1) {
            return -1;
        }
        int i11 = 0;
        while (i10 != -1 && i11 < this.f5555a) {
            if (this.f5560f[i10] == solverVariable.f5535c) {
                return i10;
            }
            i10 = this.f5561g[i10];
            i11++;
        }
        return -1;
    }

    public boolean f(SolverVariable solverVariable) {
        int i10 = this.f5563i;
        if (i10 == -1) {
            return false;
        }
        int i11 = 0;
        while (i10 != -1 && i11 < this.f5555a) {
            if (this.f5560f[i10] == solverVariable.f5535c) {
                return true;
            }
            i10 = this.f5561g[i10];
            i11++;
        }
        return false;
    }

    public SolverVariable g(int i10) {
        int i11 = this.f5563i;
        int i12 = 0;
        while (i11 != -1 && i12 < this.f5555a) {
            if (i12 == i10) {
                return this.f5557c.f5577d[this.f5560f[i11]];
            }
            i11 = this.f5561g[i11];
            i12++;
        }
        return null;
    }

    public void h(SolverVariable solverVariable, float f10, boolean z10) {
        float f11 = f5554o;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f5563i;
            if (i10 == -1) {
                this.f5563i = 0;
                this.f5562h[0] = f10;
                this.f5560f[0] = solverVariable.f5535c;
                this.f5561g[0] = -1;
                solverVariable.f5545m++;
                solverVariable.a(this.f5556b);
                this.f5555a++;
                if (!this.f5565k) {
                    int i11 = this.f5564j + 1;
                    this.f5564j = i11;
                    int[] iArr = this.f5560f;
                    if (i11 >= iArr.length) {
                        this.f5565k = true;
                        this.f5564j = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i12 = 0;
            int i13 = -1;
            while (i10 != -1 && i12 < this.f5555a) {
                int i14 = this.f5560f[i10];
                int i15 = solverVariable.f5535c;
                if (i14 == i15) {
                    float[] fArr = this.f5562h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f5554o;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f5563i) {
                            this.f5563i = this.f5561g[i10];
                        } else {
                            int[] iArr2 = this.f5561g;
                            iArr2[i13] = iArr2[i10];
                        }
                        if (z10) {
                            solverVariable.j(this.f5556b);
                        }
                        if (this.f5565k) {
                            this.f5564j = i10;
                        }
                        solverVariable.f5545m--;
                        this.f5555a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i13 = i10;
                }
                i10 = this.f5561g[i10];
                i12++;
            }
            int i16 = this.f5564j;
            int i17 = i16 + 1;
            if (this.f5565k) {
                int[] iArr3 = this.f5560f;
                if (iArr3[i16] != -1) {
                    i16 = iArr3.length;
                }
            } else {
                i16 = i17;
            }
            int[] iArr4 = this.f5560f;
            if (i16 >= iArr4.length && this.f5555a < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f5560f;
                    if (i18 >= iArr5.length) {
                        break;
                    } else if (iArr5[i18] == -1) {
                        i16 = i18;
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            int[] iArr6 = this.f5560f;
            if (i16 >= iArr6.length) {
                i16 = iArr6.length;
                int i19 = this.f5558d * 2;
                this.f5558d = i19;
                this.f5565k = false;
                this.f5564j = i16 - 1;
                this.f5562h = Arrays.copyOf(this.f5562h, i19);
                this.f5560f = Arrays.copyOf(this.f5560f, this.f5558d);
                this.f5561g = Arrays.copyOf(this.f5561g, this.f5558d);
            }
            this.f5560f[i16] = solverVariable.f5535c;
            this.f5562h[i16] = f10;
            int[] iArr7 = this.f5561g;
            if (i13 != -1) {
                iArr7[i16] = iArr7[i13];
                iArr7[i13] = i16;
            } else {
                iArr7[i16] = this.f5563i;
                this.f5563i = i16;
            }
            solverVariable.f5545m++;
            solverVariable.a(this.f5556b);
            this.f5555a++;
            if (!this.f5565k) {
                this.f5564j++;
            }
            int i20 = this.f5564j;
            int[] iArr8 = this.f5560f;
            if (i20 >= iArr8.length) {
                this.f5565k = true;
                this.f5564j = iArr8.length - 1;
            }
        }
    }

    public final float i(SolverVariable solverVariable, boolean z10) {
        if (this.f5559e == solverVariable) {
            this.f5559e = null;
        }
        int i10 = this.f5563i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f5555a) {
            if (this.f5560f[i10] == solverVariable.f5535c) {
                if (i10 == this.f5563i) {
                    this.f5563i = this.f5561g[i10];
                } else {
                    int[] iArr = this.f5561g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    solverVariable.j(this.f5556b);
                }
                solverVariable.f5545m--;
                this.f5555a--;
                this.f5560f[i10] = -1;
                if (this.f5565k) {
                    this.f5564j = i10;
                }
                return this.f5562h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f5561g[i10];
        }
        return 0.0f;
    }

    public int j() {
        return (this.f5560f.length * 4 * 3) + 0 + 36;
    }

    public void k() {
        int i10 = this.f5555a;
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
        b.a aVar = bVar.f5572e;
        int d10 = aVar.d();
        for (int i10 = 0; i10 < d10; i10++) {
            SolverVariable g10 = aVar.g(i10);
            h(g10, aVar.o(g10) * o10, z10);
        }
        return o10;
    }

    public final void m(SolverVariable solverVariable, float f10) {
        if (f10 == 0.0f) {
            i(solverVariable, true);
            return;
        }
        int i10 = this.f5563i;
        if (i10 == -1) {
            this.f5563i = 0;
            this.f5562h[0] = f10;
            this.f5560f[0] = solverVariable.f5535c;
            this.f5561g[0] = -1;
            solverVariable.f5545m++;
            solverVariable.a(this.f5556b);
            this.f5555a++;
            if (!this.f5565k) {
                int i11 = this.f5564j + 1;
                this.f5564j = i11;
                int[] iArr = this.f5560f;
                if (i11 >= iArr.length) {
                    this.f5565k = true;
                    this.f5564j = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i12 = 0;
        int i13 = -1;
        while (i10 != -1 && i12 < this.f5555a) {
            int i14 = this.f5560f[i10];
            int i15 = solverVariable.f5535c;
            if (i14 == i15) {
                this.f5562h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i13 = i10;
            }
            i10 = this.f5561g[i10];
            i12++;
        }
        int i16 = this.f5564j;
        int i17 = i16 + 1;
        if (this.f5565k) {
            int[] iArr2 = this.f5560f;
            if (iArr2[i16] != -1) {
                i16 = iArr2.length;
            }
        } else {
            i16 = i17;
        }
        int[] iArr3 = this.f5560f;
        if (i16 >= iArr3.length && this.f5555a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f5560f;
                if (i18 >= iArr4.length) {
                    break;
                } else if (iArr4[i18] == -1) {
                    i16 = i18;
                    break;
                } else {
                    i18++;
                }
            }
        }
        int[] iArr5 = this.f5560f;
        if (i16 >= iArr5.length) {
            i16 = iArr5.length;
            int i19 = this.f5558d * 2;
            this.f5558d = i19;
            this.f5565k = false;
            this.f5564j = i16 - 1;
            this.f5562h = Arrays.copyOf(this.f5562h, i19);
            this.f5560f = Arrays.copyOf(this.f5560f, this.f5558d);
            this.f5561g = Arrays.copyOf(this.f5561g, this.f5558d);
        }
        this.f5560f[i16] = solverVariable.f5535c;
        this.f5562h[i16] = f10;
        int[] iArr6 = this.f5561g;
        if (i13 != -1) {
            iArr6[i16] = iArr6[i13];
            iArr6[i13] = i16;
        } else {
            iArr6[i16] = this.f5563i;
            this.f5563i = i16;
        }
        solverVariable.f5545m++;
        solverVariable.a(this.f5556b);
        int i20 = this.f5555a + 1;
        this.f5555a = i20;
        if (!this.f5565k) {
            this.f5564j++;
        }
        int[] iArr7 = this.f5560f;
        if (i20 >= iArr7.length) {
            this.f5565k = true;
        }
        if (this.f5564j >= iArr7.length) {
            this.f5565k = true;
            this.f5564j = iArr7.length - 1;
        }
    }

    public float n(int i10) {
        int i11 = this.f5563i;
        int i12 = 0;
        while (i11 != -1 && i12 < this.f5555a) {
            if (i12 == i10) {
                return this.f5562h[i11];
            }
            i11 = this.f5561g[i11];
            i12++;
        }
        return 0.0f;
    }

    public final float o(SolverVariable solverVariable) {
        int i10 = this.f5563i;
        int i11 = 0;
        while (i10 != -1 && i11 < this.f5555a) {
            if (this.f5560f[i10] == solverVariable.f5535c) {
                return this.f5562h[i10];
            }
            i10 = this.f5561g[i10];
            i11++;
        }
        return 0.0f;
    }

    public void p(float f10) {
        int i10 = this.f5563i;
        int i11 = 0;
        while (i10 != -1 && i11 < this.f5555a) {
            float[] fArr = this.f5562h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f5561g[i10];
            i11++;
        }
    }

    public final int q(int i10) {
        return this.f5561g[i10];
    }

    /* access modifiers changed from: package-private */
    public SolverVariable r() {
        SolverVariable solverVariable = this.f5559e;
        if (solverVariable != null) {
            return solverVariable;
        }
        int i10 = this.f5563i;
        int i11 = 0;
        SolverVariable solverVariable2 = null;
        while (i10 != -1 && i11 < this.f5555a) {
            if (this.f5562h[i10] < 0.0f) {
                SolverVariable solverVariable3 = this.f5557c.f5577d[this.f5560f[i10]];
                if (solverVariable2 == null || solverVariable2.f5537e < solverVariable3.f5537e) {
                    solverVariable2 = solverVariable3;
                }
            }
            i10 = this.f5561g[i10];
            i11++;
        }
        return solverVariable2;
    }

    public final float s(int i10) {
        return this.f5562h[i10];
    }

    /* access modifiers changed from: package-private */
    public boolean t() {
        int i10 = this.f5563i;
        int i11 = 0;
        while (i10 != -1 && i11 < this.f5555a) {
            if (this.f5562h[i10] > 0.0f) {
                return true;
            }
            i10 = this.f5561g[i10];
            i11++;
        }
        return false;
    }

    public String toString() {
        int i10 = this.f5563i;
        String str = "";
        int i11 = 0;
        while (i10 != -1 && i11 < this.f5555a) {
            str = ((str + " -> ") + this.f5562h[i10] + " : ") + this.f5557c.f5577d[this.f5560f[i10]];
            i10 = this.f5561g[i10];
            i11++;
        }
        return str;
    }
}
