package org.jsoup.helper;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.text.y;
import org.jsoup.Connection;
import org.jsoup.UncheckedIOException;
import org.jsoup.nodes.Document;
import org.jsoup.parser.g;

public class b implements Connection {

    /* renamed from: c  reason: collision with root package name */
    public static final String f102910c = "Content-Encoding";

    /* renamed from: d  reason: collision with root package name */
    public static final String f102911d = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_6) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/53.0.2785.143 Safari/537.36";

    /* renamed from: e  reason: collision with root package name */
    private static final String f102912e = "User-Agent";

    /* renamed from: f  reason: collision with root package name */
    public static final String f102913f = "Content-Type";

    /* renamed from: g  reason: collision with root package name */
    public static final String f102914g = "multipart/form-data";

    /* renamed from: h  reason: collision with root package name */
    public static final String f102915h = "application/x-www-form-urlencoded";

    /* renamed from: i  reason: collision with root package name */
    private static final int f102916i = 307;

    /* renamed from: j  reason: collision with root package name */
    private static final String f102917j = "application/octet-stream";

    /* renamed from: a  reason: collision with root package name */
    private Connection.c f102918a = new d();

    /* renamed from: b  reason: collision with root package name */
    private Connection.d f102919b = new e();

    /* renamed from: org.jsoup.helper.b$b  reason: collision with other inner class name */
    private static abstract class C0703b<T extends Connection.a> implements Connection.a<T> {

        /* renamed from: a  reason: collision with root package name */
        URL f102920a;

        /* renamed from: b  reason: collision with root package name */
        Connection.Method f102921b;

        /* renamed from: c  reason: collision with root package name */
        Map<String, List<String>> f102922c;

        /* renamed from: d  reason: collision with root package name */
        Map<String, String> f102923d;

        private C0703b() {
            this.f102922c = new LinkedHashMap();
            this.f102923d = new LinkedHashMap();
        }

        private static String V(String str) {
            try {
                byte[] bytes = str.getBytes("ISO-8859-1");
                return !X(bytes) ? str : new String(bytes, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return str;
            }
        }

        private List<String> W(String str) {
            c.j(str);
            for (Map.Entry next : this.f102922c.entrySet()) {
                if (str.equalsIgnoreCase((String) next.getKey())) {
                    return (List) next.getValue();
                }
            }
            return Collections.emptyList();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0026, code lost:
            if ((((r8[1] & 255) == 187) & ((r8[2] & 255) == 191)) != false) goto L_0x002a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static boolean X(byte[] r8) {
            /*
                int r0 = r8.length
                r1 = 1
                r2 = 0
                r3 = 3
                if (r0 < r3) goto L_0x0029
                byte r0 = r8[r2]
                r0 = r0 & 255(0xff, float:3.57E-43)
                r4 = 239(0xef, float:3.35E-43)
                if (r0 != r4) goto L_0x0029
                byte r0 = r8[r1]
                r0 = r0 & 255(0xff, float:3.57E-43)
                r4 = 187(0xbb, float:2.62E-43)
                if (r0 != r4) goto L_0x0018
                r0 = r1
                goto L_0x0019
            L_0x0018:
                r0 = r2
            L_0x0019:
                r4 = 2
                byte r4 = r8[r4]
                r4 = r4 & 255(0xff, float:3.57E-43)
                r5 = 191(0xbf, float:2.68E-43)
                if (r4 != r5) goto L_0x0024
                r4 = r1
                goto L_0x0025
            L_0x0024:
                r4 = r2
            L_0x0025:
                r0 = r0 & r4
                if (r0 == 0) goto L_0x0029
                goto L_0x002a
            L_0x0029:
                r3 = r2
            L_0x002a:
                int r0 = r8.length
            L_0x002b:
                if (r3 >= r0) goto L_0x0061
                byte r4 = r8[r3]
                r5 = r4 & 128(0x80, float:1.794E-43)
                if (r5 != 0) goto L_0x0034
                goto L_0x005e
            L_0x0034:
                r5 = r4 & 224(0xe0, float:3.14E-43)
                r6 = 192(0xc0, float:2.69E-43)
                if (r5 != r6) goto L_0x003d
                int r4 = r3 + 1
                goto L_0x004e
            L_0x003d:
                r5 = r4 & 240(0xf0, float:3.36E-43)
                r7 = 224(0xe0, float:3.14E-43)
                if (r5 != r7) goto L_0x0046
                int r4 = r3 + 2
                goto L_0x004e
            L_0x0046:
                r4 = r4 & 248(0xf8, float:3.48E-43)
                r5 = 240(0xf0, float:3.36E-43)
                if (r4 != r5) goto L_0x0060
                int r4 = r3 + 3
            L_0x004e:
                int r5 = r8.length
                if (r4 < r5) goto L_0x0052
                return r2
            L_0x0052:
                if (r3 >= r4) goto L_0x005e
                int r3 = r3 + 1
                byte r5 = r8[r3]
                r5 = r5 & r6
                r7 = 128(0x80, float:1.794E-43)
                if (r5 == r7) goto L_0x0052
                return r2
            L_0x005e:
                int r3 = r3 + r1
                goto L_0x002b
            L_0x0060:
                return r2
            L_0x0061:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.helper.b.C0703b.X(byte[]):boolean");
        }

        private Map.Entry<String, List<String>> Y(String str) {
            String a10 = org.jsoup.internal.b.a(str);
            for (Map.Entry<String, List<String>> next : this.f102922c.entrySet()) {
                if (org.jsoup.internal.b.a(next.getKey()).equals(a10)) {
                    return next;
                }
            }
            return null;
        }

        public Map<String, String> A() {
            return this.f102923d;
        }

        public String B(String str) {
            c.i(str, "Cookie name must not be empty");
            return this.f102923d.get(str);
        }

        public T D(String str, String str2) {
            c.h(str);
            if (str2 == null) {
                str2 = "";
            }
            List M = M(str);
            if (M.isEmpty()) {
                M = new ArrayList();
                this.f102922c.put(str, M);
            }
            M.add(V(str2));
            return this;
        }

        public boolean E(String str) {
            c.i(str, "Cookie name must not be empty");
            return this.f102923d.containsKey(str);
        }

        public T F(String str) {
            c.i(str, "Header name must not be empty");
            Map.Entry<String, List<String>> Y = Y(str);
            if (Y != null) {
                this.f102922c.remove(Y.getKey());
            }
            return this;
        }

        public String G(String str) {
            c.k(str, "Header name must not be null");
            List<String> W = W(str);
            if (W.size() > 0) {
                return org.jsoup.internal.c.j(W, ", ");
            }
            return null;
        }

        public boolean H(String str) {
            c.i(str, "Header name must not be empty");
            return W(str).size() != 0;
        }

        public T K(String str) {
            c.i(str, "Cookie name must not be empty");
            this.f102923d.remove(str);
            return this;
        }

        public List<String> M(String str) {
            c.h(str);
            return W(str);
        }

        public Map<String, List<String>> N() {
            return this.f102922c;
        }

        public T c(String str, String str2) {
            c.i(str, "Cookie name must not be empty");
            c.k(str2, "Cookie value must not be null");
            this.f102923d.put(str, str2);
            return this;
        }

        public Map<String, String> headers() {
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.f102922c.size());
            for (Map.Entry next : this.f102922c.entrySet()) {
                String str = (String) next.getKey();
                List list = (List) next.getValue();
                if (list.size() > 0) {
                    linkedHashMap.put(str, list.get(0));
                }
            }
            return linkedHashMap;
        }

        public T k(URL url) {
            c.k(url, "URL must not be null");
            this.f102920a = url;
            return this;
        }

        public T l(String str, String str2) {
            c.i(str, "Header name must not be empty");
            F(str);
            D(str, str2);
            return this;
        }

        public Connection.Method method() {
            return this.f102921b;
        }

        public T n(Connection.Method method) {
            c.k(method, "Method must not be null");
            this.f102921b = method;
            return this;
        }

        public URL v() {
            return this.f102920a;
        }

        public boolean w(String str, String str2) {
            c.h(str);
            c.h(str2);
            for (String equalsIgnoreCase : M(str)) {
                if (str2.equalsIgnoreCase(equalsIgnoreCase)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class c implements Connection.b {

        /* renamed from: a  reason: collision with root package name */
        private String f102924a;

        /* renamed from: b  reason: collision with root package name */
        private String f102925b;

        /* renamed from: c  reason: collision with root package name */
        private InputStream f102926c;

        /* renamed from: d  reason: collision with root package name */
        private String f102927d;

        private c() {
        }

        public static c a(String str, String str2) {
            return new c().g(str).h(str2);
        }

        public static c b(String str, String str2, InputStream inputStream) {
            return new c().g(str).h(str2).i(inputStream);
        }

        public InputStream V() {
            return this.f102926c;
        }

        /* renamed from: c */
        public c i(InputStream inputStream) {
            c.k(this.f102925b, "Data input stream must not be null");
            this.f102926c = inputStream;
            return this;
        }

        /* renamed from: d */
        public c g(String str) {
            c.i(str, "Data key must not be empty");
            this.f102924a = str;
            return this;
        }

        public String e() {
            return this.f102927d;
        }

        public Connection.b f(String str) {
            c.h(str);
            this.f102927d = str;
            return this;
        }

        public boolean j() {
            return this.f102926c != null;
        }

        /* renamed from: k */
        public c h(String str) {
            c.k(str, "Data value must not be null");
            this.f102925b = str;
            return this;
        }

        public String key() {
            return this.f102924a;
        }

        public String toString() {
            return this.f102924a + "=" + this.f102925b;
        }

        public String value() {
            return this.f102925b;
        }
    }

    public static class d extends C0703b<Connection.c> implements Connection.c {

        /* renamed from: e  reason: collision with root package name */
        private Proxy f102928e;

        /* renamed from: f  reason: collision with root package name */
        private int f102929f = 30000;

        /* renamed from: g  reason: collision with root package name */
        private int f102930g = 1048576;

        /* renamed from: h  reason: collision with root package name */
        private boolean f102931h = true;

        /* renamed from: i  reason: collision with root package name */
        private Collection<Connection.b> f102932i = new ArrayList();

        /* renamed from: j  reason: collision with root package name */
        private String f102933j = null;

        /* renamed from: k  reason: collision with root package name */
        private boolean f102934k = false;

        /* renamed from: l  reason: collision with root package name */
        private boolean f102935l = false;

        /* renamed from: m  reason: collision with root package name */
        private org.jsoup.parser.e f102936m;
        /* access modifiers changed from: private */

        /* renamed from: n  reason: collision with root package name */
        public boolean f102937n = false;

        /* renamed from: o  reason: collision with root package name */
        private String f102938o = "UTF-8";

        /* renamed from: p  reason: collision with root package name */
        private SSLSocketFactory f102939p;

        d() {
            super();
            this.f102921b = Connection.Method.GET;
            D("Accept-Encoding", "gzip");
            D("User-Agent", b.f102911d);
            this.f102936m = org.jsoup.parser.e.c();
        }

        public /* bridge */ /* synthetic */ Map A() {
            return super.A();
        }

        public /* bridge */ /* synthetic */ String B(String str) {
            return super.B(str);
        }

        public boolean C() {
            return this.f102931h;
        }

        public /* bridge */ /* synthetic */ boolean E(String str) {
            return super.E(str);
        }

        public /* bridge */ /* synthetic */ String G(String str) {
            return super.G(str);
        }

        public /* bridge */ /* synthetic */ boolean H(String str) {
            return super.H(str);
        }

        public boolean J() {
            return this.f102935l;
        }

        public /* bridge */ /* synthetic */ List M(String str) {
            return super.M(str);
        }

        public /* bridge */ /* synthetic */ Map N() {
            return super.N();
        }

        public String Q() {
            return this.f102933j;
        }

        public int R() {
            return this.f102930g;
        }

        public org.jsoup.parser.e U() {
            return this.f102936m;
        }

        public Connection.c a(boolean z10) {
            this.f102931h = z10;
            return this;
        }

        /* renamed from: a0 */
        public d z(Connection.b bVar) {
            c.k(bVar, "Key val must not be null");
            this.f102932i.add(bVar);
            return this;
        }

        public Connection.c b(String str) {
            this.f102933j = str;
            return this;
        }

        /* renamed from: b0 */
        public d j(org.jsoup.parser.e eVar) {
            this.f102936m = eVar;
            this.f102937n = true;
            return this;
        }

        /* renamed from: c0 */
        public d o(String str, int i10) {
            this.f102928e = new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(str, i10));
            return this;
        }

        /* renamed from: d0 */
        public d i(Proxy proxy) {
            this.f102928e = proxy;
            return this;
        }

        /* renamed from: e0 */
        public d d(int i10) {
            c.e(i10 >= 0, "Timeout milliseconds must be 0 (infinite) or greater");
            this.f102929f = i10;
            return this;
        }

        public Collection<Connection.b> f() {
            return this.f102932i;
        }

        public void g(SSLSocketFactory sSLSocketFactory) {
            this.f102939p = sSLSocketFactory;
        }

        public Connection.c h(String str) {
            c.k(str, "Charset must not be null");
            if (Charset.isSupported(str)) {
                this.f102938o = str;
                return this;
            }
            throw new IllegalCharsetNameException(str);
        }

        public /* bridge */ /* synthetic */ Map headers() {
            return super.headers();
        }

        public /* bridge */ /* synthetic */ Connection.Method method() {
            return super.method();
        }

        public Connection.c p(int i10) {
            c.e(i10 >= 0, "maxSize must be 0 (unlimited) or larger");
            this.f102930g = i10;
            return this;
        }

        public Connection.c q(boolean z10) {
            this.f102934k = z10;
            return this;
        }

        public Connection.c r(boolean z10) {
            this.f102935l = z10;
            return this;
        }

        public boolean s() {
            return this.f102934k;
        }

        public String t() {
            return this.f102938o;
        }

        public int timeout() {
            return this.f102929f;
        }

        public /* bridge */ /* synthetic */ URL v() {
            return super.v();
        }

        public /* bridge */ /* synthetic */ boolean w(String str, String str2) {
            return super.w(str, str2);
        }

        public SSLSocketFactory x() {
            return this.f102939p;
        }

        public Proxy y() {
            return this.f102928e;
        }
    }

    public static class e extends C0703b<Connection.d> implements Connection.d {

        /* renamed from: p  reason: collision with root package name */
        private static final int f102940p = 20;

        /* renamed from: q  reason: collision with root package name */
        private static final String f102941q = "Location";

        /* renamed from: r  reason: collision with root package name */
        private static final Pattern f102942r = Pattern.compile("(application|text)/\\w*\\+?xml.*");

        /* renamed from: e  reason: collision with root package name */
        private int f102943e;

        /* renamed from: f  reason: collision with root package name */
        private String f102944f;

        /* renamed from: g  reason: collision with root package name */
        private ByteBuffer f102945g;

        /* renamed from: h  reason: collision with root package name */
        private InputStream f102946h;

        /* renamed from: i  reason: collision with root package name */
        private HttpURLConnection f102947i;

        /* renamed from: j  reason: collision with root package name */
        private String f102948j;

        /* renamed from: k  reason: collision with root package name */
        private String f102949k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f102950l = false;

        /* renamed from: m  reason: collision with root package name */
        private boolean f102951m = false;

        /* renamed from: n  reason: collision with root package name */
        private int f102952n = 0;

        /* renamed from: o  reason: collision with root package name */
        private Connection.c f102953o;

        e() {
            super();
        }

        private e(e eVar) throws IOException {
            super();
            if (eVar != null) {
                int i10 = eVar.f102952n + 1;
                this.f102952n = i10;
                if (i10 >= 20) {
                    throw new IOException(String.format("Too many redirects occurred trying to load URL %s", new Object[]{eVar.v()}));
                }
            }
        }

        private static HttpURLConnection a0(Connection.c cVar) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) (cVar.y() == null ? cVar.v().openConnection() : cVar.v().openConnection(cVar.y()));
            httpURLConnection.setRequestMethod(cVar.method().name());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(cVar.timeout());
            httpURLConnection.setReadTimeout(cVar.timeout() / 2);
            if (cVar.x() != null && (httpURLConnection instanceof HttpsURLConnection)) {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(cVar.x());
            }
            if (cVar.method().hasBody()) {
                httpURLConnection.setDoOutput(true);
            }
            if (cVar.A().size() > 0) {
                httpURLConnection.addRequestProperty(HttpHeaders.Names.COOKIE, e0(cVar));
            }
            for (Map.Entry next : cVar.N().entrySet()) {
                for (String addRequestProperty : (List) next.getValue()) {
                    httpURLConnection.addRequestProperty((String) next.getKey(), addRequestProperty);
                }
            }
            return httpURLConnection;
        }

        private static LinkedHashMap<String, List<String>> b0(HttpURLConnection httpURLConnection) {
            LinkedHashMap<String, List<String>> linkedHashMap = new LinkedHashMap<>();
            int i10 = 0;
            while (true) {
                String headerFieldKey = httpURLConnection.getHeaderFieldKey(i10);
                String headerField = httpURLConnection.getHeaderField(i10);
                if (headerFieldKey == null && headerField == null) {
                    return linkedHashMap;
                }
                i10++;
                if (!(headerFieldKey == null || headerField == null)) {
                    if (linkedHashMap.containsKey(headerFieldKey)) {
                        linkedHashMap.get(headerFieldKey).add(headerField);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(headerField);
                        linkedHashMap.put(headerFieldKey, arrayList);
                    }
                }
            }
        }

        static e c0(Connection.c cVar) throws IOException {
            return d0(cVar, (e) null);
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x008b A[Catch:{ IOException -> 0x01fa }] */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00ac A[Catch:{ IOException -> 0x01fa }] */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x0117 A[Catch:{ IOException -> 0x01fa }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static org.jsoup.helper.b.e d0(org.jsoup.Connection.c r9, org.jsoup.helper.b.e r10) throws java.io.IOException {
            /*
                java.lang.String r0 = "Content-Encoding"
                java.lang.String r1 = "Location"
                java.lang.String r2 = "Request must not be null"
                org.jsoup.helper.c.k(r9, r2)
                java.net.URL r2 = r9.v()
                java.lang.String r3 = "URL must be specified to connect"
                org.jsoup.helper.c.k(r2, r3)
                java.net.URL r2 = r9.v()
                java.lang.String r2 = r2.getProtocol()
                java.lang.String r3 = "http"
                boolean r3 = r2.equals(r3)
                if (r3 != 0) goto L_0x0033
                java.lang.String r3 = "https"
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L_0x002b
                goto L_0x0033
            L_0x002b:
                java.net.MalformedURLException r9 = new java.net.MalformedURLException
                java.lang.String r10 = "Only http & https protocols supported"
                r9.<init>(r10)
                throw r9
            L_0x0033:
                org.jsoup.Connection$Method r2 = r9.method()
                boolean r2 = r2.hasBody()
                java.lang.String r3 = r9.Q()
                r4 = 1
                if (r3 == 0) goto L_0x0044
                r3 = r4
                goto L_0x0045
            L_0x0044:
                r3 = 0
            L_0x0045:
                if (r2 != 0) goto L_0x005f
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "Cannot set a request body for HTTP method "
                r5.append(r6)
                org.jsoup.Connection$Method r6 = r9.method()
                r5.append(r6)
                java.lang.String r5 = r5.toString()
                org.jsoup.helper.c.c(r3, r5)
            L_0x005f:
                java.util.Collection r5 = r9.f()
                int r5 = r5.size()
                r6 = 0
                if (r5 <= 0) goto L_0x0072
                if (r2 == 0) goto L_0x006e
                if (r3 == 0) goto L_0x0072
            L_0x006e:
                i0(r9)
                goto L_0x0079
            L_0x0072:
                if (r2 == 0) goto L_0x0079
                java.lang.String r2 = j0(r9)
                goto L_0x007a
            L_0x0079:
                r2 = r6
            L_0x007a:
                long r7 = java.lang.System.nanoTime()
                java.net.HttpURLConnection r3 = a0(r9)
                r3.connect()     // Catch:{ IOException -> 0x01fa }
                boolean r5 = r3.getDoOutput()     // Catch:{ IOException -> 0x01fa }
                if (r5 == 0) goto L_0x0092
                java.io.OutputStream r5 = r3.getOutputStream()     // Catch:{ IOException -> 0x01fa }
                l0(r9, r5, r2)     // Catch:{ IOException -> 0x01fa }
            L_0x0092:
                int r2 = r3.getResponseCode()     // Catch:{ IOException -> 0x01fa }
                org.jsoup.helper.b$e r5 = new org.jsoup.helper.b$e     // Catch:{ IOException -> 0x01fa }
                r5.<init>(r10)     // Catch:{ IOException -> 0x01fa }
                r5.k0(r3, r10)     // Catch:{ IOException -> 0x01fa }
                r5.f102953o = r9     // Catch:{ IOException -> 0x01fa }
                boolean r10 = r5.H(r1)     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x0117
                boolean r10 = r9.C()     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x0117
                r10 = 307(0x133, float:4.3E-43)
                if (r2 == r10) goto L_0x00c4
                org.jsoup.Connection$Method r10 = org.jsoup.Connection.Method.GET     // Catch:{ IOException -> 0x01fa }
                r9.n(r10)     // Catch:{ IOException -> 0x01fa }
                java.util.Collection r10 = r9.f()     // Catch:{ IOException -> 0x01fa }
                r10.clear()     // Catch:{ IOException -> 0x01fa }
                r9.b(r6)     // Catch:{ IOException -> 0x01fa }
                java.lang.String r10 = "Content-Type"
                r9.F(r10)     // Catch:{ IOException -> 0x01fa }
            L_0x00c4:
                java.lang.String r10 = r5.G(r1)     // Catch:{ IOException -> 0x01fa }
                java.lang.String r0 = "http:/"
                boolean r0 = r10.startsWith(r0)     // Catch:{ IOException -> 0x01fa }
                if (r0 == 0) goto L_0x00dd
                r0 = 6
                char r1 = r10.charAt(r0)     // Catch:{ IOException -> 0x01fa }
                r2 = 47
                if (r1 == r2) goto L_0x00dd
                java.lang.String r10 = r10.substring(r0)     // Catch:{ IOException -> 0x01fa }
            L_0x00dd:
                java.net.URL r0 = r9.v()     // Catch:{ IOException -> 0x01fa }
                java.net.URL r10 = org.jsoup.internal.c.q(r0, r10)     // Catch:{ IOException -> 0x01fa }
                java.net.URL r10 = org.jsoup.helper.b.M(r10)     // Catch:{ IOException -> 0x01fa }
                r9.k(r10)     // Catch:{ IOException -> 0x01fa }
                java.util.Map<java.lang.String, java.lang.String> r10 = r5.f102923d     // Catch:{ IOException -> 0x01fa }
                java.util.Set r10 = r10.entrySet()     // Catch:{ IOException -> 0x01fa }
                java.util.Iterator r10 = r10.iterator()     // Catch:{ IOException -> 0x01fa }
            L_0x00f6:
                boolean r0 = r10.hasNext()     // Catch:{ IOException -> 0x01fa }
                if (r0 == 0) goto L_0x0112
                java.lang.Object r0 = r10.next()     // Catch:{ IOException -> 0x01fa }
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ IOException -> 0x01fa }
                java.lang.Object r1 = r0.getKey()     // Catch:{ IOException -> 0x01fa }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ IOException -> 0x01fa }
                java.lang.Object r0 = r0.getValue()     // Catch:{ IOException -> 0x01fa }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ IOException -> 0x01fa }
                r9.c(r1, r0)     // Catch:{ IOException -> 0x01fa }
                goto L_0x00f6
            L_0x0112:
                org.jsoup.helper.b$e r9 = d0(r9, r5)     // Catch:{ IOException -> 0x01fa }
                return r9
            L_0x0117:
                r10 = 200(0xc8, float:2.8E-43)
                if (r2 < r10) goto L_0x011f
                r10 = 400(0x190, float:5.6E-43)
                if (r2 < r10) goto L_0x0125
            L_0x011f:
                boolean r10 = r9.s()     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x01ea
            L_0x0125:
                java.lang.String r10 = r5.e()     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x0156
                boolean r1 = r9.J()     // Catch:{ IOException -> 0x01fa }
                if (r1 != 0) goto L_0x0156
                java.lang.String r1 = "text/"
                boolean r1 = r10.startsWith(r1)     // Catch:{ IOException -> 0x01fa }
                if (r1 != 0) goto L_0x0156
                java.util.regex.Pattern r1 = f102942r     // Catch:{ IOException -> 0x01fa }
                java.util.regex.Matcher r1 = r1.matcher(r10)     // Catch:{ IOException -> 0x01fa }
                boolean r1 = r1.matches()     // Catch:{ IOException -> 0x01fa }
                if (r1 == 0) goto L_0x0146
                goto L_0x0156
            L_0x0146:
                org.jsoup.UnsupportedMimeTypeException r0 = new org.jsoup.UnsupportedMimeTypeException     // Catch:{ IOException -> 0x01fa }
                java.lang.String r1 = "Unhandled content type. Must be text/*, application/xml, or application/xhtml+xml"
                java.net.URL r9 = r9.v()     // Catch:{ IOException -> 0x01fa }
                java.lang.String r9 = r9.toString()     // Catch:{ IOException -> 0x01fa }
                r0.<init>(r1, r10, r9)     // Catch:{ IOException -> 0x01fa }
                throw r0     // Catch:{ IOException -> 0x01fa }
            L_0x0156:
                if (r10 == 0) goto L_0x0178
                java.util.regex.Pattern r1 = f102942r     // Catch:{ IOException -> 0x01fa }
                java.util.regex.Matcher r10 = r1.matcher(r10)     // Catch:{ IOException -> 0x01fa }
                boolean r10 = r10.matches()     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x0178
                boolean r10 = r9 instanceof org.jsoup.helper.b.d     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x0178
                r10 = r9
                org.jsoup.helper.b$d r10 = (org.jsoup.helper.b.d) r10     // Catch:{ IOException -> 0x01fa }
                boolean r10 = r10.f102937n     // Catch:{ IOException -> 0x01fa }
                if (r10 != 0) goto L_0x0178
                org.jsoup.parser.e r10 = org.jsoup.parser.e.s()     // Catch:{ IOException -> 0x01fa }
                r9.j(r10)     // Catch:{ IOException -> 0x01fa }
            L_0x0178:
                java.lang.String r10 = r5.f102949k     // Catch:{ IOException -> 0x01fa }
                java.lang.String r10 = org.jsoup.helper.a.d(r10)     // Catch:{ IOException -> 0x01fa }
                r5.f102948j = r10     // Catch:{ IOException -> 0x01fa }
                int r10 = r3.getContentLength()     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x01e1
                org.jsoup.Connection$Method r10 = r9.method()     // Catch:{ IOException -> 0x01fa }
                org.jsoup.Connection$Method r1 = org.jsoup.Connection.Method.HEAD     // Catch:{ IOException -> 0x01fa }
                if (r10 == r1) goto L_0x01e1
                r5.f102946h = r6     // Catch:{ IOException -> 0x01fa }
                java.io.InputStream r10 = r3.getErrorStream()     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x019b
                java.io.InputStream r10 = r3.getErrorStream()     // Catch:{ IOException -> 0x01fa }
                goto L_0x019f
            L_0x019b:
                java.io.InputStream r10 = r3.getInputStream()     // Catch:{ IOException -> 0x01fa }
            L_0x019f:
                r5.f102946h = r10     // Catch:{ IOException -> 0x01fa }
                java.lang.String r10 = "gzip"
                boolean r10 = r5.w(r0, r10)     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x01b3
                java.util.zip.GZIPInputStream r10 = new java.util.zip.GZIPInputStream     // Catch:{ IOException -> 0x01fa }
                java.io.InputStream r0 = r5.f102946h     // Catch:{ IOException -> 0x01fa }
                r10.<init>(r0)     // Catch:{ IOException -> 0x01fa }
            L_0x01b0:
                r5.f102946h = r10     // Catch:{ IOException -> 0x01fa }
                goto L_0x01c8
            L_0x01b3:
                java.lang.String r10 = "deflate"
                boolean r10 = r5.w(r0, r10)     // Catch:{ IOException -> 0x01fa }
                if (r10 == 0) goto L_0x01c8
                java.util.zip.InflaterInputStream r10 = new java.util.zip.InflaterInputStream     // Catch:{ IOException -> 0x01fa }
                java.io.InputStream r0 = r5.f102946h     // Catch:{ IOException -> 0x01fa }
                java.util.zip.Inflater r1 = new java.util.zip.Inflater     // Catch:{ IOException -> 0x01fa }
                r1.<init>(r4)     // Catch:{ IOException -> 0x01fa }
                r10.<init>(r0, r1)     // Catch:{ IOException -> 0x01fa }
                goto L_0x01b0
            L_0x01c8:
                java.io.InputStream r10 = r5.f102946h     // Catch:{ IOException -> 0x01fa }
                int r0 = r9.R()     // Catch:{ IOException -> 0x01fa }
                r1 = 32768(0x8000, float:4.5918E-41)
                org.jsoup.internal.a r10 = org.jsoup.internal.a.g(r10, r1, r0)     // Catch:{ IOException -> 0x01fa }
                int r9 = r9.timeout()     // Catch:{ IOException -> 0x01fa }
                long r0 = (long) r9     // Catch:{ IOException -> 0x01fa }
                org.jsoup.internal.a r9 = r10.e(r7, r0)     // Catch:{ IOException -> 0x01fa }
                r5.f102946h = r9     // Catch:{ IOException -> 0x01fa }
                goto L_0x01e7
            L_0x01e1:
                java.nio.ByteBuffer r9 = org.jsoup.helper.a.c()     // Catch:{ IOException -> 0x01fa }
                r5.f102945g = r9     // Catch:{ IOException -> 0x01fa }
            L_0x01e7:
                r5.f102950l = r4
                return r5
            L_0x01ea:
                org.jsoup.HttpStatusException r10 = new org.jsoup.HttpStatusException     // Catch:{ IOException -> 0x01fa }
                java.lang.String r0 = "HTTP error fetching URL"
                java.net.URL r9 = r9.v()     // Catch:{ IOException -> 0x01fa }
                java.lang.String r9 = r9.toString()     // Catch:{ IOException -> 0x01fa }
                r10.<init>(r0, r2, r9)     // Catch:{ IOException -> 0x01fa }
                throw r10     // Catch:{ IOException -> 0x01fa }
            L_0x01fa:
                r9 = move-exception
                r3.disconnect()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.helper.b.e.d0(org.jsoup.Connection$c, org.jsoup.helper.b$e):org.jsoup.helper.b$e");
        }

        private static String e0(Connection.c cVar) {
            StringBuilder b10 = org.jsoup.internal.c.b();
            boolean z10 = true;
            for (Map.Entry next : cVar.A().entrySet()) {
                if (!z10) {
                    b10.append("; ");
                } else {
                    z10 = false;
                }
                b10.append((String) next.getKey());
                b10.append('=');
                b10.append((String) next.getValue());
            }
            return org.jsoup.internal.c.o(b10);
        }

        private void f0() {
            c.e(this.f102950l, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            if (this.f102945g == null) {
                c.c(this.f102951m, "Request has already been read (with .parse())");
                try {
                    this.f102945g = a.j(this.f102946h, this.f102953o.R());
                    this.f102951m = true;
                    h0();
                } catch (IOException e10) {
                    throw new UncheckedIOException(e10);
                } catch (Throwable th2) {
                    this.f102951m = true;
                    h0();
                    throw th2;
                }
            }
        }

        private void h0() {
            HttpURLConnection httpURLConnection = this.f102947i;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                this.f102947i = null;
            }
            InputStream inputStream = this.f102946h;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f102946h = null;
                    throw th2;
                }
                this.f102946h = null;
            }
        }

        private static void i0(Connection.c cVar) throws IOException {
            boolean z10;
            URL v10 = cVar.v();
            StringBuilder b10 = org.jsoup.internal.c.b();
            b10.append(v10.getProtocol());
            b10.append("://");
            b10.append(v10.getAuthority());
            b10.append(v10.getPath());
            b10.append("?");
            if (v10.getQuery() != null) {
                b10.append(v10.getQuery());
                z10 = false;
            } else {
                z10 = true;
            }
            for (Connection.b next : cVar.f()) {
                c.c(next.j(), "InputStream data not supported in URL query string.");
                if (!z10) {
                    b10.append(y.f92897d);
                } else {
                    z10 = false;
                }
                b10.append(URLEncoder.encode(next.key(), "UTF-8"));
                b10.append('=');
                b10.append(URLEncoder.encode(next.value(), "UTF-8"));
            }
            cVar.k(new URL(org.jsoup.internal.c.o(b10)));
            cVar.f().clear();
        }

        private static String j0(Connection.c cVar) {
            StringBuilder sb2;
            String str;
            if (cVar.H("Content-Type")) {
                if (cVar.G("Content-Type").contains("multipart/form-data") && !cVar.G("Content-Type").contains(HttpHeaders.Values.BOUNDARY)) {
                    str = a.h();
                    sb2 = new StringBuilder();
                }
                return null;
            } else if (b.N(cVar)) {
                str = a.h();
                sb2 = new StringBuilder();
            } else {
                cVar.l("Content-Type", "application/x-www-form-urlencoded; charset=" + cVar.t());
                return null;
            }
            sb2.append("multipart/form-data; boundary=");
            sb2.append(str);
            cVar.l("Content-Type", sb2.toString());
            return str;
        }

        private void k0(HttpURLConnection httpURLConnection, e eVar) throws IOException {
            this.f102947i = httpURLConnection;
            this.f102921b = Connection.Method.valueOf(httpURLConnection.getRequestMethod());
            this.f102920a = httpURLConnection.getURL();
            this.f102943e = httpURLConnection.getResponseCode();
            this.f102944f = httpURLConnection.getResponseMessage();
            this.f102949k = httpURLConnection.getContentType();
            g0(b0(httpURLConnection));
            if (eVar != null) {
                for (Map.Entry entry : eVar.A().entrySet()) {
                    if (!E((String) entry.getKey())) {
                        c((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                eVar.h0();
            }
        }

        private static void l0(Connection.c cVar, OutputStream outputStream, String str) throws IOException {
            Collection<Connection.b> f10 = cVar.f();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, cVar.t()));
            if (str != null) {
                for (Connection.b next : f10) {
                    bufferedWriter.write("--");
                    bufferedWriter.write(str);
                    bufferedWriter.write("\r\n");
                    bufferedWriter.write("Content-Disposition: form-data; name=\"");
                    bufferedWriter.write(b.K(next.key()));
                    bufferedWriter.write("\"");
                    if (next.j()) {
                        bufferedWriter.write("; filename=\"");
                        bufferedWriter.write(b.K(next.value()));
                        bufferedWriter.write("\"\r\nContent-Type: ");
                        bufferedWriter.write(next.e() != null ? next.e() : "application/octet-stream");
                        bufferedWriter.write(kl.a.f87085b);
                        bufferedWriter.flush();
                        a.a(next.V(), outputStream);
                        outputStream.flush();
                    } else {
                        bufferedWriter.write(kl.a.f87085b);
                        bufferedWriter.write(next.value());
                    }
                    bufferedWriter.write("\r\n");
                }
                bufferedWriter.write("--");
                bufferedWriter.write(str);
                bufferedWriter.write("--");
            } else if (cVar.Q() != null) {
                bufferedWriter.write(cVar.Q());
            } else {
                boolean z10 = true;
                for (Connection.b next2 : f10) {
                    if (!z10) {
                        bufferedWriter.append(y.f92897d);
                    } else {
                        z10 = false;
                    }
                    bufferedWriter.write(URLEncoder.encode(next2.key(), cVar.t()));
                    bufferedWriter.write(61);
                    bufferedWriter.write(URLEncoder.encode(next2.value(), cVar.t()));
                }
            }
            bufferedWriter.close();
        }

        public /* bridge */ /* synthetic */ Map A() {
            return super.A();
        }

        public /* bridge */ /* synthetic */ String B(String str) {
            return super.B(str);
        }

        public /* bridge */ /* synthetic */ boolean E(String str) {
            return super.E(str);
        }

        public /* bridge */ /* synthetic */ String G(String str) {
            return super.G(str);
        }

        public /* bridge */ /* synthetic */ boolean H(String str) {
            return super.H(str);
        }

        public String I() {
            return this.f102948j;
        }

        public /* bridge */ /* synthetic */ List M(String str) {
            return super.M(str);
        }

        public /* bridge */ /* synthetic */ Map N() {
            return super.N();
        }

        public Connection.d O() {
            f0();
            return this;
        }

        public int P() {
            return this.f102943e;
        }

        public String S() {
            return this.f102944f;
        }

        public byte[] T() {
            f0();
            return this.f102945g.array();
        }

        /* renamed from: Z */
        public e L(String str) {
            this.f102948j = str;
            return this;
        }

        public String e() {
            return this.f102949k;
        }

        /* access modifiers changed from: package-private */
        public void g0(Map<String, List<String>> map) {
            for (Map.Entry next : map.entrySet()) {
                String str = (String) next.getKey();
                if (str != null) {
                    List<String> list = (List) next.getValue();
                    if (str.equalsIgnoreCase(HttpHeaders.Names.SET_COOKIE)) {
                        for (String str2 : list) {
                            if (str2 != null) {
                                g gVar = new g(str2);
                                String trim = gVar.e("=").trim();
                                String trim2 = gVar.m(";").trim();
                                if (trim.length() > 0) {
                                    c(trim, trim2);
                                }
                            }
                        }
                    }
                    for (String D : list) {
                        D(str, D);
                    }
                }
            }
        }

        public /* bridge */ /* synthetic */ Map headers() {
            return super.headers();
        }

        public String m() {
            f0();
            String str = this.f102948j;
            if (str == null) {
                str = "UTF-8";
            }
            String charBuffer = Charset.forName(str).decode(this.f102945g).toString();
            this.f102945g.rewind();
            return charBuffer;
        }

        public /* bridge */ /* synthetic */ Connection.Method method() {
            return super.method();
        }

        public Document parse() throws IOException {
            c.e(this.f102950l, "Request must be executed (with .execute(), .get(), or .post() before parsing response");
            if (this.f102945g != null) {
                this.f102946h = new ByteArrayInputStream(this.f102945g.array());
                this.f102951m = false;
            }
            c.c(this.f102951m, "Input stream already read and parsed, cannot re-read.");
            Document i10 = a.i(this.f102946h, this.f102948j, this.f102920a.toExternalForm(), this.f102953o.U());
            this.f102948j = i10.z2().a().name();
            this.f102951m = true;
            h0();
            return i10;
        }

        public BufferedInputStream u() {
            c.e(this.f102950l, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            c.c(this.f102951m, "Request has already been read");
            this.f102951m = true;
            return org.jsoup.internal.a.g(this.f102946h, 32768, this.f102953o.R());
        }

        public /* bridge */ /* synthetic */ URL v() {
            return super.v();
        }

        public /* bridge */ /* synthetic */ boolean w(String str, String str2) {
            return super.w(str, str2);
        }
    }

    public static Connection I(String str) {
        b bVar = new b();
        bVar.x(str);
        return bVar;
    }

    public static Connection J(URL url) {
        b bVar = new b();
        bVar.k(url);
        return bVar;
    }

    /* access modifiers changed from: private */
    public static String K(String str) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("\"", "%22");
    }

    private static String L(String str) {
        try {
            return M(new URL(str)).toExternalForm();
        } catch (Exception unused) {
            return str;
        }
    }

    static URL M(URL url) {
        try {
            return new URL(new URI(url.toExternalForm().replaceAll(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "%20")).toASCIIString());
        } catch (Exception unused) {
            return url;
        }
    }

    /* access modifiers changed from: private */
    public static boolean N(Connection.c cVar) {
        for (Connection.b j10 : cVar.f()) {
            if (j10.j()) {
                return true;
            }
        }
        return false;
    }

    public Connection A(Map<String, String> map) {
        c.k(map, "Cookie map must not be null");
        for (Map.Entry next : map.entrySet()) {
            this.f102918a.c((String) next.getKey(), (String) next.getValue());
        }
        return this;
    }

    public Connection B(String str, String str2, InputStream inputStream) {
        this.f102918a.z(c.b(str, str2, inputStream));
        return this;
    }

    public Connection C(Connection.d dVar) {
        this.f102919b = dVar;
        return this;
    }

    public Connection D(String... strArr) {
        c.k(strArr, "Data key value pairs must not be null");
        c.e(strArr.length % 2 == 0, "Must supply an even number of key value pairs");
        for (int i10 = 0; i10 < strArr.length; i10 += 2) {
            String str = strArr[i10];
            String str2 = strArr[i10 + 1];
            c.i(str, "Data key must not be empty");
            c.k(str2, "Data value must not be null");
            this.f102918a.z(c.a(str, str2));
        }
        return this;
    }

    public Connection.b E(String str) {
        c.i(str, "Data key must not be empty");
        for (Connection.b next : m().f()) {
            if (next.key().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public Connection F(Map<String, String> map) {
        c.k(map, "Data map must not be null");
        for (Map.Entry next : map.entrySet()) {
            this.f102918a.z(c.a((String) next.getKey(), (String) next.getValue()));
        }
        return this;
    }

    public Connection a(boolean z10) {
        this.f102918a.a(z10);
        return this;
    }

    public Connection b(String str) {
        this.f102918a.b(str);
        return this;
    }

    public Connection c(String str, String str2) {
        this.f102918a.c(str, str2);
        return this;
    }

    public Connection d(int i10) {
        this.f102918a.d(i10);
        return this;
    }

    public Connection e(Collection<Connection.b> collection) {
        c.k(collection, "Data collection must not be null");
        for (Connection.b z10 : collection) {
            this.f102918a.z(z10);
        }
        return this;
    }

    public Connection.d execute() throws IOException {
        e c02 = e.c0(this.f102918a);
        this.f102919b = c02;
        return c02;
    }

    public Connection f(Map<String, String> map) {
        c.k(map, "Header map must not be null");
        for (Map.Entry next : map.entrySet()) {
            this.f102918a.l((String) next.getKey(), (String) next.getValue());
        }
        return this;
    }

    public Connection g(SSLSocketFactory sSLSocketFactory) {
        this.f102918a.g(sSLSocketFactory);
        return this;
    }

    public Document get() throws IOException {
        this.f102918a.n(Connection.Method.GET);
        execute();
        return this.f102919b.parse();
    }

    public Connection h(String str) {
        this.f102918a.h(str);
        return this;
    }

    public Connection i(Proxy proxy) {
        this.f102918a.i(proxy);
        return this;
    }

    public Connection j(org.jsoup.parser.e eVar) {
        this.f102918a.j(eVar);
        return this;
    }

    public Connection k(URL url) {
        this.f102918a.k(url);
        return this;
    }

    public Connection l(String str, String str2) {
        this.f102918a.l(str, str2);
        return this;
    }

    public Connection.c m() {
        return this.f102918a;
    }

    public Connection n(Connection.Method method) {
        this.f102918a.n(method);
        return this;
    }

    public Connection o(String str, int i10) {
        this.f102918a.o(str, i10);
        return this;
    }

    public Connection p(int i10) {
        this.f102918a.p(i10);
        return this;
    }

    public Connection q(boolean z10) {
        this.f102918a.q(z10);
        return this;
    }

    public Connection r(boolean z10) {
        this.f102918a.r(z10);
        return this;
    }

    public Connection s(String str, String str2, InputStream inputStream, String str3) {
        this.f102918a.z(c.b(str, str2, inputStream).f(str3));
        return this;
    }

    public Connection t(String str, String str2) {
        this.f102918a.z(c.a(str, str2));
        return this;
    }

    public Document u() throws IOException {
        this.f102918a.n(Connection.Method.POST);
        execute();
        return this.f102919b.parse();
    }

    public Connection v(String str) {
        c.k(str, "User agent must not be null");
        this.f102918a.l("User-Agent", str);
        return this;
    }

    public Connection w(Connection.c cVar) {
        this.f102918a = cVar;
        return this;
    }

    public Connection x(String str) {
        c.i(str, "Must supply a valid URL");
        try {
            this.f102918a.k(new URL(L(str)));
            return this;
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Malformed URL: " + str, e10);
        }
    }

    public Connection.d y() {
        return this.f102919b;
    }

    public Connection z(String str) {
        c.k(str, "Referrer must not be null");
        this.f102918a.l("Referer", str);
        return this;
    }
}
