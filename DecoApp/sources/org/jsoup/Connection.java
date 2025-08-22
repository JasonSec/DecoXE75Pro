package org.jsoup;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.net.URL;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.nodes.Document;
import org.jsoup.parser.e;

public interface Connection {

    public enum Method {
        GET(false),
        POST(true),
        PUT(true),
        DELETE(false),
        PATCH(true),
        HEAD(false),
        OPTIONS(false),
        TRACE(false);
        
        private final boolean hasBody;

        private Method(boolean z10) {
            this.hasBody = z10;
        }

        public final boolean hasBody() {
            return this.hasBody;
        }
    }

    public interface a<T extends a> {
        Map<String, String> A();

        String B(String str);

        T D(String str, String str2);

        boolean E(String str);

        T F(String str);

        String G(String str);

        boolean H(String str);

        T K(String str);

        List<String> M(String str);

        Map<String, List<String>> N();

        T c(String str, String str2);

        Map<String, String> headers();

        T k(URL url);

        T l(String str, String str2);

        Method method();

        T n(Method method);

        URL v();

        boolean w(String str, String str2);
    }

    public interface b {
        InputStream V();

        String e();

        b f(String str);

        b g(String str);

        b h(String str);

        b i(InputStream inputStream);

        boolean j();

        String key();

        String value();
    }

    public interface c extends a<c> {
        boolean C();

        boolean J();

        String Q();

        int R();

        e U();

        c a(boolean z10);

        c b(String str);

        c d(int i10);

        Collection<b> f();

        void g(SSLSocketFactory sSLSocketFactory);

        c h(String str);

        c i(Proxy proxy);

        c j(e eVar);

        c o(String str, int i10);

        c p(int i10);

        c q(boolean z10);

        c r(boolean z10);

        boolean s();

        String t();

        int timeout();

        SSLSocketFactory x();

        Proxy y();

        c z(b bVar);
    }

    public interface d extends a<d> {
        String I();

        d L(String str);

        d O();

        int P();

        String S();

        byte[] T();

        String e();

        String m();

        Document parse() throws IOException;

        BufferedInputStream u();
    }

    Connection A(Map<String, String> map);

    Connection B(String str, String str2, InputStream inputStream);

    Connection C(d dVar);

    Connection D(String... strArr);

    b E(String str);

    Connection F(Map<String, String> map);

    Connection a(boolean z10);

    Connection b(String str);

    Connection c(String str, String str2);

    Connection d(int i10);

    Connection e(Collection<b> collection);

    d execute() throws IOException;

    Connection f(Map<String, String> map);

    Connection g(SSLSocketFactory sSLSocketFactory);

    Document get() throws IOException;

    Connection h(String str);

    Connection i(Proxy proxy);

    Connection j(e eVar);

    Connection k(URL url);

    Connection l(String str, String str2);

    c m();

    Connection n(Method method);

    Connection o(String str, int i10);

    Connection p(int i10);

    Connection q(boolean z10);

    Connection r(boolean z10);

    Connection s(String str, String str2, InputStream inputStream, String str3);

    Connection t(String str, String str2);

    Document u() throws IOException;

    Connection v(String str);

    Connection w(c cVar);

    Connection x(String str);

    d y();

    Connection z(String str);
}
