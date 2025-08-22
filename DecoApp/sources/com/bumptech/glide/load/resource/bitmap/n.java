package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import java.security.MessageDigest;

public class n extends h {

    /* renamed from: c  reason: collision with root package name */
    private static final String f19392c = "com.bumptech.glide.load.resource.bitmap.CenterInside";

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f19393d = f19392c.getBytes(c.f18634b);

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f19393d);
    }

    /* access modifiers changed from: protected */
    public Bitmap c(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return j0.c(eVar, bitmap, i10, i11);
    }

    public boolean equals(Object obj) {
        return obj instanceof n;
    }

    public int hashCode() {
        return -670243078;
    }
}
