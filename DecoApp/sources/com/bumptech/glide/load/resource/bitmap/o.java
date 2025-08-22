package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import java.security.MessageDigest;

public class o extends h {

    /* renamed from: c  reason: collision with root package name */
    private static final int f19394c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final String f19395d = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1";

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f19396e = f19395d.getBytes(c.f18634b);

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f19396e);
    }

    /* access modifiers changed from: protected */
    public Bitmap c(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return j0.d(eVar, bitmap, i10, i11);
    }

    public boolean equals(Object obj) {
        return obj instanceof o;
    }

    public int hashCode() {
        return 1101716364;
    }
}
