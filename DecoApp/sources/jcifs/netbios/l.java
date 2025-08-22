package jcifs.netbios;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.io.InputStream;

public abstract class l {

    /* renamed from: c  reason: collision with root package name */
    static final int f91694c = 0;

    /* renamed from: d  reason: collision with root package name */
    static final int f91695d = 129;

    /* renamed from: e  reason: collision with root package name */
    public static final int f91696e = 130;

    /* renamed from: f  reason: collision with root package name */
    public static final int f91697f = 131;

    /* renamed from: g  reason: collision with root package name */
    static final int f91698g = 132;

    /* renamed from: h  reason: collision with root package name */
    static final int f91699h = 133;

    /* renamed from: i  reason: collision with root package name */
    static final int f91700i = 131071;

    /* renamed from: j  reason: collision with root package name */
    static final int f91701j = 4;

    /* renamed from: a  reason: collision with root package name */
    int f91702a;

    /* renamed from: b  reason: collision with root package name */
    int f91703b;

    static int b(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 8) + (bArr[i10 + 1] & 255);
    }

    static int c(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << BinaryMemcacheOpcodes.FLUSHQ) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    static int d(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        return ((bArr[i11] & 1) << 16) + ((bArr[i12] & 255) << 8) + (bArr[i12 + 1] & 255);
    }

    static int e(InputStream inputStream, byte[] bArr, int i10) throws IOException {
        int h10 = h(inputStream, bArr, i10, 4);
        if (h10 == 4) {
            return bArr[i10] & 255;
        }
        if (h10 == -1) {
            return -1;
        }
        throw new IOException("unexpected EOF reading netbios session header");
    }

    static int h(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int read = inputStream.read(bArr, i10 + i12, i11 - i12);
            if (read <= 0) {
                break;
            }
            i12 += read;
        }
        return i12;
    }

    static void j(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) ((i10 >> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
    }

    static void k(int i10, byte[] bArr, int i11) {
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i10 >> 24) & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i10 >> 16) & 255);
        bArr[i13] = (byte) ((i10 >> 8) & 255);
        bArr[i13 + 1] = (byte) (i10 & 255);
    }

    /* access modifiers changed from: package-private */
    public int a(InputStream inputStream, byte[] bArr, int i10) {
        int i11 = i10 + 1;
        this.f91702a = bArr[i10] & 255;
        this.f91703b = ((bArr[i11] & 1) << 16) + b(bArr, i11 + 1);
        return 4;
    }

    /* access modifiers changed from: package-private */
    public abstract int f(InputStream inputStream, byte[] bArr, int i10) throws IOException;

    /* access modifiers changed from: package-private */
    public int g(InputStream inputStream, byte[] bArr, int i10) throws IOException {
        a(inputStream, bArr, i10);
        return f(inputStream, bArr, i10) + 4;
    }

    /* access modifiers changed from: package-private */
    public int i(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        bArr[i10] = (byte) this.f91702a;
        int i12 = this.f91703b;
        if (i12 > 65535) {
            bArr[i11] = 1;
        }
        j(i12, bArr, i11 + 1);
        return 4;
    }

    /* access modifiers changed from: package-private */
    public abstract int l(byte[] bArr, int i10);

    public int m(byte[] bArr, int i10) {
        this.f91703b = l(bArr, i10 + 4);
        i(bArr, i10);
        return this.f91703b + 4;
    }
}
