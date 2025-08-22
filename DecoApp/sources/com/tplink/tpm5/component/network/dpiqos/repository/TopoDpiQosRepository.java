package com.tplink.tpm5.component.network.dpiqos.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.data.qos.dpi.model.d;
import com.tplink.apps.data.qos.dpi.model.f;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.repository.o;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosModeRemoveParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import dagger.hilt.android.qualifiers.ApplicationContext;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010*\u001a\u00020(\u0012\u0006\u0010-\u001a\u00020+¢\u0006\u0004\bD\u0010EJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0016\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0016J\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00110\u0016H\u0016J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\b\u0010\u001c\u001a\u00020\u0018H\u0016J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\u0016\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00110\u0016H\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\u0018H\u0016J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\"H\u0016J\u0010\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0016H\u0016R\u0014\u0010*\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R#\u00104\u001a\n /*\u0004\u0018\u00010.0.8BX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R#\u00108\u001a\n /*\u0004\u0018\u000105058BX\u0002¢\u0006\f\n\u0004\b \u00101\u001a\u0004\b6\u00107R#\u0010<\u001a\n /*\u0004\u0018\u000109098BX\u0002¢\u0006\f\n\u0004\b\u001f\u00101\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0002¢\u0006\f\n\u0004\b>\u00101\u001a\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010B¨\u0006F"}, d2 = {"Lcom/tplink/tpm5/component/network/dpiqos/repository/TopoDpiQosRepository;", "Lk6/a;", "Lcom/tplink/apps/data/qos/dpi/model/d;", "baseInfo", "Lcom/tplink/apps/data/qos/dpi/model/a;", "info", "Lkotlin/d1;", "a0", "", "id", "Lcom/tplink/apps/data/qos/dpi/model/c;", "S", "Lio/reactivex/z;", "Lcom/tplink/apps/data/qos/dpi/model/b;", "x", "params", "b", "", "ids", "Lio/reactivex/a;", "u", "g", "Landroidx/lifecycle/LiveData;", "a", "", "s", "()Ljava/lang/Integer;", "n", "m", "z", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "e", "d", "t", "", "p", "i", "o", "Lcom/tplink/apps/data/qos/dpi/model/f;", "j", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/network/dpiqos/repository/a;", "kotlin.jvm.PlatformType", "c", "Lkotlin/p;", "U", "()Lcom/tplink/tpm5/component/network/dpiqos/repository/a;", "meshDpiQosRepository", "Lcom/tplink/tpm5/component/more/speedtest/repository/o;", "V", "()Lcom/tplink/tpm5/component/more/speedtest/repository/o;", "meshSpeedTestRepository", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "T", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "familyCareRepository", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "f", "Q", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "clientRepository", "Lcom/tplink/apps/data/qos/dpi/model/b;", "mDpiQosOverviewInfo", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoDpiQosRepository implements k6.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f74030a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final com.tplink.libtpnetwork.mesh.context.c f74031b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f74032c = r.a(new TopoDpiQosRepository$meshDpiQosRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f74033d = r.a(new TopoDpiQosRepository$meshSpeedTestRepository$2(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f74034e = r.a(new TopoDpiQosRepository$familyCareRepository$2(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f74035f = r.a(new TopoDpiQosRepository$clientRepository$2(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public com.tplink.apps.data.qos.dpi.model.b f74036g;

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
            r3 = (com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult) r3.c();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.List<com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean> apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult> r3) {
            /*
                r2 = this;
                com.tplink.apps.extensions.resource.k r3 = (com.tplink.apps.extensions.resource.k) r3
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                if (r3 == 0) goto L_0x0016
                java.lang.Object r3 = r3.c()
                com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult r3 = (com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult) r3
                if (r3 == 0) goto L_0x0016
                java.util.List r3 = r3.getAppBlockList()
                goto L_0x0017
            L_0x0016:
                r3 = 0
            L_0x0017:
                if (r3 != 0) goto L_0x001f
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                goto L_0x0026
            L_0x001f:
                java.lang.String r1 = "it?.data?.appBlockList ?: ArrayList()"
                kotlin.jvm.internal.f0.o(r3, r1)
                java.util.Collection r3 = (java.util.Collection) r3
            L_0x0026:
                r0.addAll(r3)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.dpiqos.repository.TopoDpiQosRepository.a.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TopoDpiQosRepository f74037a;

        public b(TopoDpiQosRepository topoDpiQosRepository) {
            this.f74037a = topoDpiQosRepository;
        }

        public final List<? extends SceneAppMetadata> apply(List<DpiAppBlockBean> list) {
            Iterable<DpiAppBlockBean> iterable = list;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (DpiAppBlockBean j10 : iterable) {
                SceneAppMetadata j11 = i.j(j10);
                j11.setAppIcon(this.f74037a.T().C0().get(t.X0(j11.getAppId())));
                Map map = this.f74037a.T().G0().get(t.X0(j11.getAppId()));
                if (map == null) {
                    map = u0.z();
                }
                j11.setLocalizeAppNameMap(map);
                arrayList.add(j11);
            }
            return arrayList;
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<I, O> implements m.a {
        public final f apply(k<SpeedTestBean> kVar) {
            SpeedTestBean speedTestBean;
            k kVar2 = kVar;
            if (kVar2 == null || !kVar2.j() || (speedTestBean = (SpeedTestBean) kVar2.c()) == null) {
                return null;
            }
            return i.a(speedTestBean);
        }
    }

    @Inject
    public TopoDpiQosRepository(@ApplicationContext @NotNull Context context, @NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(context, "context");
        f0.p(cVar, "networkContext");
        this.f74030a = context;
        this.f74031b = cVar;
        T().b3(context, true).J0();
    }

    /* access modifiers changed from: private */
    public final k0 Q() {
        Object value = this.f74035f.getValue();
        f0.o(value, "<get-clientRepository>(...)");
        return (k0) value;
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.qos.dpi.model.b R(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.qos.dpi.model.b) lVar.invoke(obj);
    }

    private final com.tplink.apps.data.qos.dpi.model.c S(String str) {
        List<com.tplink.apps.data.qos.dpi.model.c> list;
        com.tplink.apps.data.qos.dpi.model.b bVar = this.f74036g;
        if (bVar == null || (list = bVar.a()) == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        for (com.tplink.apps.data.qos.dpi.model.c next : list) {
            if (f0.g(next.x(), str)) {
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final u0 T() {
        return (u0) this.f74034e.getValue();
    }

    private final a U() {
        return (a) this.f74032c.getValue();
    }

    private final o V() {
        return (o) this.f74033d.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000f, code lost:
        r0 = r0.a();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void W(com.tplink.tpm5.component.network.dpiqos.repository.TopoDpiQosRepository r6, java.util.List r7) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "$ids"
            kotlin.jvm.internal.f0.p(r7, r0)
            com.tplink.apps.data.qos.dpi.model.b r0 = r6.f74036g
            r1 = 0
            if (r0 == 0) goto L_0x001c
            java.util.List r0 = r0.a()
            if (r0 == 0) goto L_0x001c
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.List r0 = kotlin.collections.CollectionsKt___CollectionsKt.T5(r0)
            goto L_0x001d
        L_0x001c:
            r0 = r1
        L_0x001d:
            if (r0 == 0) goto L_0x0024
            java.util.Iterator r2 = r0.iterator()
            goto L_0x0025
        L_0x0024:
            r2 = r1
        L_0x0025:
            r3 = 0
            if (r2 == 0) goto L_0x0030
            boolean r4 = r2.hasNext()
            r5 = 1
            if (r4 != r5) goto L_0x0030
            r3 = r5
        L_0x0030:
            if (r3 == 0) goto L_0x0049
            java.lang.Object r3 = r2.next()
            com.tplink.apps.data.qos.dpi.model.c r3 = (com.tplink.apps.data.qos.dpi.model.c) r3
            r4 = r7
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.lang.String r3 = r3.x()
            boolean r3 = kotlin.collections.CollectionsKt___CollectionsKt.R1(r4, r3)
            if (r3 == 0) goto L_0x0025
            r2.remove()
            goto L_0x0025
        L_0x0049:
            com.tplink.apps.data.qos.dpi.model.b r6 = r6.f74036g
            if (r6 == 0) goto L_0x0051
            java.util.List r1 = r6.a()
        L_0x0051:
            java.lang.String r6 = "null cannot be cast to non-null type java.util.ArrayList<com.tplink.apps.data.qos.dpi.model.DpiQosScene>"
            kotlin.jvm.internal.f0.n(r1, r6)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.clear()
            if (r0 == 0) goto L_0x0062
            java.util.Collection r0 = (java.util.Collection) r0
            r1.addAll(r0)
        L_0x0062:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.dpiqos.repository.TopoDpiQosRepository.W(com.tplink.tpm5.component.network.dpiqos.repository.TopoDpiQosRepository, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public static final e0 X(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.qos.dpi.model.a Y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.qos.dpi.model.a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void a0(d dVar, com.tplink.apps.data.qos.dpi.model.a aVar) {
        com.tplink.apps.data.qos.dpi.model.b bVar = this.f74036g;
        if (bVar != null) {
            bVar.v(true);
            bVar.g(dVar.d());
            Integer e10 = dVar.e();
            if (e10 != null) {
                bVar.h(Integer.valueOf(e10.intValue()));
            }
            Integer c10 = dVar.c();
            if (c10 != null) {
                bVar.f(Integer.valueOf(c10.intValue()));
            }
            List<com.tplink.apps.data.qos.dpi.model.c> a10 = aVar.a();
            if (a10 == null) {
                a10 = CollectionsKt__CollectionsKt.F();
            }
            for (com.tplink.apps.data.qos.dpi.model.c next : a10) {
                String x10 = next.x();
                String str = "";
                if (x10 == null) {
                    x10 = str;
                }
                if (S(x10) == null) {
                    List<com.tplink.apps.data.qos.dpi.model.c> a11 = bVar.a();
                    f0.n(a11, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.apps.data.qos.dpi.model.DpiQosScene>");
                    ((ArrayList) a11).add(next);
                } else {
                    String x11 = next.x();
                    if (x11 != null) {
                        str = x11;
                    }
                    com.tplink.apps.data.qos.dpi.model.c S = S(str);
                    if (S != null) {
                        S.K(next.A());
                        S.I(next.getName());
                        S.H(next.w());
                        S.M(next.D());
                        S.J(next.z());
                        S.E(next.C());
                        S.G(next.v());
                        S.F(next.u());
                        S.L(next.B());
                    }
                }
            }
        }
    }

    @NotNull
    public LiveData<List<String>> a() {
        List<Integer> t10;
        com.tplink.apps.data.qos.dpi.model.b bVar = this.f74036g;
        ArrayList arrayList = null;
        Collection t11 = bVar != null ? bVar.t() : null;
        if (!(t11 == null || t11.isEmpty())) {
            com.tplink.apps.data.qos.dpi.model.b bVar2 = this.f74036g;
            if (!(bVar2 == null || (t10 = bVar2.t()) == null)) {
                Iterable<Number> iterable = t10;
                arrayList = new ArrayList(v.Z(iterable, 10));
                for (Number intValue : iterable) {
                    arrayList.add(String.valueOf(intValue.intValue()));
                }
            }
        } else {
            arrayList = CollectionsKt__CollectionsKt.s("28", TerminalMeta.ANDROID, "43", "800", "428");
        }
        return new androidx.lifecycle.f0(arrayList);
    }

    @NotNull
    public z<com.tplink.apps.data.qos.dpi.model.a> b(@NotNull d dVar) {
        f0.p(dVar, "params");
        z<R> doOnNext = U().g(i.i(dVar)).flatMap(new c(new TopoDpiQosRepository$setDpiQosInfo$1(dVar, this))).map(new d(TopoDpiQosRepository$setDpiQosInfo$2.f74038a)).doOnNext(new e(new TopoDpiQosRepository$setDpiQosInfo$3(this, dVar)));
        f0.o(doOnNext, "override fun setDpiQosIn…eInfo(params, it) }\n    }");
        return doOnNext;
    }

    @NotNull
    public String d() {
        return com.tplink.tpm5.b.f21598i;
    }

    @NotNull
    public LiveData<List<SceneAppMetadata>> e() {
        LiveData<k<DpiAppBlockResult>> A0 = T().A0();
        f0.o(A0, "familyCareRepository.defaultDpiAppBlockLiveData");
        LiveData<Y> b10 = r0.b(A0, new a());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        LiveData<List<SceneAppMetadata>> b11 = r0.b(b10, new b(this));
        f0.o(b11, "crossinline transform: (…p(this) { transform(it) }");
        return b11;
    }

    @Nullable
    public com.tplink.apps.data.qos.dpi.model.b g() {
        return this.f74036g;
    }

    public boolean i() {
        return this.f74031b.s2();
    }

    @NotNull
    public LiveData<f> j() {
        LiveData<k<SpeedTestBean>> A = V().A();
        f0.o(A, "meshSpeedTestRepository.speedTestResultData");
        LiveData<f> b10 = r0.b(A, new c());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public int m() {
        return 10000;
    }

    @Nullable
    public Integer n() {
        Long l10;
        List<SpeedTestBean> y10 = V().y();
        f0.o(y10, "meshSpeedTestRepository.speedTestHistoryList");
        Iterator it2 = y10.iterator();
        if (!it2.hasNext()) {
            l10 = null;
        } else {
            l10 = Long.valueOf(((SpeedTestBean) it2.next()).getUploadSpeed());
            while (it2.hasNext()) {
                Long valueOf = Long.valueOf(((SpeedTestBean) it2.next()).getUploadSpeed());
                if (l10.compareTo(valueOf) < 0) {
                    l10 = valueOf;
                }
            }
        }
        Long l11 = l10;
        if (l11 != null) {
            return Integer.valueOf((int) (l11.longValue() / ((long) 1000)));
        }
        return null;
    }

    public boolean o() {
        return this.f74031b.f3();
    }

    public boolean p() {
        return this.f74031b.X7();
    }

    @Nullable
    public Integer s() {
        Long l10;
        List<SpeedTestBean> y10 = V().y();
        f0.o(y10, "meshSpeedTestRepository.speedTestHistoryList");
        Iterator it2 = y10.iterator();
        if (!it2.hasNext()) {
            l10 = null;
        } else {
            l10 = Long.valueOf(((SpeedTestBean) it2.next()).getDownloadSpeed());
            while (it2.hasNext()) {
                Long valueOf = Long.valueOf(((SpeedTestBean) it2.next()).getDownloadSpeed());
                if (l10.compareTo(valueOf) < 0) {
                    l10 = valueOf;
                }
            }
        }
        Long l11 = l10;
        if (l11 != null) {
            return Integer.valueOf((int) (l11.longValue() / ((long) 1000)));
        }
        return null;
    }

    public int t() {
        return 20;
    }

    @NotNull
    public io.reactivex.a u(@NotNull List<String> list) {
        f0.p(list, "ids");
        io.reactivex.a M = U().f(new DpiQosModeRemoveParams(list)).M(new f(this, list));
        f0.o(M, "meshDpiQosRepository.rem…          }\n            }");
        return M;
    }

    @NotNull
    public z<com.tplink.apps.data.qos.dpi.model.b> x() {
        z<R> map = U().e().map(new b(new TopoDpiQosRepository$getDpiQosInfo$1(this)));
        f0.o(map, "override fun getDpiQosIn…wInfo\n            }\n    }");
        return map;
    }

    public int z() {
        return 10000;
    }
}
