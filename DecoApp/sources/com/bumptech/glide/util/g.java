package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.g;

public class g<T> implements g.b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int[] f19831a;

    public g(int i10, int i11) {
        this.f19831a = new int[]{i10, i11};
    }

    @Nullable
    public int[] a(@NonNull T t10, int i10, int i11) {
        return this.f19831a;
    }
}
