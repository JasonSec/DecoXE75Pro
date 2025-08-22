package com.tplink.libtpanalytics.utils;

import android.content.Context;
import com.amazon.identity.auth.device.datastore.a;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;

public class l extends m {

    /* renamed from: c  reason: collision with root package name */
    private static l f55325c = null;

    /* renamed from: d  reason: collision with root package name */
    private static final String f55326d = "os_version";

    /* renamed from: e  reason: collision with root package name */
    private static final String f55327e = "app_version";

    /* renamed from: f  reason: collision with root package name */
    private static final String f55328f = "aes_generate_time";

    /* renamed from: g  reason: collision with root package name */
    private static final String f55329g = "uuid";

    /* renamed from: h  reason: collision with root package name */
    private static final String f55330h = "server_url_map";

    /* renamed from: i  reason: collision with root package name */
    private static final String f55331i = "account_id";

    private l(Context context, String str) {
        super(context, str);
    }

    private void F(String str) {
        p(f55330h, str);
    }

    private String x() {
        return i(f55330h, "");
    }

    public static l y(Context context) {
        if (f55325c == null) {
            synchronized (l.class) {
                if (f55325c == null) {
                    f55325c = new l(context, "tpa_sp");
                }
            }
        }
        return f55325c;
    }

    public String A() {
        return i(f55329g, "");
    }

    public void B(String str) {
        p(f55331i, str);
    }

    public void C(long j10) {
        o(f55328f, j10);
    }

    public void D(String str) {
        p(f55327e, str);
    }

    public void E(String str, String str2) {
        String str3 = str2 + a.f17691i + j.g();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Gson gson = new Gson();
        String x10 = x();
        if (!x10.isEmpty()) {
            linkedHashMap = (LinkedHashMap) gson.n(x10, linkedHashMap.getClass());
            if (linkedHashMap.size() > 2) {
                linkedHashMap.remove(((Map.Entry) linkedHashMap.entrySet().iterator().next()).getKey());
            }
        }
        linkedHashMap.put(str, str3);
        F(gson.z(linkedHashMap));
    }

    public void G(String str) {
        p(f55326d, str);
    }

    public void H(String str) {
        p(f55329g, str);
    }

    public void s() {
        if (a(f55330h)) {
            r(f55330h);
        }
    }

    public String t() {
        return i(f55331i, "");
    }

    public long u() {
        return f(f55328f, -1);
    }

    public String v() {
        return i(f55327e, "");
    }

    public String w(String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Gson gson = new Gson();
        String x10 = x();
        if (!x10.isEmpty() && (str2 = (String) ((LinkedHashMap) gson.n(x10, linkedHashMap.getClass())).get(str)) != null && !str2.isEmpty()) {
            String[] split = str2.split("\\|");
            return (split.length != 2 || split[1].isEmpty() || j.i(split[1], j.g(), 1)) ? "" : split[0];
        }
        return "";
    }

    public String z() {
        return i(f55326d, "");
    }
}
