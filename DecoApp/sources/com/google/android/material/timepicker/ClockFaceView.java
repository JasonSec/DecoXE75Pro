package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import com.google.android.material.resources.c;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import v2.a;

class ClockFaceView extends RadialViewGroup implements ClockHandView.c {
    private static final String E3 = "";
    private static final float V2 = 0.001f;

    /* renamed from: w3  reason: collision with root package name */
    private static final int f25302w3 = 12;
    private final ColorStateList O2;
    /* access modifiers changed from: private */
    public final ClockHandView S;
    private final float[] V1;
    /* access modifiers changed from: private */
    public final Rect W;

    /* renamed from: b1  reason: collision with root package name */
    private final RectF f25303b1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public final int f25304b2;

    /* renamed from: i1  reason: collision with root package name */
    private final Rect f25305i1;

    /* renamed from: i2  reason: collision with root package name */
    private final int f25306i2;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public final SparseArray<TextView> f25307v1;

    /* renamed from: v2  reason: collision with root package name */
    private final int f25308v2;

    /* renamed from: w2  reason: collision with root package name */
    private final int f25309w2;

    /* renamed from: x1  reason: collision with root package name */
    private final androidx.core.view.a f25310x1;

    /* renamed from: x2  reason: collision with root package name */
    private String[] f25311x2;

    /* renamed from: y1  reason: collision with root package name */
    private final int[] f25312y1;

    /* renamed from: y2  reason: collision with root package name */
    private float f25313y2;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.J(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.S.getSelectorRadius()) - ClockFaceView.this.f25304b2);
            return true;
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            int intValue = ((Integer) view.getTag(a.h.material_value_index)).intValue();
            if (intValue > 0) {
                f0Var.U1((View) ClockFaceView.this.f25307v1.get(intValue - 1));
            }
            f0Var.c1(f0.d.h(0, 1, intValue, 1, false, view.isSelected()));
            f0Var.a1(true);
            f0Var.b(f0.a.f9726j);
        }

        public boolean F(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.F(view, i10, bundle);
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.W);
            long j10 = uptimeMillis;
            float centerX = (float) ClockFaceView.this.W.centerX();
            float centerY = (float) ClockFaceView.this.W.centerY();
            ClockFaceView.this.S.onTouchEvent(MotionEvent.obtain(uptimeMillis, j10, 0, centerX, centerY, 0));
            ClockFaceView.this.S.onTouchEvent(MotionEvent.obtain(uptimeMillis, j10, 1, centerX, centerY, 0));
            return true;
        }
    }

    public ClockFaceView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.materialClockStyle);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.W = new Rect();
        this.f25303b1 = new RectF();
        this.f25305i1 = new Rect();
        this.f25307v1 = new SparseArray<>();
        this.V1 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.ClockFaceView, i10, a.n.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList a10 = c.a(context, obtainStyledAttributes, a.o.ClockFaceView_clockNumberTextColor);
        this.O2 = a10;
        LayoutInflater.from(context).inflate(a.k.material_clockface_view, this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(a.h.material_clock_hand);
        this.S = clockHandView;
        this.f25304b2 = resources.getDimensionPixelSize(a.f.material_clock_hand_padding);
        int colorForState = a10.getColorForState(new int[]{16842913}, a10.getDefaultColor());
        this.f25312y1 = new int[]{colorForState, colorForState, a10.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = e.a.a(context, a.e.material_timepicker_clockface).getDefaultColor();
        ColorStateList a11 = c.a(context, obtainStyledAttributes, a.o.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(a11 != null ? a11.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f25310x1 = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        c(strArr, 0);
        this.f25306i2 = resources.getDimensionPixelSize(a.f.material_time_picker_minimum_screen_height);
        this.f25308v2 = resources.getDimensionPixelSize(a.f.material_time_picker_minimum_screen_width);
        this.f25309w2 = resources.getDimensionPixelSize(a.f.material_clock_size);
    }

    private void R() {
        RectF currentSelectorBox = this.S.getCurrentSelectorBox();
        TextView U = U(currentSelectorBox);
        for (int i10 = 0; i10 < this.f25307v1.size(); i10++) {
            TextView textView = this.f25307v1.get(i10);
            if (textView != null) {
                textView.setSelected(textView == U);
                textView.getPaint().setShader(T(currentSelectorBox, textView));
                textView.invalidate();
            }
        }
    }

    @Nullable
    private RadialGradient T(RectF rectF, TextView textView) {
        textView.getHitRect(this.W);
        this.f25303b1.set(this.W);
        textView.getLineBounds(0, this.f25305i1);
        RectF rectF2 = this.f25303b1;
        Rect rect = this.f25305i1;
        rectF2.inset((float) rect.left, (float) rect.top);
        if (!RectF.intersects(rectF, this.f25303b1)) {
            return null;
        }
        return new RadialGradient(rectF.centerX() - this.f25303b1.left, rectF.centerY() - this.f25303b1.top, rectF.width() * 0.5f, this.f25312y1, this.V1, Shader.TileMode.CLAMP);
    }

    @Nullable
    private TextView U(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.f25307v1.size(); i10++) {
            TextView textView2 = this.f25307v1.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.W);
                this.f25303b1.set(this.W);
                this.f25303b1.union(rectF);
                float width = this.f25303b1.width() * this.f25303b1.height();
                if (width < f10) {
                    textView = textView2;
                    f10 = width;
                }
            }
        }
        return textView;
    }

    private static float V(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    private void X(@StringRes int i10) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.f25307v1.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f25311x2.length, size); i11++) {
            TextView textView = this.f25307v1.get(i11);
            if (i11 >= this.f25311x2.length) {
                removeView(textView);
                this.f25307v1.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(a.k.material_clockface_textview, this, false);
                    this.f25307v1.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f25311x2[i11]);
                textView.setTag(a.h.material_value_index, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(a.h.material_clock_level, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                ViewCompat.B1(textView, this.f25310x1);
                textView.setTextColor(this.O2);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, new Object[]{this.f25311x2[i11]}));
                }
            }
        }
        this.S.setMultiLevel(z10);
    }

    public void J(int i10) {
        if (i10 != I()) {
            super.J(i10);
            this.S.setCircleRadius(I());
        }
    }

    /* access modifiers changed from: protected */
    public void L() {
        super.L();
        for (int i10 = 0; i10 < this.f25307v1.size(); i10++) {
            this.f25307v1.get(i10).setVisibility(0);
        }
    }

    /* access modifiers changed from: package-private */
    public int S() {
        return this.S.getCurrentLevel();
    }

    /* access modifiers changed from: package-private */
    public void W(int i10) {
        this.S.setCurrentLevel(i10);
    }

    public void c(String[] strArr, @StringRes int i10) {
        this.f25311x2 = strArr;
        X(i10);
    }

    public void f(float f10, boolean z10) {
        if (Math.abs(this.f25313y2 - f10) > V2) {
            this.f25313y2 = f10;
            R();
        }
    }

    public void g(@FloatRange(from = 0.0d, to = 360.0d) float f10) {
        this.S.setHandRotation(f10);
        R();
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        f0.c2(accessibilityNodeInfo).b1(f0.c.f(1, this.f25311x2.length, false, 1));
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        R();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int V = (int) (((float) this.f25309w2) / V(((float) this.f25306i2) / ((float) displayMetrics.heightPixels), ((float) this.f25308v2) / ((float) displayMetrics.widthPixels), 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(V, 1073741824);
        setMeasuredDimension(V, V);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }
}
