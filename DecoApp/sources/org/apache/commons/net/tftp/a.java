package org.apache.commons.net.tftp;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.DatagramPacket;
import java.net.SocketException;

public class a extends org.apache.commons.net.a {

    /* renamed from: k  reason: collision with root package name */
    public static final int f95383k = 0;

    /* renamed from: l  reason: collision with root package name */
    public static final int f95384l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f95385m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f95386n = 1;

    /* renamed from: o  reason: collision with root package name */
    public static final int f95387o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f95388p = 5000;

    /* renamed from: q  reason: collision with root package name */
    public static final int f95389q = 69;

    /* renamed from: r  reason: collision with root package name */
    static final int f95390r = 516;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f95391g = null;

    /* renamed from: h  reason: collision with root package name */
    private DatagramPacket f95392h = null;

    /* renamed from: i  reason: collision with root package name */
    private DatagramPacket f95393i;

    /* renamed from: j  reason: collision with root package name */
    byte[] f95394j;

    public a() {
        n(5000);
    }

    public static final String u(int i10) {
        return h.f95426m[i10];
    }

    public final void p() {
        this.f95391g = new byte[f95390r];
        byte[] bArr = this.f95391g;
        this.f95392h = new DatagramPacket(bArr, bArr.length);
        this.f95394j = new byte[f95390r];
        byte[] bArr2 = this.f95394j;
        this.f95393i = new DatagramPacket(bArr2, bArr2.length);
    }

    public final f q() throws IOException, InterruptedIOException, SocketException, TFTPPacketException {
        this.f95392h.setData(this.f95391g);
        this.f95392h.setLength(this.f95391g.length);
        this.f94740c.receive(this.f95392h);
        f f10 = f.f(this.f95392h);
        x("<", f10);
        return f10;
    }

    public final void r(f fVar) throws IOException {
        x(">", fVar);
        this.f94740c.send(fVar.a(this.f95393i, this.f95394j));
    }

    public final void s() throws IOException {
        DatagramPacket datagramPacket = new DatagramPacket(new byte[f95390r], f95390r);
        int g10 = g();
        o(1);
        while (true) {
            try {
                this.f94740c.receive(datagramPacket);
            } catch (InterruptedIOException | SocketException unused) {
                o(g10);
                return;
            }
        }
    }

    public final void t() {
        this.f95391g = null;
        this.f95392h = null;
        this.f95394j = null;
        this.f95393i = null;
    }

    public final f v() throws IOException, InterruptedIOException, SocketException, TFTPPacketException {
        DatagramPacket datagramPacket = new DatagramPacket(new byte[f95390r], f95390r);
        this.f94740c.receive(datagramPacket);
        f f10 = f.f(datagramPacket);
        x("<", f10);
        return f10;
    }

    public final void w(f fVar) throws IOException {
        x(">", fVar);
        this.f94740c.send(fVar.e());
    }

    /* access modifiers changed from: protected */
    public void x(String str, f fVar) {
    }
}
