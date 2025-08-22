package com.tplink.base.util.wireless.kasa;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketException;

public class d {

    /* renamed from: c  reason: collision with root package name */
    private static final int f45720c = 8192;

    /* renamed from: a  reason: collision with root package name */
    private DatagramSocket f45721a;

    /* renamed from: b  reason: collision with root package name */
    private DatagramPacket f45722b;

    public void a(byte[] bArr, int i10, String str) throws IOException {
        if (this.f45721a == null) {
            throw new IllegalStateException("must invoke open function first to create socket.");
        } else if (bArr != null && bArr.length > 0) {
            this.f45721a.send(new DatagramPacket(bArr, bArr.length, new InetSocketAddress(str, i10)));
        }
    }

    public void b() {
        DatagramSocket datagramSocket = this.f45721a;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f45721a = null;
        }
    }

    public String c() {
        DatagramPacket datagramPacket = this.f45722b;
        return datagramPacket != null ? datagramPacket.getAddress().getHostAddress() : "";
    }

    public void d() throws SocketException {
        b();
        DatagramSocket datagramSocket = new DatagramSocket();
        this.f45721a = datagramSocket;
        datagramSocket.setBroadcast(true);
    }

    public byte[] e(int i10) {
        if (this.f45721a != null) {
            byte[] bArr = new byte[8192];
            if (this.f45722b == null) {
                this.f45722b = new DatagramPacket(bArr, 8192);
            }
            try {
                this.f45721a.setSoTimeout(i10);
            } catch (SocketException e10) {
                e10.printStackTrace();
            }
            try {
                this.f45721a.receive(this.f45722b);
                int length = this.f45722b.getLength();
                if (length <= 0) {
                    return null;
                }
                byte[] bArr2 = new byte[length];
                for (int i11 = 0; i11 < length; i11++) {
                    bArr2[i11] = this.f45722b.getData()[i11];
                }
                return bArr2;
            } catch (IOException unused) {
                return null;
            }
        } else {
            throw new IllegalStateException("must invoke open function first to create socket.");
        }
    }
}
