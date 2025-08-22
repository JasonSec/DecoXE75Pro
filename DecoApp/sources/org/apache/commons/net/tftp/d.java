package org.apache.commons.net.tftp;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.net.DatagramPacket;
import java.net.InetAddress;

public final class d extends f {

    /* renamed from: o  reason: collision with root package name */
    public static final int f95400o = 512;

    /* renamed from: p  reason: collision with root package name */
    public static final int f95401p = 0;

    /* renamed from: k  reason: collision with root package name */
    int f95402k;

    /* renamed from: l  reason: collision with root package name */
    int f95403l;

    /* renamed from: m  reason: collision with root package name */
    int f95404m;

    /* renamed from: n  reason: collision with root package name */
    byte[] f95405n;

    d(DatagramPacket datagramPacket) throws TFTPPacketException {
        super(3, datagramPacket.getAddress(), datagramPacket.getPort());
        this.f95405n = datagramPacket.getData();
        this.f95404m = 4;
        int d10 = d();
        byte[] bArr = this.f95405n;
        if (d10 == bArr[1]) {
            this.f95402k = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
            int length = datagramPacket.getLength() - 4;
            this.f95403l = length;
            if (length > 512) {
                this.f95403l = 512;
                return;
            }
            return;
        }
        throw new TFTPPacketException("TFTP operator code does not match type.");
    }

    public d(InetAddress inetAddress, int i10, int i11, byte[] bArr) {
        this(inetAddress, i10, i11, bArr, 0, bArr.length);
    }

    public d(InetAddress inetAddress, int i10, int i11, byte[] bArr, int i12, int i13) {
        super(3, inetAddress, i10);
        this.f95402k = i11;
        this.f95405n = bArr;
        this.f95404m = i12;
        if (i13 > 512) {
            this.f95403l = 512;
        } else {
            this.f95403l = i13;
        }
    }

    /* access modifiers changed from: package-private */
    public DatagramPacket a(DatagramPacket datagramPacket, byte[] bArr) {
        bArr[0] = 0;
        bArr[1] = (byte) this.f95423a;
        int i10 = this.f95402k;
        bArr[2] = (byte) ((65535 & i10) >> 8);
        bArr[3] = (byte) (i10 & 255);
        byte[] bArr2 = this.f95405n;
        if (bArr != bArr2) {
            System.arraycopy(bArr2, this.f95404m, bArr, 4, this.f95403l);
        }
        datagramPacket.setAddress(this.f95425c);
        datagramPacket.setPort(this.f95424b);
        datagramPacket.setData(bArr);
        datagramPacket.setLength(this.f95403l + 4);
        return datagramPacket;
    }

    public DatagramPacket e() {
        int i10 = this.f95403l;
        byte[] bArr = new byte[(i10 + 4)];
        bArr[0] = 0;
        bArr[1] = (byte) this.f95423a;
        int i11 = this.f95402k;
        bArr[2] = (byte) ((65535 & i11) >> 8);
        bArr[3] = (byte) (i11 & 255);
        System.arraycopy(this.f95405n, this.f95404m, bArr, 4, i10);
        return new DatagramPacket(bArr, this.f95403l + 4, this.f95425c, this.f95424b);
    }

    public int i() {
        return this.f95402k;
    }

    public byte[] j() {
        return this.f95405n;
    }

    public int k() {
        return this.f95403l;
    }

    public int l() {
        return this.f95404m;
    }

    public void m(int i10) {
        this.f95402k = i10;
    }

    public void n(byte[] bArr, int i10, int i11) {
        this.f95405n = bArr;
        this.f95404m = i10;
        this.f95403l = i11;
        if (i11 > 512) {
            this.f95403l = 512;
        } else {
            this.f95403l = i11;
        }
    }

    public String toString() {
        return super.toString() + " DATA " + this.f95402k + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f95403l;
    }
}
