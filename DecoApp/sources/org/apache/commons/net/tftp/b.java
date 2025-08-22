package org.apache.commons.net.tftp;

import java.net.DatagramPacket;
import java.net.InetAddress;

public final class b extends f {

    /* renamed from: k  reason: collision with root package name */
    int f95395k;

    b(DatagramPacket datagramPacket) throws TFTPPacketException {
        super(4, datagramPacket.getAddress(), datagramPacket.getPort());
        byte[] data = datagramPacket.getData();
        if (d() == data[1]) {
            this.f95395k = (data[3] & 255) | ((data[2] & 255) << 8);
            return;
        }
        throw new TFTPPacketException("TFTP operator code does not match type.");
    }

    public b(InetAddress inetAddress, int i10, int i11) {
        super(4, inetAddress, i10);
        this.f95395k = i11;
    }

    /* access modifiers changed from: package-private */
    public DatagramPacket a(DatagramPacket datagramPacket, byte[] bArr) {
        bArr[0] = 0;
        bArr[1] = (byte) this.f95423a;
        int i10 = this.f95395k;
        bArr[2] = (byte) ((65535 & i10) >> 8);
        bArr[3] = (byte) (i10 & 255);
        datagramPacket.setAddress(this.f95425c);
        datagramPacket.setPort(this.f95424b);
        datagramPacket.setData(bArr);
        datagramPacket.setLength(4);
        return datagramPacket;
    }

    public DatagramPacket e() {
        int i10 = this.f95395k;
        return new DatagramPacket(new byte[]{0, (byte) this.f95423a, (byte) ((65535 & i10) >> 8), (byte) (i10 & 255)}, 4, this.f95425c, this.f95424b);
    }

    public int i() {
        return this.f95395k;
    }

    public void j(int i10) {
        this.f95395k = i10;
    }

    public String toString() {
        return super.toString() + " ACK " + this.f95395k;
    }
}
