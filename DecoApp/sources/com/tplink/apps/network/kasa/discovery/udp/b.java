package com.tplink.apps.network.kasa.discovery.udp;

import java.net.DatagramSocket;
import java.net.SocketException;
import oa.e;

public class b implements e<DatagramSocket> {

    /* renamed from: a  reason: collision with root package name */
    protected static volatile e<DatagramSocket> f44246a;

    /* renamed from: b  reason: collision with root package name */
    protected static final Object f44247b = new Object();

    public static e<DatagramSocket> c() {
        if (f44246a == null) {
            synchronized (f44247b) {
                f44246a = new b();
            }
        }
        return f44246a;
    }

    /* renamed from: d */
    public DatagramSocket getSocket() {
        try {
            return new DatagramSocket();
        } catch (SocketException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* renamed from: e */
    public DatagramSocket a(int i10) {
        try {
            return new DatagramSocket(i10);
        } catch (SocketException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* renamed from: f */
    public boolean b(DatagramSocket datagramSocket) {
        return true;
    }
}
