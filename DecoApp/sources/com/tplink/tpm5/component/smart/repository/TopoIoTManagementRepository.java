package com.tplink.tpm5.component.smart.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import c5.b;
import c5.e;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.d;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.smart.client.repository.MeshMatterRepository;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceScanParams;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.IotProductProfileBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.r;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.q;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gm.l;
import io.reactivex.b0;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001+B\u0011\b\u0007\u0012\u0006\u0010A\u001a\u00020?¢\u0006\u0004\bT\u0010UJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0002J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010\u000b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u001c\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u0014\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\fH\u0016J\u0014\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0017H\u0016J\u0014\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0017H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\fH\u0016J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 H\u0016J\u0010\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0016J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\fH\u0016J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u0016\u0010*\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010+\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010,\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020/0\f2\u0006\u0010.\u001a\u00020#H\u0016J\u0016\u00104\u001a\b\u0012\u0004\u0012\u0002030\f2\u0006\u00102\u001a\u000201H\u0016J\u0016\u00106\u001a\b\u0012\u0004\u0012\u0002050\f2\u0006\u00102\u001a\u000201H\u0016J\b\u00108\u001a\u000207H\u0016J\u0010\u0010:\u001a\u0002072\u0006\u00109\u001a\u00020#H\u0016J\u0010\u0010;\u001a\u00020\u00052\u0006\u00102\u001a\u000201H\u0016J\u0018\u0010>\u001a\u0002072\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u0011H\u0016R\u0014\u0010A\u001a\u00020?8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010@R#\u0010G\u001a\n C*\u0004\u0018\u00010B0B8BX\u0002¢\u0006\f\n\u0004\b\"\u0010D\u001a\u0004\bE\u0010FR#\u0010K\u001a\n C*\u0004\u0018\u00010H0H8BX\u0002¢\u0006\f\n\u0004\b-\u0010D\u001a\u0004\bI\u0010JR#\u0010O\u001a\n C*\u0004\u0018\u00010L0L8BX\u0002¢\u0006\f\n\u0004\b%\u0010D\u001a\u0004\bM\u0010NR#\u0010S\u001a\n C*\u0004\u0018\u00010P0P8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010D\u001a\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Lcom/tplink/tpm5/component/smart/repository/TopoIoTManagementRepository;", "Lk5/a;", "", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "iotDeviceList", "Lio/reactivex/a;", "a0", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationTaskBean;", "taskBeanList", "R", "p", "C", "Lio/reactivex/z;", "Lcom/tplink/apps/data/iot/client/model/d;", "i", "o", "", "", "z", "q", "iotClientBean", "B", "g", "Landroidx/lifecycle/LiveData;", "j", "Lcom/tplink/apps/extensions/resource/k;", "", "f", "Le5/a;", "l", "e", "iotClientId", "Lcom/tplink/apps/data/iot/client/model/EnumIotModuleType;", "module", "b", "", "nodeId", "d", "t", "n", "m", "x", "r", "a", "h", "c", "iotNodeId", "Lh5/a;", "v", "Lc5/e;", "params", "Lc5/b;", "u", "Lc5/d;", "w", "Lkotlin/d1;", "k", "time", "y", "A", "clientId", "spaceId", "s", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/smart/client/repository/r;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "X", "()Lcom/tplink/tpm5/component/smart/client/repository/r;", "meshIoTDeviceRepository", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/r;", "W", "()Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/r;", "meshAutomationRepository", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/q;", "Z", "()Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/q;", "meshShortcutRepository", "Lcom/tplink/tpm5/component/smart/client/repository/MeshMatterRepository;", "Y", "()Lcom/tplink/tpm5/component/smart/client/repository/MeshMatterRepository;", "meshMatterRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoIoTManagementRepository implements k5.a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f79169f = new a((u) null);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f79170g = "iot list is empty";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f79171a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f79172b = r.a(new TopoIoTManagementRepository$meshIoTDeviceRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f79173c = r.a(new TopoIoTManagementRepository$meshAutomationRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f79174d = r.a(new TopoIoTManagementRepository$meshShortcutRepository$2(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f79175e = r.a(new TopoIoTManagementRepository$meshMatterRepository$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/repository/TopoIoTManagementRepository$a;", "", "", "CONSTANT_IOT_LIST_EMPTY", "Ljava/lang/String;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Inject
    public TopoIoTManagementRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f79171a = cVar;
    }

    private final List<AutomationTaskBean> R(List<? extends AutomationTaskBean> list) {
        ArrayList arrayList = new ArrayList();
        for (AutomationTaskBean automationTaskBean : list) {
            if (ExtensionsKt.d(automationTaskBean)) {
                arrayList.add(automationTaskBean);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final d1 S(TopoIoTManagementRepository topoIoTManagementRepository) {
        f0.p(topoIoTManagementRepository, "this$0");
        topoIoTManagementRepository.X().F1();
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public static final e0 T(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k U(ld.c cVar) {
        boolean z10 = false;
        if (cVar != null && cVar.b() == 0) {
            z10 = true;
        }
        k.a aVar = k.f29754e;
        return z10 ? aVar.g(Boolean.TRUE) : aVar.b(Boolean.FALSE, (Throwable) null);
    }

    /* access modifiers changed from: private */
    public static final e5.a V(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e5.a) lVar.invoke(obj);
    }

    private final r W() {
        return (r) this.f79173c.getValue();
    }

    /* access modifiers changed from: private */
    public final com.tplink.tpm5.component.smart.client.repository.r X() {
        return (com.tplink.tpm5.component.smart.client.repository.r) this.f79172b.getValue();
    }

    private final MeshMatterRepository Y() {
        return (MeshMatterRepository) this.f79175e.getValue();
    }

    private final q Z() {
        return (q) this.f79174d.getValue();
    }

    private final io.reactivex.a a0(List<? extends IotClientBean> list) {
        List<AutomationTaskBean> D = W().D();
        f0.o(D, "meshAutomationRepository.getAutomationTaskList()");
        List<AutomationTaskBean> R = R(D);
        ArrayList arrayList = new ArrayList();
        for (IotClientBean iotClientBean : list) {
            for (AutomationTaskBean next : R) {
                if (f0.g(next.getAction_list().get(0).getIot_client_list().get(0).getIot_client_id(), iotClientBean.getIot_client_id())) {
                    arrayList.add(next);
                }
            }
        }
        io.reactivex.a j02 = W().j0(arrayList);
        f0.o(j02, "meshAutomationRepository…ionTaskList(removeIdList)");
        return j02;
    }

    /* access modifiers changed from: private */
    public static final h5.a b0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (h5.a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c0(TopoIoTManagementRepository topoIoTManagementRepository, List list, b0 b0Var) {
        f0.p(topoIoTManagementRepository, "this$0");
        f0.p(list, "$scanList");
        f0.p(b0Var, "emmiter");
        topoIoTManagementRepository.X().J1(list).M(new i(b0Var)).O(new j(new TopoIoTManagementRepository$scanIotClient$1$2(b0Var))).J0();
    }

    /* access modifiers changed from: private */
    public static final void d0(b0 b0Var) {
        f0.p(b0Var, "$emmiter");
        b0Var.onNext(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void e0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 f0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 g0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 h0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 i0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    @NotNull
    public io.reactivex.a A(@NotNull e eVar) {
        f0.p(eVar, "params");
        io.reactivex.a K1 = X().K1(x.e(eVar.a()));
        f0.o(K1, "meshIoTDeviceRepository.…opScanIotClient(scanList)");
        return K1;
    }

    @NotNull
    public z<List<IotClientBean>> B(@NotNull IotClientBean iotClientBean) {
        f0.p(iotClientBean, "iotClientBean");
        z<List<IotClientBean>> X = X().X(iotClientBean);
        f0.o(X, "meshIoTDeviceRepository.…tIotClient(iotClientBean)");
        return X;
    }

    @NotNull
    public io.reactivex.a C(@NotNull List<? extends IotClientBean> list) {
        f0.p(list, "iotDeviceList");
        io.reactivex.a l10 = X().w(list).l(a0(list).s0());
        f0.o(l10, "meshIoTDeviceRepository.…eList).onErrorComplete())");
        return l10;
    }

    @NotNull
    public io.reactivex.a a(@NotNull List<? extends IotClientBean> list) {
        io.reactivex.a aVar;
        String str;
        f0.p(list, "iotDeviceList");
        if (!list.isEmpty()) {
            aVar = X().p1((IotClientBean) list.get(0));
            str = "{\n            meshIoTDev…tDeviceList[0])\n        }";
        } else {
            aVar = io.reactivex.a.T(new RuntimeException(f79170g));
            str = "{\n            Completabl…OT_LIST_EMPTY))\n        }";
        }
        f0.o(aVar, str);
        return aVar;
    }

    @Nullable
    public IotClientBean b(@NotNull String str, @NotNull EnumIotModuleType enumIotModuleType) {
        f0.p(str, "iotClientId");
        f0.p(enumIotModuleType, "module");
        return X().p0(str, enumIotModuleType);
    }

    @NotNull
    public io.reactivex.a c(@NotNull IotClientBean iotClientBean) {
        f0.p(iotClientBean, "iotClientBean");
        io.reactivex.a x12 = X().x1(iotClientBean);
        f0.o(x12, "meshIoTDeviceRepository.…eIotClient(iotClientBean)");
        return x12;
    }

    public long d(long j10) {
        return Y().o(j10);
    }

    @NotNull
    public z<e5.a> e() {
        z<R> map = X().k0().map(new s(TopoIoTManagementRepository$getIotProfile$1.f79176a));
        f0.o(map, "meshIoTDeviceRepository.…ctProfileBean()\n        }");
        return map;
    }

    @NotNull
    public LiveData<k<Boolean>> f() {
        LiveData<k<Boolean>> b10 = r0.b(X().c0(), new r());
        f0.o(b10, "map(meshIoTDeviceReposit…         }\n            })");
        return b10;
    }

    @NotNull
    public z<List<IotClientBean>> g() {
        z<List<IotClientBean>> flatMap = z.fromCallable(new h(this)).flatMap(new k(new TopoIoTManagementRepository$getIotClientList$2(this)));
        f0.o(flatMap, "override fun getIotClien…entList()\n        }\n    }");
        return flatMap;
    }

    @NotNull
    public io.reactivex.a h(@NotNull List<? extends IotClientBean> list) {
        f0.p(list, "iotDeviceList");
        io.reactivex.a k12 = X().k1(list);
        f0.o(k12, "meshIoTDeviceRepository.…ClientList(iotDeviceList)");
        return k12;
    }

    @NotNull
    public z<d> i() {
        z<d> E = X().E();
        f0.o(E, "meshIoTDeviceRepository.electZigbeeMaster()");
        return E;
    }

    @NotNull
    public LiveData<List<IotClientBean>> j() {
        LiveData<List<IotClientBean>> b02 = X().b0();
        f0.o(b02, "meshIoTDeviceRepository.getIotClientListData()");
        return b02;
    }

    public void k() {
        Z().f0();
    }

    @NotNull
    public e5.a l() {
        IotProductProfileBean i02 = X().i0();
        f0.o(i02, "meshIoTDeviceRepository.iotProductProfile");
        return x.D(i02);
    }

    @NotNull
    public List<IotClientBean> m() {
        List<IotClientBean> E0 = X().E0();
        f0.o(E0, "meshIoTDeviceRepository.zigbeeDeviceList");
        return E0;
    }

    @NotNull
    public z<Long> n() {
        z<Long> A0 = X().A0();
        f0.o(A0, "meshIoTDeviceRepository.…martEntryLastUploadTime()");
        return A0;
    }

    @NotNull
    public List<IotClientBean> o() {
        List<IotClientBean> K = X().K();
        f0.o(K, "meshIoTDeviceRepository.allIotDeviceList");
        return K;
    }

    @NotNull
    public io.reactivex.a p(@NotNull List<? extends IotClientBean> list) {
        f0.p(list, "iotDeviceList");
        io.reactivex.a w10 = X().w(list);
        f0.o(w10, "meshIoTDeviceRepository.…ClientList(iotDeviceList)");
        return w10;
    }

    @NotNull
    public List<IotClientBean> q() {
        List<IotClientBean> N = X().N();
        f0.o(N, "meshIoTDeviceRepository.foundIotDeviceList");
        return N;
    }

    @NotNull
    public io.reactivex.a r(@NotNull List<? extends IotClientBean> list) {
        io.reactivex.a aVar;
        String str;
        f0.p(list, "iotDeviceList");
        if (!list.isEmpty()) {
            aVar = X().q1((IotClientBean) list.get(0));
            str = "{\n            meshIoTDev…tDeviceList[0])\n        }";
        } else {
            aVar = io.reactivex.a.T(new RuntimeException(f79170g));
            str = "{\n            Completabl…OT_LIST_EMPTY))\n        }";
        }
        f0.o(aVar, str);
        return aVar;
    }

    public void s(@NotNull String str, @NotNull String str2) {
        f0.p(str, e.f17503d);
        f0.p(str2, "spaceId");
        X().l1(str, str2);
    }

    @NotNull
    public LiveData<Boolean> t() {
        LiveData<Boolean> B = Z().B();
        f0.o(B, "meshShortcutRepository.getShowSmartGuideLiveData()");
        return B;
    }

    @NotNull
    public z<b> u(@NotNull e eVar) {
        f0.p(eVar, "params");
        List<IotDeviceScanParams> e10 = x.e(eVar.a());
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        z<b> flatMap = z.create(new o(this, e10)).flatMap(new p(new TopoIoTManagementRepository$scanIotClient$2(this, eVar, booleanRef, new Ref.LongRef())));
        f0.o(flatMap, "override fun scanIotClie…        }\n        }\n    }");
        return flatMap;
    }

    @NotNull
    public z<h5.a> v(long j10) {
        z<R> map = Y().w(j10).map(new q(TopoIoTManagementRepository$requestPairingCode$1.f79177a));
        f0.o(map, "meshMatterRepository.req…iringCodeBean()\n        }");
        return map;
    }

    @NotNull
    public z<c5.d> w(@NotNull e eVar) {
        f0.p(eVar, "params");
        List<IotDeviceScanParams> e10 = x.e(eVar.a());
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        z<c5.d> flatMap = X().J1(e10).o(z.just(Boolean.TRUE)).flatMap(new l(new TopoIoTManagementRepository$scanIotClientForLocal$1(this, eVar, booleanRef, new Ref.LongRef()))).onErrorResumeNext(new m(TopoIoTManagementRepository$scanIotClientForLocal$2.f79178a)).flatMap(new n(new TopoIoTManagementRepository$scanIotClientForLocal$3(this)));
        f0.o(flatMap, "override fun scanIotClie…    }\n            }\n    }");
        return flatMap;
    }

    @NotNull
    public io.reactivex.a x(@NotNull IotClientBean iotClientBean) {
        f0.p(iotClientBean, "iotClientBean");
        io.reactivex.a I0 = X().I0(iotClientBean);
        f0.o(I0, "meshIoTDeviceRepository.…yIotClient(iotClientBean)");
        return I0;
    }

    public void y(long j10) {
        X().H1(j10);
    }

    @NotNull
    public Map<String, IotClientBean> z() {
        Map<String, IotClientBean> J = X().J();
        f0.o(J, "meshIoTDeviceRepository.…lCacheIotClientWithMacMap");
        return J;
    }
}
