package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.d;
import com.google.android.material.color.n;
import v2.a;

public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: g  reason: collision with root package name */
    private static final int f24447g = a.n.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* renamed from: h  reason: collision with root package name */
    private static final int[][] f24448h = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private ColorStateList f24449e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f24450f;

    public MaterialRadioButton(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.radioButtonStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialRadioButton(@androidx.annotation.NonNull android.content.Context r8, @androidx.annotation.Nullable android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = f24447g
            android.content.Context r8 = d3.a.c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.content.Context r8 = r7.getContext()
            int[] r2 = v2.a.o.MaterialRadioButton
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r10 = v2.a.o.MaterialRadioButton_buttonTint
            boolean r0 = r9.hasValue(r10)
            if (r0 == 0) goto L_0x0028
            android.content.res.ColorStateList r8 = com.google.android.material.resources.c.a(r8, r9, r10)
            androidx.core.widget.d.d(r7, r8)
        L_0x0028:
            int r8 = v2.a.o.MaterialRadioButton_useMaterialThemeColors
            boolean r8 = r9.getBoolean(r8, r6)
            r7.f24450f = r8
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.radiobutton.MaterialRadioButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f24449e == null) {
            int d10 = n.d(this, a.c.colorControlActivated);
            int d11 = n.d(this, a.c.colorOnSurface);
            int d12 = n.d(this, a.c.colorSurface);
            int[][] iArr = f24448h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = n.o(d12, d10, 1.0f);
            iArr2[1] = n.o(d12, d11, 0.54f);
            iArr2[2] = n.o(d12, d11, 0.38f);
            iArr2[3] = n.o(d12, d11, 0.38f);
            this.f24449e = new ColorStateList(iArr, iArr2);
        }
        return this.f24449e;
    }

    public boolean a() {
        return this.f24450f;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f24450f && d.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f24450f = z10;
        d.d(this, z10 ? getMaterialThemeColorsTintList() : null);
    }
}
