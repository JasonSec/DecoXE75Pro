package kf;

import android.text.TextUtils;
import android.util.Base64;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import com.tplink.libtputility.security.c;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import ob.a;
import org.json.JSONException;
import org.json.JSONObject;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private String f67173a;

    /* renamed from: b  reason: collision with root package name */
    private String f67174b;

    /* renamed from: c  reason: collision with root package name */
    private String f67175c;

    /* renamed from: d  reason: collision with root package name */
    private String f67176d;

    /* renamed from: e  reason: collision with root package name */
    private String f67177e;

    /* renamed from: f  reason: collision with root package name */
    private String f67178f;

    /* renamed from: g  reason: collision with root package name */
    private int f67179g;

    /* renamed from: h  reason: collision with root package name */
    private String f67180h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f67181i;

    private static String h(String str) {
        try {
            return new String(Base64.encode(new c.b().d(PlainEncryptKeyDelegate.e()).a().i(str), 2), "UTF-8");
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    private static String u(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String a() {
        return this.f67174b;
    }

    public String b() {
        return this.f67176d;
    }

    public String c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params", u(h(toString())));
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public int d() {
        return this.f67179g;
    }

    public String e() {
        return this.f67178f;
    }

    public String f() {
        return this.f67173a;
    }

    public String g() {
        return this.f67177e;
    }

    public String i() {
        return this.f67175c;
    }

    public String j() {
        return this.f67180h;
    }

    public boolean k() {
        return this.f67181i;
    }

    public void l(String str) {
        this.f67174b = str;
    }

    public void m(String str) {
        this.f67176d = str;
    }

    public void n(int i10) {
        this.f67179g = i10;
    }

    public void o(boolean z10) {
        this.f67181i = z10;
    }

    public void p(String str) {
        this.f67178f = str;
    }

    public void q(String str) {
        this.f67173a = str;
    }

    public void r(String str) {
        this.f67177e = str;
    }

    public void s(String str) {
        this.f67175c = str;
    }

    public void t(String str) {
        this.f67180h = str;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean isEmpty = TextUtils.isEmpty(this.f67173a);
        arrayList.add("method");
        arrayList2.add(!isEmpty ? this.f67173a : "active");
        boolean isEmpty2 = TextUtils.isEmpty(this.f67174b);
        arrayList.add("app_type");
        if (!isEmpty2) {
            arrayList2.add(this.f67174b);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty3 = TextUtils.isEmpty(this.f67175c);
        arrayList.add("token");
        if (!isEmpty3) {
            arrayList2.add(this.f67175c);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty4 = TextUtils.isEmpty(this.f67176d);
        arrayList.add("app_ver");
        if (!isEmpty4) {
            arrayList2.add(this.f67176d);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty5 = TextUtils.isEmpty(this.f67177e);
        arrayList.add("os");
        if (!isEmpty5) {
            arrayList2.add(this.f67177e);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty6 = TextUtils.isEmpty(this.f67178f);
        arrayList.add(a.e.f49632f);
        if (!isEmpty6) {
            arrayList2.add(this.f67178f);
        } else {
            arrayList2.add("");
        }
        int i10 = this.f67179g;
        arrayList.add("first_login");
        arrayList2.add(Integer.valueOf(i10 <= 0 ? 0 : 1));
        boolean isEmpty7 = TextUtils.isEmpty(this.f67180h);
        arrayList.add("web_ver");
        if (!isEmpty7) {
            arrayList2.add(this.f67180h);
        } else {
            arrayList2.add("");
        }
        arrayList.add(ok.a.f87260e);
        arrayList2.add(Boolean.valueOf(this.f67181i));
        return com.tplink.libtpnetwork.utils.b.c(arrayList, arrayList2);
    }
}
