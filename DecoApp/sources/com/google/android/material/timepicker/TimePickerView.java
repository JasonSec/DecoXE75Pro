package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Locale;
import v2.a;

class TimePickerView extends ConstraintLayout implements TimePickerControls {

    /* renamed from: b1  reason: collision with root package name */
    static final String f25391b1 = "android.view.View";
    private final Chip I;
    private final Chip J;
    private final ClockHandView K;
    private final ClockFaceView L;
    private final MaterialButtonToggleGroup M;
    private final View.OnClickListener P;
    private e Q;
    /* access modifiers changed from: private */
    public f S;
    /* access modifiers changed from: private */
    public d W;

    class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f25393b;

        a() {
        }

        public void onClick(View view) {
            if (this.f25393b == null) {
                this.f25393b = new sb.c();
            }
            if (!this.f25393b.b(sb.d.b("com/google/android/material/timepicker/TimePickerView$1", "onClick", new Object[]{view})) && TimePickerView.this.S != null) {
                TimePickerView.this.S.e(((Integer) view.getTag(a.h.selection_type)).intValue());
            }
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            d H = TimePickerView.this.W;
            if (H == null) {
                return false;
            }
            H.E();
            return true;
        }
    }

    class c implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GestureDetector f25395a;

        c(GestureDetector gestureDetector) {
            this.f25395a = gestureDetector;
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f25395a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface d {
        void E();
    }

    interface e {
        void d(int i10);
    }

    interface f {
        void e(int i10);
    }

    public TimePickerView(Context context) {
        this(context, (AttributeSet) null);
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.P = new a();
        LayoutInflater.from(context).inflate(a.k.material_timepicker, this);
        this.L = (ClockFaceView) findViewById(a.h.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(a.h.material_clock_period_toggle);
        this.M = materialButtonToggleGroup;
        materialButtonToggleGroup.b(new k(this));
        this.I = (Chip) findViewById(a.h.material_minute_tv);
        this.J = (Chip) findViewById(a.h.material_hour_tv);
        this.K = (ClockHandView) findViewById(a.h.material_clock_hand);
        V();
        U();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
        e eVar;
        if (z10 && (eVar = this.Q) != null) {
            eVar.d(i10 == a.h.material_clock_period_pm_button ? 1 : 0);
        }
    }

    private void U() {
        Chip chip2 = this.I;
        int i10 = a.h.selection_type;
        chip2.setTag(i10, 12);
        this.J.setTag(i10, 10);
        this.I.setOnClickListener(this.P);
        this.J.setOnClickListener(this.P);
        this.I.setAccessibilityClassName(f25391b1);
        this.J.setAccessibilityClassName(f25391b1);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void V() {
        c cVar = new c(new GestureDetector(getContext(), new b()));
        this.I.setOnTouchListener(cVar);
        this.J.setOnTouchListener(cVar);
    }

    private void X(Chip chip2, boolean z10) {
        chip2.setChecked(z10);
        ViewCompat.D1(chip2, z10 ? 2 : 0);
    }

    public void I(ClockHandView.c cVar) {
        this.K.b(cVar);
    }

    /* access modifiers changed from: package-private */
    public int J() {
        return this.L.S();
    }

    public void L(boolean z10) {
        this.K.setAnimateOnTouchUp(z10);
    }

    /* access modifiers changed from: package-private */
    public void M(int i10) {
        this.L.W(i10);
    }

    public void N(float f10, boolean z10) {
        this.K.setHandRotation(f10, z10);
    }

    public void O(androidx.core.view.a aVar) {
        ViewCompat.B1(this.I, aVar);
    }

    public void P(androidx.core.view.a aVar) {
        ViewCompat.B1(this.J, aVar);
    }

    public void Q(ClockHandView.b bVar) {
        this.K.setOnActionUpListener(bVar);
    }

    /* access modifiers changed from: package-private */
    public void R(@Nullable d dVar) {
        this.W = dVar;
    }

    /* access modifiers changed from: package-private */
    public void S(e eVar) {
        this.Q = eVar;
    }

    /* access modifiers changed from: package-private */
    public void T(f fVar) {
        this.S = fVar;
    }

    public void W() {
        this.M.setVisibility(0);
    }

    public void a(int i10) {
        boolean z10 = true;
        X(this.I, i10 == 12);
        Chip chip2 = this.J;
        if (i10 != 10) {
            z10 = false;
        }
        X(chip2, z10);
    }

    @SuppressLint({"DefaultLocale"})
    public void b(int i10, int i11, int i12) {
        this.M.e(i10 == 1 ? a.h.material_clock_period_pm_button : a.h.material_clock_period_am_button);
        Locale locale = getResources().getConfiguration().locale;
        String format = String.format(locale, TimeModel.f25382h, new Object[]{Integer.valueOf(i12)});
        String format2 = String.format(locale, TimeModel.f25382h, new Object[]{Integer.valueOf(i11)});
        if (!TextUtils.equals(this.I.getText(), format)) {
            this.I.setText(format);
        }
        if (!TextUtils.equals(this.J.getText(), format2)) {
            this.J.setText(format2);
        }
    }

    public void c(String[] strArr, @StringRes int i10) {
        this.L.c(strArr, i10);
    }

    public void g(float f10) {
        this.K.setHandRotation(f10);
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(@NonNull View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.J.sendAccessibilityEvent(8);
        }
    }
}
