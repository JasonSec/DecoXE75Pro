package com.tplink.tpm5.base;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.nbu.repo.abtest.NbuAbTestIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.alexa.NbuAlexaIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.cvm.NbuCvmIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.homecare.NbuHomeCareIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.isp.NbuProviderIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.matter.NbuMatterIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.notification.NbuNotificationIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.CloudDataStore;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.nbu.https.s;
import com.tplink.tpm5.base.lifecycle.h;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.i0;
import io.reactivex.k0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import mb.c;
import mb.d;
import okhttp3.logging.HttpLoggingInterceptor;

public class e implements AppCloudNetworkService.a {

    /* renamed from: i  reason: collision with root package name */
    private static final String f21619i = "https://";

    /* renamed from: j  reason: collision with root package name */
    private static final String f21620j = "1";

    /* renamed from: a  reason: collision with root package name */
    private String f21621a;

    /* renamed from: b  reason: collision with root package name */
    private String f21622b;

    /* renamed from: c  reason: collision with root package name */
    private final String f21623c;

    /* renamed from: d  reason: collision with root package name */
    private String f21624d;

    /* renamed from: e  reason: collision with root package name */
    private String f21625e;

    /* renamed from: f  reason: collision with root package name */
    private int f21626f;

    /* renamed from: g  reason: collision with root package name */
    private String f21627g;

    /* renamed from: h  reason: collision with root package name */
    private c f21628h;

    private static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final e f21629a = new e();

        private b() {
        }
    }

    private e() {
        this.f21623c = "Android " + Build.VERSION.RELEASE;
    }

    public static boolean k(List<String> list) {
        return list != null && list.contains(s().f21627g);
    }

    public static String p() {
        return com.tplink.tpm5.b.f21596g;
    }

    public static String q() {
        return com.tplink.tpm5.b.D;
    }

    public static String r() {
        return com.tplink.tpm5.b.F;
    }

    public static e s() {
        return b.f21629a;
    }

    public static boolean w(String str) {
        return s().f21627g != null && !s().f21627g.isEmpty() && s().f21627g.equals(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void x(k0 k0Var, Task task) {
        if (task.isSuccessful()) {
            k0Var.onSuccess((String) task.getResult());
        } else {
            k0Var.onError(task.getException());
        }
    }

    public void B(String str) {
        this.f21627g = str;
    }

    public c a() {
        return this.f21628h;
    }

    public String b() {
        try {
            String str = (String) i0.A(new c()).i();
            td.a.A("getCloudPushToken " + str);
            return str;
        } catch (Exception e10) {
            td.a.f("getCloudPushToken " + e10);
            return null;
        }
    }

    public TCAccountBean c() {
        return new TCAccountBean("test@tp-link.net", "test");
    }

    @NonNull
    public List<String> d() {
        return Arrays.asList(com.tplink.tpm5.b.U);
    }

    @Nullable
    public TCAccountBean e() {
        return AppDataStoreDAO.A().D();
    }

    public com.tplink.apps.network.cloud.basic.repo.a f(@NonNull d dVar) {
        return new CloudDataStore(dVar);
    }

    public String l() {
        return this.f21624d;
    }

    public String m() {
        return this.f21621a;
    }

    public String n() {
        return this.f21625e;
    }

    public int o() {
        return this.f21626f;
    }

    public String t() {
        return this.f21623c;
    }

    public String u() {
        return this.f21622b;
    }

    public void v(Context context) {
        h.a(context);
        this.f21626f = PlatformUtils.k(context);
        c.L(true, new d(), HttpLoggingInterceptor.Level.BODY);
        c cVar = new c();
        this.f21628h = cVar;
        String r10 = ExtensionsKt.r(context);
        this.f21622b = r10;
        cVar.V(r10);
        c cVar2 = this.f21628h;
        this.f21621a = com.tplink.tpm5.b.f21605p;
        cVar2.D(com.tplink.tpm5.b.f21605p);
        c cVar3 = this.f21628h;
        String m10 = PlatformUtils.m(context);
        this.f21625e = m10;
        cVar3.F(m10);
        c cVar4 = this.f21628h;
        String packageName = context.getPackageName();
        this.f21624d = packageName;
        cVar4.E(packageName);
        this.f21628h.N(com.tplink.tpm5.b.f21607r);
        this.f21628h.Q(PlatformUtils.e(context));
        this.f21628h.O(Locale.getDefault().toString());
        this.f21628h.C(com.tplink.tpm5.b.f21603n);
        this.f21628h.U(com.tplink.tpm5.b.f21608s);
        this.f21628h.G("TPLINK");
        this.f21628h.H(Collections.singletonList(com.tplink.tpm5.b.f21606q));
        this.f21628h.P(ExtensionsKt.p());
        this.f21628h.X(ExtensionsKt.j());
        this.f21628h.W("1");
        this.f21628h.R(this.f21623c);
        this.f21628h.I("app_version_code", Integer.valueOf(this.f21626f));
        this.f21628h.I(s.f57412k, com.tplink.tpm5.b.J);
        this.f21628h.I(s.f57413l, com.tplink.tpm5.b.M);
        this.f21628h.I(s.f57414m, com.tplink.tpm5.b.L);
        this.f21628h.I(s.f57415n, "Deco");
        this.f21628h.I(NbuCvmIntegratedRepository.f43943l, id.a.f67024u);
        this.f21628h.J(id.a.f67020q.replace("https://", ""), new Pair("", 0L));
        this.f21628h.J(id.a.f67018o.replace("https://", ""), new Pair("", 0L));
        this.f21628h.J(id.a.f67022s.replace("https://", ""), new Pair("", 0L));
        this.f21628h.J(id.a.f67015l.replace("https://", ""), new Pair("", 0L));
        this.f21628h.J(id.a.f67008e.replace("https://", ""), new Pair("", 0L));
        this.f21628h.J(id.a.f67010g.replace("https://", ""), new Pair("", 0L));
        this.f21628h.J(id.a.f67023t.replace("https://", ""), new Pair("", 0L));
        this.f21628h.J(id.a.f67016m.replace("https://", ""), new Pair("", 0L));
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("*.tplinknbu.com", "sha256/1aRdjLcdKmZ5w7j8FqmNMee/emL17odWBLKhAnOEbmg="));
        arrayList.add(new Pair("*.tplinknbu.com", "sha256/4H6OXny7MqJPbCOTpHyS0fSSUeHk/I5nKbIyuQwnfsA="));
        arrayList.add(new Pair("*.tplinknbu.com", "sha256/r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E="));
        arrayList.add(new Pair("*.tplinkcloud.com", "sha256/hAHh3ODubSpeYae2zl9Pr1Q7dfzqgrk9H++q9r3Qg20="));
        arrayList.add(new Pair("*.tplinkcloud.com", "sha256/FWN0bUK+G5UtW1TnZEs2o7RvMbuwcVO5Dv69SGU/xwQ="));
        arrayList.add(new Pair("*.tplinkcloud.com", "sha256/esp3Rf3jZTN/NshwLAi/Yv76ZLtGJYHByPCPpCDc2Kg="));
        hashMap.put(s.f57416o, arrayList);
        this.f21628h.S(hashMap);
        this.f21628h.I("nbu_home_care_cloud_url", id.a.f67020q);
        this.f21628h.I(NbuBillingIntegratedRepository.f44049r, id.a.f67018o);
        this.f21628h.I(NbuAlexaIntegratedRepository.f43869i, id.a.f67015l);
        this.f21628h.I("nbu_home_care_cloud_url", id.a.f67020q);
        this.f21628h.I(NbuHomeCareIntegratedRepository.f43961m, id.a.f67019p);
        this.f21628h.I(NbuProviderIntegratedRepository.f43992n, id.a.f67017n);
        this.f21628h.I(NbuMatterIntegratedRepository.f44023h, id.a.f67010g);
        this.f21628h.I(NbuNotificationIntegratedRepository.f44029j, id.a.f67022s);
        this.f21628h.I("nbu_router_server_cloud_url", id.a.f67023t);
        this.f21628h.I("nbu_router_server_cloud_url", id.a.f67023t);
        this.f21628h.I(NbuAbTestIntegratedRepository.f43832l, id.a.f67011h);
        this.f21628h.I(NbuCvmIntegratedRepository.f43942k, id.a.f67016m);
        AppCloudNetworkService.n(this);
    }
}
