package org.apache.commons.net;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.nio.charset.Charset;

public abstract class a {

    /* renamed from: f  reason: collision with root package name */
    private static final b f94737f = new c();

    /* renamed from: a  reason: collision with root package name */
    private Charset f94738a = Charset.defaultCharset();

    /* renamed from: b  reason: collision with root package name */
    protected int f94739b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected DatagramSocket f94740c = null;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f94741d = false;

    /* renamed from: e  reason: collision with root package name */
    protected b f94742e = f94737f;

    public void a() {
        DatagramSocket datagramSocket = this.f94740c;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
        this.f94740c = null;
        this.f94741d = false;
    }

    public Charset b() {
        return this.f94738a;
    }

    public String c() {
        return this.f94738a.name();
    }

    public int d() {
        return this.f94739b;
    }

    public InetAddress e() {
        return this.f94740c.getLocalAddress();
    }

    public int f() {
        return this.f94740c.getLocalPort();
    }

    public int g() throws SocketException {
        return this.f94740c.getSoTimeout();
    }

    public boolean h() {
        return this.f94741d;
    }

    public void i() throws SocketException {
        DatagramSocket c10 = this.f94742e.c();
        this.f94740c = c10;
        c10.setSoTimeout(this.f94739b);
        this.f94741d = true;
    }

    public void j(int i10) throws SocketException {
        DatagramSocket b10 = this.f94742e.b(i10);
        this.f94740c = b10;
        b10.setSoTimeout(this.f94739b);
        this.f94741d = true;
    }

    public void k(int i10, InetAddress inetAddress) throws SocketException {
        DatagramSocket a10 = this.f94742e.a(i10, inetAddress);
        this.f94740c = a10;
        a10.setSoTimeout(this.f94739b);
        this.f94741d = true;
    }

    public void l(Charset charset) {
        this.f94738a = charset;
    }

    public void m(b bVar) {
        if (bVar == null) {
            bVar = f94737f;
        }
        this.f94742e = bVar;
    }

    public void n(int i10) {
        this.f94739b = i10;
    }

    public void o(int i10) throws SocketException {
        this.f94740c.setSoTimeout(i10);
    }
}
