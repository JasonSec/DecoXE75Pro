package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.i;
import com.bumptech.glide.util.j;
import com.bumptech.glide.util.n;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

final class u implements c {

    /* renamed from: k  reason: collision with root package name */
    private static final j<Class<?>, byte[]> f19081k = new j<>(50);

    /* renamed from: c  reason: collision with root package name */
    private final b f19082c;

    /* renamed from: d  reason: collision with root package name */
    private final c f19083d;

    /* renamed from: e  reason: collision with root package name */
    private final c f19084e;

    /* renamed from: f  reason: collision with root package name */
    private final int f19085f;

    /* renamed from: g  reason: collision with root package name */
    private final int f19086g;

    /* renamed from: h  reason: collision with root package name */
    private final Class<?> f19087h;

    /* renamed from: i  reason: collision with root package name */
    private final f f19088i;

    /* renamed from: j  reason: collision with root package name */
    private final i<?> f19089j;

    u(b bVar, c cVar, c cVar2, int i10, int i11, i<?> iVar, Class<?> cls, f fVar) {
        this.f19082c = bVar;
        this.f19083d = cVar;
        this.f19084e = cVar2;
        this.f19085f = i10;
        this.f19086g = i11;
        this.f19089j = iVar;
        this.f19087h = cls;
        this.f19088i = fVar;
    }

    private byte[] c() {
        j<Class<?>, byte[]> jVar = f19081k;
        byte[] j10 = jVar.j(this.f19087h);
        if (j10 != null) {
            return j10;
        }
        byte[] bytes = this.f19087h.getName().getBytes(c.f18634b);
        jVar.n(this.f19087h, bytes);
        return bytes;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f19082c.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f19085f).putInt(this.f19086g).array();
        this.f19084e.b(messageDigest);
        this.f19083d.b(messageDigest);
        messageDigest.update(bArr);
        i<?> iVar = this.f19089j;
        if (iVar != null) {
            iVar.b(messageDigest);
        }
        this.f19088i.b(messageDigest);
        messageDigest.update(c());
        this.f19082c.e(bArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f19086g == uVar.f19086g && this.f19085f == uVar.f19085f && n.d(this.f19089j, uVar.f19089j) && this.f19087h.equals(uVar.f19087h) && this.f19083d.equals(uVar.f19083d) && this.f19084e.equals(uVar.f19084e) && this.f19088i.equals(uVar.f19088i);
    }

    public int hashCode() {
        int hashCode = (((((this.f19083d.hashCode() * 31) + this.f19084e.hashCode()) * 31) + this.f19085f) * 31) + this.f19086g;
        i<?> iVar = this.f19089j;
        if (iVar != null) {
            hashCode = (hashCode * 31) + iVar.hashCode();
        }
        return (((hashCode * 31) + this.f19087h.hashCode()) * 31) + this.f19088i.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f19083d + ", signature=" + this.f19084e + ", width=" + this.f19085f + ", height=" + this.f19086g + ", decodedResourceClass=" + this.f19087h + ", transformation='" + this.f19089j + '\'' + ", options=" + this.f19088i + '}';
    }
}
