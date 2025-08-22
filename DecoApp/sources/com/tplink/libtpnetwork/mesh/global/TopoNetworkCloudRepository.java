package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.repo.account.n0;
import com.tplink.apps.network.cloud.basic.repo.app.TcProtocolIntegratedRepository;
import com.tplink.apps.network.cloud.basic.repo.device.h0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.cvm.h;
import com.tplink.apps.network.cloud.nbu.repo.isp.o;
import com.tplink.apps.network.cloud.nbu.repo.notification.j;
import com.tplink.apps.network.manager.model.a;
import com.tplink.apps.network.manager.repo.AbstractNetworkCloudRepository;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuProviderRepository;
import com.tplink.nbu.bean.notification.NotificationDeviceBean;
import gm.l;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import kotlin.p;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J0\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J$\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0002J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J6\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0014J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0014J\u001e\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J(\u0010\u001e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\b0\u001d0\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0014R\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/tplink/libtpnetwork/mesh/global/TopoNetworkCloudRepository;", "Lcom/tplink/apps/network/manager/repo/AbstractNetworkCloudRepository;", "", "deviceToken", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "tcMeshDeviceBeans", "Lio/reactivex/z;", "", "", "B0", "connectionAlertStateMap", "Lio/reactivex/a;", "N0", "Lcom/tplink/nbu/bean/notification/NotificationDeviceBean;", "M0", "", "I0", "Lcom/tplink/cloud/context/TCAccountBean;", "accountInfo", "Lkotlin/d1;", "g", "f0", "e0", "devices", "o0", "b", "Lcom/tplink/apps/network/manager/model/a;", "accountExtras", "Lcom/tplink/apps/extensions/resource/k;", "J", "Lcom/tplink/libtpnetwork/cloud/basic/repository/TCMessagePushRepository;", "h", "Lkotlin/p;", "K0", "()Lcom/tplink/libtpnetwork/cloud/basic/repository/TCMessagePushRepository;", "mMessagePushRepository", "Lcom/tplink/apps/network/cloud/nbu/repo/notification/j;", "i", "L0", "()Lcom/tplink/apps/network/cloud/nbu/repo/notification/j;", "mNotificationRepository", "Lcom/tplink/apps/network/cloud/nbu/repo/cvm/h;", "j", "J0", "()Lcom/tplink/apps/network/cloud/nbu/repo/cvm/h;", "mCvmRepository", "Lmb/d;", "accountContext", "<init>", "(Lmb/d;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoNetworkCloudRepository extends AbstractNetworkCloudRepository {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f56195h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final p f56196i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f56197j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TopoNetworkCloudRepository(@NotNull d dVar) {
        super(dVar, (TcProtocolIntegratedRepository) c.a(dVar, TcProtocolIntegratedRepository.class), (n0) c.a(dVar, TCAccountRepository.class), (h0) c.a(dVar, TCDeviceRepository.class), (o) c.a(dVar, NbuProviderRepository.class));
        f0.p(dVar, "accountContext");
        this.f56195h = r.a(new TopoNetworkCloudRepository$mMessagePushRepository$2(dVar));
        this.f56196i = r.a(new TopoNetworkCloudRepository$mNotificationRepository$2(dVar));
        this.f56197j = r.a(new TopoNetworkCloudRepository$mCvmRepository$2(dVar));
    }

    private final z<Map<String, Boolean>> B0(String str, List<TCGenericDevice> list) {
        z<R> zipWith = L0().m0(str, M0(list)).zipWith(z.just(list), new b0(new TopoNetworkCloudRepository$batchCheckNotificationFeature$1(this)));
        f0.o(zipWith, "private fun batchCheckNo… devices)\n        }\n    }");
        return zipWith;
    }

    /* access modifiers changed from: private */
    public static final Map C0(gm.p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return (Map) pVar.invoke(obj, obj2);
    }

    /* access modifiers changed from: private */
    public static final Boolean D0(a aVar) {
        f0.p(aVar, "$accountExtras");
        TCAccountBean h10 = aVar.h();
        boolean z10 = false;
        if (h10 != null && h10.isAccountInfoFullValid()) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    /* access modifiers changed from: private */
    public static final e0 E0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void G0(TopoNetworkCloudRepository topoNetworkCloudRepository, ArrayList arrayList) {
        f0.p(topoNetworkCloudRepository, "this$0");
        f0.p(arrayList, "$tcDeviceBeans");
        h0 h0Var = topoNetworkCloudRepository.f44435d;
        f0.n(h0Var, "null cannot be cast to non-null type com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository");
        ((TCDeviceRepository) h0Var).D4(arrayList);
    }

    /* access modifiers changed from: private */
    public static final void H0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final Map<String, Boolean> I0(Map<String, Boolean> map, List<TCGenericDevice> list) {
        HashMap hashMap = new HashMap();
        for (TCGenericDevice next : list) {
            hashMap.put(next.getDeviceId(), next);
        }
        for (TCGenericDevice next2 : list) {
            Boolean bool = map.get(next2.getDeviceId());
            if (bool != null && bool.booleanValue() && next2.isMaster()) {
                for (TCGenericDevice next3 : next2.getSlaveDeviceList()) {
                    if (hashMap.containsKey(next3.getDeviceId())) {
                        map.put(next3.getDeviceId(), Boolean.TRUE);
                    }
                }
            } else if (bool == null || !bool.booleanValue()) {
                map.put(next2.getDeviceId(), Boolean.FALSE);
            }
        }
        return map;
    }

    private final h J0() {
        return (h) this.f56197j.getValue();
    }

    private final TCMessagePushRepository K0() {
        return (TCMessagePushRepository) this.f56195h.getValue();
    }

    private final j L0() {
        return (j) this.f56196i.getValue();
    }

    private final List<NotificationDeviceBean> M0(List<TCGenericDevice> list) {
        ArrayList arrayList = new ArrayList();
        for (TCGenericDevice next : list) {
            if (next.isMaster()) {
                arrayList.add(new NotificationDeviceBean(next.getDeviceId(), next.getFwVer(), next.getHwId(), next.getOemId()));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final io.reactivex.a N0(String str, Map<String, Boolean> map) {
        TCMessagePushRepository K0 = K0();
        Object obj = this.f44432a.i().i().get("app_version_code");
        f0.n(obj, "null cannot be cast to non-null type kotlin.Int");
        io.reactivex.a l10 = K0.E1("ANDROID", ((Integer) obj).intValue(), this.f44432a.i().e(), str, this.f44432a.i().d(), Locale.getDefault().toString()).l(K0().C3(map));
        f0.o(l10, "mMessagePushRepository.l…connectionAlertStateMap))");
        return l10;
    }

    /* access modifiers changed from: private */
    public static final g O0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<k<Map<String, TCGenericDevice>>> J(@NotNull a aVar) {
        f0.p(aVar, "accountExtras");
        ArrayList arrayList = new ArrayList();
        z<k<Map<String, TCGenericDevice>>> doOnError = z.concat(z.fromCallable(new w(aVar)).flatMap(new x(new TopoNetworkCloudRepository$getAccountCloudDevices$2(this))).onErrorResumeNext(z.empty()), (z) super.J(aVar).doOnNext(new y(new TopoNetworkCloudRepository$getAccountCloudDevices$3(arrayList))).doOnComplete(new z(this, arrayList))).doOnError(new a0(new TopoNetworkCloudRepository$getAccountCloudDevices$5(this)));
        f0.o(doOnError, "override fun getAccountC…    }\n            }\n    }");
        return doOnError;
    }

    public void b(@NotNull String str) {
        f0.p(str, "deviceToken");
        if (K0().isCloudAvailable()) {
            TCAccountBean d10 = this.f44432a.d();
            if ((d10 != null ? d10.getToken() : null) != null) {
                j0(new Pair(str, Boolean.TRUE));
                TCMessagePushRepository K0 = K0();
                Object obj = this.f44432a.i().i().get("app_version_code");
                f0.n(obj, "null cannot be cast to non-null type kotlin.Int");
                K0.E1("ANDROID", ((Integer) obj).intValue(), this.f44432a.i().e(), str, this.f44432a.i().d(), Locale.getDefault().toString());
                return;
            }
        }
        j0(new Pair(str, Boolean.FALSE));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<String> e0() {
        return AppCloudNetworkService.i();
    }

    /* access modifiers changed from: protected */
    public void f0() {
        K0().C1().J0();
        J0().x().subscribe();
    }

    public void g(@NotNull TCAccountBean tCAccountBean) {
        f0.p(tCAccountBean, "accountInfo");
        super.g(tCAccountBean);
        K0().u3();
        L0().T0();
        J0().t().o1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public io.reactivex.a o0(@NotNull String str, @NotNull List<TCGenericDevice> list) {
        f0.p(str, "deviceToken");
        f0.p(list, "devices");
        io.reactivex.a flatMapCompletable = B0(str, list).flatMapCompletable(new c0(new TopoNetworkCloudRepository$subscribeCloudMessagePush$1(str, this)));
        f0.o(flatMapCompletable, "override fun subscribeCl…eMap)\n            }\n    }");
        return flatMapCompletable;
    }
}
