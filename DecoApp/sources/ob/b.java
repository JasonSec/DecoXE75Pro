package ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.tplink.cloud.https.n;
import com.tplink.cloud.https.u;
import java.util.List;
import java.util.Map;
import mb.c;
import okhttp3.logging.HttpLoggingInterceptor;

public class b implements u.a {

    /* renamed from: a  reason: collision with root package name */
    private String f49638a;

    /* renamed from: b  reason: collision with root package name */
    private String f49639b;

    /* renamed from: c  reason: collision with root package name */
    private String f49640c;

    /* renamed from: d  reason: collision with root package name */
    private String f49641d;

    /* renamed from: e  reason: collision with root package name */
    private String f49642e;

    /* renamed from: f  reason: collision with root package name */
    private String f49643f;

    /* renamed from: g  reason: collision with root package name */
    private String f49644g;

    /* renamed from: h  reason: collision with root package name */
    private String f49645h;

    /* renamed from: i  reason: collision with root package name */
    private String f49646i;

    /* renamed from: j  reason: collision with root package name */
    private String f49647j;

    /* renamed from: k  reason: collision with root package name */
    private String f49648k;

    /* renamed from: l  reason: collision with root package name */
    private String f49649l;

    /* renamed from: m  reason: collision with root package name */
    private String f49650m;

    /* renamed from: n  reason: collision with root package name */
    private n f49651n;

    /* renamed from: o  reason: collision with root package name */
    private HttpLoggingInterceptor.a f49652o;

    /* renamed from: p  reason: collision with root package name */
    private List<String> f49653p;

    /* renamed from: q  reason: collision with root package name */
    private Map<String, List<Pair<String, String>>> f49654q;

    public b() {
    }

    public b(@NonNull c cVar) {
        p(cVar.d());
        q(cVar.f());
        v(cVar.m());
        y(cVar.q());
        B(cVar.v());
        w(cVar.o());
        r(cVar.g());
        x(cVar.p());
        D(cVar.x());
        C(cVar.w());
        a(cVar.c());
        A(cVar.u());
        u(cVar.l());
        t(cVar.k());
        s(cVar.h());
        z(cVar.s());
    }

    public void A(String str) {
        this.f49650m = str;
    }

    public void B(String str) {
        this.f49641d = str;
    }

    public void C(String str) {
        this.f49648k = str;
    }

    public void D(String str) {
        this.f49647j = str;
    }

    public void E(String str) {
        this.f49639b = str;
    }

    public void a(String str) {
        this.f49649l = str;
    }

    public String b() {
        return this.f49638a;
    }

    public String c() {
        return this.f49641d;
    }

    public String d() {
        return this.f49642e;
    }

    public String e() {
        return this.f49649l;
    }

    public String f() {
        return this.f49650m;
    }

    public String g() {
        return this.f49643f;
    }

    public String getLocale() {
        return this.f49644g;
    }

    public String getModel() {
        return this.f49646i;
    }

    public String getToken() {
        return this.f49639b;
    }

    public Map<String, List<Pair<String, String>>> h() {
        return this.f49654q;
    }

    public List<String> i() {
        return this.f49653p;
    }

    public n j() {
        return this.f49651n;
    }

    public String k() {
        return this.f49645h;
    }

    public String l() {
        return this.f49647j;
    }

    public String m() {
        return this.f49640c;
    }

    public String n() {
        return this.f49648k;
    }

    public HttpLoggingInterceptor.a o() {
        return this.f49652o;
    }

    public void p(String str) {
        this.f49640c = str;
    }

    public void q(String str) {
        this.f49642e = str;
    }

    public void r(String str) {
        this.f49645h = str;
    }

    public void s(List<String> list) {
        this.f49653p = list;
    }

    public void t(HttpLoggingInterceptor.a aVar) {
        this.f49652o = aVar;
    }

    public void u(n nVar) {
        this.f49651n = nVar;
    }

    public void v(String str) {
        this.f49638a = str;
    }

    public void w(String str) {
        this.f49644g = str;
    }

    public void x(String str) {
        this.f49646i = str;
    }

    public void y(String str) {
        this.f49643f = str;
    }

    public void z(Map<String, List<Pair<String, String>>> map) {
        this.f49654q = map;
    }
}
