package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class d implements q {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f11258a;

    public d(ByteBuffer byteBuffer) {
        this.f11258a = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    public int a() {
        return this.f11258a.limit();
    }

    public void b(int i10, byte[] bArr, int i11, int i12) {
        d((i12 - i11) + i10);
        int position = this.f11258a.position();
        this.f11258a.position(i10);
        this.f11258a.put(bArr, i11, i12);
        this.f11258a.position(position);
    }

    public void c(double d10) {
        this.f11258a.putDouble(d10);
    }

    public boolean d(int i10) {
        return i10 <= this.f11258a.limit();
    }

    public void e(int i10, int i11) {
        d(i10 + 4);
        this.f11258a.putInt(i10, i11);
    }

    public byte[] f() {
        return this.f11258a.array();
    }

    public void g(int i10, float f10) {
        d(i10 + 4);
        this.f11258a.putFloat(i10, f10);
    }

    public byte get(int i10) {
        return this.f11258a.get(i10);
    }

    public boolean getBoolean(int i10) {
        return get(i10) != 0;
    }

    public double getDouble(int i10) {
        return this.f11258a.getDouble(i10);
    }

    public float getFloat(int i10) {
        return this.f11258a.getFloat(i10);
    }

    public int getInt(int i10) {
        return this.f11258a.getInt(i10);
    }

    public long getLong(int i10) {
        return this.f11258a.getLong(i10);
    }

    public short getShort(int i10) {
        return this.f11258a.getShort(i10);
    }

    public void h(int i10, boolean z10) {
        k(i10, z10 ? (byte) 1 : 0);
    }

    public String i(int i10, int i11) {
        return Utf8Safe.h(this.f11258a, i10, i11);
    }

    public void j(int i10, double d10) {
        d(i10 + 8);
        this.f11258a.putDouble(i10, d10);
    }

    public void k(int i10, byte b10) {
        d(i10 + 1);
        this.f11258a.put(i10, b10);
    }

    public void l(int i10, long j10) {
        d(i10 + 8);
        this.f11258a.putLong(i10, j10);
    }

    public int m() {
        return this.f11258a.position();
    }

    public void n(float f10) {
        this.f11258a.putFloat(f10);
    }

    public void o(byte b10) {
        this.f11258a.put(b10);
    }

    public void p(short s10) {
        this.f11258a.putShort(s10);
    }

    public void q(int i10, short s10) {
        d(i10 + 2);
        this.f11258a.putShort(i10, s10);
    }

    public void r(boolean z10) {
        this.f11258a.put(z10 ? (byte) 1 : 0);
    }

    public void s(int i10) {
        this.f11258a.putInt(i10);
    }

    public void t(byte[] bArr, int i10, int i11) {
        this.f11258a.put(bArr, i10, i11);
    }

    public void u(long j10) {
        this.f11258a.putLong(j10);
    }
}
