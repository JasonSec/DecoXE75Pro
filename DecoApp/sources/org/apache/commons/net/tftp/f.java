package org.apache.commons.net.tftp;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.net.DatagramPacket;
import java.net.InetAddress;

public abstract class f {

    /* renamed from: d  reason: collision with root package name */
    static final int f95416d = 4;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95417e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f95418f = 2;

    /* renamed from: g  reason: collision with root package name */
    public static final int f95419g = 3;

    /* renamed from: h  reason: collision with root package name */
    public static final int f95420h = 4;

    /* renamed from: i  reason: collision with root package name */
    public static final int f95421i = 5;

    /* renamed from: j  reason: collision with root package name */
    public static final int f95422j = 512;

    /* renamed from: a  reason: collision with root package name */
    int f95423a;

    /* renamed from: b  reason: collision with root package name */
    int f95424b;

    /* renamed from: c  reason: collision with root package name */
    InetAddress f95425c;

    f(int i10, InetAddress inetAddress, int i11) {
        this.f95423a = i10;
        this.f95425c = inetAddress;
        this.f95424b = i11;
    }

    public static final f f(DatagramPacket datagramPacket) throws TFTPPacketException {
        if (datagramPacket.getLength() >= 4) {
            byte b10 = datagramPacket.getData()[1];
            if (b10 == 1) {
                return new g(datagramPacket);
            }
            if (b10 == 2) {
                return new i(datagramPacket);
            }
            if (b10 == 3) {
                return new d(datagramPacket);
            }
            if (b10 == 4) {
                return new b(datagramPacket);
            }
            if (b10 == 5) {
                return new e(datagramPacket);
            }
            throw new TFTPPacketException("Bad packet.  Invalid TFTP operator code.");
        }
        throw new TFTPPacketException("Bad packet. Datagram data length is too short.");
    }

    /* access modifiers changed from: package-private */
    public abstract DatagramPacket a(DatagramPacket datagramPacket, byte[] bArr);

    public final InetAddress b() {
        return this.f95425c;
    }

    public final int c() {
        return this.f95424b;
    }

    public final int d() {
        return this.f95423a;
    }

    public abstract DatagramPacket e();

    public final void g(InetAddress inetAddress) {
        this.f95425c = inetAddress;
    }

    public final void h(int i10) {
        this.f95424b = i10;
    }

    public String toString() {
        return this.f95425c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f95424b + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f95423a;
    }
}
