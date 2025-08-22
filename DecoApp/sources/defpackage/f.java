package defpackage;

import java.net.InetAddress;

/* renamed from: f  reason: default package */
class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ InetAddress f21669a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ int f21670b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ g f21671c;

    f(g gVar, InetAddress inetAddress, int i10) {
        this.f21671c = gVar;
        this.f21669a = inetAddress;
        this.f21670b = i10;
    }

    public void run() {
        this.f21671c.z(this.f21669a, this.f21670b);
    }
}
