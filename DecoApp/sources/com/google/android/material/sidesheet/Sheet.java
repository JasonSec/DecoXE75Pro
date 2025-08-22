package com.google.android.material.sidesheet;

import androidx.annotation.RestrictTo;
import com.google.android.material.sidesheet.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

interface Sheet<C extends b> {

    /* renamed from: a  reason: collision with root package name */
    public static final int f24823a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final int f24824b = 2;

    /* renamed from: c  reason: collision with root package name */
    public static final int f24825c = 3;

    /* renamed from: d  reason: collision with root package name */
    public static final int f24826d = 5;

    /* renamed from: e  reason: collision with root package name */
    public static final int f24827e = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface SheetEdge {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface SheetState {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface StableSheetState {
    }

    void a(C c10);

    void b(int i10);

    void c(C c10);

    int getState();
}
