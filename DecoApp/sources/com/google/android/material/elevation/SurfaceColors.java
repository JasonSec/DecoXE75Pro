package com.google.android.material.elevation;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import com.google.android.material.color.n;
import v2.a;

public enum SurfaceColors {
    SURFACE_0(a.f.m3_sys_elevation_level0),
    SURFACE_1(a.f.m3_sys_elevation_level1),
    SURFACE_2(a.f.m3_sys_elevation_level2),
    SURFACE_3(a.f.m3_sys_elevation_level3),
    SURFACE_4(a.f.m3_sys_elevation_level4),
    SURFACE_5(a.f.m3_sys_elevation_level5);
    
    private final int elevationResId;

    private SurfaceColors(@DimenRes int i10) {
        this.elevationResId = i10;
    }

    @ColorInt
    public static int getColorForElevation(@NonNull Context context, @Dimension float f10) {
        return new z2.a(context).c(n.b(context, a.c.colorSurface, 0), f10);
    }

    @ColorInt
    public int getColor(@NonNull Context context) {
        return getColorForElevation(context, context.getResources().getDimension(this.elevationResId));
    }
}
