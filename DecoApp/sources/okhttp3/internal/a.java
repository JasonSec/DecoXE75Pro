package okhttp3.internal;

import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.f0;
import okhttp3.internal.connection.c;
import okhttp3.internal.connection.d;
import okhttp3.internal.connection.f;
import okhttp3.k;
import okhttp3.l;
import okhttp3.u;
import okhttp3.z;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f93480a;

    public static void i() {
        new z();
    }

    public abstract void a(u.a aVar, String str);

    public abstract void b(u.a aVar, String str, String str2);

    public abstract void c(l lVar, SSLSocket sSLSocket, boolean z10);

    public abstract int d(d0.a aVar);

    public abstract boolean e(k kVar, c cVar);

    public abstract Socket f(k kVar, okhttp3.a aVar, f fVar);

    public abstract boolean g(okhttp3.a aVar, okhttp3.a aVar2);

    public abstract c h(k kVar, okhttp3.a aVar, f fVar, f0 f0Var);

    public abstract boolean j(IllegalArgumentException illegalArgumentException);

    public abstract e k(z zVar, b0 b0Var);

    public abstract void l(k kVar, c cVar);

    public abstract d m(k kVar);

    public abstract void n(z.b bVar, okhttp3.internal.cache.f fVar);

    public abstract f o(e eVar);

    @Nullable
    public abstract IOException p(e eVar, @Nullable IOException iOException);
}
