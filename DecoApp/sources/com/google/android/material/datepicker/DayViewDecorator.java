package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public abstract class DayViewDecorator implements Parcelable {
    @Nullable
    public ColorStateList b(@NonNull Context context, int i10, int i11, int i12, boolean z10, boolean z11) {
        return null;
    }

    @Nullable
    public Drawable c(@NonNull Context context, int i10, int i11, int i12, boolean z10, boolean z11) {
        return null;
    }

    @Nullable
    public Drawable d(@NonNull Context context, int i10, int i11, int i12, boolean z10, boolean z11) {
        return null;
    }

    @Nullable
    public Drawable f(@NonNull Context context, int i10, int i11, int i12, boolean z10, boolean z11) {
        return null;
    }

    @Nullable
    public Drawable i(@NonNull Context context, int i10, int i11, int i12, boolean z10, boolean z11) {
        return null;
    }

    @Nullable
    public CharSequence k(@NonNull Context context, int i10, int i11, int i12, boolean z10, boolean z11, @Nullable CharSequence charSequence) {
        return charSequence;
    }

    public void m(@NonNull Context context) {
    }
}
