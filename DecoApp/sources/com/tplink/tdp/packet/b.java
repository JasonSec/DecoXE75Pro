package com.tplink.tdp.packet;

import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.zip.CRC32;
import vd.a;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private byte f57635a;

    /* renamed from: b  reason: collision with root package name */
    private byte f57636b;

    /* renamed from: c  reason: collision with root package name */
    private short f57637c;

    /* renamed from: d  reason: collision with root package name */
    private short f57638d;

    /* renamed from: e  reason: collision with root package name */
    private byte f57639e;

    /* renamed from: f  reason: collision with root package name */
    private byte f57640f;

    /* renamed from: g  reason: collision with root package name */
    private int f57641g;

    /* renamed from: h  reason: collision with root package name */
    private int f57642h;

    /* renamed from: i  reason: collision with root package name */
    protected byte[] f57643i;

    public b(byte b10, byte b11) {
        this(b10, b11, (byte[]) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public b(byte b10, byte b11, byte[] bArr) {
        this(b10, b10 == 1 ? (short) 2 : 1, b11, bArr);
    }

    public b(byte b10, short s10, byte b11, byte[] bArr) {
        this(b10, s10, b11, bArr, (byte) 0);
    }

    public b(byte b10, short s10, byte b11, byte[] bArr, byte b12) {
        this.f57643i = new byte[0];
        this.f57635a = b10;
        this.f57636b = 0;
        this.f57637c = s10;
        if (bArr != null) {
            this.f57638d = (short) bArr.length;
        } else {
            this.f57638d = 0;
        }
        this.f57639e = b11;
        this.f57640f = b12;
        this.f57641g = c();
        this.f57642h = 1516993677;
        this.f57643i = new byte[(this.f57638d + 16)];
        b();
        if (bArr != null && bArr.length > 0) {
            System.arraycopy(bArr, 0, this.f57643i, 16, this.f57638d);
        }
        a();
    }

    public b(ByteBuffer byteBuffer) {
        this.f57643i = new byte[0];
        this.f57635a = byteBuffer.get();
        this.f57636b = byteBuffer.get();
        this.f57637c = n(byteBuffer);
        this.f57638d = n(byteBuffer);
        this.f57639e = byteBuffer.get();
        this.f57640f = byteBuffer.get();
        this.f57641g = m(byteBuffer);
        this.f57642h = m(byteBuffer);
    }

    private void a() {
        CRC32 crc32 = new CRC32();
        crc32.update(this.f57643i);
        int value = (int) crc32.getValue();
        this.f57642h = value;
        System.arraycopy(a.e(value), 0, this.f57643i, 12, 4);
    }

    private void b() {
        byte[] bArr = this.f57643i;
        byte[] bArr2 = {this.f57635a};
        System.arraycopy(bArr2, 0, bArr, 0, 1);
        bArr2[0] = this.f57636b;
        System.arraycopy(bArr2, 0, bArr, 1, 1);
        System.arraycopy(a.f(this.f57637c), 0, bArr, 2, 2);
        byte[] f10 = a.f(this.f57638d);
        System.arraycopy(f10, 0, bArr, 4, 2);
        f10[0] = this.f57639e;
        System.arraycopy(f10, 0, bArr, 6, 1);
        f10[0] = this.f57640f;
        System.arraycopy(f10, 0, bArr, 7, 1);
        System.arraycopy(a.e(this.f57641g), 0, bArr, 8, 4);
        System.arraycopy(a.e(1516993677), 0, bArr, 12, 4);
    }

    private int c() {
        return new SecureRandom().nextInt(268435456) + 0;
    }

    private static int m(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return a.j(bArr);
    }

    private static short n(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        return a.k(bArr);
    }

    public int d() {
        return this.f57642h;
    }

    public byte[] e() {
        return this.f57643i;
    }

    public byte f() {
        return this.f57639e;
    }

    public short g() {
        return this.f57637c;
    }

    public short h() {
        return this.f57638d;
    }

    public byte i() {
        return this.f57636b;
    }

    public byte j() {
        return this.f57640f;
    }

    public int k() {
        return this.f57641g;
    }

    public byte l() {
        return this.f57635a;
    }

    public void o(int i10) {
        this.f57642h = i10;
    }

    public void p(byte[] bArr) {
        this.f57643i = bArr;
    }

    public void q(byte b10) {
        this.f57639e = b10;
    }

    public void r(short s10) {
        this.f57637c = s10;
    }

    public void s(short s10) {
        this.f57638d = s10;
    }

    public void t(byte b10) {
        this.f57636b = b10;
    }

    public void u(byte b10) {
        this.f57640f = b10;
    }

    public void v(int i10) {
        this.f57641g = i10;
    }

    public void w(byte b10) {
        this.f57635a = b10;
    }

    public boolean x(byte[] bArr, int i10) {
        if (h() <= 0) {
            return false;
        }
        System.arraycopy(a.e(1516993677), 0, bArr, 12, 4);
        int h10 = h() + 16;
        byte[] bArr2 = new byte[h10];
        if (bArr.length < h10) {
            return false;
        }
        System.arraycopy(bArr, i10, bArr2, 0, h10);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr2);
        return this.f57642h == ((int) crc32.getValue());
    }
}
