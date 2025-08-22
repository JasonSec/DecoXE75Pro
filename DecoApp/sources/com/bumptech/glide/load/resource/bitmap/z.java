package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.util.n;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public final class z extends h {

    /* renamed from: g  reason: collision with root package name */
    private static final String f19420g = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners";

    /* renamed from: h  reason: collision with root package name */
    private static final byte[] f19421h = f19420g.getBytes(c.f18634b);

    /* renamed from: c  reason: collision with root package name */
    private final float f19422c;

    /* renamed from: d  reason: collision with root package name */
    private final float f19423d;

    /* renamed from: e  reason: collision with root package name */
    private final float f19424e;

    /* renamed from: f  reason: collision with root package name */
    private final float f19425f;

    public z(float f10, float f11, float f12, float f13) {
        this.f19422c = f10;
        this.f19423d = f11;
        this.f19424e = f12;
        this.f19425f = f13;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f19421h);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.f19422c).putFloat(this.f19423d).putFloat(this.f19424e).putFloat(this.f19425f).array());
    }

    /* access modifiers changed from: protected */
    public Bitmap c(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return j0.p(eVar, bitmap, this.f19422c, this.f19423d, this.f19424e, this.f19425f);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f19422c == zVar.f19422c && this.f19423d == zVar.f19423d && this.f19424e == zVar.f19424e && this.f19425f == zVar.f19425f;
    }

    public int hashCode() {
        return n.n(this.f19425f, n.n(this.f19424e, n.n(this.f19423d, n.p(-2013597734, n.m(this.f19422c)))));
    }
}
