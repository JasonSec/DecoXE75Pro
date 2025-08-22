package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    final a f93396a;

    /* renamed from: b  reason: collision with root package name */
    final Proxy f93397b;

    /* renamed from: c  reason: collision with root package name */
    final InetSocketAddress f93398c;

    public f0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f93396a = aVar;
            this.f93397b = proxy;
            this.f93398c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    public a a() {
        return this.f93396a;
    }

    public Proxy b() {
        return this.f93397b;
    }

    public boolean c() {
        return this.f93396a.f93264i != null && this.f93397b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.f93398c;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            return f0Var.f93396a.equals(this.f93396a) && f0Var.f93397b.equals(this.f93397b) && f0Var.f93398c.equals(this.f93398c);
        }
    }

    public int hashCode() {
        return ((((527 + this.f93396a.hashCode()) * 31) + this.f93397b.hashCode()) * 31) + this.f93398c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f93398c + "}";
    }
}
