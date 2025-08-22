package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.n;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public final class h0 extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final String f19367d = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f19368e = f19367d.getBytes(c.f18634b);

    /* renamed from: c  reason: collision with root package name */
    private final int f19369c;

    public h0(int i10) {
        m.a(i10 > 0, "roundingRadius must be greater than 0.");
        this.f19369c = i10;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f19368e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f19369c).array());
    }

    /* access modifiers changed from: protected */
    public Bitmap c(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return j0.q(eVar, bitmap, this.f19369c);
    }

    public boolean equals(Object obj) {
        return (obj instanceof h0) && this.f19369c == ((h0) obj).f19369c;
    }

    public int hashCode() {
        return n.p(-569625254, n.o(this.f19369c));
    }
}
