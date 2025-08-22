package wm;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import org.apache.commons.net.a;

public final class b extends a {

    /* renamed from: j  reason: collision with root package name */
    public static final int f98459j = 11;

    /* renamed from: k  reason: collision with root package name */
    public static final int f98460k = 15;

    /* renamed from: l  reason: collision with root package name */
    public static final int f98461l = 17;

    /* renamed from: m  reason: collision with root package name */
    public static final int f98462m = 19;

    /* renamed from: n  reason: collision with root package name */
    public static final int f98463n = 19;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f98464g;

    /* renamed from: h  reason: collision with root package name */
    private final DatagramPacket f98465h;

    /* renamed from: i  reason: collision with root package name */
    private final DatagramPacket f98466i = new DatagramPacket(new byte[0], 0);

    public b() {
        byte[] bArr = new byte[512];
        this.f98464g = bArr;
        this.f98465h = new DatagramPacket(bArr, bArr.length);
    }

    public byte[] p() throws IOException {
        this.f94740c.receive(this.f98465h);
        int length = this.f98465h.getLength();
        byte[] bArr = new byte[length];
        System.arraycopy(this.f98464g, 0, bArr, 0, length);
        return bArr;
    }

    public void q(InetAddress inetAddress) throws IOException {
        r(inetAddress, 19);
    }

    public void r(InetAddress inetAddress, int i10) throws IOException {
        this.f98466i.setAddress(inetAddress);
        this.f98466i.setPort(i10);
        this.f94740c.send(this.f98466i);
    }
}
