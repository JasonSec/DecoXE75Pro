package jcifs.internal.dfs;

import java.nio.charset.StandardCharsets;
import tl.m;
import wl.a;

public class c implements m {

    /* renamed from: j0  reason: collision with root package name */
    private final int f91036j0;

    /* renamed from: k0  reason: collision with root package name */
    private final String f91037k0;

    public c(String str, int i10) {
        this.f91037k0 = str;
        this.f91036j0 = i10;
    }

    public int p(byte[] bArr, int i10) {
        a.f((long) this.f91036j0, bArr, i10);
        int i11 = i10 + 2;
        byte[] bytes = this.f91037k0.getBytes(StandardCharsets.UTF_16LE);
        System.arraycopy(bytes, 0, bArr, i11, bytes.length);
        int length = i11 + bytes.length;
        a.f(0, bArr, length);
        return (length + 2) - i10;
    }

    public int size() {
        return (this.f91037k0.length() * 2) + 4;
    }
}
