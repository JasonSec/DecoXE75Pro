package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import java.security.MessageDigest;

public class m extends h {

    /* renamed from: c  reason: collision with root package name */
    private static final String f19390c = "com.bumptech.glide.load.resource.bitmap.CenterCrop";

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f19391d = f19390c.getBytes(c.f18634b);

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f19391d);
    }

    /* access modifiers changed from: protected */
    public Bitmap c(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return j0.b(eVar, bitmap, i10, i11);
    }

    public boolean equals(Object obj) {
        return obj instanceof m;
    }

    public int hashCode() {
        return -599754482;
    }
}
