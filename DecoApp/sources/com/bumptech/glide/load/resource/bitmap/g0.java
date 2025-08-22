package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.util.n;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public class g0 extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final String f19364d = "com.bumptech.glide.load.resource.bitmap.Rotate";

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f19365e = f19364d.getBytes(c.f18634b);

    /* renamed from: c  reason: collision with root package name */
    private final int f19366c;

    public g0(int i10) {
        this.f19366c = i10;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f19365e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f19366c).array());
    }

    /* access modifiers changed from: protected */
    public Bitmap c(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return j0.n(bitmap, this.f19366c);
    }

    public boolean equals(Object obj) {
        return (obj instanceof g0) && this.f19366c == ((g0) obj).f19366c;
    }

    public int hashCode() {
        return n.p(-950519196, n.o(this.f19366c));
    }
}
