package defpackage;

import java.net.InetAddress;

/* renamed from: e  reason: default package */
class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ InetAddress f21660a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ int f21661b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ g f21662c;

    e(g gVar, InetAddress inetAddress, int i10) {
        this.f21662c = gVar;
        this.f21660a = inetAddress;
        this.f21661b = i10;
    }

    public void run() {
        this.f21662c.y(this.f21660a, this.f21661b);
    }
}
