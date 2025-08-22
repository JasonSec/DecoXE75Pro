package com.tplink.tpm5.component.smart.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCMeshDeviceBean;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.more.camerasecurity.repository.g;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.e;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.component.smart.iotonboarding.bean.a;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import k5.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\\\u001a\u00020\u0002¢\u0006\u0004\b{\u0010|J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0016\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016J\u0016\u0010\u0014\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0017H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\fH\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016J\u0014\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f0\u001cH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\fH\u0016J\b\u0010$\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020\u0004H\u0016J\b\u0010&\u001a\u00020\u0004H\u0016J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\fH\u0016J\b\u0010(\u001a\u00020\u0019H\u0016J\b\u0010)\u001a\u00020\u0004H\u0016J\b\u0010*\u001a\u00020\nH\u0016J\b\u0010+\u001a\u00020\nH\u0016J\b\u0010,\u001a\u00020\nH\u0016J\b\u0010-\u001a\u00020\nH\u0016J\b\u0010.\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020\nH\u0016J\b\u00100\u001a\u00020\nH\u0016J\b\u00101\u001a\u00020\nH\u0016J\b\u00102\u001a\u00020\nH\u0016J\b\u00103\u001a\u00020\nH\u0016J\b\u00104\u001a\u00020\nH\u0016J\b\u00105\u001a\u00020\nH\u0016J\b\u00106\u001a\u00020\nH\u0016J\b\u00107\u001a\u00020\nH\u0016J\b\u00108\u001a\u00020\nH\u0016J\b\u00109\u001a\u00020\nH\u0016J\b\u0010:\u001a\u00020\nH\u0016J\b\u0010;\u001a\u00020\nH\u0016J\b\u0010<\u001a\u00020\nH\u0016J\b\u0010=\u001a\u00020\nH\u0016J\b\u0010>\u001a\u00020\nH\u0016J\b\u0010?\u001a\u00020\nH\u0016J\b\u0010@\u001a\u00020\nH\u0016J\b\u0010A\u001a\u00020\nH\u0016J\b\u0010B\u001a\u00020\nH\u0016J\b\u0010C\u001a\u00020\nH\u0016J\b\u0010D\u001a\u00020\nH\u0016J\b\u0010E\u001a\u00020\nH\u0016J\b\u0010F\u001a\u00020\nH\u0016J\b\u0010G\u001a\u00020\nH\u0016J\b\u0010H\u001a\u00020\nH\u0016J\b\u0010I\u001a\u00020\nH\u0016J\b\u0010J\u001a\u00020\nH\u0016J\b\u0010K\u001a\u00020\nH\u0016J\b\u0010L\u001a\u00020\nH\u0016J\b\u0010M\u001a\u00020\nH\u0016J\b\u0010N\u001a\u00020\nH\u0016J\b\u0010O\u001a\u00020\nH\u0016J\b\u0010P\u001a\u00020\nH\u0016J\b\u0010Q\u001a\u00020\nH\u0016J\b\u0010R\u001a\u00020\nH\u0016J\b\u0010S\u001a\u00020\nH\u0016J\u0016\u0010U\u001a\u00020\u00122\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00190\fH\u0016J\u0016\u0010W\u001a\u00020\u00122\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00190\fH\u0016J\b\u0010X\u001a\u00020\u0012H\u0016J\u0006\u0010Y\u001a\u00020\u0004J\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u0014\u0010\\\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010[R#\u0010b\u001a\n ^*\u0004\u0018\u00010]0]8BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010_\u001a\u0004\b`\u0010aR#\u0010f\u001a\n ^*\u0004\u0018\u00010c0c8BX\u0002¢\u0006\f\n\u0004\b0\u0010_\u001a\u0004\bd\u0010eR#\u0010j\u001a\n ^*\u0004\u0018\u00010g0g8BX\u0002¢\u0006\f\n\u0004\b \u0010_\u001a\u0004\bh\u0010iR#\u0010n\u001a\n ^*\u0004\u0018\u00010k0k8BX\u0002¢\u0006\f\n\u0004\b*\u0010_\u001a\u0004\bl\u0010mR#\u0010r\u001a\n ^*\u0004\u0018\u00010o0o8BX\u0002¢\u0006\f\n\u0004\b.\u0010_\u001a\u0004\bp\u0010qR#\u0010v\u001a\n ^*\u0004\u0018\u00010s0s8BX\u0002¢\u0006\f\n\u0004\bR\u0010_\u001a\u0004\bt\u0010uR\u001b\u0010z\u001a\u00020w8BX\u0002¢\u0006\f\n\u0004\b+\u0010_\u001a\u0004\bx\u0010y¨\u0006}"}, d2 = {"Lcom/tplink/tpm5/component/smart/repository/TopoIoTMetadataRepository;", "Lk5/b;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "", "t0", "Lcom/tplink/libtpnetwork/cloud/basic/device/TCMeshDeviceBean;", "u0", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "bean", "", "D0", "", "Lcom/tplink/tpm5/component/smart/iotonboarding/bean/a;", "F0", "E0", "Lcom/tplink/apps/data/iot/client/model/network/SimpleClientBean;", "blockBeanList", "Lio/reactivex/a;", "i0", "i", "b", "C", "Landroidx/lifecycle/LiveData;", "k", "", "e0", "j", "Lio/reactivex/z;", "a", "V", "Lcom/tplink/cloud/context/TCAccountBean;", "d", "Li5/b;", "N", "Li5/a;", "d0", "Z", "n", "S", "P", "K", "e", "h", "R", "U", "f", "M", "c", "m", "f0", "b0", "j0", "g0", "p", "a0", "v", "J", "X", "L", "s", "Y", "z", "I", "x", "r", "l", "E", "A", "B", "F", "u", "t", "W", "O", "G", "q", "Q", "y", "h0", "c0", "o", "g", "H", "allowList", "T", "unblockLis", "w", "D", "C0", "p0", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "x0", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "meshClientRepository", "Lcom/tplink/tpm5/component/more/camerasecurity/repository/g;", "w0", "()Lcom/tplink/tpm5/component/more/camerasecurity/repository/g;", "meshCameraSecurityRepository", "Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "A0", "()Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "meshWirelessRepository", "Lcom/tplink/libtpnetwork/mesh/repository/s1;", "z0", "()Lcom/tplink/libtpnetwork/mesh/repository/s1;", "meshNetworkRepository", "Lcom/tplink/tpm5/component/smart/client/repository/r;", "y0", "()Lcom/tplink/tpm5/component/smart/client/repository/r;", "meshIoTDeviceRepository", "Lcom/tplink/tpm5/component/network/qos/repository/e;", "v0", "()Lcom/tplink/tpm5/component/network/qos/repository/e;", "meshBandWidthRepository", "Lcom/tplink/libtpnetwork/cloud/basic/repository/TCDeviceRepository;", "B0", "()Lcom/tplink/libtpnetwork/cloud/basic/repository/TCDeviceRepository;", "tcDeviceRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoIoTMetadataRepository implements b {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f79185a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f79186b = r.a(new TopoIoTMetadataRepository$meshClientRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f79187c = r.a(new TopoIoTMetadataRepository$meshCameraSecurityRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f79188d = r.a(new TopoIoTMetadataRepository$meshWirelessRepository$2(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f79189e = r.a(new TopoIoTMetadataRepository$meshNetworkRepository$2(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f79190f = r.a(new TopoIoTMetadataRepository$meshIoTDeviceRepository$2(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f79191g = r.a(new TopoIoTMetadataRepository$meshBandWidthRepository$2(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f79192h = r.a(new TopoIoTMetadataRepository$tcDeviceRepository$2(this));

    @Inject
    public TopoIoTMetadataRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f79185a = cVar;
        v0().i().subscribe();
    }

    private final MeshWirelessRepository A0() {
        return (MeshWirelessRepository) this.f79188d.getValue();
    }

    private final TCDeviceRepository B0() {
        return (TCDeviceRepository) this.f79192h.getValue();
    }

    /* access modifiers changed from: private */
    public final boolean D0(ClientBean clientBean) {
        List<String> q10 = w0().q();
        f0.o(q10, "meshCameraSecurityReposi…CameraSecurityBlockList()");
        return q10.contains(clientBean.getMac());
    }

    private final List<a> E0() {
        if (!this.f79185a.b8() || A0().s0() == null || A0().s0().f() == null) {
            return new ArrayList();
        }
        k<WirelessMloInfoBean> f10 = A0().s0().f();
        f0.m(f10);
        WirelessMloInfoBean wirelessMloInfoBean = (WirelessMloInfoBean) f10.c();
        if (wirelessMloInfoBean == null) {
            return new ArrayList();
        }
        if (!wirelessMloInfoBean.is2g4Enable() || !WirelessBandBean.enableIoTOnboardingEncryptionMode(wirelessMloInfoBean.getMlo().getEncryptionMode())) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a(wirelessMloInfoBean.getMlo().getSsid(), wirelessMloInfoBean.getMlo().getPassword(), wirelessMloInfoBean.getMlo().getEncryptionMode(), "NETWORK_MLO"));
        return arrayList;
    }

    private final List<a> F0() {
        if (!(A0().p0() == null || A0().p0().f() == null)) {
            k<WirelessInfoBean> f10 = A0().p0().f();
            f0.m(f10);
            if (f10.c() != null) {
                k<WirelessInfoBean> f11 = A0().p0().f();
                f0.m(f11);
                Object c10 = f11.c();
                f0.m(c10);
                WirelessInfoBean wirelessInfoBean = (WirelessInfoBean) c10;
                if ((wirelessInfoBean != null ? wirelessInfoBean.getBandOn2G4() : null) == null) {
                    return new ArrayList();
                }
                WirelessBandBean bandOn2G4 = wirelessInfoBean.getBandOn2G4();
                ArrayList arrayList = new ArrayList();
                WirelessIoTBean iot = bandOn2G4.getIot();
                if (wirelessInfoBean.isWirelessIoTBand2G4Enable() && WirelessBandBean.enableIoTOnboardingEncryptionMode(iot.getEncryptionMode())) {
                    arrayList.add(new a(iot.getSsid(), iot.getPassword(), iot.getEncryptionMode(), "NETWORK_IOT"));
                }
                WirelessHostBean host = bandOn2G4.getHost();
                if (wirelessInfoBean.isWirelessHostBand2G4Enable() && WirelessBandBean.enableIoTOnboardingEncryptionMode(host.getEncryptionMode())) {
                    arrayList.add(new a(host.getSsid(), host.getPassword(), host.getEncryptionMode(), "NETWORK_MAIN"));
                }
                WirelessGuestBean guest = bandOn2G4.getGuest();
                if (wirelessInfoBean.isWirelessGuestBand2G4Enable() && WirelessBandBean.enableIoTOnboardingEncryptionMode(guest.getEncryptionMode())) {
                    arrayList.add(new a(guest.getSsid(), guest.getPassword(), guest.getEncryptionMode(), "NETWORK_GUEST"));
                }
                return arrayList;
            }
        }
        return new ArrayList();
    }

    /* access modifiers changed from: private */
    public static final Boolean q0(gm.p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return (Boolean) pVar.invoke(obj, obj2);
    }

    /* access modifiers changed from: private */
    public static final Boolean r0(List list) {
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public static final List s0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    private final int t0(c cVar) {
        if (cVar.M0()) {
            return 2;
        }
        if (u0() != null) {
            return C0() > 0 ? 4 : 5;
        }
        return 3;
    }

    private final TCMeshDeviceBean u0() {
        TCMeshDeviceBean a02 = z0().a0();
        f0.o(a02, "meshNetworkRepository.getDecomposedZigbeeMaster()");
        return a02;
    }

    private final e v0() {
        return (e) this.f79191g.getValue();
    }

    private final g w0() {
        return (g) this.f79187c.getValue();
    }

    private final k0 x0() {
        return (k0) this.f79186b.getValue();
    }

    private final r y0() {
        return (r) this.f79190f.getValue();
    }

    private final s1 z0() {
        return (s1) this.f79189e.getValue();
    }

    public boolean A() {
        return this.f79185a.H5();
    }

    public boolean B() {
        return this.f79185a.I5();
    }

    @NotNull
    public io.reactivex.a C() {
        String str;
        z<WirelessMloInfoBean> zVar;
        if (this.f79185a.b8()) {
            zVar = A0().r0();
            str = "{\n            meshWirele…wirelessMloInfo\n        }";
        } else {
            zVar = z.just(new WirelessMloInfoBean());
            str = "{\n            Observable…sMloInfoBean())\n        }";
        }
        f0.o(zVar, str);
        io.reactivex.a ignoreElements = z.zip(zVar, A0().n0(), new d0(TopoIoTMetadataRepository$getAllWirelessInfo$1.f79193a)).ignoreElements();
        f0.o(ignoreElements, "zip<WirelessMloInfoBean,…       }.ignoreElements()");
        return ignoreElements;
    }

    public final int C0() {
        return y0().D0();
    }

    @NotNull
    public io.reactivex.a D() {
        io.reactivex.a ignoreElements = w0().s().ignoreElements();
        f0.o(ignoreElements, "meshCameraSecurityReposi…tyInfo().ignoreElements()");
        return ignoreElements;
    }

    public boolean E() {
        return this.f79185a.E5();
    }

    public boolean F() {
        return this.f79185a.w5();
    }

    public boolean G() {
        return this.f79185a.E7();
    }

    public boolean H() {
        return this.f79185a.B9(B0().x4());
    }

    public boolean I() {
        return this.f79185a.q5();
    }

    public boolean J() {
        return this.f79185a.k5();
    }

    public int K() {
        c cVar = this.f79185a;
        return cVar.N() ? cVar.M0() ? 2 : 3 : t0(cVar);
    }

    public boolean L() {
        return this.f79185a.F5();
    }

    public boolean M() {
        return this.f79185a.V1();
    }

    @NotNull
    public List<i5.b> N() {
        return f0.j(p0());
    }

    public boolean O() {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0012, code lost:
        r0 = r0.getDeviceNickname();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String P() {
        /*
            r2 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r2.f79185a
            boolean r0 = r0.M0()
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x001b
            com.tplink.libtpnetwork.mesh.context.c r0 = r2.f79185a
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.K0()
            if (r0 == 0) goto L_0x0032
            java.lang.String r0 = r0.getDeviceNickname()
            if (r0 != 0) goto L_0x0019
            goto L_0x0032
        L_0x0019:
            r1 = r0
            goto L_0x0032
        L_0x001b:
            com.tplink.libtpnetwork.mesh.context.c r0 = r2.f79185a
            boolean r0 = r0.N()
            if (r0 != 0) goto L_0x0032
            com.tplink.libtpnetwork.cloud.basic.device.TCMeshDeviceBean r0 = r2.u0()
            if (r0 == 0) goto L_0x0032
            java.lang.String r1 = r0.getDisplayName()
            java.lang.String r0 = "coordinator.displayName"
            kotlin.jvm.internal.f0.o(r1, r0)
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.repository.TopoIoTMetadataRepository.P():java.lang.String");
    }

    public boolean Q() {
        return y0().O0();
    }

    public boolean R() {
        return this.f79185a.H1();
    }

    @NotNull
    public List<i5.a> S() {
        ArrayList arrayList = new ArrayList();
        GenericNetwork f10 = this.f79185a.w().f();
        if (f10 != null) {
            arrayList.addAll(f0.d(f10.F()));
        }
        return arrayList;
    }

    @NotNull
    public io.reactivex.a T(@NotNull List<String> list) {
        f0.p(list, "allowList");
        io.reactivex.a Y1 = x0().Y1(list);
        f0.o(Y1, "meshClientRepository.rem…llowClientList(allowList)");
        return Y1;
    }

    public boolean U() {
        return this.f79185a.I1();
    }

    @NotNull
    public List<SimpleClientBean> V() {
        List<ClientBlockBean> y02 = x0().y0();
        f0.o(y02, "meshClientRepository.getDeviceWhiteList()");
        return f0.h(y02);
    }

    public boolean W() {
        return this.f79185a.p5();
    }

    public boolean X() {
        return this.f79185a.l5();
    }

    public boolean Y() {
        return this.f79185a.n5();
    }

    public int Z() {
        return x0().M0();
    }

    @NotNull
    public z<List<SimpleClientBean>> a() {
        z<R> map = x0().l0().map(new c0(new TopoIoTMetadataRepository$getClientList$1(this)));
        f0.o(map, "override fun getClientLi…ap result\n        }\n    }");
        return map;
    }

    public boolean a0() {
        return this.f79185a.j5();
    }

    @NotNull
    public List<SimpleClientBean> b() {
        ArrayList arrayList = new ArrayList();
        List<ClientBean> d02 = x0().d0();
        f0.o(d02, "meshClientRepository.allClients");
        for (ClientBean clientBean : d02) {
            f0.o(clientBean, "it");
            arrayList.add(f0.f(clientBean, false, D0(clientBean)));
        }
        return arrayList;
    }

    public boolean b0() {
        return this.f79185a.f5();
    }

    public boolean c() {
        return this.f79185a.c2();
    }

    public boolean c0() {
        return this.f79185a.d9();
    }

    @NotNull
    public TCAccountBean d() {
        TCAccountBean d10 = this.f79185a.g().d();
        f0.o(d10, "networkContext.getAccountContext().getAccount()");
        return d10;
    }

    @NotNull
    public i5.a d0() {
        String r10 = this.f79185a.r();
        String m10 = this.f79185a.m();
        String str = m10 == null ? "" : m10;
        String l10 = this.f79185a.l();
        return new i5.a("", "", -1, true, "", true, r10, str, l10 == null ? "" : l10);
    }

    public boolean e() {
        BandWidthBean j10 = v0().j();
        if (j10 != null) {
            return j10.isHasSetBandwidth();
        }
        return false;
    }

    @NotNull
    public List<String> e0() {
        List<String> q10 = w0().q();
        f0.o(q10, "meshCameraSecurityReposi…CameraSecurityBlockList()");
        return q10;
    }

    public boolean f() {
        return this.f79185a.N1();
    }

    public boolean f0() {
        return x0().g1();
    }

    public boolean g() {
        return this.f79185a.l9();
    }

    public boolean g0() {
        return this.f79185a.x5();
    }

    public boolean h() {
        return this.f79185a.Q0();
    }

    public boolean h0() {
        return x0().l1();
    }

    @NotNull
    public io.reactivex.a i(@NotNull List<? extends SimpleClientBean> list) {
        f0.p(list, "blockBeanList");
        io.reactivex.a U = x0().U(f0.b(list));
        f0.o(U, "meshClientRepository.blo…eshClientBlockBeanList())");
        return U;
    }

    @NotNull
    public io.reactivex.a i0(@NotNull List<? extends SimpleClientBean> list) {
        f0.p(list, "blockBeanList");
        io.reactivex.a O = x0().O(f0.b(list));
        f0.o(O, "meshClientRepository.add…eshClientBlockBeanList())");
        return O;
    }

    @NotNull
    public List<SimpleClientBean> j() {
        List<ClientBlockBean> x02 = x0().x0();
        f0.o(x02, "meshClientRepository.getDeviceBlockBeanList()");
        return f0.h(x02);
    }

    public boolean j0() {
        return this.f79185a.g5();
    }

    @NotNull
    public LiveData<Boolean> k() {
        LiveData<Boolean> b10 = r0.b(x0().g0(), new e0());
        f0.o(b10, "map(meshClientRepository…return@map true\n        }");
        return b10;
    }

    public boolean l() {
        return this.f79185a.D5();
    }

    public boolean m() {
        return this.f79185a.t3();
    }

    public int n() {
        return x0().N0();
    }

    public boolean o() {
        return this.f79185a.o9();
    }

    public boolean p() {
        return this.f79185a.i5();
    }

    @NotNull
    public final List<a> p0() {
        List<a> F0 = F0();
        List<a> E0 = E0();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(F0);
        arrayList.addAll(E0);
        return arrayList;
    }

    public boolean q() {
        return this.f79185a.R7();
    }

    public boolean r() {
        return this.f79185a.t5();
    }

    public boolean s() {
        return this.f79185a.u5();
    }

    public boolean t() {
        return this.f79185a.L5();
    }

    public boolean u() {
        return this.f79185a.K5();
    }

    public boolean v() {
        return this.f79185a.c7();
    }

    @NotNull
    public io.reactivex.a w(@NotNull List<String> list) {
        f0.p(list, "unblockLis");
        io.reactivex.a x22 = x0().x2(list);
        f0.o(x22, "meshClientRepository.unblockClientList(unblockLis)");
        return x22;
    }

    public boolean x() {
        return this.f79185a.s5();
    }

    public boolean y() {
        return y0().P0();
    }

    public boolean z() {
        return this.f79185a.e6();
    }
}
