package td;

import android.content.Context;
import android.util.Pair;
import com.orhanobut.logger.g;
import com.orhanobut.logger.j;
import com.tplink.libtputility.log.logger.x;
import com.tplink.libtputility.log.tiny.d;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import ud.c;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f68050a = false;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f68051b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f68052c = false;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f68053d = false;

    /* renamed from: e  reason: collision with root package name */
    private static volatile boolean f68054e = false;

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, Pair<Boolean, String>> f68055f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private static final ConcurrentHashMap<String, String> f68056g;

    /* renamed from: h  reason: collision with root package name */
    private static g f68057h;

    static {
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        f68056g = concurrentHashMap;
        concurrentHashMap.put("tiny_log_block_buffer_size", "2048000");
    }

    private a() {
    }

    public static void A(String str) {
        x.a().n(str);
    }

    public static void B(String str, String str2) {
        x.a().j(str, str2);
    }

    public static void C(String str) {
        x.a().q(str);
    }

    public static void D(String str, String str2) {
        x.a().l(str, str2);
    }

    public static void E(String str) {
        x.a().f(str);
    }

    public static void F(String str, String str2) {
        x.a().i(str, str2);
    }

    public static void a() {
        f68054e = false;
        j.b();
    }

    public static void b(Object obj) {
        x.a().d(obj);
    }

    public static void c(String str) {
        x.a().e(str);
    }

    public static void d(String str, Object obj) {
        x.a().s(str, obj);
    }

    public static void e(String str, String str2) {
        x.a().b(str, str2);
    }

    public static void f(String str) {
        x.a().o(str);
    }

    public static void g(String str, String str2) {
        x.a().a(str, str2);
    }

    public static void h(String str, Throwable th2, String str2, Object... objArr) {
        x.a().r(str, th2, str2, objArr);
    }

    public static void i(Throwable th2, String str, Object... objArr) {
        x.a().h(th2, str, objArr);
    }

    public static String j(String str) {
        return f68056g.get(str);
    }

    public static void k(String str) {
        x.a().m(str);
    }

    public static void l(String str, String str2) {
        x.a().g(str, str2);
    }

    public static void m(Context context, String str, boolean z10, boolean z11, boolean z12, g gVar, c... cVarArr) {
        HashMap hashMap = new HashMap();
        if (z12) {
            d.i(context, hashMap, gVar).d(cVarArr);
        }
        n(context, str, z10, z11, z12, hashMap, false, gVar);
    }

    public static void n(Context context, String str, boolean z10, boolean z11, boolean z12, Map<String, Pair<Boolean, String>> map, boolean z13, g gVar) {
        f68050a = z10;
        f68051b = z11;
        f68052c = z12;
        f68053d = z13;
        Map<String, Pair<Boolean, String>> map2 = f68055f;
        map2.clear();
        map2.putAll(map);
        f68057h = gVar;
        if (z10) {
            j.a(new com.orhanobut.logger.a());
        }
        if (z11) {
            j.a(com.tplink.libtputility.log.pure.a.h(context, str, 0));
        }
        if (z12) {
            j.a(d.i(context, map, gVar));
        }
        x.b(f68053d);
        f68054e = true;
    }

    public static void o(Context context, String str, boolean z10, boolean z11, boolean z12, boolean z13, g gVar) {
        n(context, str, z10, z11, z12, new HashMap(), z13, gVar);
    }

    public static boolean p() {
        return f68054e;
    }

    public static void q(String str) {
        x.a().c(str);
    }

    public static void r(String str, String str2) {
        x.a().t(str, str2);
    }

    public static void s(Context context, String str) {
        if (f68050a) {
            j.a(new com.orhanobut.logger.a());
        }
        if (f68051b) {
            j.a(com.tplink.libtputility.log.pure.a.h(context, str, 0));
        }
        if (f68052c) {
            j.a(d.i(context, f68055f, f68057h));
        }
        f68054e = true;
    }

    public static void t(String str, String str2) {
        f68056g.put(str, str2);
    }

    public static void u() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        JSONObject jSONObject = new JSONObject();
        for (int i10 = 0; i10 < stackTrace.length; i10++) {
            try {
                jSONObject.put(i10 + "", stackTrace[i10].toString());
            } catch (JSONException e10) {
                f(e10.toString());
            }
        }
        q(jSONObject.toString());
    }

    public static void v(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        JSONObject jSONObject = new JSONObject();
        for (int i10 = 0; i10 < stackTrace.length; i10++) {
            try {
                jSONObject.put(i10 + "", stackTrace[i10].toString());
            } catch (JSONException e10) {
                f(e10.toString());
            }
        }
        r(str, jSONObject.toString());
    }

    public static void w(String str) {
        e(d.f57171f, str);
    }

    public static void x(String str) {
        r(d.f57171f, str);
    }

    public static void y(String str) {
        x.a().p(str);
    }

    public static void z(String str, String str2) {
        x.a().k(str, str2);
    }
}
