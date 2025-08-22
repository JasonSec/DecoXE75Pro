package com.tplink.base.util.wireless.ssdp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private MulticastSocket f45810a = new MulticastSocket(a.f45792b);

    /* renamed from: b  reason: collision with root package name */
    private InetAddress f45811b;

    public c() throws IOException {
        InetAddress byName = InetAddress.getByName(a.f45791a);
        this.f45811b = byName;
        this.f45810a.joinGroup(byName);
    }

    public void a() {
        MulticastSocket multicastSocket = this.f45810a;
        if (multicastSocket != null) {
            multicastSocket.close();
        }
    }

    public DatagramPacket b() throws IOException {
        DatagramPacket datagramPacket = new DatagramPacket(new byte[1024], 1024);
        this.f45810a.receive(datagramPacket);
        return datagramPacket;
    }

    public void c(String str) throws IOException {
        this.f45810a.send(new DatagramPacket(str.getBytes(), str.length(), this.f45811b, a.f45792b));
    }
}
