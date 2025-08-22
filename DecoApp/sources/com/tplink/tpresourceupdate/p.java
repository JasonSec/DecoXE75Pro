package com.tplink.tpresourceupdate;

import android.os.Build;
import com.google.gson.Gson;
import com.google.gson.k;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiMostUsedFragment;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.cloud.bean.ota.params.AppResourceParams;
import com.tplink.cloud.bean.ota.result.AppResourceInfo;
import com.tplink.cloud.bean.ota.result.AppResourceResult;
import com.tplink.cloud.bean.ota.result.OtaResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.tpresourceupdate.packageinstall.c;
import com.tplink.tpresourceupdate.utils.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import lb.m;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qk.b;
import qk.d;

@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010$\u001a\u00020!\u0012\u0006\u0010(\u001a\u00020%\u0012\u0006\u0010,\u001a\u00020)¢\u0006\u0004\bQ\u0010RJ\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002J \u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0012\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002J\u0016\u0010\u0019\u001a\u00020\u00182\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u001c\u0010\u001d\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001bJ\u000e\u0010 \u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001bR\u0014\u0010$\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0013058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r058\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001b0;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER8\u0010L\u001a&\u0012\f\u0012\n H*\u0004\u0018\u00010\u00030\u0003 H*\u0012\u0012\f\u0012\n H*\u0004\u0018\u00010\u00030\u0003\u0018\u00010I0G8\u0002X\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006S"}, d2 = {"Lcom/tplink/tpresourceupdate/p;", "", "", "", "packageNameList", "Lpk/b;", "resultListener", "Lkotlin/d1;", "s", "packageName", "Lpk/d;", "ur", "y", "Lqk/b;", "progress", "", "isSuccess", "errMsg", "B", "Lcom/tplink/cloud/bean/ota/result/AppResourceInfo;", "versionInfo", "Lcom/google/gson/k;", "w", "v", "Lcom/tplink/cloud/bean/ota/params/AppResourceParams;", "x", "A", "Lpk/c;", "updateListener", "r", "callback", "q", "z", "Lcom/tplink/tpresourceupdate/e;", "a", "Lcom/tplink/tpresourceupdate/e;", "ruContext", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "b", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "mResourceConfigManager", "Lcom/tplink/tpresourceupdate/eventreport/a;", "c", "Lcom/tplink/tpresourceupdate/eventreport/a;", "mResourceEventReporter", "Lcom/tplink/tpresourceupdate/packageinstall/c;", "d", "Lcom/tplink/tpresourceupdate/packageinstall/c;", "mPackageInstallManager", "Lqk/d;", "e", "Lqk/d;", "mDownloadManager", "Ljava/util/concurrent/ConcurrentHashMap;", "f", "Ljava/util/concurrent/ConcurrentHashMap;", "mVersionInfoMap", "g", "mDownloadProgressMap", "Ljava/util/concurrent/CopyOnWriteArrayList;", "h", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mUpdateListeners", "", "i", "I", "mUpdatePackageAllSize", "Llb/m;", "j", "Llb/m;", "mOtaApi", "", "kotlin.jvm.PlatformType", "", "k", "Ljava/util/Set;", "onUpdatingPackageNames", "Ljava/lang/Object;", "l", "Ljava/lang/Object;", "lock", "<init>", "(Lcom/tplink/tpresourceupdate/e;Lcom/tplink/tpresourceupdate/resourceconfig/a;Lcom/tplink/tpresourceupdate/eventreport/a;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class p {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final e f80036a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.tplink.tpresourceupdate.resourceconfig.a f80037b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final com.tplink.tpresourceupdate.eventreport.a f80038c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final c f80039d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final d f80040e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final ConcurrentHashMap<String, AppResourceInfo> f80041f = new ConcurrentHashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final ConcurrentHashMap<String, b> f80042g = new ConcurrentHashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final CopyOnWriteArrayList<pk.c> f80043h = new CopyOnWriteArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f80044i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final m f80045j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final Set<String> f80046k = Collections.synchronizedSet(new LinkedHashSet());
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final Object f80047l = new Object();

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J \u0010\n\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/tpresourceupdate/p$a", "Lpk/b;", "", "Lpk/a;", "urList", "Lkotlin/d1;", "a", "", "packageNameList", "errorMsg", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements pk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f80048a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<List<String>> f80049b;

        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J(\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0010"}, d2 = {"com/tplink/tpresourceupdate/p$a$a", "Lqk/a;", "", "packageName", "Lqk/b;", "progress", "Lkotlin/d1;", "c", "", "throwable", "", "isResumed", "", "avgBytesPerMs", "a", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
        /* renamed from: com.tplink.tpresourceupdate.p$a$a  reason: collision with other inner class name */
        public static final class C0524a implements qk.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ p f80050a;

            @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/tpresourceupdate/p$a$a$a", "Lcom/tplink/tpresourceupdate/packageinstall/b;", "Lkotlin/d1;", "a", "", "errCode", "", "errMsg", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
            /* renamed from: com.tplink.tpresourceupdate.p$a$a$a  reason: collision with other inner class name */
            public static final class C0525a implements com.tplink.tpresourceupdate.packageinstall.b {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ p f80051a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ String f80052b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ b f80053c;

                C0525a(p pVar, String str, b bVar) {
                    this.f80051a = pVar;
                    this.f80052b = str;
                    this.f80053c = bVar;
                }

                public void a() {
                    this.f80051a.f80046k.remove(this.f80052b);
                    this.f80051a.B(this.f80053c, true, "");
                }

                public void b(int i10, @NotNull String str) {
                    f0.p(str, "errMsg");
                    this.f80051a.f80046k.remove(this.f80052b);
                    this.f80051a.B(this.f80053c, false, str);
                }
            }

            C0524a(p pVar) {
                this.f80050a = pVar;
            }

            public void a(@NotNull String str, @NotNull Throwable th2, boolean z10, double d10) {
                f0.p(str, "packageName");
                f0.p(th2, "throwable");
                e.f80154a.b(th2);
                this.f80050a.y(str, new pk.d(str, false, th2.getMessage() + ""));
                this.f80050a.f80046k.remove(str);
                this.f80050a.f80038c.d(str, z10, d10, th2.getMessage());
            }

            public void b(@NotNull String str, @NotNull b bVar) {
                f0.p(str, "packageName");
                f0.p(bVar, "progress");
                if (bVar.k()) {
                    this.f80050a.f80039d.i(new C0525a(this.f80050a, str, bVar), bVar.j(), bVar.i());
                }
            }

            public void c(@NotNull String str, @NotNull b bVar) {
                f0.p(str, "packageName");
                f0.p(bVar, "progress");
                if (this.f80050a.f80042g.contains(str)) {
                    b bVar2 = (b) this.f80050a.f80042g.get(str);
                    if (bVar2 != null) {
                        bVar2.l(bVar.g());
                    }
                } else {
                    this.f80050a.f80042g.put(str, bVar);
                }
                Iterator it2 = this.f80050a.f80043h.iterator();
                while (it2.hasNext()) {
                    ((pk.c) it2.next()).a(this.f80050a.f80042g);
                }
            }
        }

        a(p pVar, Ref.ObjectRef<List<String>> objectRef) {
            this.f80048a = pVar;
            this.f80049b = objectRef;
        }

        public void a(@NotNull List<pk.a> list) {
            f0.p(list, "urList");
            ConcurrentHashMap k10 = this.f80048a.f80041f;
            Ref.ObjectRef<List<String>> objectRef = this.f80049b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : k10.entrySet()) {
                if (((List) objectRef.element).contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            List Q5 = CollectionsKt___CollectionsKt.Q5(linkedHashMap.values());
            p pVar = this.f80048a;
            pVar.f80044i = pVar.f80044i + Q5.size();
            this.f80048a.f80040e.c(com.tplink.tpresourceupdate.utils.d.f80153a.x(this.f80048a.f80036a.x()), Q5, new C0524a(this.f80048a));
        }

        public void b(@NotNull List<String> list, @Nullable String str) {
            f0.p(list, "packageNameList");
            e.a aVar = e.f80154a;
            aVar.a("-- onUpdateResult = " + str);
            this.f80048a.f80046k.removeAll(CollectionsKt___CollectionsKt.V5(list));
            Iterator it2 = this.f80048a.f80043h.iterator();
            while (it2.hasNext()) {
                ((pk.c) it2.next()).c("check error");
            }
        }
    }

    public p(@NotNull e eVar, @NotNull com.tplink.tpresourceupdate.resourceconfig.a aVar, @NotNull com.tplink.tpresourceupdate.eventreport.a aVar2) {
        f0.p(eVar, "ruContext");
        f0.p(aVar, "mResourceConfigManager");
        f0.p(aVar2, "mResourceEventReporter");
        this.f80036a = eVar;
        this.f80037b = aVar;
        this.f80038c = aVar2;
        this.f80039d = new c(aVar, aVar2);
        this.f80040e = new d(aVar, aVar2);
        mb.c cVar = new mb.c();
        cVar.F(com.tplink.tpresourceupdate.utils.m.b(eVar.x()));
        cVar.D(eVar.s());
        cVar.P(eVar.B());
        cVar.V(eVar.D());
        cVar.R(com.tplink.tpresourceupdate.utils.m.f());
        cVar.C(eVar.u());
        cVar.U(eVar.w());
        cVar.N(eVar.v());
        cVar.Q(eVar.C());
        if (mb.c.n() == null) {
            mb.c.L(eVar.A(), new m(), HttpLoggingInterceptor.Level.BODY);
        }
        Object m10 = new mb.d(new TCAccountBean(), cVar).h().m(m.class);
        f0.o(m10, "accountContext.cloudClie…Api::class.java\n        )");
        this.f80045j = (m) m10;
    }

    private final void A(AppResourceInfo appResourceInfo) {
        com.tplink.tpresourceupdate.utils.d dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
        String d10 = dVar.d(dVar.d(dVar.x(this.f80036a.x()), appResourceInfo.getResourcePackageName()), appResourceInfo.getMd5());
        String d11 = dVar.d(d10, b.f79969f);
        if (dVar.h(d11)) {
            new File(d11).delete();
        }
        File file = new File(d10);
        if (!file.exists()) {
            file.mkdirs();
        }
        dVar.H(w(appResourceInfo), d11);
    }

    /* access modifiers changed from: private */
    public final void B(b bVar, boolean z10, String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put(bVar.j(), new pk.d(bVar.j(), z10, str));
        Iterator<pk.c> it2 = this.f80043h.iterator();
        while (it2.hasNext()) {
            it2.next().b(concurrentHashMap);
        }
        e.a aVar = e.f80154a;
        aVar.a(" updateResultMap =" + concurrentHashMap);
    }

    /* access modifiers changed from: private */
    public static final void d(String str) {
        if (str != null) {
            td.a.e("OkHttp", str);
        }
    }

    private final void s(List<String> list, pk.b bVar) {
        AppResourceParams x10 = x(list);
        long currentTimeMillis = System.currentTimeMillis();
        this.f80038c.b(list, currentTimeMillis);
        List<String> list2 = list;
        long j10 = currentTimeMillis;
        pk.b bVar2 = bVar;
        this.f80045j.a(this.f80036a.v(), x10).subscribeOn(io.reactivex.schedulers.b.d()).doOnError(new n(this, list2, j10, bVar2)).doOnNext(new o(this, list2, j10, bVar2)).subscribe();
    }

    /* access modifiers changed from: private */
    public static final void t(p pVar, List list, long j10, pk.b bVar, Throwable th2) {
        f0.p(pVar, "this$0");
        f0.p(list, "$packageNameList");
        f0.p(bVar, "$resultListener");
        pVar.f80038c.a(list, j10, DpiMostUsedFragment.M);
        bVar.b(list, th2.getMessage());
        e.f80154a.b(th2);
    }

    /* access modifiers changed from: private */
    public static final void u(p pVar, List list, long j10, pk.b bVar, OtaResult otaResult) {
        AppResourceInfo appResourceInfo;
        Object obj;
        f0.p(pVar, "this$0");
        f0.p(list, "$packageNameList");
        f0.p(bVar, "$resultListener");
        if (f0.g(otaResult.getErrorCode(), "0")) {
            ArrayList arrayList = new ArrayList();
            AppResourceResult appResourceResult = (AppResourceResult) otaResult.getResult();
            List<AppResourceInfo> appResourceList = appResourceResult != null ? appResourceResult.getAppResourceList() : null;
            pVar.f80038c.c(list, j10);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (appResourceList != null) {
                    Iterator it3 = appResourceList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it3.next();
                        if (f0.g(str, ((AppResourceInfo) obj).getResourcePackageName())) {
                            break;
                        }
                    }
                    appResourceInfo = (AppResourceInfo) obj;
                } else {
                    appResourceInfo = null;
                }
                boolean v10 = pVar.v(appResourceInfo);
                arrayList.add(new pk.a(str, v10, appResourceInfo != null ? appResourceInfo.getResourceUrl() : null, appResourceInfo != null ? appResourceInfo.getSize() : null, appResourceInfo != null ? appResourceInfo.getReleaseNote() : null));
                if (!v10 || appResourceInfo == null) {
                    pVar.f80046k.remove(str);
                } else {
                    pVar.A(appResourceInfo);
                    pVar.f80041f.put(str, appResourceInfo);
                }
            }
            e.f80154a.a("-- onUpdateResult =" + arrayList);
            bVar.a(arrayList);
            return;
        }
        bVar.b(list, otaResult.getErrorCode() + otaResult.getMsg());
        com.tplink.tpresourceupdate.eventreport.a aVar = pVar.f80038c;
        String errorCode = otaResult.getErrorCode();
        f0.o(errorCode, "otaResult.errorCode");
        aVar.a(list, j10, errorCode);
    }

    private final boolean v(AppResourceInfo appResourceInfo) {
        if (appResourceInfo == null) {
            return false;
        }
        String resourceUrl = appResourceInfo.getResourceUrl();
        if (resourceUrl == null || resourceUrl.length() == 0) {
            return false;
        }
        String md5 = appResourceInfo.getMd5();
        if (md5 == null || md5.length() == 0) {
            return false;
        }
        Integer resourceVersionCode = appResourceInfo.getResourceVersionCode();
        f0.o(resourceVersionCode, "versionInfo.resourceVersionCode");
        return resourceVersionCode.intValue() > 0;
    }

    private final k w(AppResourceInfo appResourceInfo) {
        k t10 = new Gson().G(appResourceInfo).t();
        f0.o(t10, "gson.toJsonTree(versionInfo).asJsonObject");
        return t10;
    }

    private final AppResourceParams x(List<String> list) {
        AppResourceParams appResourceParams = new AppResourceParams();
        ArrayList arrayList = new ArrayList();
        for (String next : list) {
            AppResourceInfo appResourceInfo = new AppResourceInfo();
            appResourceInfo.setResourcePackageName(next);
            appResourceInfo.setCurrentVersion(Integer.valueOf(this.f80037b.f(next)));
            arrayList.add(appResourceInfo);
        }
        appResourceParams.setAppResourceCategoryInfoList(arrayList);
        appResourceParams.setAppPackageName(this.f80036a.t());
        appResourceParams.setPlatformVersionCode(Integer.valueOf(com.tplink.tpresourceupdate.utils.m.c(this.f80036a.x())));
        appResourceParams.setCountryCode(this.f80036a.y());
        appResourceParams.setOperatingSystem(AppPlatform.ANDROID);
        appResourceParams.setOsVersion(Build.VERSION.RELEASE);
        appResourceParams.setAccountId(this.f80036a.r());
        return appResourceParams;
    }

    /* access modifiers changed from: private */
    public final void y(String str, pk.d dVar) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put(str, dVar);
        Iterator<pk.c> it2 = this.f80043h.iterator();
        while (it2.hasNext()) {
            it2.next().b(concurrentHashMap);
        }
    }

    public final void q(@NotNull pk.c cVar) {
        f0.p(cVar, "callback");
        if (!this.f80043h.contains(cVar)) {
            this.f80043h.add(cVar);
        }
    }

    public final void r(@NotNull List<String> list, @NotNull pk.c cVar) {
        f0.p(list, "packageNameList");
        f0.p(cVar, "updateListener");
        this.f80043h.add(cVar);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.f80047l) {
            T arrayList = new ArrayList();
            for (Object next : list) {
                if (!this.f80046k.contains((String) next)) {
                    arrayList.add(next);
                }
            }
            objectRef.element = arrayList;
            if (!((List) arrayList).isEmpty()) {
                this.f80046k.addAll((Collection) objectRef.element);
                s((List) objectRef.element, new a(this, objectRef));
            }
        }
    }

    public final void z(@NotNull pk.c cVar) {
        f0.p(cVar, "callback");
        if (this.f80043h.contains(cVar)) {
            this.f80043h.remove(cVar);
        }
    }
}
