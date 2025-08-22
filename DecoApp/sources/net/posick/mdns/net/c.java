package net.posick.mdns.net;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import net.posick.mdns.utils.a;

public class c {

    /* renamed from: f  reason: collision with root package name */
    protected static int f93190f;

    /* renamed from: a  reason: collision with root package name */
    private final InetAddress f93191a;

    /* renamed from: b  reason: collision with root package name */
    private final int f93192b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f93193c;

    /* renamed from: d  reason: collision with root package name */
    protected int f93194d;

    /* renamed from: e  reason: collision with root package name */
    protected a f93195e;

    protected c(DatagramPacket datagramPacket) {
        this(datagramPacket.getAddress(), datagramPacket.getPort(), datagramPacket.getData(), datagramPacket.getOffset(), datagramPacket.getLength());
    }

    protected c(InetAddress inetAddress, int i10, byte[] bArr, int i11, int i12) {
        this.f93195e = new a();
        int i13 = f93190f;
        f93190f = i13 + 1;
        this.f93194d = i13;
        this.f93191a = inetAddress;
        this.f93192b = i10;
        this.f93193c = bArr;
    }

    public InetAddress a() {
        return this.f93191a;
    }

    public byte[] b() {
        return this.f93193c;
    }

    public int c() {
        return this.f93192b;
    }

    public SocketAddress d() {
        return new InetSocketAddress(this.f93191a, this.f93192b);
    }
}
