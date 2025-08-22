package androidx.emoji2.text.flatbuffer;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.Arrays;

public class a implements q {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f11252a;

    /* renamed from: b  reason: collision with root package name */
    private int f11253b;

    public a() {
        this(10);
    }

    public a(int i10) {
        this(new byte[i10]);
    }

    public a(byte[] bArr) {
        this.f11252a = bArr;
        this.f11253b = 0;
    }

    public a(byte[] bArr, int i10) {
        this.f11252a = bArr;
        this.f11253b = i10;
    }

    public int a() {
        return this.f11253b;
    }

    public void b(int i10, byte[] bArr, int i11, int i12) {
        d((i12 - i11) + i10);
        System.arraycopy(bArr, i11, this.f11252a, i10, i12);
    }

    public void c(double d10) {
        j(this.f11253b, d10);
        this.f11253b += 8;
    }

    public boolean d(int i10) {
        byte[] bArr = this.f11252a;
        if (bArr.length > i10) {
            return true;
        }
        int length = bArr.length;
        this.f11252a = Arrays.copyOf(bArr, length + (length >> 1));
        return true;
    }

    public void e(int i10, int i11) {
        d(i10 + 4);
        byte[] bArr = this.f11252a;
        int i12 = i10 + 1;
        bArr[i10] = (byte) (i11 & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i11 >> 8) & 255);
        bArr[i13] = (byte) ((i11 >> 16) & 255);
        bArr[i13 + 1] = (byte) ((i11 >> 24) & 255);
    }

    public byte[] f() {
        return this.f11252a;
    }

    public void g(int i10, float f10) {
        d(i10 + 4);
        int floatToRawIntBits = Float.floatToRawIntBits(f10);
        byte[] bArr = this.f11252a;
        int i11 = i10 + 1;
        bArr[i10] = (byte) (floatToRawIntBits & 255);
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((floatToRawIntBits >> 8) & 255);
        bArr[i12] = (byte) ((floatToRawIntBits >> 16) & 255);
        bArr[i12 + 1] = (byte) ((floatToRawIntBits >> 24) & 255);
    }

    public byte get(int i10) {
        return this.f11252a[i10];
    }

    public boolean getBoolean(int i10) {
        return this.f11252a[i10] != 0;
    }

    public double getDouble(int i10) {
        return Double.longBitsToDouble(getLong(i10));
    }

    public float getFloat(int i10) {
        return Float.intBitsToFloat(getInt(i10));
    }

    public int getInt(int i10) {
        byte[] bArr = this.f11252a;
        return (bArr[i10] & 255) | (bArr[i10 + 3] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 1] & 255) << 8);
    }

    public long getLong(int i10) {
        byte[] bArr = this.f11252a;
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        int i14 = i13 + 1;
        int i15 = i14 + 1;
        int i16 = i15 + 1;
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i11]) & 255) << 8) | ((((long) bArr[i12]) & 255) << 16) | ((((long) bArr[i13]) & 255) << 24) | ((((long) bArr[i14]) & 255) << 32) | ((((long) bArr[i15]) & 255) << 40) | ((255 & ((long) bArr[i16])) << 48) | (((long) bArr[i16 + 1]) << 56);
    }

    public short getShort(int i10) {
        byte[] bArr = this.f11252a;
        return (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
    }

    public void h(int i10, boolean z10) {
        k(i10, z10 ? (byte) 1 : 0);
    }

    public String i(int i10, int i11) {
        return Utf8Safe.g(this.f11252a, i10, i11);
    }

    public void j(int i10, double d10) {
        d(i10 + 8);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d10);
        int i11 = (int) doubleToRawLongBits;
        byte[] bArr = this.f11252a;
        int i12 = i10 + 1;
        bArr[i10] = (byte) (i11 & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i11 >> 8) & 255);
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((i11 >> 16) & 255);
        int i15 = i14 + 1;
        bArr[i14] = (byte) ((i11 >> 24) & 255);
        int i16 = (int) (doubleToRawLongBits >> 32);
        int i17 = i15 + 1;
        bArr[i15] = (byte) (i16 & 255);
        int i18 = i17 + 1;
        bArr[i17] = (byte) ((i16 >> 8) & 255);
        bArr[i18] = (byte) ((i16 >> 16) & 255);
        bArr[i18 + 1] = (byte) ((i16 >> 24) & 255);
    }

    public void k(int i10, byte b10) {
        d(i10 + 1);
        this.f11252a[i10] = b10;
    }

    public void l(int i10, long j10) {
        d(i10 + 8);
        int i11 = (int) j10;
        byte[] bArr = this.f11252a;
        int i12 = i10 + 1;
        bArr[i10] = (byte) (i11 & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i11 >> 8) & 255);
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((i11 >> 16) & 255);
        int i15 = i14 + 1;
        bArr[i14] = (byte) ((i11 >> 24) & 255);
        int i16 = (int) (j10 >> 32);
        int i17 = i15 + 1;
        bArr[i15] = (byte) (i16 & 255);
        int i18 = i17 + 1;
        bArr[i17] = (byte) ((i16 >> 8) & 255);
        bArr[i18] = (byte) ((i16 >> 16) & 255);
        bArr[i18 + 1] = (byte) ((i16 >> 24) & 255);
    }

    public int m() {
        return this.f11253b;
    }

    public void n(float f10) {
        g(this.f11253b, f10);
        this.f11253b += 4;
    }

    public void o(byte b10) {
        k(this.f11253b, b10);
        this.f11253b++;
    }

    public void p(short s10) {
        q(this.f11253b, s10);
        this.f11253b += 2;
    }

    public void q(int i10, short s10) {
        d(i10 + 2);
        byte[] bArr = this.f11252a;
        bArr[i10] = (byte) (s10 & 255);
        bArr[i10 + 1] = (byte) ((s10 >> 8) & 255);
    }

    public void r(boolean z10) {
        h(this.f11253b, z10);
        this.f11253b++;
    }

    public void s(int i10) {
        e(this.f11253b, i10);
        this.f11253b += 4;
    }

    public void t(byte[] bArr, int i10, int i11) {
        b(this.f11253b, bArr, i10, i11);
        this.f11253b += i11;
    }

    public void u(long j10) {
        l(this.f11253b, j10);
        this.f11253b += 8;
    }
}
