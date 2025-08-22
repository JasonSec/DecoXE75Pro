package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.f0;
import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import v2.a;
import zl.c;

class f implements ClockHandView.c, TimePickerView.f, TimePickerView.e, ClockHandView.b, g {

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f25402f = {"12", TerminalMeta.ANDROID, "2", "3", TerminalMeta.IPAD, c.f98594b, "6", "7", "8", "9", "10", "11"};

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f25403g = {"00", TerminalMeta.ANDROID, "2", "3", TerminalMeta.IPAD, c.f98594b, "6", "7", "8", "9", "10", "11", "12", "13", c.f98595c, "15", "16", "17", "18", "19", "20", "21", "22", "23"};

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f25404h = {"00", c.f98594b, "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* renamed from: i  reason: collision with root package name */
    private static final int f25405i = 30;

    /* renamed from: j  reason: collision with root package name */
    private static final int f25406j = 6;

    /* renamed from: a  reason: collision with root package name */
    private final TimePickerView f25407a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final TimeModel f25408b;

    /* renamed from: c  reason: collision with root package name */
    private float f25409c;

    /* renamed from: d  reason: collision with root package name */
    private float f25410d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f25411e = false;

    class a extends a {
        a(Context context, int i10) {
            super(context, i10);
        }

        public void C(View view, f0 f0Var) {
            super.C(view, f0Var);
            f0Var.d1(view.getResources().getString(f.this.f25408b.d(), new Object[]{String.valueOf(f.this.f25408b.f())}));
        }
    }

    class b extends a {
        b(Context context, int i10) {
            super(context, i10);
        }

        public void C(View view, f0 f0Var) {
            super.C(view, f0Var);
            f0Var.d1(view.getResources().getString(a.m.material_minute_suffix, new Object[]{String.valueOf(f.this.f25408b.f25388e)}));
        }
    }

    public f(TimePickerView timePickerView, TimeModel timeModel) {
        this.f25407a = timePickerView;
        this.f25408b = timeModel;
        b();
    }

    private String[] i() {
        return this.f25408b.f25386c == 1 ? f25403g : f25402f;
    }

    private int j() {
        return (this.f25408b.f() * 30) % 360;
    }

    private void k(int i10, int i11) {
        TimeModel timeModel = this.f25408b;
        if (timeModel.f25388e != i11 || timeModel.f25387d != i10) {
            this.f25407a.performHapticFeedback(4);
        }
    }

    private void m() {
        TimeModel timeModel = this.f25408b;
        int i10 = 1;
        if (timeModel.f25389f == 10 && timeModel.f25386c == 1 && timeModel.f25387d >= 12) {
            i10 = 2;
        }
        this.f25407a.M(i10);
    }

    private void n() {
        TimePickerView timePickerView = this.f25407a;
        TimeModel timeModel = this.f25408b;
        timePickerView.b(timeModel.f25390g, timeModel.f(), this.f25408b.f25388e);
    }

    private void o() {
        p(f25402f, "%d");
        p(f25404h, TimeModel.f25382h);
    }

    private void p(String[] strArr, String str) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            strArr[i10] = TimeModel.c(this.f25407a.getResources(), strArr[i10], str);
        }
    }

    public void a() {
        this.f25407a.setVisibility(0);
    }

    public void b() {
        if (this.f25408b.f25386c == 0) {
            this.f25407a.W();
        }
        this.f25407a.I(this);
        this.f25407a.T(this);
        this.f25407a.S(this);
        this.f25407a.Q(this);
        o();
        invalidate();
    }

    public void c(float f10, boolean z10) {
        this.f25411e = true;
        TimeModel timeModel = this.f25408b;
        int i10 = timeModel.f25388e;
        int i11 = timeModel.f25387d;
        if (timeModel.f25389f == 10) {
            this.f25407a.N(this.f25410d, false);
            AccessibilityManager accessibilityManager = (AccessibilityManager) ContextCompat.getSystemService(this.f25407a.getContext(), AccessibilityManager.class);
            if (!(accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled())) {
                l(12, true);
            }
        } else {
            int round = Math.round(f10);
            if (!z10) {
                this.f25408b.p(((round + 15) / 30) * 5);
                this.f25409c = (float) (this.f25408b.f25388e * 6);
            }
            this.f25407a.N(this.f25409c, z10);
        }
        this.f25411e = false;
        n();
        k(i11, i10);
    }

    public void d(int i10) {
        this.f25408b.s(i10);
    }

    public void e(int i10) {
        l(i10, true);
    }

    public void f(float f10, boolean z10) {
        if (!this.f25411e) {
            TimeModel timeModel = this.f25408b;
            int i10 = timeModel.f25387d;
            int i11 = timeModel.f25388e;
            int round = Math.round(f10);
            TimeModel timeModel2 = this.f25408b;
            if (timeModel2.f25389f == 12) {
                timeModel2.p((round + 3) / 6);
                this.f25409c = (float) Math.floor((double) (this.f25408b.f25388e * 6));
            } else {
                int i12 = (round + 15) / 30;
                if (timeModel2.f25386c == 1) {
                    i12 %= 12;
                    if (this.f25407a.J() == 2) {
                        i12 += 12;
                    }
                }
                this.f25408b.n(i12);
                this.f25410d = (float) j();
            }
            if (!z10) {
                n();
                k(i10, i11);
            }
        }
    }

    public void g() {
        this.f25407a.setVisibility(8);
    }

    public void invalidate() {
        this.f25410d = (float) j();
        TimeModel timeModel = this.f25408b;
        this.f25409c = (float) (timeModel.f25388e * 6);
        l(timeModel.f25389f, false);
        n();
    }

    /* access modifiers changed from: package-private */
    public void l(int i10, boolean z10) {
        boolean z11 = i10 == 12;
        this.f25407a.L(z11);
        this.f25408b.f25389f = i10;
        this.f25407a.c(z11 ? f25404h : i(), z11 ? a.m.material_minute_suffix : this.f25408b.d());
        m();
        this.f25407a.N(z11 ? this.f25409c : this.f25410d, z10);
        this.f25407a.a(i10);
        this.f25407a.P(new a(this.f25407a.getContext(), a.m.material_hour_selection));
        this.f25407a.O(new b(this.f25407a.getContext(), a.m.material_minute_selection));
    }
}
