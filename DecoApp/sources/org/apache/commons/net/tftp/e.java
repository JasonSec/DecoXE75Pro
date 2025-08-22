package org.apache.commons.net.tftp;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.net.DatagramPacket;
import java.net.InetAddress;

public final class e extends f {

    /* renamed from: m  reason: collision with root package name */
    public static final int f95406m = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final int f95407n = 1;

    /* renamed from: o  reason: collision with root package name */
    public static final int f95408o = 2;

    /* renamed from: p  reason: collision with root package name */
    public static final int f95409p = 3;

    /* renamed from: q  reason: collision with root package name */
    public static final int f95410q = 4;

    /* renamed from: r  reason: collision with root package name */
    public static final int f95411r = 5;

    /* renamed from: s  reason: collision with root package name */
    public static final int f95412s = 6;

    /* renamed from: t  reason: collision with root package name */
    public static final int f95413t = 7;

    /* renamed from: k  reason: collision with root package name */
    int f95414k;

    /* renamed from: l  reason: collision with root package name */
    String f95415l;

    e(DatagramPacket datagramPacket) throws TFTPPacketException {
        super(5, datagramPacket.getAddress(), datagramPacket.getPort());
        byte[] data = datagramPacket.getData();
        int length = datagramPacket.getLength();
        if (d() == data[1]) {
            this.f95414k = ((data[2] & 255) << 8) | (data[3] & 255);
            if (length >= 5) {
                StringBuilder sb2 = new StringBuilder();
                for (int i10 = 4; i10 < length; i10++) {
                    byte b10 = data[i10];
                    if (b10 == 0) {
                        break;
                    }
                    sb2.append((char) b10);
                }
                this.f95415l = sb2.toString();
                return;
            }
            throw new TFTPPacketException("Bad error packet. No message.");
        }
        throw new TFTPPacketException("TFTP operator code does not match type.");
    }

    public e(InetAddress inetAddress, int i10, int i11, String str) {
        super(5, inetAddress, i10);
        this.f95414k = i11;
        this.f95415l = str;
    }

    /* access modifiers changed from: package-private */
    public DatagramPacket a(DatagramPacket datagramPacket, byte[] bArr) {
        int length = this.f95415l.length();
        bArr[0] = 0;
        bArr[1] = (byte) this.f95423a;
        int i10 = this.f95414k;
        bArr[2] = (byte) ((65535 & i10) >> 8);
        bArr[3] = (byte) (i10 & 255);
        System.arraycopy(this.f95415l.getBytes(), 0, bArr, 4, length);
        int i11 = length + 4;
        bArr[i11] = 0;
        datagramPacket.setAddress(this.f95425c);
        datagramPacket.setPort(this.f95424b);
        datagramPacket.setData(bArr);
        datagramPacket.setLength(i11);
        return datagramPacket;
    }

    public DatagramPacket e() {
        int length = this.f95415l.length();
        int i10 = length + 5;
        byte[] bArr = new byte[i10];
        bArr[0] = 0;
        bArr[1] = (byte) this.f95423a;
        int i11 = this.f95414k;
        bArr[2] = (byte) ((65535 & i11) >> 8);
        bArr[3] = (byte) (i11 & 255);
        System.arraycopy(this.f95415l.getBytes(), 0, bArr, 4, length);
        bArr[length + 4] = 0;
        return new DatagramPacket(bArr, i10, this.f95425c, this.f95424b);
    }

    public int i() {
        return this.f95414k;
    }

    public String j() {
        return this.f95415l;
    }

    public String toString() {
        return super.toString() + " ERR " + this.f95414k + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f95415l;
    }
}
