package com.google.android.material.switchmaterial;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.color.n;
import com.google.android.material.internal.j0;
import v2.a;

public class SwitchMaterial extends SwitchCompat {
    private static final int E3 = a.n.Widget_MaterialComponents_CompoundButton_Switch;
    private static final int[][] M3 = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    @Nullable
    private ColorStateList O2;
    @Nullable
    private ColorStateList V2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f25041w3;
    @NonNull

    /* renamed from: y2  reason: collision with root package name */
    private final z2.a f25042y2;

    public SwitchMaterial(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.switchStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SwitchMaterial(@androidx.annotation.NonNull android.content.Context r7, @androidx.annotation.Nullable android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = E3
            android.content.Context r7 = d3.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            z2.a r7 = new z2.a
            r7.<init>(r0)
            r6.f25042y2 = r7
            int[] r2 = v2.a.o.SwitchMaterial
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r9 = v2.a.o.SwitchMaterial_useMaterialThemeColors
            boolean r7 = r8.getBoolean(r9, r7)
            r6.f25041w3 = r7
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.switchmaterial.SwitchMaterial.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.O2 == null) {
            int d10 = n.d(this, a.c.colorSurface);
            int d11 = n.d(this, a.c.colorControlActivated);
            float dimension = getResources().getDimension(a.f.mtrl_switch_thumb_elevation);
            if (this.f25042y2.l()) {
                dimension += j0.n(this);
            }
            int e10 = this.f25042y2.e(d10, dimension);
            int[][] iArr = M3;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = n.o(d10, d11, 1.0f);
            iArr2[1] = e10;
            iArr2[2] = n.o(d10, d11, 0.38f);
            iArr2[3] = e10;
            this.O2 = new ColorStateList(iArr, iArr2);
        }
        return this.O2;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.V2 == null) {
            int[][] iArr = M3;
            int[] iArr2 = new int[iArr.length];
            int d10 = n.d(this, a.c.colorSurface);
            int d11 = n.d(this, a.c.colorControlActivated);
            int d12 = n.d(this, a.c.colorOnSurface);
            iArr2[0] = n.o(d10, d11, 0.54f);
            iArr2[1] = n.o(d10, d12, 0.32f);
            iArr2[2] = n.o(d10, d11, 0.12f);
            iArr2[3] = n.o(d10, d12, 0.12f);
            this.V2 = new ColorStateList(iArr, iArr2);
        }
        return this.V2;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f25041w3 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f25041w3 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public boolean q() {
        return this.f25041w3;
    }

    public void setUseMaterialThemeColors(boolean z10) {
        ColorStateList colorStateList;
        this.f25041w3 = z10;
        if (z10) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            colorStateList = getMaterialThemeColorsTrackTintList();
        } else {
            colorStateList = null;
            setThumbTintList((ColorStateList) null);
        }
        setTrackTintList(colorStateList);
    }
}
