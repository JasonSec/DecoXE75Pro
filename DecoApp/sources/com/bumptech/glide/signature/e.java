package com.bumptech.glide.signature;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.m;
import java.security.MessageDigest;

public final class e implements c {

    /* renamed from: c  reason: collision with root package name */
    private final Object f19809c;

    public e(@NonNull Object obj) {
        this.f19809c = m.d(obj);
    }

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f19809c.toString().getBytes(c.f18634b));
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f19809c.equals(((e) obj).f19809c);
        }
        return false;
    }

    public int hashCode() {
        return this.f19809c.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f19809c + '}';
    }
}
