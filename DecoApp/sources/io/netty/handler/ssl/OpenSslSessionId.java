package io.netty.handler.ssl;

import io.netty.util.internal.EmptyArrays;
import java.util.Arrays;

final class OpenSslSessionId {
    static final OpenSslSessionId NULL_ID = new OpenSslSessionId(EmptyArrays.EMPTY_BYTES);
    private final int hashCode;

    /* renamed from: id  reason: collision with root package name */
    private final byte[] f87902id;

    OpenSslSessionId(byte[] bArr) {
        this.f87902id = bArr;
        this.hashCode = Arrays.hashCode(bArr);
    }

    /* access modifiers changed from: package-private */
    public byte[] cloneBytes() {
        return (byte[]) this.f87902id.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenSslSessionId)) {
            return false;
        }
        return Arrays.equals(this.f87902id, ((OpenSslSessionId) obj).f87902id);
    }

    public int hashCode() {
        return this.hashCode;
    }

    public String toString() {
        return "OpenSslSessionId{id=" + Arrays.toString(this.f87902id) + '}';
    }
}
