package com.google.android.material.color;

import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import v2.a;

public final class j {

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f23379c = {a.c.colorError, a.c.colorOnError, a.c.colorErrorContainer, a.c.colorOnErrorContainer};

    /* renamed from: a  reason: collision with root package name */
    private final int[] f23380a;
    @StyleRes

    /* renamed from: b  reason: collision with root package name */
    private final int f23381b;

    private j(@AttrRes @NonNull int[] iArr, @StyleRes int i10) {
        if (i10 == 0 || iArr.length != 0) {
            this.f23380a = iArr;
            this.f23381b = i10;
            return;
        }
        throw new IllegalArgumentException("Theme overlay should be used with the accompanying int[] attributes.");
    }

    @NonNull
    public static j a(@AttrRes @NonNull int[] iArr) {
        return new j(iArr, 0);
    }

    @NonNull
    public static j b(@AttrRes @NonNull int[] iArr, @StyleRes int i10) {
        return new j(iArr, i10);
    }

    @NonNull
    public static j c() {
        return b(f23379c, a.n.ThemeOverlay_Material3_HarmonizedColors);
    }

    @NonNull
    public int[] d() {
        return this.f23380a;
    }

    @StyleRes
    public int e() {
        return this.f23381b;
    }
}
