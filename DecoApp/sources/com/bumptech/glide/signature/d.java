package com.bumptech.glide.signature;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public class d implements c {
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final String f19806c;

    /* renamed from: d  reason: collision with root package name */
    private final long f19807d;

    /* renamed from: e  reason: collision with root package name */
    private final int f19808e;

    public d(@Nullable String str, long j10, int i10) {
        this.f19806c = str == null ? "" : str;
        this.f19807d = j10;
        this.f19808e = i10;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f19807d).putInt(this.f19808e).array());
        messageDigest.update(this.f19806c.getBytes(c.f18634b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f19807d == dVar.f19807d && this.f19808e == dVar.f19808e && this.f19806c.equals(dVar.f19806c);
    }

    public int hashCode() {
        long j10 = this.f19807d;
        return (((this.f19806c.hashCode() * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f19808e;
    }
}
