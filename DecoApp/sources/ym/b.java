package ym;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;

public final class b extends org.apache.commons.net.discard.b {

    /* renamed from: j  reason: collision with root package name */
    public static final int f98589j = 7;

    /* renamed from: i  reason: collision with root package name */
    private final DatagramPacket f98590i = new DatagramPacket(new byte[0], 0);

    public void p(byte[] bArr, int i10, InetAddress inetAddress) throws IOException {
        q(bArr, i10, inetAddress, 7);
    }

    public void r(byte[] bArr, InetAddress inetAddress) throws IOException {
        q(bArr, bArr.length, inetAddress, 7);
    }

    public int s(byte[] bArr) throws IOException {
        return t(bArr, bArr.length);
    }

    public int t(byte[] bArr, int i10) throws IOException {
        this.f98590i.setData(bArr);
        this.f98590i.setLength(i10);
        this.f94740c.receive(this.f98590i);
        return this.f98590i.getLength();
    }
}
