package org.apache.commons.net.ntp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;

public final class a extends org.apache.commons.net.a {

    /* renamed from: h  reason: collision with root package name */
    public static final int f95154h = 123;

    /* renamed from: g  reason: collision with root package name */
    private int f95155g = 3;

    public e p(InetAddress inetAddress) throws IOException {
        return q(inetAddress, 123);
    }

    public e q(InetAddress inetAddress, int i10) throws IOException {
        if (!h()) {
            i();
        }
        c cVar = new c();
        cVar.E(3);
        cVar.setVersion(this.f95155g);
        DatagramPacket h10 = cVar.h();
        h10.setAddress(inetAddress);
        h10.setPort(i10);
        c cVar2 = new c();
        DatagramPacket h11 = cVar2.h();
        cVar.p(TimeStamp.getCurrentTime());
        this.f94740c.send(h10);
        this.f94740c.receive(h11);
        return new e((d) cVar2, System.currentTimeMillis(), false);
    }

    public int r() {
        return this.f95155g;
    }

    public void s(int i10) {
        this.f95155g = i10;
    }
}
