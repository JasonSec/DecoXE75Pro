package mb;

import android.util.Pair;
import com.tplink.cloud.https.n;
import com.tplink.cloud.https.p;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.logging.HttpLoggingInterceptor;
import td.a;

public class c {

    /* renamed from: v  reason: collision with root package name */
    private static volatile HttpLoggingInterceptor f48858v;

    /* renamed from: w  reason: collision with root package name */
    private static volatile p f48859w;

    /* renamed from: a  reason: collision with root package name */
    private String f48860a;

    /* renamed from: b  reason: collision with root package name */
    private String f48861b;

    /* renamed from: c  reason: collision with root package name */
    private String f48862c;

    /* renamed from: d  reason: collision with root package name */
    private String f48863d;

    /* renamed from: e  reason: collision with root package name */
    private String f48864e;

    /* renamed from: f  reason: collision with root package name */
    private String f48865f;

    /* renamed from: g  reason: collision with root package name */
    private String f48866g;

    /* renamed from: h  reason: collision with root package name */
    private String f48867h;

    /* renamed from: i  reason: collision with root package name */
    private String f48868i;

    /* renamed from: j  reason: collision with root package name */
    private String f48869j;

    /* renamed from: k  reason: collision with root package name */
    private String f48870k;

    /* renamed from: l  reason: collision with root package name */
    private String f48871l;

    /* renamed from: m  reason: collision with root package name */
    private String f48872m;

    /* renamed from: n  reason: collision with root package name */
    private String f48873n;

    /* renamed from: o  reason: collision with root package name */
    private String f48874o;

    /* renamed from: p  reason: collision with root package name */
    private n f48875p;

    /* renamed from: q  reason: collision with root package name */
    private HttpLoggingInterceptor.a f48876q;

    /* renamed from: r  reason: collision with root package name */
    private List<String> f48877r;

    /* renamed from: s  reason: collision with root package name */
    private Map<String, Object> f48878s = new HashMap();

    /* renamed from: t  reason: collision with root package name */
    private Map<String, Pair<String, Long>> f48879t = new HashMap();

    /* renamed from: u  reason: collision with root package name */
    private Map<String, List<Pair<String, String>>> f48880u;

    /* access modifiers changed from: private */
    public static z<String> A(String str) {
        return z.fromCallable(new b(str)).subscribeOn(b.d());
    }

    public static void B(String... strArr) {
        z.fromArray(strArr).flatMap(new a()).subscribe();
    }

    public static void L(boolean z10, HttpLoggingInterceptor.a aVar, HttpLoggingInterceptor.Level level) {
        HttpLoggingInterceptor httpLoggingInterceptor;
        if (z10) {
            if (aVar != null) {
                httpLoggingInterceptor = new HttpLoggingInterceptor(aVar);
            }
            f48858v = httpLoggingInterceptor;
            HttpLoggingInterceptor httpLoggingInterceptor2 = f48858v;
            if (level == null) {
                level = HttpLoggingInterceptor.Level.NONE;
            }
            httpLoggingInterceptor2.f(level);
            return;
        }
        f48858v = null;
    }

    public static void T(boolean z10, HttpLoggingInterceptor.a aVar) {
        p pVar;
        if (!z10) {
            pVar = null;
        } else if (aVar != null) {
            pVar = new p(aVar);
        }
        f48859w = pVar;
    }

    public static HttpLoggingInterceptor n() {
        return f48858v;
    }

    public static p t() {
        return f48859w;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String z(String str) throws Exception {
        a.B("OkHttp-hahahaha", "preDnsLookup CLOUD_URL Before");
        InetAddress.getByName(str);
        a.B("OkHttp-hahahaha", "preDnsLookup CLOUD_URL After");
        return str;
    }

    public void C(String str) {
        this.f48872m = str;
    }

    public void D(String str) {
        this.f48862c = str;
    }

    public void E(String str) {
        this.f48874o = str;
    }

    public void F(String str) {
        this.f48865f = str;
    }

    public void G(String str) {
        this.f48868i = str;
    }

    public void H(List<String> list) {
        this.f48877r = list;
    }

    public void I(String str, Object obj) {
        this.f48878s.put(str, obj);
    }

    public void J(String str, Pair<String, Long> pair) {
        this.f48879t.put(str, pair);
    }

    public void K(HttpLoggingInterceptor.a aVar) {
        this.f48876q = aVar;
    }

    public void M(n nVar) {
        this.f48875p = nVar;
    }

    public void N(String str) {
        this.f48860a = str;
    }

    public void O(String str) {
        this.f48867h = str;
    }

    public void P(String str) {
        this.f48869j = str;
    }

    public void Q(String str) {
        this.f48866g = str;
    }

    public void R(String str) {
        this.f48864e = str;
    }

    public void S(Map<String, List<Pair<String, String>>> map) {
        this.f48880u = map;
    }

    public void U(String str) {
        this.f48873n = str;
    }

    public void V(String str) {
        this.f48863d = str;
    }

    public void W(String str) {
        this.f48871l = str;
    }

    public void X(String str) {
        this.f48870k = str;
    }

    public void Y(String str) {
        this.f48861b = str;
    }

    public String c() {
        return this.f48872m;
    }

    public String d() {
        return this.f48862c;
    }

    public String e() {
        return this.f48874o;
    }

    public String f() {
        return this.f48865f;
    }

    public String g() {
        return this.f48868i;
    }

    public List<String> h() {
        return this.f48877r;
    }

    public Map<String, Object> i() {
        return this.f48878s;
    }

    public Map<String, Pair<String, Long>> j() {
        return this.f48879t;
    }

    public HttpLoggingInterceptor.a k() {
        return this.f48876q;
    }

    public n l() {
        return this.f48875p;
    }

    public String m() {
        return this.f48860a;
    }

    public String o() {
        return this.f48867h;
    }

    public String p() {
        return this.f48869j;
    }

    public String q() {
        return this.f48866g;
    }

    public String r() {
        return this.f48864e;
    }

    public Map<String, List<Pair<String, String>>> s() {
        return this.f48880u;
    }

    public String u() {
        return this.f48873n;
    }

    public String v() {
        return this.f48863d;
    }

    public String w() {
        return this.f48871l;
    }

    public String x() {
        return this.f48870k;
    }

    public String y() {
        return this.f48861b;
    }
}
