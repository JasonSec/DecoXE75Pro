package pe;

import java.net.DatagramSocket;
import qe.n;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private a f67843a;

    /* renamed from: b  reason: collision with root package name */
    private n f67844b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f67845c;

    public interface a {
        void a();

        io.reactivex.a b(DatagramSocket datagramSocket);
    }

    public k(a aVar, n nVar) {
        this(aVar, nVar, false);
    }

    public k(a aVar, n nVar, boolean z10) {
        this.f67843a = aVar;
        this.f67844b = nVar;
        this.f67845c = z10;
    }

    public a a() {
        return this.f67843a;
    }

    public n b() {
        return this.f67844b;
    }

    public boolean c() {
        return this.f67845c;
    }

    public void d(a aVar) {
        this.f67843a = aVar;
    }

    public void e(boolean z10) {
        this.f67845c = z10;
    }

    public void f(n nVar) {
        this.f67844b = nVar;
    }
}
