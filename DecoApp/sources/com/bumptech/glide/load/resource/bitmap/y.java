package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import java.security.MessageDigest;

public class y extends h {

    /* renamed from: c  reason: collision with root package name */
    private static final String f19418c = "com.bumptech.glide.load.resource.bitmap.FitCenter";

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f19419d = f19418c.getBytes(c.f18634b);

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f19419d);
    }

    /* access modifiers changed from: protected */
    public Bitmap c(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return j0.f(eVar, bitmap, i10, i11);
    }

    public boolean equals(Object obj) {
        return obj instanceof y;
    }

    public int hashCode() {
        return 1572326941;
    }
}
