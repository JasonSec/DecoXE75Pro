package jcifs.internal.dfs;

import com.alibaba.android.arouter.utils.b;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.j;

public class a implements b {

    /* renamed from: o  reason: collision with root package name */
    private static final Logger f91021o = LoggerFactory.getLogger((Class<?>) a.class);

    /* renamed from: a  reason: collision with root package name */
    private int f91022a;

    /* renamed from: b  reason: collision with root package name */
    private long f91023b;

    /* renamed from: c  reason: collision with root package name */
    private String f91024c;

    /* renamed from: d  reason: collision with root package name */
    private String f91025d;

    /* renamed from: e  reason: collision with root package name */
    private String f91026e;

    /* renamed from: f  reason: collision with root package name */
    private String f91027f;

    /* renamed from: g  reason: collision with root package name */
    private long f91028g;

    /* renamed from: h  reason: collision with root package name */
    private int f91029h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f91030i;

    /* renamed from: j  reason: collision with root package name */
    private a f91031j = this;

    /* renamed from: k  reason: collision with root package name */
    private Map<String, b> f91032k;

    /* renamed from: l  reason: collision with root package name */
    private String f91033l;

    /* renamed from: m  reason: collision with root package name */
    private String f91034m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f91035n;

    private static int q(String str, String[] strArr) {
        int length = strArr.length - 1;
        int length2 = str.length();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 != length) {
            if (i11 == length2 || str.charAt(i11) == '\\') {
                strArr[i10] = str.substring(i12, i11);
                i13++;
                i12 = i11 + 1;
                i10++;
            }
            int i14 = i11 + 1;
            if (i11 >= length2) {
                while (i10 < strArr.length) {
                    strArr[i10] = "";
                    i10++;
                }
                return i13;
            }
            i11 = i14;
        }
        strArr[length] = str.substring(i12);
        return i13;
    }

    public static a r(e eVar, String str, long j10, int i10) {
        a aVar = new a();
        String[] strArr = new String[4];
        aVar.f91023b = (long) eVar.p();
        int k10 = eVar.k();
        aVar.f91029h = k10;
        aVar.f91028g = j10;
        if ((k10 & 2) == 2) {
            String[] d10 = eVar.d();
            aVar.f91024c = (d10.length > 0 ? d10[0] : eVar.o()).substring(1).toLowerCase();
            Logger logger = f91021o;
            if (logger.isDebugEnabled()) {
                logger.debug("Server " + aVar.f91024c + " path " + str + " remain " + str.substring(i10) + " path consumed " + i10);
            }
            aVar.f91022a = i10;
        } else {
            Logger logger2 = f91021o;
            if (logger2.isDebugEnabled()) {
                logger2.debug("Node " + eVar.g() + " path " + str + " remain " + str.substring(i10) + " path consumed " + i10);
            }
            q(eVar.g(), strArr);
            aVar.f91024c = strArr[1];
            aVar.f91025d = strArr[2];
            aVar.f91027f = strArr[3];
            aVar.f91022a = i10;
            if (str.charAt(i10 - 1) == '\\') {
                if (logger2.isDebugEnabled()) {
                    logger2.debug("Server consumed trailing slash of request path, adjusting");
                }
                aVar.f91022a--;
            }
            if (logger2.isDebugEnabled()) {
                logger2.debug("Request " + str + " ref path " + aVar.f91027f + " consumed " + aVar.f91022a + kl.a.f87086c + str.substring(0, i10));
            }
        }
        return aVar;
    }

    public void a(String str) {
        this.f91033l = str;
    }

    public String b() {
        return this.f91024c;
    }

    public boolean c() {
        return this.f91035n;
    }

    public String d() {
        return this.f91025d;
    }

    public b e(j jVar) {
        a aVar = new a();
        aVar.f91024c = jVar.b();
        aVar.f91025d = jVar.d();
        aVar.f91028g = jVar.o();
        aVar.f91027f = jVar.getPath();
        int m10 = this.f91022a + jVar.m();
        aVar.f91022a = m10;
        String str = this.f91027f;
        if (str != null) {
            aVar.f91022a = m10 - (str != null ? str.length() + 1 : 0);
        }
        aVar.f91034m = jVar.getDomain();
        return aVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Objects.equals(b(), jVar.b()) && Objects.equals(d(), jVar.d()) && Objects.equals(getPath(), jVar.getPath()) && Objects.equals(Integer.valueOf(m()), Integer.valueOf(jVar.m()));
    }

    public void f(int i10) {
        int i11 = this.f91022a;
        if (i10 <= i11) {
            this.f91022a = i11 - i10;
            return;
        }
        throw new IllegalArgumentException("Stripping more than consumed");
    }

    public void g(String str) {
        this.f91026e = str;
    }

    public String getDomain() {
        return this.f91034m;
    }

    public String getKey() {
        return this.f91033l;
    }

    public String getPath() {
        return this.f91027f;
    }

    public void h() {
        String str;
        Map<String, b> map = this.f91032k;
        if (map != null && (str = this.f91033l) != null) {
            map.put(str, this);
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f91024c, this.f91025d, this.f91027f, Integer.valueOf(this.f91022a)});
    }

    public void i(Map<String, b> map) {
        this.f91032k = map;
    }

    public String j() {
        return this.f91026e;
    }

    public void k(b bVar) {
        a aVar = (a) bVar;
        aVar.f91031j = this.f91031j;
        this.f91031j = aVar;
    }

    public void l(String str) {
        String b10 = b();
        if (b10.indexOf(46) < 0) {
            Locale locale = Locale.ROOT;
            if (b10.toUpperCase(locale).equals(b10)) {
                if (str.startsWith(b10.toLowerCase(locale) + b.f17338h)) {
                    Logger logger = f91021o;
                    if (logger.isDebugEnabled()) {
                        logger.debug("Adjusting server name " + b10 + " to " + str);
                    }
                    this.f91024c = str;
                    return;
                }
                Logger logger2 = f91021o;
                logger2.warn("Have unmappable netbios name " + b10);
            }
        }
    }

    public int m() {
        return this.f91022a;
    }

    public void n(String str) {
        String b10 = b();
        if (b10.indexOf(46) < 0 && b10.toUpperCase(Locale.ROOT).equals(b10)) {
            String str2 = b10 + b.f17338h + str;
            Logger logger = f91021o;
            if (logger.isDebugEnabled()) {
                logger.debug(String.format("Applying DFS netbios name hack %s -> %s ", new Object[]{b10, str2}));
            }
            this.f91024c = str2;
        }
    }

    public long o() {
        return this.f91028g;
    }

    public boolean p() {
        return this.f91030i;
    }

    public int s() {
        return this.f91029h;
    }

    public long t() {
        return this.f91023b;
    }

    public String toString() {
        return "DfsReferralData[pathConsumed=" + this.f91022a + ",server=" + this.f91024c + ",share=" + this.f91025d + ",link=" + this.f91026e + ",path=" + this.f91027f + ",ttl=" + this.f91023b + ",expiration=" + this.f91028g + ",remain=" + (this.f91028g - System.currentTimeMillis()) + "]";
    }

    public void u() {
        this.f91035n = true;
    }

    public <T extends j> T unwrap(Class<T> cls) {
        if (cls.isAssignableFrom(getClass())) {
            return this;
        }
        throw new ClassCastException();
    }

    /* renamed from: v */
    public a next() {
        return this.f91031j;
    }

    public void w(String str) {
        this.f91034m = str;
    }
}
