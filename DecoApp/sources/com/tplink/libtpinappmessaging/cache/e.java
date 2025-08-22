package com.tplink.libtpinappmessaging.cache;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import com.tplink.libtpinappmessaging.utils.f;
import com.tplink.libtpinappmessaging.utils.j;
import com.tplink.libtpinappmessaging.utils.k;
import dd.g;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class e implements g {

    /* renamed from: d  reason: collision with root package name */
    private static final String f55361d = g.class.getSimpleName();

    /* renamed from: e  reason: collision with root package name */
    private static final String f55362e = "tp_iam_account_id";

    /* renamed from: f  reason: collision with root package name */
    private static final String f55363f = "tp_iam_resources_map";

    /* renamed from: g  reason: collision with root package name */
    private static final String f55364g = "tp_iam_splash_resources_map";

    /* renamed from: h  reason: collision with root package name */
    private static final String f55365h = "tp_iam_banner_version_map";

    /* renamed from: i  reason: collision with root package name */
    private static final String f55366i = "tp_iam_other_message_showed_map";

    /* renamed from: j  reason: collision with root package name */
    private static final String f55367j = "tpIamCacheDirectory";

    /* renamed from: k  reason: collision with root package name */
    private static final String f55368k = "tpIam";

    /* renamed from: l  reason: collision with root package name */
    private static final String f55369l = "tasks";

    /* renamed from: m  reason: collision with root package name */
    private static final String f55370m = "tp_iam_server_url_key";

    /* renamed from: n  reason: collision with root package name */
    private static final String f55371n = "tp_token_info_key";

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f55372a;

    /* renamed from: b  reason: collision with root package name */
    private final String f55373b;

    /* renamed from: c  reason: collision with root package name */
    private final String f55374c;

    class a extends com.google.gson.reflect.a<HashMap<String, String>> {
        a() {
        }
    }

    class b extends com.google.gson.reflect.a<HashMap<String, String>> {
        b() {
        }
    }

    class c extends com.google.gson.reflect.a<HashMap<String, Integer>> {
        c() {
        }
    }

    class d extends com.google.gson.reflect.a<HashMap<String, Integer>> {
        d() {
        }
    }

    public e(Application application, String str, String str2) {
        this.f55372a = application.getSharedPreferences("tp_iam_sp", 0);
        this.f55373b = str;
        this.f55374c = str2;
        k.e(application);
        x();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(String str) {
        String str2 = this.f55374c + File.separator + str;
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        j.b(f55361d + " delete \n[file]:" + str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(String str) {
        String str2 = this.f55373b + File.separator + str;
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        j.b(f55361d + " delete \n[file]:" + str2);
    }

    private void x() {
        File file = new File(this.f55373b);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(this.f55374c);
        if (!file2.exists()) {
            file2.mkdir();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() {
        com.tplink.libtpinappmessaging.utils.e.a(this.f55374c + File.separator);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() {
        com.tplink.libtpinappmessaging.utils.e.a(this.f55373b + File.separator);
    }

    public String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f55372a;
        String string = sharedPreferences.getString(str + str2, "");
        if (!string.isEmpty()) {
            String[] split = string.split("\\|");
            if (split.length == 2 && !split[1].isEmpty()) {
                if (!com.tplink.libtpinappmessaging.utils.d.b(split[1], com.tplink.libtpinappmessaging.utils.d.a(), 7)) {
                    return split[0];
                }
                j.b("cached url is expired");
                return "";
            }
        }
        return "";
    }

    public void b() {
        cd.a.a().execute(new a(this));
    }

    public void c(String str) {
        cd.a.a().execute(new c(this, str));
    }

    public void clear(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                k.j(f55367j, f55368k, f55363f);
                k.j(f55367j, f55368k, f55369l + str);
            }
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
            e10.printStackTrace();
        }
        SharedPreferences.Editor edit = this.f55372a.edit();
        String string = this.f55372a.getString(f55370m, "");
        if (!string.isEmpty()) {
            edit.remove(string);
            edit.remove(f55370m);
        }
        edit.apply();
    }

    public void d(Map<String, Integer> map) {
        try {
            String z10 = f.f55640a.z(map);
            j.b(f55361d + " saveBannerVersionsMap \n[resMapString]:" + z10);
            SharedPreferences.Editor edit = this.f55372a.edit();
            edit.putString(f55365h, z10);
            edit.apply();
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
        }
    }

    public Map<String, Integer> e() {
        try {
            String string = this.f55372a.getString(f55366i, "");
            if (TextUtils.isEmpty(string)) {
                return new HashMap();
            }
            Map<String, Integer> map = (Map) f.f55640a.o(string, new d().getType());
            j.b(f55361d + " getOtherMessageShowedMap \n[resMapString]:" + map);
            return map;
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
            return new HashMap();
        }
    }

    public void f(Map<String, String> map) {
        try {
            String z10 = f.f55640a.z(map);
            j.b(f55361d + " saveResourcesMap \n[resMapString]:" + z10);
            SharedPreferences.Editor edit = this.f55372a.edit();
            edit.putString(f55363f, z10);
            edit.apply();
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
        }
    }

    public Map<String, String> g() {
        try {
            String string = this.f55372a.getString(f55364g, "");
            if (TextUtils.isEmpty(string)) {
                return new HashMap();
            }
            Map<String, String> map = (Map) f.f55640a.o(string, new b().getType());
            j.b(f55361d + " getSplashResourcesMap \n[resMapString]:" + map);
            return map;
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
            return new HashMap();
        }
    }

    public String getAccountId() {
        try {
            String str = (String) k.a(f55367j, f55368k, f55362e);
            j.b(f55361d + " getAccountId: " + str);
            return str;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public Map<String, String> h() {
        try {
            String string = this.f55372a.getString(f55363f, "");
            if (TextUtils.isEmpty(string)) {
                return new HashMap();
            }
            Map<String, String> map = (Map) f.f55640a.o(string, new a().getType());
            j.b(f55361d + " getResourcesMap \n[resMapString]:" + map);
            return map;
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
            return new HashMap();
        }
    }

    public void i(String str) {
        try {
            j.b(f55361d + " saveAccountId: " + str);
            k.l(f55367j, str, f55368k, f55362e);
        } catch (Exception e10) {
            e10.printStackTrace();
            j.a(Log.getStackTraceString(e10));
        }
    }

    public TokenInfo j(String str, String str2) {
        try {
            TokenInfo tokenInfo = (TokenInfo) k.a(f55367j, f55368k, f55371n + str + str2);
            return tokenInfo == null ? new TokenInfo() : tokenInfo;
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
            return new TokenInfo();
        }
    }

    public Map<String, Integer> k() {
        try {
            String string = this.f55372a.getString(f55365h, "");
            if (TextUtils.isEmpty(string)) {
                return new HashMap();
            }
            Map<String, Integer> map = (Map) f.f55640a.o(string, new c().getType());
            j.b(f55361d + " getBannerVersionMap \n[resMapString]:" + map);
            return map;
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
            return new HashMap();
        }
    }

    public void l(String str) {
        cd.a.a().execute(new d(this, str));
    }

    public void m() {
        cd.a.a().execute(new b(this));
    }

    public void n(Map<String, String> map) {
        try {
            String z10 = f.f55640a.z(map);
            j.b(f55361d + " saveSplashResourcesMap \n[resMapString]:" + z10);
            SharedPreferences.Editor edit = this.f55372a.edit();
            edit.putString(f55364g, z10);
            edit.apply();
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
        }
    }

    public void o(Map<String, Integer> map) {
        try {
            String z10 = f.f55640a.z(map);
            j.b(f55361d + " saveOtherMessageShowedMap \n[resMapString]:" + z10);
            SharedPreferences.Editor edit = this.f55372a.edit();
            edit.putString(f55366i, z10);
            edit.apply();
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
        }
    }

    @Nullable
    public MaterialsResult p(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            MaterialsResult materialsResult = (MaterialsResult) k.b(f55367j, f55368k, f55369l + str, MaterialsResult.class);
            j.b(f55361d + " getCacheSplashMaterialsTask: " + f.f55640a.z(materialsResult));
            return materialsResult;
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
            e10.printStackTrace();
            return null;
        }
    }

    public void q(String str, MaterialsResult materialsResult) {
        if (!TextUtils.isEmpty(str) && materialsResult != null) {
            try {
                j.b(f55361d + " saveSplashMaterialsTask: " + f.f55640a.z(materialsResult));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(f55369l);
                sb2.append(str);
                k.m(f55367j, materialsResult, f55368k, sb2.toString());
            } catch (Exception e10) {
                j.a(Log.getStackTraceString(e10));
                e10.printStackTrace();
            }
        }
    }

    public void r(String str, String str2, String str3) {
        SharedPreferences.Editor edit = this.f55372a.edit();
        String str4 = str3 + com.amazon.identity.auth.device.datastore.a.f17691i + com.tplink.libtpinappmessaging.utils.d.a();
        String string = this.f55372a.getString(f55370m, "");
        String str5 = str + str2;
        if (!string.isEmpty() && !string.equals(str5)) {
            edit.remove(string);
        }
        edit.putString(f55370m, str + str2);
        edit.putString(str5, str4);
        edit.apply();
    }

    public void s(String str, String str2, TokenInfo tokenInfo) {
        try {
            k.l(f55367j, tokenInfo, f55368k, f55371n + str + str2);
        } catch (Exception e10) {
            j.a(Log.getStackTraceString(e10));
        }
    }
}
