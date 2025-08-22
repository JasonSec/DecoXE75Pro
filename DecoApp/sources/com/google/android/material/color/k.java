package com.google.android.material.color;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ContextThemeWrapper;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import java.util.HashMap;
import java.util.Map;
import v2.a;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private static final String f23382a = "k";

    private k() {
    }

    @RequiresApi(api = 30)
    private static void a(@NonNull Map<Integer, Integer> map, @NonNull TypedArray typedArray, @Nullable TypedArray typedArray2, @ColorInt int i10) {
        if (typedArray2 == null) {
            typedArray2 = typedArray;
        }
        for (int i11 = 0; i11 < typedArray.getIndexCount(); i11++) {
            int resourceId = typedArray2.getResourceId(i11, 0);
            if (resourceId != 0 && typedArray.hasValue(i11) && q.b(typedArray.getType(i11))) {
                map.put(Integer.valueOf(resourceId), Integer.valueOf(n.k(typedArray.getColor(i11, 0), i10)));
            }
        }
    }

    @NonNull
    public static void b(@NonNull Context context, @NonNull l lVar) {
        if (d()) {
            Map<Integer, Integer> c10 = c(context, lVar);
            int e10 = lVar.e(0);
            if (q.a(context, c10) && e10 != 0) {
                r.a(context, e10);
            }
        }
    }

    @RequiresApi(api = 30)
    private static Map<Integer, Integer> c(Context context, l lVar) {
        HashMap hashMap = new HashMap();
        int c10 = n.c(context, lVar.b(), f23382a);
        for (int i10 : lVar.d()) {
            hashMap.put(Integer.valueOf(i10), Integer.valueOf(n.k(ContextCompat.getColor(context, i10), c10)));
        }
        j c11 = lVar.c();
        if (c11 != null) {
            int[] d10 = c11.d();
            if (d10.length > 0) {
                int e10 = c11.e();
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(d10);
                TypedArray obtainStyledAttributes2 = e10 != 0 ? new ContextThemeWrapper(context, e10).obtainStyledAttributes(d10) : null;
                a(hashMap, obtainStyledAttributes, obtainStyledAttributes2, c10);
                obtainStyledAttributes.recycle();
                if (obtainStyledAttributes2 != null) {
                    obtainStyledAttributes2.recycle();
                }
            }
        }
        return hashMap;
    }

    @ChecksSdkIntAtLeast(api = 30)
    public static boolean d() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @NonNull
    public static Context e(@NonNull Context context, @NonNull l lVar) {
        if (!d()) {
            return context;
        }
        Map<Integer, Integer> c10 = c(context, lVar);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, lVar.e(a.n.ThemeOverlay_Material3_HarmonizedColors_Empty));
        contextThemeWrapper.applyOverrideConfiguration(new Configuration());
        return q.a(contextThemeWrapper, c10) ? contextThemeWrapper : context;
    }
}
