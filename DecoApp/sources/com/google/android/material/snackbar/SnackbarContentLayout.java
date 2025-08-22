package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import c3.a;
import com.google.android.material.animation.b;
import com.google.android.material.color.n;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SnackbarContentLayout extends LinearLayout implements a {

    /* renamed from: a  reason: collision with root package name */
    private TextView f25022a;

    /* renamed from: b  reason: collision with root package name */
    private Button f25023b;

    /* renamed from: c  reason: collision with root package name */
    private final TimeInterpolator f25024c;

    /* renamed from: d  reason: collision with root package name */
    private int f25025d;

    public SnackbarContentLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SnackbarContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25024c = a.g(context, a.c.motionEasingEmphasizedInterpolator, b.f22512b);
    }

    private static void d(@NonNull View view, int i10, int i11) {
        if (ViewCompat.Y0(view)) {
            ViewCompat.d2(view, ViewCompat.k0(view), i10, ViewCompat.j0(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    private boolean e(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f25022a.getPaddingTop() == i11 && this.f25022a.getPaddingBottom() == i12) {
            return z10;
        }
        d(this.f25022a, i11, i12);
        return true;
    }

    public void a(int i10, int i11) {
        this.f25022a.setAlpha(0.0f);
        long j10 = (long) i11;
        long j11 = (long) i10;
        this.f25022a.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f25024c).setStartDelay(j11).start();
        if (this.f25023b.getVisibility() == 0) {
            this.f25023b.setAlpha(0.0f);
            this.f25023b.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f25024c).setStartDelay(j11).start();
        }
    }

    public void b(int i10, int i11) {
        this.f25022a.setAlpha(1.0f);
        long j10 = (long) i11;
        long j11 = (long) i10;
        this.f25022a.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f25024c).setStartDelay(j11).start();
        if (this.f25023b.getVisibility() == 0) {
            this.f25023b.setAlpha(1.0f);
            this.f25023b.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f25024c).setStartDelay(j11).start();
        }
    }

    /* access modifiers changed from: package-private */
    public void c(float f10) {
        if (f10 != 1.0f) {
            this.f25023b.setTextColor(n.o(n.d(this, a.c.colorSurface), this.f25023b.getCurrentTextColor(), f10));
        }
    }

    public Button getActionView() {
        return this.f25023b;
    }

    public TextView getMessageView() {
        return this.f25022a;
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f25022a = (TextView) findViewById(a.h.snackbar_text);
        this.f25023b = (Button) findViewById(a.h.snackbar_action);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0047, code lost:
        if (e(1, r0, r0 - r2) != false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0052, code lost:
        if (e(0, r0, r0) != false) goto L_0x0056;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            super.onMeasure(r8, r9)
            int r0 = r7.getOrientation()
            r1 = 1
            if (r0 != r1) goto L_0x000b
            return
        L_0x000b:
            android.content.res.Resources r0 = r7.getResources()
            int r2 = v2.a.f.design_snackbar_padding_vertical_2lines
            int r0 = r0.getDimensionPixelSize(r2)
            android.content.res.Resources r2 = r7.getResources()
            int r3 = v2.a.f.design_snackbar_padding_vertical
            int r2 = r2.getDimensionPixelSize(r3)
            android.widget.TextView r3 = r7.f25022a
            android.text.Layout r3 = r3.getLayout()
            r4 = 0
            if (r3 == 0) goto L_0x0030
            int r3 = r3.getLineCount()
            if (r3 <= r1) goto L_0x0030
            r3 = r1
            goto L_0x0031
        L_0x0030:
            r3 = r4
        L_0x0031:
            if (r3 == 0) goto L_0x004a
            int r5 = r7.f25025d
            if (r5 <= 0) goto L_0x004a
            android.widget.Button r5 = r7.f25023b
            int r5 = r5.getMeasuredWidth()
            int r6 = r7.f25025d
            if (r5 <= r6) goto L_0x004a
            int r2 = r0 - r2
            boolean r0 = r7.e(r1, r0, r2)
            if (r0 == 0) goto L_0x0055
            goto L_0x0056
        L_0x004a:
            if (r3 == 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r0 = r2
        L_0x004e:
            boolean r0 = r7.e(r4, r0, r0)
            if (r0 == 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r1 = r4
        L_0x0056:
            if (r1 == 0) goto L_0x005b
            super.onMeasure(r8, r9)
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarContentLayout.onMeasure(int, int):void");
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f25025d = i10;
    }
}
