package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.a;
import com.tplink.apps.data.tss.repository.TssCloudIntegratedRepository;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.client.repository.r;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import lb.f;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010 \u001a\u00020\u001e\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u0016\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0016\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0016\u0010\u0016\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/repository/b;", "Lcom/tplink/apps/data/tss/repository/TssCloudIntegratedRepository;", "", "", "l", "g", "", "j", "Lcom/tplink/apps/data/tss/model/a;", "deviceImageResourceParams", "", "k", "Lkotlin/d1;", "b", "", "y", "B", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDeviceList", "A", "i", "D", "Lyf/b;", "h", "Lyf/b;", "notificationManager", "Lcom/tplink/libtpnetwork/mesh/global/MeshNetworkManager;", "Lcom/tplink/libtpnetwork/mesh/global/MeshNetworkManager;", "networkManager", "Lmb/d;", "Lmb/d;", "accountContext", "Llb/f;", "deviceApi", "<init>", "(Lyf/b;Lcom/tplink/libtpnetwork/mesh/global/MeshNetworkManager;Lmb/d;Llb/f;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends TssCloudIntegratedRepository {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final yf.b f79400h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final MeshNetworkManager f79401i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final d f79402j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull yf.b bVar, @NotNull MeshNetworkManager meshNetworkManager, @NotNull d dVar, @NotNull f fVar) {
        super(fVar);
        f0.p(bVar, "notificationManager");
        f0.p(meshNetworkManager, "networkManager");
        f0.p(dVar, "accountContext");
        f0.p(fVar, "deviceApi");
        this.f79400h = bVar;
        this.f79401i = meshNetworkManager;
        this.f79402j = dVar;
    }

    public boolean A(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        if (!this.f79401i.b3().isEmpty() && this.f79401i.T2() != null && f0.g(list.get(0).getBrandType(), "Deco")) {
            for (TssDeviceBean supportSystemModeList : list) {
                if (supportSystemModeList.getSupportSystemModeList().contains("RE")) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean B() {
        c T2;
        if (this.f79401i.b3().isEmpty() || (T2 = this.f79401i.T2()) == null) {
            return false;
        }
        MeshWirelessRepository meshWirelessRepository = (MeshWirelessRepository) t.a(T2, MeshWirelessRepository.class);
        return meshWirelessRepository.x0() && meshWirelessRepository.k0() != null;
    }

    public int D(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        if (list.isEmpty()) {
            return 0;
        }
        int meshGroupImageRes = OnboardingDeviceModel.fromModelOrDefault(list.get(0).getDeviceModel()).getMeshGroupImageRes();
        return meshGroupImageRes > 0 ? meshGroupImageRes : list.get(0).getDeviceImageRes();
    }

    public void b() {
        this.f79400h.g();
    }

    @NotNull
    public String g() {
        String g10 = this.f79402j.g();
        f0.o(g10, "accountContext.accountServerUrlNonNull");
        return g10;
    }

    public boolean i(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        List<GenericNetwork> b32 = this.f79401i.b3();
        f0.o(b32, "networkManager.networkList");
        if (!(!b32.isEmpty()) && this.f79401i.T2() == null && f0.g(list.get(0).getBrandType(), "Deco")) {
            for (TssDeviceBean foundByGatewayDevice : list) {
                if (foundByGatewayDevice.getFoundByGatewayDevice()) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public Set<String> j() {
        String mac;
        c T2 = this.f79401i.T2();
        if (this.f79401i.b3().isEmpty() || T2 == null) {
            return new LinkedHashSet();
        }
        List<String> I0 = T2.I0();
        r rVar = (r) t.a(T2, r.class);
        if (rVar.M0()) {
            for (IotClientBean next : rVar.K()) {
                if (next.isOnline() && (mac = next.getMac()) != null) {
                    I0.add(u.k2(mac, "-", "", false, 4, (Object) null));
                }
            }
        }
        f0.o(I0, "macList");
        return CollectionsKt___CollectionsKt.U5(I0);
    }

    public int k(@NotNull a aVar) {
        f0.p(aVar, "deviceImageResourceParams");
        String h10 = aVar.h();
        if (f0.g(h10, "Deco")) {
            return OnboardingDeviceModel.fromModelOrDefault(aVar.j()).getCategoryImageResource();
        }
        if (!f0.g(h10, "Tapo")) {
            return R.mipmap.ic_device_router;
        }
        IoTOnboardingDeviceModel fromDeviceModel = IoTOnboardingDeviceModel.fromDeviceModel(aVar.j());
        Integer num = null;
        Integer valueOf = fromDeviceModel != null ? Integer.valueOf(fromDeviceModel.getDeviceImageRes()) : null;
        IoTOnboardingDeviceModel fromDeviceType = IoTOnboardingDeviceModel.fromDeviceType(aVar.k());
        if (fromDeviceType != null) {
            num = Integer.valueOf(fromDeviceType.getDeviceImageRes());
        }
        return valueOf != null ? valueOf.intValue() : num != null ? num.intValue() : R.mipmap.ill_tss_default_device_icon;
    }

    @NotNull
    public Set<String> l() {
        return e1.f("Deco");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000e, code lost:
        r0 = r2.f79401i.T2();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean y() {
        /*
            r2 = this;
            com.tplink.libtpnetwork.mesh.global.MeshNetworkManager r0 = r2.f79401i
            java.util.List r0 = r0.b3()
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x000e
            return r1
        L_0x000e:
            com.tplink.libtpnetwork.mesh.global.MeshNetworkManager r0 = r2.f79401i
            com.tplink.libtpnetwork.mesh.context.c r0 = r0.T2()
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.I5()
            if (r0 == 0) goto L_0x001d
            r1 = 1
        L_0x001d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.tss.repository.b.y():boolean");
    }
}
