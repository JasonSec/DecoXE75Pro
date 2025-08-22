package hf;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libtpnetwork.utils.b;
import java.util.ArrayList;
import ob.a;
import org.json.JSONException;
import org.json.JSONObject;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f66175a;

    /* renamed from: b  reason: collision with root package name */
    private String f66176b;

    /* renamed from: c  reason: collision with root package name */
    private String f66177c;

    /* renamed from: d  reason: collision with root package name */
    private String f66178d;

    /* renamed from: e  reason: collision with root package name */
    private String f66179e;

    /* renamed from: f  reason: collision with root package name */
    private String f66180f;

    /* renamed from: g  reason: collision with root package name */
    private String f66181g;

    /* renamed from: h  reason: collision with root package name */
    private String f66182h;

    /* renamed from: i  reason: collision with root package name */
    private String f66183i;

    public String a() {
        return this.f66181g;
    }

    public String b() {
        return this.f66175a;
    }

    public String c() {
        return this.f66178d;
    }

    public String d() {
        return this.f66182h;
    }

    public String e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params", toString());
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String f() {
        return this.f66180f;
    }

    public String g() {
        return this.f66183i;
    }

    public String h() {
        return this.f66179e;
    }

    public String i() {
        return this.f66177c;
    }

    public String j() {
        return this.f66176b;
    }

    public void k(String str) {
        this.f66181g = str;
    }

    public void l(String str) {
        this.f66175a = str;
    }

    public void m(String str) {
        this.f66178d = str;
    }

    public void n(String str) {
        this.f66182h = str;
    }

    public void o(String str) {
        this.f66180f = str;
    }

    public void p(String str) {
        this.f66183i = str;
    }

    public void q(String str) {
        this.f66179e = str;
    }

    public void r(String str) {
        this.f66177c = str;
    }

    public void s(String str) {
        this.f66176b = str;
    }

    @NonNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean isEmpty = TextUtils.isEmpty(this.f66175a);
        arrayList.add("appType");
        if (!isEmpty) {
            arrayList2.add(this.f66175a);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty2 = TextUtils.isEmpty(this.f66176b);
        arrayList.add("terminalUUID");
        if (!isEmpty2) {
            arrayList2.add(this.f66176b);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty3 = TextUtils.isEmpty(this.f66177c);
        arrayList.add(a.e.f49629c);
        if (!isEmpty3) {
            arrayList2.add(this.f66177c);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty4 = TextUtils.isEmpty(this.f66178d);
        arrayList.add("appVersion");
        if (!isEmpty4) {
            arrayList2.add(this.f66178d);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty5 = TextUtils.isEmpty(this.f66179e);
        arrayList.add(a.e.f49631e);
        if (!isEmpty5) {
            arrayList2.add(this.f66179e);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty6 = TextUtils.isEmpty(this.f66180f);
        arrayList.add(a.e.f49632f);
        if (!isEmpty6) {
            arrayList2.add(this.f66180f);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty7 = TextUtils.isEmpty(this.f66181g);
        arrayList.add("accountBrand");
        if (!isEmpty7) {
            arrayList2.add(this.f66181g);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty8 = TextUtils.isEmpty(this.f66182h);
        arrayList.add("cloudUserName");
        if (!isEmpty8) {
            arrayList2.add(this.f66182h);
        } else {
            arrayList2.add("");
        }
        boolean isEmpty9 = TextUtils.isEmpty(this.f66183i);
        arrayList.add(a.e.f49635i);
        if (!isEmpty9) {
            arrayList2.add(this.f66183i);
        } else {
            arrayList2.add("");
        }
        return b.c(arrayList, arrayList2);
    }
}
