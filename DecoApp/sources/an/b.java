package an;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.util.Date;
import org.apache.commons.net.a;

public final class b extends a {

    /* renamed from: i  reason: collision with root package name */
    public static final int f87559i = 37;

    /* renamed from: j  reason: collision with root package name */
    public static final long f87560j = 2208988800L;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f87561g = new byte[1];

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f87562h = new byte[4];

    public Date p(InetAddress inetAddress) throws IOException {
        return new Date((s(inetAddress, 37) - 2208988800L) * 1000);
    }

    public Date q(InetAddress inetAddress, int i10) throws IOException {
        return new Date((s(inetAddress, i10) - 2208988800L) * 1000);
    }

    public long r(InetAddress inetAddress) throws IOException {
        return s(inetAddress, 37);
    }

    public long s(InetAddress inetAddress, int i10) throws IOException {
        byte[] bArr = this.f87561g;
        DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length, inetAddress, i10);
        byte[] bArr2 = this.f87562h;
        DatagramPacket datagramPacket2 = new DatagramPacket(bArr2, bArr2.length);
        this.f94740c.send(datagramPacket);
        this.f94740c.receive(datagramPacket2);
        byte[] bArr3 = this.f87562h;
        return (((long) (bArr3[3] & 255)) & 4294967295L) | (((long) ((bArr3[0] & 255) << BinaryMemcacheOpcodes.FLUSHQ)) & 4294967295L) | 0 | (((long) ((bArr3[1] & 255) << 16)) & 4294967295L) | (((long) ((bArr3[2] & 255) << 8)) & 4294967295L);
    }
}
