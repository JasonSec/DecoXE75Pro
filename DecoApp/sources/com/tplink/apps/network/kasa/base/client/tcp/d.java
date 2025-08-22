package com.tplink.apps.network.kasa.base.client.tcp;

import java.net.Socket;
import oa.e;

public class d implements e<Socket> {

    /* renamed from: a  reason: collision with root package name */
    protected static volatile e f44165a;

    /* renamed from: b  reason: collision with root package name */
    protected static final Object f44166b = new Object();

    protected d() {
    }

    public static e c() {
        if (f44165a == null) {
            synchronized (f44166b) {
                f44165a = new d();
            }
        }
        return f44165a;
    }

    /* renamed from: d */
    public Socket getSocket() {
        return new Socket();
    }

    /* renamed from: e */
    public Socket a(int i10) {
        return getSocket();
    }

    /* renamed from: f */
    public boolean b(Socket socket) {
        return true;
    }
}
