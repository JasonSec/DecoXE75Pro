package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class j1 {

    /* renamed from: a  reason: collision with root package name */
    private ViewParent f9918a;

    /* renamed from: b  reason: collision with root package name */
    private ViewParent f9919b;

    /* renamed from: c  reason: collision with root package name */
    private final View f9920c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f9921d;

    /* renamed from: e  reason: collision with root package name */
    private int[] f9922e;

    public j1(@NonNull View view) {
        this.f9920c = view;
    }

    private boolean h(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @Nullable int[] iArr2) {
        ViewParent i15;
        int i16;
        int i17;
        int[] iArr3;
        int[] iArr4 = iArr;
        if (!m() || (i15 = i(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr4 != null) {
                iArr4[0] = 0;
                iArr4[1] = 0;
            }
            return false;
        }
        if (iArr4 != null) {
            this.f9920c.getLocationInWindow(iArr4);
            i17 = iArr4[0];
            i16 = iArr4[1];
        } else {
            i17 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            int[] j10 = j();
            j10[0] = 0;
            j10[1] = 0;
            iArr3 = j10;
        } else {
            iArr3 = iArr2;
        }
        n3.i(i15, this.f9920c, i10, i11, i12, i13, i14, iArr3);
        if (iArr4 != null) {
            this.f9920c.getLocationInWindow(iArr4);
            iArr4[0] = iArr4[0] - i17;
            iArr4[1] = iArr4[1] - i16;
        }
        return true;
    }

    private ViewParent i(int i10) {
        if (i10 == 0) {
            return this.f9918a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f9919b;
    }

    private int[] j() {
        if (this.f9922e == null) {
            this.f9922e = new int[2];
        }
        return this.f9922e;
    }

    private void q(int i10, ViewParent viewParent) {
        if (i10 == 0) {
            this.f9918a = viewParent;
        } else if (i10 == 1) {
            this.f9919b = viewParent;
        }
    }

    public boolean a(float f10, float f11, boolean z10) {
        ViewParent i10;
        if (!m() || (i10 = i(0)) == null) {
            return false;
        }
        return n3.c(i10, this.f9920c, f10, f11, z10);
    }

    public boolean b(float f10, float f11) {
        ViewParent i10;
        if (!m() || (i10 = i(0)) == null) {
            return false;
        }
        return n3.d(i10, this.f9920c, f10, f11);
    }

    public boolean c(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return d(i10, i11, iArr, iArr2, 0);
    }

    public boolean d(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
        ViewParent i13;
        int i14;
        int i15;
        if (!m() || (i13 = i(i12)) == null) {
            return false;
        }
        if (i10 != 0 || i11 != 0) {
            if (iArr2 != null) {
                this.f9920c.getLocationInWindow(iArr2);
                i15 = iArr2[0];
                i14 = iArr2[1];
            } else {
                i15 = 0;
                i14 = 0;
            }
            if (iArr == null) {
                iArr = j();
            }
            iArr[0] = 0;
            iArr[1] = 0;
            n3.f(i13, this.f9920c, i10, i11, iArr, i12);
            if (iArr2 != null) {
                this.f9920c.getLocationInWindow(iArr2);
                iArr2[0] = iArr2[0] - i15;
                iArr2[1] = iArr2[1] - i14;
            }
            return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
        } else if (iArr2 == null) {
            return false;
        } else {
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
    }

    public void e(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @Nullable int[] iArr2) {
        h(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public boolean f(int i10, int i11, int i12, int i13, @Nullable int[] iArr) {
        return h(i10, i11, i12, i13, iArr, 0, (int[]) null);
    }

    public boolean g(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14) {
        return h(i10, i11, i12, i13, iArr, i14, (int[]) null);
    }

    public boolean k() {
        return l(0);
    }

    public boolean l(int i10) {
        return i(i10) != null;
    }

    public boolean m() {
        return this.f9921d;
    }

    public void n() {
        ViewCompat.G2(this.f9920c);
    }

    public void o(@NonNull View view) {
        ViewCompat.G2(this.f9920c);
    }

    public void p(boolean z10) {
        if (this.f9921d) {
            ViewCompat.G2(this.f9920c);
        }
        this.f9921d = z10;
    }

    public boolean r(int i10) {
        return s(i10, 0);
    }

    public boolean s(int i10, int i11) {
        if (l(i11)) {
            return true;
        }
        if (!m()) {
            return false;
        }
        View view = this.f9920c;
        for (ViewParent parent = this.f9920c.getParent(); parent != null; parent = parent.getParent()) {
            if (n3.m(parent, view, this.f9920c, i10, i11)) {
                q(i11, parent);
                n3.k(parent, view, this.f9920c, i10, i11);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void t() {
        u(0);
    }

    public void u(int i10) {
        ViewParent i11 = i(i10);
        if (i11 != null) {
            n3.o(i11, this.f9920c, i10);
            q(i10, (ViewParent) null);
        }
    }
}
