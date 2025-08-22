package com.bumptech.glide.load.resource;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.i;
import java.security.MessageDigest;

public final class l<T> implements i<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final i<?> f19520c = new l();

    private l() {
    }

    @NonNull
    public static <T> l<T> c() {
        return (l) f19520c;
    }

    @NonNull
    public s<T> a(@NonNull Context context, @NonNull s<T> sVar, int i10, int i11) {
        return sVar;
    }

    public void b(@NonNull MessageDigest messageDigest) {
    }
}
