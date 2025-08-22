package org.apache.commons.net.discard;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import org.apache.commons.net.a;

public class b extends a {

    /* renamed from: h  reason: collision with root package name */
    public static final int f94751h = 9;

    /* renamed from: g  reason: collision with root package name */
    DatagramPacket f94752g = new DatagramPacket(new byte[0], 0);

    public void p(byte[] bArr, int i10, InetAddress inetAddress) throws IOException {
        q(bArr, i10, inetAddress, 9);
    }

    public void q(byte[] bArr, int i10, InetAddress inetAddress, int i11) throws IOException {
        this.f94752g.setData(bArr);
        this.f94752g.setLength(i10);
        this.f94752g.setAddress(inetAddress);
        this.f94752g.setPort(i11);
        this.f94740c.send(this.f94752g);
    }

    public void r(byte[] bArr, InetAddress inetAddress) throws IOException {
        q(bArr, bArr.length, inetAddress, 9);
    }
}
