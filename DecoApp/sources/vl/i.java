package vl;

import java.nio.charset.StandardCharsets;
import jcifs.internal.SMBProtocolDecodingException;
import wl.a;

public class i implements g {

    /* renamed from: j0  reason: collision with root package name */
    private boolean f98412j0;

    /* renamed from: k0  reason: collision with root package name */
    private String f98413k0;

    public i() {
    }

    public i(String str, boolean z10) {
        this.f98413k0 = str;
        this.f98412j0 = z10;
    }

    public byte e() {
        return 10;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f98412j0 = bArr[i10] != 0;
        int i12 = i10 + 8 + 8;
        int b10 = a.b(bArr, i12);
        int i13 = i12 + 4;
        byte[] bArr2 = new byte[b10];
        System.arraycopy(bArr, i13, bArr2, 0, b10);
        this.f98413k0 = new String(bArr2, StandardCharsets.UTF_16LE);
        return (i13 + b10) - i10;
    }

    public int p(byte[] bArr, int i10) {
        bArr[i10] = this.f98412j0 ? (byte) 1 : 0;
        int i11 = i10 + 8 + 8;
        byte[] bytes = this.f98413k0.getBytes(StandardCharsets.UTF_16LE);
        a.g((long) bytes.length, bArr, i11);
        int i12 = i11 + 4;
        System.arraycopy(bytes, 0, bArr, i12, bytes.length);
        return (i12 + bytes.length) - i10;
    }

    public int size() {
        return (this.f98413k0.length() * 2) + 20;
    }
}
