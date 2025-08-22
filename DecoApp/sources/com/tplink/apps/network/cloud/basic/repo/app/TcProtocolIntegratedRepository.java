package com.tplink.apps.network.cloud.basic.repo.app;

import com.tplink.apps.network.cloud.basic.repo.AbstractCloudStoreRepository;
import com.tplink.cloud.bean.protocol.params.HelloCloudParams;
import gm.l;
import gm.p;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import lb.q;
import mb.c;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0001(B\u0017\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\u0010\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\tJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00030\u00030\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006)"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/app/TcProtocolIntegratedRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/AbstractCloudStoreRepository;", "Lio/reactivex/z;", "", "Z2", "L2", "", "pingAddress", "M2", "", "P2", "appVersion", "Lkotlin/d1;", "Y2", "T2", "I2", "Llb/q;", "b", "Llb/q;", "mProtocolApi", "Lcom/tplink/cloud/bean/protocol/params/HelloCloudParams;", "c", "Lcom/tplink/cloud/bean/protocol/params/HelloCloudParams;", "mHelloCloudParams", "Lio/reactivex/subjects/a;", "kotlin.jvm.PlatformType", "d", "Lio/reactivex/subjects/a;", "mHelloCloudStatusSubject", "Lio/reactivex/disposables/a;", "e", "Lio/reactivex/disposables/a;", "mCompositeDisposable", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "f", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class TcProtocolIntegratedRepository extends AbstractCloudStoreRepository {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f43722f = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f43723g = "114.114.114.114";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f43724h = "8.8.8.8";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f43725i = "before_update_app_version";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final q f43726b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final HelloCloudParams f43727c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final io.reactivex.subjects.a<Boolean> f43728d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final io.reactivex.disposables.a f43729e = new io.reactivex.disposables.a();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/app/TcProtocolIntegratedRepository$a;", "", "", "CONNECTIVITY_PING_HOST_1", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getCONNECTIVITY_PING_HOST_1$annotations", "()V", "CONNECTIVITY_PING_HOST_2", "e", "getCONNECTIVITY_PING_HOST_2$annotations", "BEFORE_UPDATE_APP_VERSION", "a", "getBEFORE_UPDATE_APP_VERSION$annotations", "<init>", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void b() {
        }

        @JvmStatic
        public static /* synthetic */ void d() {
        }

        @JvmStatic
        public static /* synthetic */ void f() {
        }

        @NotNull
        public final String a() {
            return TcProtocolIntegratedRepository.f43725i;
        }

        @NotNull
        public final String c() {
            return TcProtocolIntegratedRepository.f43723g;
        }

        @NotNull
        public final String e() {
            return TcProtocolIntegratedRepository.f43724h;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TcProtocolIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudStore");
        io.reactivex.subjects.a<Boolean> l10 = io.reactivex.subjects.a.l();
        f0.o(l10, "create<Boolean>()");
        this.f43728d = l10;
        c i10 = dVar.i();
        HelloCloudParams helloCloudParams = new HelloCloudParams();
        this.f43727c = helloCloudParams;
        helloCloudParams.setTerminalUUID(i10.v());
        helloCloudParams.setTcspVer("1.1");
        helloCloudParams.setAppType(i10.d());
        helloCloudParams.setAppPackageName(i10.e());
        Object m10 = dVar.h().m(q.class);
        f0.o(m10, "accountContext.cloudClie…rotocolV2Api::class.java)");
        this.f43726b = (q) m10;
        T2().subscribeOn(b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public static final Integer J2(TcProtocolIntegratedRepository tcProtocolIntegratedRepository) {
        f0.p(tcProtocolIntegratedRepository, "this$0");
        Boolean n10 = tcProtocolIntegratedRepository.f43728d.n();
        return Integer.valueOf(n10 == null ? Integer.MIN_VALUE : n10.booleanValue() ? Integer.MAX_VALUE : 0);
    }

    /* access modifiers changed from: private */
    public static final e0 K2(TcProtocolIntegratedRepository tcProtocolIntegratedRepository, int i10) {
        f0.p(tcProtocolIntegratedRepository, "this$0");
        if (i10 == Integer.MIN_VALUE) {
            return z.merge(tcProtocolIntegratedRepository.Z2(), tcProtocolIntegratedRepository.L2()).take(1);
        }
        if (i10 != Integer.MAX_VALUE) {
            if (tcProtocolIntegratedRepository.f43729e.g() <= 0) {
                tcProtocolIntegratedRepository.T2().subscribeOn(b.d()).subscribe();
            }
            return tcProtocolIntegratedRepository.L2();
        }
        if (tcProtocolIntegratedRepository.f43729e.g() <= 0) {
            tcProtocolIntegratedRepository.T2().subscribeOn(b.d()).subscribe();
        }
        return z.just(Boolean.TRUE);
    }

    private final z<Boolean> L2() {
        return z.zip(M2(f43723g), M2(f43724h), new c(TcProtocolIntegratedRepository$checkNetworkConnectivityByPing$1.f43730a));
    }

    private final z<Boolean> M2(String str) {
        z<Boolean> subscribeOn = z.fromCallable(new j(str)).onErrorReturnItem(Boolean.FALSE).subscribeOn(b.d());
        f0.o(subscribeOn, "fromCallable {\n         …scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final Boolean N2(p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return (Boolean) pVar.invoke(obj, obj2);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0063, code lost:
        if (kotlin.text.StringsKt__StringsKt.V2(r5, "100% packet loss", false, 2, (java.lang.Object) null) == false) goto L_0x0067;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Boolean O2(java.lang.String r5) {
        /*
            if (r5 != 0) goto L_0x0005
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L_0x0005:
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "ping -c 3 -i 0.5 -w 3 "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.Process r5 = r0.exec(r5)
            java.io.InputStream r5 = r5.getInputStream()
            if (r5 != 0) goto L_0x0027
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L_0x0027:
            java.io.BufferedReader r0 = new java.io.BufferedReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            r1.<init>(r5)
            r0.<init>(r1)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L_0x0036:
            java.lang.String r1 = r0.readLine()
            if (r1 == 0) goto L_0x0045
            r5.append(r1)
            java.lang.String r1 = "\n"
            r5.append(r1)
            goto L_0x0036
        L_0x0045:
            int r0 = r5.length()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L_0x004f
            r0 = r1
            goto L_0x0050
        L_0x004f:
            r0 = r2
        L_0x0050:
            if (r0 == 0) goto L_0x0066
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "stringBuilder.toString()"
            kotlin.jvm.internal.f0.o(r5, r0)
            r0 = 2
            r3 = 0
            java.lang.String r4 = "100% packet loss"
            boolean r5 = kotlin.text.StringsKt__StringsKt.V2(r5, r4, r2, r0, r3)
            if (r5 != 0) goto L_0x0066
            goto L_0x0067
        L_0x0066:
            r1 = r2
        L_0x0067:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.app.TcProtocolIntegratedRepository.O2(java.lang.String):java.lang.Boolean");
    }

    @NotNull
    public static final String Q2() {
        return f43722f.a();
    }

    @NotNull
    public static final String R2() {
        return f43722f.c();
    }

    @NotNull
    public static final String S2() {
        return f43722f.e();
    }

    /* access modifiers changed from: private */
    public static final Boolean U2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void V2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void W2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X2(TcProtocolIntegratedRepository tcProtocolIntegratedRepository) {
        f0.p(tcProtocolIntegratedRepository, "this$0");
        tcProtocolIntegratedRepository.f43729e.e();
    }

    private final z<Boolean> Z2() {
        return this.f43728d.take(1);
    }

    @NotNull
    public final z<Boolean> I2() {
        z<Boolean> flatMap = z.fromCallable(new h(this)).flatMap(new i(this));
        f0.o(flatMap, "fromCallable {\n         …tivityByPing()\n        })");
        return flatMap;
    }

    public final int P2() {
        Integer num = (Integer) q2(f43725i, 0);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @NotNull
    public final z<Boolean> T2() {
        z<R> doFinally = this.f43726b.a(this.f43727c).map(new d(TcProtocolIntegratedRepository$helloCloud$1.f43731a)).onErrorReturnItem(Boolean.FALSE).doOnSubscribe(new e(new TcProtocolIntegratedRepository$helloCloud$2(this))).doOnNext(new f(new TcProtocolIntegratedRepository$helloCloud$3(this))).doFinally(new g(this));
        f0.o(doFinally, "fun helloCloud(): Observ…isposable.clear() }\n    }");
        return doFinally;
    }

    public final void Y2(int i10) {
        u2(f43725i, Integer.valueOf(i10));
    }
}
