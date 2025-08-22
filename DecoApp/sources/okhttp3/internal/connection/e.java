package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.f0;
import okhttp3.internal.c;
import okhttp3.r;
import okhttp3.v;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final okhttp3.a f93619a;

    /* renamed from: b  reason: collision with root package name */
    private final d f93620b;

    /* renamed from: c  reason: collision with root package name */
    private final okhttp3.e f93621c;

    /* renamed from: d  reason: collision with root package name */
    private final r f93622d;

    /* renamed from: e  reason: collision with root package name */
    private List<Proxy> f93623e = Collections.emptyList();

    /* renamed from: f  reason: collision with root package name */
    private int f93624f;

    /* renamed from: g  reason: collision with root package name */
    private List<InetSocketAddress> f93625g = Collections.emptyList();

    /* renamed from: h  reason: collision with root package name */
    private final List<f0> f93626h = new ArrayList();

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<f0> f93627a;

        /* renamed from: b  reason: collision with root package name */
        private int f93628b = 0;

        a(List<f0> list) {
            this.f93627a = list;
        }

        public List<f0> a() {
            return new ArrayList(this.f93627a);
        }

        public boolean b() {
            return this.f93628b < this.f93627a.size();
        }

        public f0 c() {
            if (b()) {
                List<f0> list = this.f93627a;
                int i10 = this.f93628b;
                this.f93628b = i10 + 1;
                return list.get(i10);
            }
            throw new NoSuchElementException();
        }
    }

    public e(okhttp3.a aVar, d dVar, okhttp3.e eVar, r rVar) {
        this.f93619a = aVar;
        this.f93620b = dVar;
        this.f93621c = eVar;
        this.f93622d = rVar;
        h(aVar.l(), aVar.g());
    }

    static String b(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    private boolean d() {
        return this.f93624f < this.f93623e.size();
    }

    private Proxy f() throws IOException {
        if (d()) {
            List<Proxy> list = this.f93623e;
            int i10 = this.f93624f;
            this.f93624f = i10 + 1;
            Proxy proxy = list.get(i10);
            g(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f93619a.l().p() + "; exhausted proxy configurations: " + this.f93623e);
    }

    private void g(Proxy proxy) throws IOException {
        String str;
        int i10;
        this.f93625g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.f93619a.l().p();
            i10 = this.f93619a.l().E();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = b(inetSocketAddress);
                i10 = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        if (i10 < 1 || i10 > 65535) {
            throw new SocketException("No route to " + str + ":" + i10 + "; port is out of range");
        } else if (proxy.type() == Proxy.Type.SOCKS) {
            this.f93625g.add(InetSocketAddress.createUnresolved(str, i10));
        } else {
            this.f93622d.j(this.f93621c, str);
            List<InetAddress> a10 = this.f93619a.c().a(str);
            if (!a10.isEmpty()) {
                this.f93622d.i(this.f93621c, str, a10);
                int size = a10.size();
                for (int i11 = 0; i11 < size; i11++) {
                    this.f93625g.add(new InetSocketAddress(a10.get(i11), i10));
                }
                return;
            }
            throw new UnknownHostException(this.f93619a.c() + " returned no addresses for " + str);
        }
    }

    private void h(v vVar, Proxy proxy) {
        List<Proxy> v10;
        if (proxy != null) {
            v10 = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.f93619a.i().select(vVar.R());
            if (select == null || select.isEmpty()) {
                v10 = c.v(Proxy.NO_PROXY);
            } else {
                v10 = c.u(select);
            }
        }
        this.f93623e = v10;
        this.f93624f = 0;
    }

    public void a(f0 f0Var, IOException iOException) {
        if (!(f0Var.b().type() == Proxy.Type.DIRECT || this.f93619a.i() == null)) {
            this.f93619a.i().connectFailed(this.f93619a.l().R(), f0Var.b().address(), iOException);
        }
        this.f93620b.b(f0Var);
    }

    public boolean c() {
        return d() || !this.f93626h.isEmpty();
    }

    public a e() throws IOException {
        if (c()) {
            ArrayList arrayList = new ArrayList();
            while (d()) {
                Proxy f10 = f();
                int size = this.f93625g.size();
                for (int i10 = 0; i10 < size; i10++) {
                    f0 f0Var = new f0(this.f93619a, f10, this.f93625g.get(i10));
                    if (this.f93620b.c(f0Var)) {
                        this.f93626h.add(f0Var);
                    } else {
                        arrayList.add(f0Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.f93626h);
                this.f93626h.clear();
            }
            return new a(arrayList);
        }
        throw new NoSuchElementException();
    }
}
