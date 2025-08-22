package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.amazon.identity.auth.device.datastore.d;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.device.utils.MAPUtils;
import com.amazon.identity.auth.map.device.utils.a;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public class AppInfo extends a {

    /* renamed from: m  reason: collision with root package name */
    private static final String f17636m = "com.amazon.identity.auth.device.dataobject.AppInfo";

    /* renamed from: n  reason: collision with root package name */
    public static final String[] f17637n = {"rowid", h.f17751n, h.f17753p, h.f17754q, h.f17755r, h.f17756s, h.f17752o, h.f17757t, h.f17758u, h.f17759v};

    /* renamed from: o  reason: collision with root package name */
    public static final String f17638o = ",";

    /* renamed from: d  reason: collision with root package name */
    private String f17639d;

    /* renamed from: e  reason: collision with root package name */
    private String f17640e;

    /* renamed from: f  reason: collision with root package name */
    private String f17641f;

    /* renamed from: g  reason: collision with root package name */
    private String f17642g;

    /* renamed from: h  reason: collision with root package name */
    private String f17643h;

    /* renamed from: i  reason: collision with root package name */
    private String f17644i;

    /* renamed from: j  reason: collision with root package name */
    private String[] f17645j;

    /* renamed from: k  reason: collision with root package name */
    private String[] f17646k;

    /* renamed from: l  reason: collision with root package name */
    private JSONObject f17647l;

    public enum COL_INDEX {
        ROW_ID(0),
        APP_FAMILY_ID(1),
        PACKAGE_NAME(2),
        ALLOWED_SCOPES(3),
        GRANTED_PERMISSIONS(4),
        CLIENT_ID(5),
        APP_VARIANT_ID(6),
        AUTHZ_HOST(7),
        EXCHANGE_HOST(8),
        PAYLOAD(9);
        
        public final int colId;

        private COL_INDEX(int i10) {
            this.colId = i10;
        }
    }

    public AppInfo() {
    }

    private AppInfo(long j10, String str, String str2, String str3, String[] strArr, String[] strArr2, String str4, String str5, String str6, JSONObject jSONObject) {
        this(str, str2, str3, strArr, strArr2, str4, str5, str6, jSONObject);
        n(j10);
    }

    public AppInfo(String str, String str2, String str3, String[] strArr, String[] strArr2, String str4, String str5, String str6, JSONObject jSONObject) {
        this.f17639d = str;
        this.f17640e = str2;
        this.f17641f = str3;
        this.f17645j = strArr;
        this.f17646k = strArr2;
        this.f17642g = str4;
        this.f17647l = jSONObject;
        this.f17643h = str5;
        this.f17644i = str6;
    }

    private JSONObject Q() {
        return this.f17647l;
    }

    private boolean T(AppInfo appInfo) {
        String str;
        String str2;
        JSONObject Q = appInfo.Q();
        JSONObject jSONObject = this.f17647l;
        if (jSONObject == null) {
            return Q == null;
        }
        if (Q == null) {
            return false;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                if (!this.f17647l.getString(next).equals(Q.getString(next))) {
                    String str3 = f17636m;
                    a.c(str3, "APIKeys not equal: key " + next + " not equal");
                    return false;
                }
            } catch (JSONException e10) {
                e = e10;
                str = f17636m;
                str2 = "APIKeys not equal: JSONException";
                a.d(str, str2, e);
                return false;
            } catch (ClassCastException e11) {
                e = e11;
                str = f17636m;
                str2 = "APIKeys not equal: ClassCastExceptionException";
                a.d(str, str2, e);
                return false;
            }
        }
        return true;
    }

    public String E() {
        return this.f17643h;
    }

    public String G() {
        return this.f17642g;
    }

    /* renamed from: H */
    public d d(Context context) {
        return d.A(context);
    }

    public String J() {
        return this.f17644i;
    }

    public String[] K() {
        return this.f17646k;
    }

    public String L() {
        return this.f17641f;
    }

    public String S() {
        String w10 = w("ver");
        return w10 != null ? w10 : TerminalMeta.ANDROID;
    }

    public void V(String[] strArr) {
        this.f17645j = strArr;
    }

    public void W(String str) {
        this.f17639d = str;
    }

    public void X(String str) {
        this.f17640e = str;
    }

    public void Y(String str) {
        this.f17643h = str;
    }

    public void Z(String str) {
        this.f17642g = str;
    }

    public void a0(String str) {
        this.f17644i = str;
    }

    public void b0(String[] strArr) {
        this.f17646k = strArr;
    }

    public void c0(String str) {
        this.f17641f = str;
    }

    public void d0(String str) {
        try {
            this.f17647l = new JSONObject(str);
        } catch (JSONException e10) {
            a.d(f17636m, "Payload String not correct JSON.  Setting payload to null", e10);
        }
    }

    public void e0(JSONObject jSONObject) {
        this.f17647l = jSONObject;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AppInfo)) {
            return false;
        }
        AppInfo appInfo = (AppInfo) obj;
        return TextUtils.equals(this.f17639d, appInfo.u()) && TextUtils.equals(this.f17640e, appInfo.v()) && TextUtils.equals(this.f17641f, appInfo.L()) && Arrays.equals(this.f17645j, appInfo.t()) && Arrays.equals(this.f17646k, appInfo.K()) && TextUtils.equals(this.f17642g, appInfo.G()) && TextUtils.equals(this.f17643h, appInfo.E()) && TextUtils.equals(this.f17644i, appInfo.J()) && T(appInfo);
    }

    public ContentValues i(Context context) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = f17637n;
        contentValues.put(strArr[COL_INDEX.APP_FAMILY_ID.colId], this.f17639d);
        contentValues.put(strArr[COL_INDEX.PACKAGE_NAME.colId], this.f17641f);
        contentValues.put(strArr[COL_INDEX.ALLOWED_SCOPES.colId], MAPUtils.n(this.f17645j, f17638o));
        contentValues.put(strArr[COL_INDEX.GRANTED_PERMISSIONS.colId], MAPUtils.n(this.f17646k, f17638o));
        contentValues.put(strArr[COL_INDEX.CLIENT_ID.colId], this.f17642g);
        contentValues.put(strArr[COL_INDEX.APP_VARIANT_ID.colId], this.f17640e);
        contentValues.put(strArr[COL_INDEX.AUTHZ_HOST.colId], this.f17643h);
        contentValues.put(strArr[COL_INDEX.EXCHANGE_HOST.colId], this.f17644i);
        String str = strArr[COL_INDEX.PAYLOAD.colId];
        JSONObject jSONObject = this.f17647l;
        contentValues.put(str, jSONObject != null ? jSONObject.toString() : null);
        return contentValues;
    }

    /* renamed from: p */
    public AppInfo clone() {
        return new AppInfo(f(), this.f17639d, this.f17640e, this.f17641f, this.f17645j, this.f17646k, this.f17642g, this.f17643h, this.f17644i, this.f17647l);
    }

    public String[] s() {
        if (this.f17645j == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.f17645j) {
            if (!c.f(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public String[] t() {
        return this.f17645j;
    }

    public String toString() {
        try {
            return this.f17647l.toString(4);
        } catch (Exception unused) {
            return "{ rowid=" + f() + ", appFamilyId=" + this.f17639d + ", appVariantId=" + this.f17640e + ", packageName=" + this.f17641f + ", allowedScopes=" + Arrays.toString(this.f17645j) + ", grantedPermissions=" + Arrays.toString(this.f17646k) + ", clientId=" + this.f17642g + ", AuthzHost=" + this.f17643h + ", ExchangeHost=" + this.f17644i + " }";
        }
    }

    public String u() {
        return this.f17639d;
    }

    public String v() {
        return this.f17640e;
    }

    public String w(String str) {
        try {
            return this.f17647l.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }
}
