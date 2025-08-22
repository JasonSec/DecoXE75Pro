package com.tplink.libtpanalytics.net;

import android.content.Context;
import com.google.gson.Gson;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.AppServiceUrlBean;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.params.DataCollectRequestParams;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpanalytics.utils.l;
import io.reactivex.e0;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import lb.u;
import ol.o;
import ol.r;

public class TPCloudManager extends com.tplink.cloud.repository.e {

    /* renamed from: f  reason: collision with root package name */
    private static final Gson f55232f = new com.google.gson.d().e().d();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final AtomicBoolean f55233g = new AtomicBoolean(false);
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final io.reactivex.subjects.c<Boolean> f55234h = PublishSubject.l();

    /* renamed from: a  reason: collision with root package name */
    private final u f55235a;

    /* renamed from: b  reason: collision with root package name */
    private qc.c f55236b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Context f55237c;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicInteger f55238d = new AtomicInteger(0);

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f55239e = false;

    class a implements o<Throwable, e0<? extends CloudResult>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f55240a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ DataCollectRequestParams f55241b;

        a(String str, DataCollectRequestParams dataCollectRequestParams) {
            this.f55240a = str;
            this.f55241b = dataCollectRequestParams;
        }

        /* renamed from: a */
        public e0<CloudResult> apply(Throwable th2) throws Exception {
            if (!(th2 instanceof CloudException) || ((CloudException) th2).getErrCode() != -20212) {
                return z.error(th2);
            }
            l.y(TPCloudManager.this.f55237c).E(this.f55240a, "");
            return TPCloudManager.this.w2(this.f55240a, this.f55241b);
        }
    }

    class b implements o<Boolean, e0<? extends String>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f55243a;

        b(String str) {
            this.f55243a = str;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
            r2 = com.tplink.libtpanalytics.utils.l.y(com.tplink.libtpanalytics.net.TPCloudManager.l2(r1.f55244b)).w(r1.f55243a);
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public io.reactivex.e0<? extends java.lang.String> apply(java.lang.Boolean r2) throws java.lang.Exception {
            /*
                r1 = this;
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L_0x0023
                com.tplink.libtpanalytics.net.TPCloudManager r2 = com.tplink.libtpanalytics.net.TPCloudManager.this
                android.content.Context r2 = r2.f55237c
                com.tplink.libtpanalytics.utils.l r2 = com.tplink.libtpanalytics.utils.l.y(r2)
                java.lang.String r0 = r1.f55243a
                java.lang.String r2 = r2.w(r0)
                if (r2 == 0) goto L_0x0023
                boolean r0 = r2.isEmpty()
                if (r0 != 0) goto L_0x0023
                io.reactivex.z r2 = io.reactivex.z.just(r2)
                return r2
            L_0x0023:
                java.lang.Exception r2 = new java.lang.Exception
                java.lang.String r0 = "get IAC service url failed"
                r2.<init>(r0)
                io.reactivex.z r2 = io.reactivex.z.error((java.lang.Throwable) r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpanalytics.net.TPCloudManager.b.apply(java.lang.Boolean):io.reactivex.e0");
        }
    }

    class c implements r<Boolean> {
        c() {
        }

        /* renamed from: a */
        public boolean test(Boolean bool) throws Exception {
            return bool.booleanValue();
        }
    }

    class d implements ol.a {
        d() {
        }

        public void run() throws Exception {
            TPCloudManager.f55234h.onNext(Boolean.TRUE);
            TPCloudManager.f55233g.set(false);
        }
    }

    class e implements ol.g<Throwable> {
        e() {
        }

        /* renamed from: a */
        public void accept(Throwable th2) throws Exception {
            TPCloudManager.f55234h.onNext(Boolean.FALSE);
        }
    }

    class f implements o<String, String> {
        f() {
        }

        /* renamed from: a */
        public String apply(String str) throws Exception {
            TPCloudManager.f55234h.onNext(Boolean.TRUE);
            return str;
        }
    }

    class g implements o<CloudResult<AppServiceUrlListResult>, e0<String>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f55249a;

        g(String str) {
            this.f55249a = str;
        }

        /* renamed from: a */
        public e0<String> apply(CloudResult<AppServiceUrlListResult> cloudResult) throws Exception {
            String str;
            AppServiceUrlBean appServiceUrlBean;
            if (cloudResult == null || cloudResult.getResult() == null || cloudResult.getResult().getServiceList() == null || cloudResult.getResult().getServiceList().isEmpty() || (appServiceUrlBean = cloudResult.getResult().getServiceList().get(0)) == null || appServiceUrlBean.getServiceUrl() == null) {
                str = "";
            } else {
                str = appServiceUrlBean.getServiceUrl();
                l.y(TPCloudManager.this.f55237c).E(this.f55249a, str);
            }
            return z.just(str);
        }
    }

    public TPCloudManager(mb.d dVar) {
        super(dVar);
        this.f55235a = (u) dVar.h().m(u.class);
    }

    private z<String> q2(String str) {
        AppServiceUrlParams appServiceUrlParams = new AppServiceUrlParams();
        appServiceUrlParams.setServiceIds(Collections.singletonList(com.tplink.libtpanalytics.core.f.f55193y));
        appServiceUrlParams.setAccountId(str);
        return this.f55235a.m(this.mAccountContext.g(), appServiceUrlParams).flatMap(new g(str));
    }

    private String r2(DataCollectRequestParams dataCollectRequestParams) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(System.currentTimeMillis() / 1000);
        String str2 = "";
        sb2.append(str2);
        String sb3 = sb2.toString();
        String str3 = this.f55238d.getAndAdd(1) + str2;
        try {
            str = com.tplink.libtpanalytics.utils.encrypt.c.h(f55232f.z(dataCollectRequestParams));
        } catch (Exception e10) {
            e10.printStackTrace();
            str = str2;
        }
        try {
            str2 = com.tplink.libtpanalytics.utils.encrypt.b.a(str + "\n" + sb3 + "\n" + str3 + "\n" + com.tplink.libtpanalytics.core.f.f55173e, this.f55236b.m());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return "Id=" + str3 + ",TimeStamp=" + sb3 + ",AccessKey=" + this.f55236b.b() + ",Signature=" + str2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 t2(String str, DataCollectRequestParams dataCollectRequestParams, String str2) throws Exception {
        if (str == null) {
            str = "";
        }
        dataCollectRequestParams.setAccountId(str);
        return this.f55235a.j(str2, r2(dataCollectRequestParams), dataCollectRequestParams);
    }

    private z<String> u2(String str) {
        AtomicBoolean atomicBoolean = f55233g;
        if (atomicBoolean.get()) {
            return f55234h.take(1).filter(new c()).take(1).flatMap(new b(str));
        }
        atomicBoolean.set(true);
        return q2(str).map(new f()).doOnError(new e()).doFinally(new d());
    }

    /* access modifiers changed from: private */
    public z<CloudResult> w2(String str, DataCollectRequestParams dataCollectRequestParams) {
        return p2(str).flatMap(new a(this, str, dataCollectRequestParams));
    }

    public z<String> p2(String str) {
        if (str == null || str.isEmpty()) {
            return z.just(this.f55236b.f());
        }
        String w10 = l.y(this.f55237c).w(str);
        return (w10 == null || w10.isEmpty()) ? u2(str) : z.just(w10);
    }

    public void s2(qc.c cVar, Context context) {
        if (!this.f55239e) {
            this.f55236b = cVar;
            this.f55239e = true;
            this.f55237c = context;
        }
    }

    public z<CloudResult> v2(DataCollectRequestParams dataCollectRequestParams, String str) {
        return w2(str, dataCollectRequestParams).onErrorResumeNext(new a(str, dataCollectRequestParams));
    }
}
