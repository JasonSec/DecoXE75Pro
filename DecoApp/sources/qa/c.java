package qa;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.m;
import okhttp3.v;
import pa.a;

public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private String f51827a;

    /* renamed from: b  reason: collision with root package name */
    private String f51828b;

    /* renamed from: c  reason: collision with root package name */
    private a f51829c;

    /* renamed from: d  reason: collision with root package name */
    private final HashMap<String, ConcurrentHashMap<String, m>> f51830d = new HashMap<>();

    public c(a aVar, String str) {
        this.f51829c = aVar;
        this.f51827a = str;
    }

    private void a(m mVar) {
        if (TextUtils.equals(mVar.h(), "TP_SESSIONID") || (TextUtils.isEmpty(mVar.h()) && mVar.h().contains("SESSIONID"))) {
            this.f51829c.g();
            h();
        }
    }

    private String b() {
        return this.f51827a;
    }

    private String c(m mVar) {
        if (mVar == null) {
            return null;
        }
        return mVar.h() + mVar.b();
    }

    private List<m> d(String str) {
        ArrayList arrayList = new ArrayList();
        if (this.f51830d.containsKey(str)) {
            for (m mVar : this.f51830d.get(str).values()) {
                if (f(mVar)) {
                    g(str, mVar);
                } else {
                    arrayList.add(mVar);
                }
            }
        }
        return arrayList;
    }

    private boolean f(m mVar) {
        return mVar.d() < System.currentTimeMillis();
    }

    private boolean g(String str, m mVar) {
        String c10 = c(mVar);
        if (!this.f51830d.containsKey(str) || !this.f51830d.get(str).containsKey(c10)) {
            return false;
        }
        this.f51830d.get(str).remove(c10);
        a(mVar);
        return true;
    }

    public void add(v vVar, List<m> list) {
        for (m next : list) {
            if (!f(next)) {
                add(vVar, next);
            }
        }
    }

    public void add(v vVar, m mVar) {
        String c10 = c(mVar);
        String b10 = b();
        if (!this.f51830d.containsKey(b10)) {
            this.f51830d.put(b10, new ConcurrentHashMap());
        }
        this.f51830d.get(b10).put(c10, mVar);
    }

    public String e() {
        return this.f51828b;
    }

    public List<m> get(v vVar) {
        return d(b());
    }

    public List<m> getCookies() {
        ArrayList arrayList = new ArrayList();
        for (String d10 : this.f51830d.keySet()) {
            arrayList.addAll(d(d10));
        }
        return arrayList;
    }

    public void h() {
        this.f51828b = null;
    }

    public void i(String str) {
        this.f51828b = str;
    }

    public boolean remove(v vVar, m mVar) {
        return g(b(), mVar);
    }

    public boolean removeAll() {
        this.f51830d.clear();
        return true;
    }

    public void removeCache() {
        this.f51829c.g();
        removeAll();
    }

    public boolean shouldAddCookie() {
        return this.f51829c.f();
    }
}
