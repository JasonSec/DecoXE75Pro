package com.tplink.tpm5.component.more.wan.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.data.iptv.model.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010'\u001a\u00020$¢\u0006\u0004\b.\u0010/J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\f\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002J\f\u0010\n\u001a\u00020\t*\u00020\bH\u0002J\f\u0010\u000b\u001a\u00020\u0005*\u00020\u0006H\u0002J\f\u0010\f\u001a\u00020\b*\u00020\tH\u0002J\f\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0002J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0015\u001a\u00020\rH\u0002J\b\u0010\u0017\u001a\u00020\u0002H\u0002J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001bH\u0016J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0006H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0016J\b\u0010!\u001a\u00020\u0002H\u0016J\b\u0010\"\u001a\u00020\u0002H\u0016J\b\u0010#\u001a\u00020\u0002H\u0016R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R#\u0010-\u001a\n )*\u0004\u0018\u00010(0(8BX\u0002¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/tplink/tpm5/component/more/wan/repository/TopoIPTVRepository;", "Lo5/a;", "", "E", "D", "Lcom/tplink/tpm5/component/more/vlan/repository/bo/IPTVPortBean;", "Lcom/tplink/apps/data/iptv/model/b;", "u", "Lcom/tplink/tpm5/component/more/vlan/repository/bo/IPTVPortBean$Port;", "Lcom/tplink/apps/data/iptv/model/PortItem;", "w", "s", "v", "Lcom/tplink/tpm5/component/more/vlan/bean/DevicePortItem;", "Lcom/tplink/apps/data/iptv/model/a;", "t", "", "x", "", "portCount", "A", "devicePortItem", "B", "C", "e", "Landroidx/lifecycle/LiveData;", "h", "Lio/reactivex/z;", "n", "portInfo", "Lio/reactivex/a;", "j", "g", "o", "b", "isReadOnly", "Lcom/tplink/libtpnetwork/mesh/context/c;", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/vlan/repository/k;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "z", "()Lcom/tplink/tpm5/component/more/vlan/repository/k;", "mVlanRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoIPTVRepository implements o5.a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f70400a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f70401b = r.a(new TopoIPTVRepository$mVlanRepository$2(this));

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TopoIPTVRepository f70402a;

        public a(TopoIPTVRepository topoIPTVRepository) {
            this.f70402a = topoIPTVRepository;
        }

        public final b apply(k<VlanBean> kVar) {
            IPTVPortBean iptvPort;
            VlanBean vlanBean = (VlanBean) kVar.c();
            if (!(vlanBean == null || (iptvPort = vlanBean.getIptvPort()) == null)) {
                TopoIPTVRepository topoIPTVRepository = this.f70402a;
                f0.o(iptvPort, "iptvPort");
                b q10 = topoIPTVRepository.u(iptvPort);
                if (q10 != null) {
                    return q10;
                }
            }
            return new b((PortItem) null, (Integer) null, (Integer) null, (List) null, 15, (u) null);
        }
    }

    public TopoIPTVRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f70400a = cVar;
    }

    private final List<Integer> A(int i10) {
        return CollectionsKt___CollectionsKt.Q5(new l(0, i10 - 1));
    }

    private final List<PortItem> B(DevicePortItem devicePortItem) {
        ArrayList arrayList = new ArrayList();
        for (Integer portItem : devicePortItem.getPortIds()) {
            arrayList.add(new PortItem((Integer) null, devicePortItem.getDevice().getDeviceId(), portItem, devicePortItem.getDeviceName(), (Boolean) null, (Boolean) null, (Boolean) null, 112, (u) null));
        }
        return arrayList;
    }

    private final boolean C() {
        int i10 = 0;
        for (GenericDevice q02 : this.f70400a.u().j()) {
            if (ld.b.q0(q02)) {
                if (i10 != 0) {
                    return false;
                }
                i10++;
            }
        }
        return true;
    }

    private final boolean D() {
        if (this.f70400a.R4() || !this.f70400a.E3()) {
            return this.f70400a.R4() && (this.f70400a.v0() == 1 || (this.f70400a.v0() > 1 && C())) && ld.b.W(this.f70400a.j()) && ld.b.G(this.f70400a.j()) > 2;
        }
        return true;
    }

    private final boolean E() {
        return this.f70400a.R4() && this.f70400a.v0() > 1 && !C();
    }

    private final IPTVPortBean s(b bVar) {
        ArrayList arrayList;
        IPTVPortBean iPTVPortBean = new IPTVPortBean();
        List<PortItem> h10 = bVar.h();
        if (h10 != null) {
            Iterable<PortItem> iterable = h10;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (PortItem v10 : iterable) {
                arrayList.add(v(v10));
            }
        } else {
            arrayList = null;
        }
        iPTVPortBean.setPorts(arrayList);
        return iPTVPortBean;
    }

    private final com.tplink.apps.data.iptv.model.a t(DevicePortItem devicePortItem) {
        String deviceName = devicePortItem.getDeviceName();
        String deviceMac = devicePortItem.getDevice().getDeviceMac();
        String deviceId = devicePortItem.getDevice().getDeviceId();
        Boolean valueOf = Boolean.valueOf(ld.b.s0(devicePortItem.getDevice()));
        List<PortItem> B = B(devicePortItem);
        int categoryImageResource = OnboardingDeviceModel.fromModelOrDefault(devicePortItem.getDevice().getDeviceModel()).getCategoryImageResource();
        int deviceMultiPortImageResource = OnboardingDeviceModel.fromModelOrDefault(devicePortItem.getDevice().getDeviceModel()).getDeviceMultiPortImageResource();
        Boolean valueOf2 = Boolean.valueOf(devicePortItem.getDevice().isMasterDevice());
        Boolean valueOf3 = Boolean.valueOf(ld.b.s0(devicePortItem.getDevice()));
        Boolean valueOf4 = Boolean.valueOf(ld.b.F0(devicePortItem.getDevice()));
        Boolean valueOf5 = Boolean.valueOf(ld.b.l0(devicePortItem.getDevice()));
        boolean z10 = true;
        Boolean valueOf6 = Boolean.valueOf(ld.b.t0(devicePortItem.getDevice()) && ld.b.t(devicePortItem.getDevice()) == EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE);
        if (!ld.b.t0(devicePortItem.getDevice()) || ld.b.t(devicePortItem.getDevice()) != EnumDeviceInternetErrorType.MOBILE_5G_BACKUP_ONLINE) {
            z10 = false;
        }
        Boolean valueOf7 = Boolean.valueOf(z10);
        Boolean valueOf8 = Boolean.valueOf(ld.b.q0(devicePortItem.getDevice()));
        DeviceComboBean e10 = ld.b.e(devicePortItem.getDevice());
        return new com.tplink.apps.data.iptv.model.a(deviceName, deviceMac, deviceId, valueOf, B, categoryImageResource, deviceMultiPortImageResource, valueOf2, valueOf3, valueOf4, valueOf5, valueOf6, valueOf7, valueOf8, e10 != null ? Integer.valueOf(e10.getIndex()) : null, ld.b.n(devicePortItem.getDevice()));
    }

    /* access modifiers changed from: private */
    public final b u(IPTVPortBean iPTVPortBean) {
        IPTVPortBean.Port uplinkPort = iPTVPortBean.getUplinkPort();
        ArrayList arrayList = null;
        PortItem w10 = uplinkPort != null ? w(uplinkPort) : null;
        Integer maxPort = iPTVPortBean.getMaxPort();
        Integer wanPort = iPTVPortBean.getWanPort();
        List<IPTVPortBean.Port> ports = iPTVPortBean.getPorts();
        if (ports != null) {
            Iterable<IPTVPortBean.Port> iterable = ports;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (IPTVPortBean.Port port : iterable) {
                f0.o(port, "it");
                arrayList.add(w(port));
            }
        }
        return new b(w10, maxPort, wanPort, arrayList);
    }

    private final IPTVPortBean.Port v(PortItem portItem) {
        Integer index = portItem.getIndex();
        int i10 = 0;
        int intValue = index != null ? index.intValue() : 0;
        String deviceId = portItem.getDeviceId();
        Integer port = portItem.getPort();
        if (port != null) {
            i10 = port.intValue();
        }
        return new IPTVPortBean.Port(intValue, deviceId, i10);
    }

    private final PortItem w(IPTVPortBean.Port port) {
        return new PortItem(Integer.valueOf(port.getIndex()), port.getDeviceId(), Integer.valueOf(port.getPortId()), (String) null, (Boolean) null, (Boolean) null, (Boolean) null, 120, (u) null);
    }

    private final List<DevicePortItem> x() {
        DevicePortItem devicePortItem;
        ArrayList arrayList = new ArrayList();
        if (E() || !D()) {
            for (GenericDevice next : this.f70400a.f44351b.F()) {
                if (ld.b.q0(next)) {
                    if (!ld.b.W(next)) {
                        devicePortItem = new DevicePortItem(next, 0, 1);
                    } else {
                        devicePortItem = new DevicePortItem(next, A(ld.b.G(next)));
                    }
                    arrayList.add(devicePortItem);
                }
            }
            return arrayList;
        }
        arrayList.add(new DevicePortItem(this.f70400a.j(), A(ld.b.G(this.f70400a.j()))));
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final b y(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (b) lVar.invoke(obj);
    }

    private final com.tplink.tpm5.component.more.vlan.repository.k z() {
        return (com.tplink.tpm5.component.more.vlan.repository.k) this.f70401b.getValue();
    }

    public boolean b() {
        return true;
    }

    public int e() {
        return 3;
    }

    @NotNull
    public List<com.tplink.apps.data.iptv.model.a> g() {
        Iterable<DevicePortItem> x10 = x();
        ArrayList arrayList = new ArrayList(v.Z(x10, 10));
        for (DevicePortItem t10 : x10) {
            arrayList.add(t(t10));
        }
        return arrayList;
    }

    @NotNull
    public LiveData<b> h() {
        LiveData<k<VlanBean>> C = z().C();
        f0.o(C, "mVlanRepository.vlanInfoLiveData");
        LiveData<b> b10 = r0.b(C, new a(this));
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean isReadOnly() {
        return this.f70400a.G();
    }

    @NotNull
    public io.reactivex.a j(@NotNull b bVar) {
        f0.p(bVar, "portInfo");
        VlanBean vlanBean = new VlanBean();
        vlanBean.setIptvPort(s(bVar));
        io.reactivex.a U = z().U(vlanBean);
        f0.o(U, "mVlanRepository.setVlan(info)");
        return U;
    }

    @NotNull
    public z<b> n() {
        z<R> map = z().A().map(new y(new TopoIPTVRepository$getIPTVPortInfo$1(this)));
        f0.o(map, "override fun getIPTVPort…ortInfo()\n        }\n    }");
        return map;
    }

    public boolean o() {
        return this.f70400a.R4() || this.f70400a.E3();
    }
}
