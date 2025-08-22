package xm;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import org.apache.commons.net.a;

public final class b extends a {

    /* renamed from: i  reason: collision with root package name */
    public static final int f98504i = 13;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f98505g = new byte[1];

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f98506h = new byte[256];

    public String p(InetAddress inetAddress) throws IOException {
        return q(inetAddress, 13);
    }

    public String q(InetAddress inetAddress, int i10) throws IOException {
        byte[] bArr = this.f98505g;
        DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length, inetAddress, i10);
        byte[] bArr2 = this.f98506h;
        DatagramPacket datagramPacket2 = new DatagramPacket(bArr2, bArr2.length);
        this.f94740c.send(datagramPacket);
        this.f94740c.receive(datagramPacket2);
        return new String(datagramPacket2.getData(), 0, datagramPacket2.getLength(), c());
    }
}
