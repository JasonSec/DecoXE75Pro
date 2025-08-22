package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Arrays;
import java.util.Comparator;

public class h extends b {

    /* renamed from: o  reason: collision with root package name */
    private static final float f5634o = 1.0E-4f;

    /* renamed from: p  reason: collision with root package name */
    private static final boolean f5635p = false;

    /* renamed from: q  reason: collision with root package name */
    static final int f5636q = -1;

    /* renamed from: i  reason: collision with root package name */
    private int f5637i = 128;

    /* renamed from: j  reason: collision with root package name */
    private SolverVariable[] f5638j = new SolverVariable[128];

    /* renamed from: k  reason: collision with root package name */
    private SolverVariable[] f5639k = new SolverVariable[128];

    /* renamed from: l  reason: collision with root package name */
    private int f5640l = 0;

    /* renamed from: m  reason: collision with root package name */
    b f5641m = new b(this);

    /* renamed from: n  reason: collision with root package name */
    c f5642n;

    class a implements Comparator<SolverVariable> {
        a() {
        }

        /* renamed from: a */
        public int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f5535c - solverVariable2.f5535c;
        }
    }

    class b {

        /* renamed from: a  reason: collision with root package name */
        SolverVariable f5644a;

        /* renamed from: b  reason: collision with root package name */
        h f5645b;

        public b(h hVar) {
            this.f5645b = hVar;
        }

        public void a(SolverVariable solverVariable) {
            for (int i10 = 0; i10 < 9; i10++) {
                float[] fArr = this.f5644a.f5541i;
                float f10 = fArr[i10] + solverVariable.f5541i[i10];
                fArr[i10] = f10;
                if (Math.abs(f10) < 1.0E-4f) {
                    this.f5644a.f5541i[i10] = 0.0f;
                }
            }
        }

        public boolean b(SolverVariable solverVariable, float f10) {
            boolean z10 = true;
            if (this.f5644a.f5533a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float[] fArr = this.f5644a.f5541i;
                    float f11 = fArr[i10] + (solverVariable.f5541i[i10] * f10);
                    fArr[i10] = f11;
                    if (Math.abs(f11) < 1.0E-4f) {
                        this.f5644a.f5541i[i10] = 0.0f;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    h.this.J(this.f5644a);
                }
                return false;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float f12 = solverVariable.f5541i[i11];
                if (f12 != 0.0f) {
                    float f13 = f12 * f10;
                    if (Math.abs(f13) < 1.0E-4f) {
                        f13 = 0.0f;
                    }
                    this.f5644a.f5541i[i11] = f13;
                } else {
                    this.f5644a.f5541i[i11] = 0.0f;
                }
            }
            return true;
        }

        public void c(SolverVariable solverVariable) {
            this.f5644a = solverVariable;
        }

        public final boolean d() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f5644a.f5541i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean e() {
            for (int i10 = 0; i10 < 9; i10++) {
                if (this.f5644a.f5541i[i10] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        public final boolean f(SolverVariable solverVariable) {
            int i10 = 8;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                float f10 = solverVariable.f5541i[i10];
                float f11 = this.f5644a.f5541i[i10];
                if (f11 == f10) {
                    i10--;
                } else if (f11 < f10) {
                    return true;
                }
            }
            return false;
        }

        public void g() {
            Arrays.fill(this.f5644a.f5541i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f5644a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f5644a.f5541i[i10] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
                }
            }
            return str + "] " + this.f5644a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f5642n = cVar;
    }

    private final void I(SolverVariable solverVariable) {
        int i10;
        int i11 = this.f5640l + 1;
        SolverVariable[] solverVariableArr = this.f5638j;
        if (i11 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f5638j = solverVariableArr2;
            this.f5639k = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f5638j;
        int i12 = this.f5640l;
        solverVariableArr3[i12] = solverVariable;
        int i13 = i12 + 1;
        this.f5640l = i13;
        if (i13 > 1 && solverVariableArr3[i13 - 1].f5535c > solverVariable.f5535c) {
            int i14 = 0;
            while (true) {
                i10 = this.f5640l;
                if (i14 >= i10) {
                    break;
                }
                this.f5639k[i14] = this.f5638j[i14];
                i14++;
            }
            Arrays.sort(this.f5639k, 0, i10, new a());
            for (int i15 = 0; i15 < this.f5640l; i15++) {
                this.f5638j[i15] = this.f5639k[i15];
            }
        }
        solverVariable.f5533a = true;
        solverVariable.a(this);
    }

    /* access modifiers changed from: private */
    public final void J(SolverVariable solverVariable) {
        int i10 = 0;
        while (i10 < this.f5640l) {
            if (this.f5638j[i10] == solverVariable) {
                while (true) {
                    int i11 = this.f5640l;
                    if (i10 < i11 - 1) {
                        SolverVariable[] solverVariableArr = this.f5638j;
                        int i12 = i10 + 1;
                        solverVariableArr[i10] = solverVariableArr[i12];
                        i10 = i12;
                    } else {
                        this.f5640l = i11 - 1;
                        solverVariable.f5533a = false;
                        return;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    public void c(e eVar, b bVar, boolean z10) {
        SolverVariable solverVariable = bVar.f5568a;
        if (solverVariable != null) {
            b.a aVar = bVar.f5572e;
            int d10 = aVar.d();
            for (int i10 = 0; i10 < d10; i10++) {
                SolverVariable g10 = aVar.g(i10);
                float n10 = aVar.n(i10);
                this.f5641m.c(g10);
                if (this.f5641m.b(solverVariable, n10)) {
                    I(g10);
                }
                this.f5569b += bVar.f5569b * n10;
            }
            J(solverVariable);
        }
    }

    public void clear() {
        this.f5640l = 0;
        this.f5569b = 0.0f;
    }

    public SolverVariable e(e eVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f5640l; i11++) {
            SolverVariable solverVariable = this.f5638j[i11];
            if (!zArr[solverVariable.f5535c]) {
                this.f5641m.c(solverVariable);
                b bVar = this.f5641m;
                if (i10 == -1) {
                    if (!bVar.d()) {
                    }
                } else if (!bVar.f(this.f5638j[i10])) {
                }
                i10 = i11;
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f5638j[i10];
    }

    public void f(SolverVariable solverVariable) {
        this.f5641m.c(solverVariable);
        this.f5641m.g();
        solverVariable.f5541i[solverVariable.f5537e] = 1.0f;
        I(solverVariable);
    }

    public boolean isEmpty() {
        return this.f5640l == 0;
    }

    public String toString() {
        String str = "" + " goal -> (" + this.f5569b + ") : ";
        for (int i10 = 0; i10 < this.f5640l; i10++) {
            this.f5641m.c(this.f5638j[i10]);
            str = str + this.f5641m + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        return str;
    }
}
