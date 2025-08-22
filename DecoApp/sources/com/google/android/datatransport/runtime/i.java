package com.google.android.datatransport.runtime;

import androidx.annotation.NonNull;
import com.google.android.datatransport.c;
import java.util.Arrays;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final c f21210a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f21211b;

    public i(@NonNull c cVar, @NonNull byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        } else if (bArr != null) {
            this.f21210a = cVar;
            this.f21211b = bArr;
        } else {
            throw new NullPointerException("bytes is null");
        }
    }

    public byte[] a() {
        return this.f21211b;
    }

    public c b() {
        return this.f21210a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!this.f21210a.equals(iVar.f21210a)) {
            return false;
        }
        return Arrays.equals(this.f21211b, iVar.f21211b);
    }

    public int hashCode() {
        return ((this.f21210a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f21211b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f21210a + ", bytes=[...]}";
    }
}
