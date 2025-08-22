package defpackage;

import java.net.Socket;

/* renamed from: d  reason: default package */
class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Socket f21658a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ g f21659b;

    d(g gVar, Socket socket) {
        this.f21659b = gVar;
        this.f21658a = socket;
    }

    public void run() {
        this.f21659b.a(this.f21658a);
    }
}
