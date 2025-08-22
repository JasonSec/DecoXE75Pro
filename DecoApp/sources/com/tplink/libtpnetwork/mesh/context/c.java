package com.tplink.libtpnetwork.mesh.context;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.n;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCMeshDeviceBean;
import com.tplink.libtpnetwork.mesh.common.MeshTmpDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.result.NegotiationResult;
import com.tplink.libtpnetwork.utils.livedata.SingleMediatorLiveEvent;
import com.tplink.tmp.business.h;
import com.tplink.tmp.business.v2.t;
import com.tplink.tmp.tmp.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import ld.b;
import mb.d;

public class c extends com.tplink.apps.network.manager.context.a {

    /* renamed from: i  reason: collision with root package name */
    private final SingleMediatorLiveEvent<k<NetworkConnectionResult>> f56183i;

    /* renamed from: j  reason: collision with root package name */
    private String f56184j = "";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f56185a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.extensions.resource.ResourceStatus[] r0 = com.tplink.apps.extensions.resource.ResourceStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f56185a = r0
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f56185a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.ERROR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f56185a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.context.c.a.<clinit>():void");
        }
    }

    public c(@NonNull d dVar, @NonNull GenericNetwork genericNetwork) {
        super(dVar, genericNetwork);
        SingleMediatorLiveEvent<k<NetworkConnectionResult>> singleMediatorLiveEvent = new SingleMediatorLiveEvent<>();
        this.f56183i = singleMediatorLiveEvent;
        singleMediatorLiveEvent.r(v(), new b(this));
    }

    public c(@NonNull d dVar, @NonNull GenericNetwork genericNetwork, @Nullable String str, @Nullable String str2) {
        super(dVar, genericNetwork, str, str2);
        SingleMediatorLiveEvent<k<NetworkConnectionResult>> singleMediatorLiveEvent = new SingleMediatorLiveEvent<>();
        this.f56183i = singleMediatorLiveEvent;
        singleMediatorLiveEvent.r(v(), new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D9(NetworkConnectionResult networkConnectionResult) {
        this.f56183i.n(k.m(networkConnectionResult));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E9(NetworkConnectionResult networkConnectionResult) {
        this.f56183i.n(k.m(networkConnectionResult));
    }

    private boolean k8(EnumComponent enumComponent) {
        if (V(enumComponent.getName())) {
            return this.f44351b.X(enumComponent.getName(), 1);
        }
        return false;
    }

    private boolean m8(EnumComponent enumComponent) {
        if (!V(enumComponent.getName())) {
            return false;
        }
        if (!b6()) {
            return true;
        }
        return !k8(enumComponent);
    }

    private TmpGenericDevice n0(GenericDevice genericDevice, @NonNull Map<String, ? extends TmpGenericDevice> map) {
        MeshTmpDevice meshTmpDevice;
        EnumDeviceInetStatus enumDeviceInetStatus;
        TmpGenericDevice tmpGenericDevice = (TmpGenericDevice) map.get(genericDevice.getDeviceIdMd5());
        if (tmpGenericDevice != null) {
            return tmpGenericDevice;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        if (tmpDevice instanceof MeshTmpDevice) {
            if (genericDevice.isMasterDevice()) {
                meshTmpDevice = (MeshTmpDevice) tmpDevice;
                meshTmpDevice.setInetErrorMsg(EnumDeviceInternetErrorType.INTERNET_WELL);
                enumDeviceInetStatus = EnumDeviceInetStatus.DEVICE_INET_STATUS_ONLINE;
            } else if (!map.isEmpty()) {
                meshTmpDevice = (MeshTmpDevice) tmpDevice;
                meshTmpDevice.setInetErrorMsg(EnumDeviceInternetErrorType.INTERNET_MISSING);
                enumDeviceInetStatus = EnumDeviceInetStatus.DEVICE_INET_STATUS_OFFLINE;
            }
            meshTmpDevice.setInetStatus(enumDeviceInetStatus);
        }
        return tmpDevice;
    }

    private boolean n8(EnumComponent enumComponent) {
        if (V(enumComponent.getName()) && b6()) {
            return k8(enumComponent);
        }
        return false;
    }

    private boolean p4() {
        return this.f44351b.X(EnumComponent.HOMECARE_AVIRA.getName(), 16);
    }

    private boolean q4() {
        return this.f44351b.X(EnumComponent.HOMECARE_AVIRA.getName(), 32);
    }

    public LiveData<k<NetworkConnectionResult>> A0() {
        return this.f56183i;
    }

    public boolean A1() {
        return V(EnumComponent.WIRELESS_BANDWIDTH_ENHANCE.getName());
    }

    public boolean A2() {
        return V(EnumComponent.DSL_SETTING.getName());
    }

    public boolean A3() {
        EnumComponent enumComponent;
        if (B3()) {
            enumComponent = EnumComponent.ECO_MODE;
        } else if (!y3()) {
            return false;
        } else {
            enumComponent = EnumComponent.ECO_MODE_ADVANCED;
        }
        return k8(enumComponent);
    }

    public boolean A4() {
        EnumComponent enumComponent = EnumComponent.HY_EXT_ANTENNA;
        return V(enumComponent.getName()) && !this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean A5() {
        return w5();
    }

    public boolean A6() {
        return m7() || W3();
    }

    public boolean A7() {
        return r4() ? q4() : g4();
    }

    public boolean A8() {
        return k8(EnumComponent.UPNP);
    }

    public boolean A9() {
        return V(EnumComponent.YOUTUBE_RESTRICTED.getName());
    }

    public String B0() {
        return this.f44351b.I();
    }

    public boolean B1() {
        return V(EnumComponent.BANDWIDTH.getName());
    }

    public boolean B2() {
        return X(EnumComponent.DS_LITE.getName(), 2);
    }

    public boolean B3() {
        return !V(EnumComponent.ECO_MODE_ADVANCED.getName()) && V(EnumComponent.ECO_MODE.getName());
    }

    public boolean B4() {
        EnumComponent enumComponent = EnumComponent.HY_MOBILE_CPE;
        return V(enumComponent.getName()) && !this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean B5() {
        return w5() || o5();
    }

    public boolean B6() {
        return X(EnumComponent.OPERATION_MODE.getName(), 2);
    }

    public boolean B7() {
        return V(EnumComponent.SECURITY_PRO.getName());
    }

    public boolean B8() {
        return k8(EnumComponent.USB_SERVICE);
    }

    public boolean B9(List<TCMeshDeviceBean> list) {
        if (N() || M0() || j() == null) {
            return false;
        }
        String x10 = x();
        if (x10.isEmpty()) {
            return false;
        }
        int i10 = 0;
        for (TCMeshDeviceBean groupId : list) {
            if (x10.equals(groupId.getGroupId())) {
                i10++;
            }
        }
        return i10 == this.f44351b.k();
    }

    public List<GenericDevice> C0() {
        return b.y(this.f44351b);
    }

    public boolean C1() {
        return V(EnumComponent.BANDWIDTH_SWITCH.getName());
    }

    public boolean C2() {
        return V(EnumComponent.DS_LITE.getName());
    }

    public boolean C3() {
        return k8(EnumComponent.EXT_ANTENNA);
    }

    public boolean C4() {
        EnumComponent enumComponent = EnumComponent.HY_NETWORK_SEARCH;
        return V(enumComponent.getName()) && !this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean C5() {
        return w5() || u5() || E5();
    }

    public boolean C6() {
        return k8(EnumComponent.OPERATION_MODE);
    }

    public boolean C7() {
        if (A6()) {
            return A7();
        }
        Boolean p02 = ((n) com.tplink.apps.network.cloud.c.c(this.f44350a).a(NbuBillingIntegratedRepository.class)).p0(P(), B());
        return p02 != null ? p02.booleanValue() : A7();
    }

    public boolean C8() {
        return V(EnumComponent.USB_SERVICE.getName());
    }

    public boolean C9() {
        ProviderExtraBean y02 = y0();
        return y02 != null && "ziggo".equals(y02.getProvider());
    }

    public List<GenericDevice> D0() {
        return b.z(this.f44351b);
    }

    public boolean D1(int i10) {
        return X(EnumComponent.BANDWIDTH_SWITCH.getName(), i10);
    }

    public boolean D2() {
        return W(EnumComponent.DS_LITE.getName(), 3);
    }

    public boolean D3() {
        return V(EnumComponent.EXT_ANTENNA.getName());
    }

    public boolean D4() {
        EnumComponent enumComponent = EnumComponent.HY_OFFLINE_DETECTION;
        return V(enumComponent.getName()) && !this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean D5() {
        return X(EnumComponent.IOT_TAPO.getName(), 2);
    }

    public boolean D6() {
        return V(EnumComponent.OPERATION_MODE.getName());
    }

    public boolean D7() {
        if (r4()) {
            return B7();
        }
        if (A6()) {
            return h4();
        }
        Boolean M = ((n) com.tplink.apps.network.cloud.c.c(this.f44350a).a(NbuBillingIntegratedRepository.class)).M(P(), B());
        return M != null ? M.booleanValue() && h4() : h4();
    }

    public boolean D8() {
        return k8(EnumComponent.USB_SHARING);
    }

    public List<GenericDevice> E0() {
        return b.A(this.f44351b);
    }

    public boolean E1(int i10) {
        return X(EnumComponent.BANDWIDTH.getName(), i10);
    }

    public boolean E2() {
        return W(EnumComponent.DATA_ANALYSIS.getName(), 3);
    }

    public boolean E3() {
        return V(EnumComponent.FAP_IPTV_PORT.getName());
    }

    public boolean E4() {
        EnumComponent enumComponent = EnumComponent.HY_PIN;
        return V(enumComponent.getName()) && !this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean E5() {
        return V(EnumComponent.IOT_TAPO.getName());
    }

    public boolean E6() {
        return U(EnumComponent.OPERATION_MODE.getName(), 2);
    }

    public boolean E7() {
        return V(EnumComponent.SECURITY.getName());
    }

    public boolean E8() {
        return V(EnumComponent.USB_SHARING.getName());
    }

    public EnumOperationMode F0() {
        return b.D(this.f44351b);
    }

    public boolean F1() {
        return k8(EnumComponent.BEAMFORMING);
    }

    public boolean F2() {
        return V(EnumComponent.DATA_ANALYSIS.getName());
    }

    public boolean F3() {
        return l8(EnumComponent.F_SECURE);
    }

    public boolean F4() {
        EnumComponent enumComponent = EnumComponent.HY_RADIO_FREQUENCY;
        return V(enumComponent.getName()) && !this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean F5() {
        return X(EnumComponent.IOT_TPRA.getName(), 2);
    }

    public boolean F6() {
        return V(EnumComponent.OUTDOOR_MOUNTING.getName());
    }

    public boolean F7(int i10) {
        return X(EnumComponent.SECURITY.getName(), i10);
    }

    public boolean F8() {
        return X(EnumComponent.V6_PLUS.getName(), 2);
    }

    public void F9(boolean z10) {
        this.f44351b.k0(z10);
    }

    public List<Integer> G0() {
        return this.f44351b.P(EnumComponent.QS_SUPPORT_RE_MODEL.getName());
    }

    public boolean G1() {
        return V(EnumComponent.BEAMFORMING.getName());
    }

    public boolean G2() {
        return W(EnumComponent.DATA_ANALYSIS.getName(), 2);
    }

    public boolean G3() {
        return V(EnumComponent.F_SECURE.getName());
    }

    public boolean G4() {
        EnumComponent enumComponent = EnumComponent.HY_SMS;
        return X(enumComponent.getName(), 2) && !U(enumComponent.getName(), 2);
    }

    public boolean G5() {
        return o5();
    }

    public boolean G6() {
        return V(EnumComponent.PPPOE_SERVICE.getName());
    }

    public boolean G7() {
        return F7(3);
    }

    public boolean G8() {
        return V(EnumComponent.V6_PLUS.getName());
    }

    public void G9() {
        this.f44355f.n(this.f44351b);
    }

    public List<Integer> H0() {
        return this.f44351b.P(EnumComponent.QUICK_SETUP.getName());
    }

    public boolean H1() {
        return k8(EnumComponent.BLACKLIST);
    }

    public boolean H2() {
        return V(EnumComponent.DECO_TSS.getName());
    }

    public boolean H3() {
        return V(EnumComponent.FIREWALL_IPV6.getName());
    }

    public boolean H4() {
        EnumComponent enumComponent = EnumComponent.HY_SMS;
        return V(enumComponent.getName()) && !this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean H5() {
        return V(EnumComponent.IOT_TSS.getName());
    }

    public boolean H6() {
        return V(EnumComponent.PPTP.getName());
    }

    public boolean H7() {
        return k8(EnumComponent.SIP_ALG);
    }

    public boolean H8() {
        return (v7() && k8(EnumComponent.VLAN)) || (q3() && k8(EnumComponent.DSL_VLAN));
    }

    public void H9(ResourceStatus resourceStatus) {
        SingleMediatorLiveEvent<k<NetworkConnectionResult>> singleMediatorLiveEvent;
        k kVar;
        int i10 = a.f56185a[resourceStatus.ordinal()];
        if (i10 == 1) {
            singleMediatorLiveEvent = this.f56183i;
            kVar = k.k(v().f());
        } else if (i10 != 2) {
            NetworkConnectionResult f10 = v().f();
            if (f10 != null) {
                this.f56183i.n(k.m(f10));
                return;
            }
            return;
        } else {
            singleMediatorLiveEvent = this.f56183i;
            kVar = k.a(v().f(), new TMPException(1));
        }
        singleMediatorLiveEvent.n(kVar);
    }

    public boolean I() {
        return AppCloudNetworkService.k().equals(this.f44350a);
    }

    public List<String> I0() {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : i()) {
            if (!next.isAgentDevice() ? !(!b.q0(next) || next.getDeviceMac() == null) : !(!b.s0(next) || next.getDeviceMac() == null)) {
                arrayList.add(next.getDeviceMac().replace("-", ""));
            }
        }
        return arrayList;
    }

    public boolean I1() {
        return V(EnumComponent.BLACKLIST.getName());
    }

    public boolean I2() {
        return W(EnumComponent.DECO_TSS.getName(), 2);
    }

    public boolean I3() {
        return k8(EnumComponent.TPG_SECURITY);
    }

    public boolean I4() {
        return b.r0(this.f44351b.p());
    }

    public boolean I5() {
        return W(EnumComponent.IOT_TSS.getName(), 2);
    }

    public boolean I6() {
        return false;
    }

    public boolean I7() {
        return V(EnumComponent.SIP_ALG.getName());
    }

    public boolean I8() {
        return v7() || q3();
    }

    public void I9(NegotiationResult negotiationResult) {
        this.f44351b.j0(b.w(negotiationResult));
        F9(true);
        G9();
    }

    public String J0() {
        return b.S(this.f44351b);
    }

    public boolean J1() {
        return X(EnumComponent.BRIDGE_PORT.getName(), 2);
    }

    public boolean J2() {
        return V(EnumComponent.DECT.getName());
    }

    public boolean J3() {
        return V(EnumComponent.TPG_SECURITY.getName());
    }

    public boolean J4() {
        return V(EnumComponent.HYBRID_MESH_GW.getName());
    }

    public boolean J5() {
        return !a5() && P() && (e4() || d4() || q1() || p1());
    }

    public boolean J6() {
        return l8(EnumComponent.PARENTAL_CONTROL);
    }

    public boolean J7() {
        return k8(EnumComponent.SIP_INFO);
    }

    public boolean J8(int i10) {
        int max = Math.max(i10 - 3, 1);
        if (!I8() || !w7(i10)) {
            return q3() && r3(max);
        }
        return true;
    }

    public boolean K() {
        return b.m0(this.f44351b);
    }

    public GenericDevice K0() {
        return b.U(this.f44351b);
    }

    public boolean K1() {
        return k8(EnumComponent.BRIDGE_PORT);
    }

    public boolean K2() {
        return false;
    }

    public boolean K3() {
        return k8(EnumComponent.FIRMWARE);
    }

    public boolean K4() {
        return V(EnumComponent.HYBRID_MESH_RE.getName());
    }

    public boolean K5() {
        return V(EnumComponent.KLAP.getName());
    }

    public boolean K6() {
        return r4() ? p4() : g4();
    }

    public boolean K7() {
        return V(EnumComponent.SIP_INFO.getName());
    }

    public boolean K8() {
        return V(EnumComponent.VPN_CLIENT_L2TP.getName());
    }

    public boolean L0() {
        return b.V(this.f44351b);
    }

    public boolean L1() {
        return V(EnumComponent.BRIDGE_PORT.getName());
    }

    public boolean L2() {
        ProviderExtraBean y02 = y0();
        return y02 != null && "delta".equals(y02.getProvider());
    }

    public boolean L3() {
        return k8(EnumComponent.FIXED_WAN_PORT);
    }

    public boolean L4() {
        return k8(EnumComponent.HYBRID_MESH_GW) && k8(EnumComponent.HYBRID_MESH_RE);
    }

    public boolean L5() {
        return X(EnumComponent.KLAP.getName(), 2);
    }

    public boolean L6() {
        if (A6()) {
            return K6();
        }
        if (d4()) {
            return false;
        }
        if (e4()) {
            return b4();
        }
        Boolean a02 = ((n) com.tplink.apps.network.cloud.c.c(this.f44350a).a(NbuBillingIntegratedRepository.class)).a0(P(), B());
        return a02 != null ? a02.booleanValue() : K6();
    }

    public boolean L7() {
        return k8(EnumComponent.SMART_ANTENNA);
    }

    public boolean L8() {
        return V(EnumComponent.VPN_CLIENT_OPEN.getName());
    }

    public boolean M0() {
        return K0() != null;
    }

    public boolean M1() {
        return W(EnumComponent.BRIDGE_PORT.getName(), 1);
    }

    public boolean M2() {
        for (GenericDevice next : this.f44351b.j()) {
            if (!next.isMasterDevice() && !b.c(next).contains(EnumConnectionType.WIRED)) {
                return false;
            }
        }
        return true;
    }

    public boolean M3() {
        return V(EnumComponent.FIXED_WAN_PORT.getName());
    }

    public boolean M4() {
        return J4() && K4();
    }

    public boolean M5() {
        return V(EnumComponent.L2TP.getName());
    }

    public boolean M6() {
        if (A6() || r4()) {
            return i4();
        }
        if (d4()) {
            return true;
        }
        if (e4()) {
            return false;
        }
        Boolean f22 = ((n) com.tplink.apps.network.cloud.c.c(this.f44350a).a(NbuBillingIntegratedRepository.class)).f2(P(), B());
        return f22 != null ? f22.booleanValue() && i4() : i4();
    }

    public boolean M7() {
        return V(EnumComponent.SMART_ANTENNA.getName());
    }

    public boolean M8() {
        return V(EnumComponent.VPN_CLIENT_PPTP.getName());
    }

    public boolean N0() {
        return k8(EnumComponent.R_11R);
    }

    public boolean N1() {
        return V(EnumComponent.CAMERA_SECURITY.getName());
    }

    public boolean N2() {
        return false;
    }

    public boolean N3() {
        return b.j0(this.f44351b);
    }

    public boolean N4() {
        return X(EnumComponent.IP_RESERVATION.getName(), 3);
    }

    public boolean N5() {
        return V(EnumComponent.TLAP.getName());
    }

    public boolean N6() {
        return V(EnumComponent.PARENTAL_CONTROL.getName());
    }

    public boolean N7() {
        return V(EnumComponent.SMART_DHCP.getName());
    }

    public boolean N8() {
        return k8(EnumComponent.VPN_CLIENT);
    }

    public boolean O0() {
        return V(EnumComponent.R_11R.getName());
    }

    public boolean O1() {
        return k8(EnumComponent.CAPTIVE_PORTAL);
    }

    public boolean O2() {
        return V(EnumComponent.FEEDBACK_LOG.getName());
    }

    public boolean O3() {
        return b.k0(this.f44351b);
    }

    public boolean O4() {
        return k8(EnumComponent.IP_RESERVATION);
    }

    public boolean O5() {
        return this.f44351b.X(EnumComponent.LED.getName(), 2);
    }

    public boolean O6(int i10) {
        return X(EnumComponent.PARENTAL_CONTROL.getName(), i10);
    }

    public boolean O7() {
        return X(EnumComponent.SMS.getName(), 2);
    }

    public boolean O8() {
        return V(EnumComponent.VPN_CLIENT.getName());
    }

    public boolean P0() {
        return V(EnumComponent.IPV6_6RD.getName());
    }

    public boolean P1() {
        return k8(EnumComponent.CELL_LOCK);
    }

    public boolean P2() {
        return Z2(4);
    }

    public boolean P3() {
        return V(EnumComponent.FRONTHAUL_BACKHAUL_LINKAGE.getName());
    }

    public boolean P4() {
        return X(EnumComponent.IP_RESERVATION.getName(), 2);
    }

    public boolean P5() {
        return V(EnumComponent.LED.getName());
    }

    public boolean P6() {
        return k8(EnumComponent.PIN);
    }

    public boolean P7() {
        return k8(EnumComponent.SMS);
    }

    public boolean P8() {
        return V(EnumComponent.VPN_SERVER_L2TP.getName());
    }

    public boolean Q0() {
        return F0() == EnumOperationMode.MODE_AP;
    }

    public boolean Q1() {
        return V(EnumComponent.CELL_LOCK.getName());
    }

    public boolean Q2() {
        return b.c0(this.f44351b.p()) || !(v().f() == NetworkConnectionResult.RESET || v().f() == NetworkConnectionResult.CONNECTED) || K();
    }

    public boolean Q3() {
        return b.n0(this.f44351b);
    }

    public boolean Q4() {
        return false;
    }

    public boolean Q5(int i10) {
        return X(EnumComponent.LED.getName(), i10);
    }

    public boolean Q6() {
        return V(EnumComponent.PIN.getName());
    }

    public boolean Q7() {
        return V(EnumComponent.SMS.getName());
    }

    public boolean Q8() {
        return V(EnumComponent.VPN_SERVER_OPEN.getName());
    }

    public boolean R0() {
        return V(EnumComponent.ACCOUNT.getName());
    }

    public boolean R1() {
        return k8(EnumComponent.CELLULAR_DATA);
    }

    public boolean R2() {
        EnumComponent enumComponent = EnumComponent.DEVICE;
        return V(enumComponent.getName()) && k8(enumComponent);
    }

    public boolean R3() {
        Iterator<GenericDevice> it2 = this.f44351b.j().iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                return true;
            }
            GenericDevice next = it2.next();
            if (b.q0(next)) {
                if (Z2(4)) {
                    z10 = b.p0(next);
                }
                if (z10) {
                    return false;
                }
            }
        }
    }

    public boolean R4() {
        return V(EnumComponent.IPTV_PORT.getName());
    }

    public boolean R5() {
        int k10 = this.f44351b.k();
        for (GenericDevice next : this.f44351b.j()) {
            if (k10 == 1 && next.isMasterDevice()) {
                return false;
            }
            if (!next.isMasterDevice() && b.o0(next)) {
                return false;
            }
        }
        return true;
    }

    public boolean R6() {
        return k8(EnumComponent.LOCATION_OPTIMIZE);
    }

    public boolean R7() {
        return V(EnumComponent.SPEED_LIMIT.getName());
    }

    public boolean R8() {
        return V(EnumComponent.VPN_SERVER_PPTP.getName());
    }

    public boolean S0(int i10) {
        return X(EnumComponent.ACCOUNT.getName(), i10);
    }

    public boolean S1() {
        return V(EnumComponent.CELLULAR_DATA.getName());
    }

    public boolean S2() {
        return V(EnumComponent.DEVICE_RESOURCE.getName());
    }

    public boolean S3() {
        return V(EnumComponent.GOOGLE_ASSISTANT.getName());
    }

    public boolean S4() {
        return k8(EnumComponent.IPTV);
    }

    public boolean S5() {
        return k8(EnumComponent.LAN_IP);
    }

    public boolean S6() {
        return this.f44351b.X(EnumComponent.LOCATION_OPTIMIZE.getName(), 2);
    }

    public boolean S7() {
        return k8(EnumComponent.SPEED_NEGOTIATION);
    }

    public boolean S8() {
        return k8(EnumComponent.VPN_SERVER);
    }

    public boolean T0() {
        return k8(EnumComponent.AFC);
    }

    public boolean T1() {
        return k8(EnumComponent.CELLULAR_WAN_INTERNET);
    }

    public boolean T2() {
        Boolean T = ((n) com.tplink.apps.network.cloud.c.c(this.f44350a).a(NbuBillingIntegratedRepository.class)).T(P(), B());
        if (T != null) {
            return T.booleanValue();
        }
        return false;
    }

    public boolean T3() {
        return this.f44351b.X(EnumComponent.WIRELESS.getName(), 4);
    }

    public boolean T4() {
        return V(EnumComponent.IPTV.getName());
    }

    public boolean T5() {
        return V(EnumComponent.LAN_IP.getName());
    }

    public boolean T6() {
        return V(EnumComponent.POE_MOUNTING.getName());
    }

    public boolean T7() {
        return V(EnumComponent.SPEED_NEGOTIATION.getName());
    }

    public boolean T8() {
        return V(EnumComponent.VPN_SERVER.getName());
    }

    public boolean U0() {
        return V(EnumComponent.AFC.getName());
    }

    public boolean U1() {
        return V(EnumComponent.CELLULAR_WAN_INTERNET.getName());
    }

    public boolean U2() {
        return Z2(5);
    }

    public boolean U3() {
        return !this.f44351b.X(EnumComponent.WIRELESS.getName(), 8);
    }

    public boolean U4(int i10) {
        return X(EnumComponent.IPTV.getName(), i10);
    }

    public boolean U5() {
        return k8(EnumComponent.LED);
    }

    public boolean U6() {
        return X(EnumComponent.PORT_FORWARDING.getName(), 3);
    }

    public boolean U7() {
        return X(EnumComponent.SPEED_TEST.getName(), 3);
    }

    public boolean U8() {
        ProviderExtraBean y02 = y0();
        return y02 != null && ("nzvdf".equals(y02.getProvider()) || "One NZ".equals(y02.getProvider()));
    }

    /* access modifiers changed from: protected */
    public boolean V(@NonNull String str) {
        if (!super.V(str)) {
            return false;
        }
        List<Integer> P = this.f44351b.P(str);
        EnumComponent nameOf = EnumComponent.nameOf(str);
        return nameOf != null && nameOf.isTargetComponentSupport(P);
    }

    public boolean V0() {
        return V(EnumComponent.ALEXA_ACCOUNT_LINK.getName());
    }

    public boolean V1() {
        return V(EnumComponent.CLIENT_DEVICE.getName());
    }

    public boolean V2() {
        return V(EnumComponent.DEVICE.getName());
    }

    public boolean V3() {
        return X(EnumComponent.HOMECARE_AVIRA.getName(), 2);
    }

    public boolean V4() {
        return V(EnumComponent.IPTV_WAN.getName());
    }

    public boolean V5() {
        ProviderExtraBean y02 = y0();
        return y02 != null && "liberty".equals(y02.getProvider());
    }

    public boolean V6() {
        return X(EnumComponent.PORT_FORWARDING.getName(), 4);
    }

    public boolean V7() {
        return k8(EnumComponent.SPEED_TEST);
    }

    public boolean V8() {
        return k8(EnumComponent.WPS);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent.nameOf(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean W(@androidx.annotation.NonNull java.lang.String r3, int r4) {
        /*
            r2 = this;
            boolean r0 = super.W(r3, r4)
            r1 = 0
            if (r0 == 0) goto L_0x0014
            com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent.nameOf(r3)
            if (r3 == 0) goto L_0x0014
            boolean r3 = r3.isTargetComponentVersionAPPSupport(r4)
            if (r3 == 0) goto L_0x0014
            r1 = 1
        L_0x0014:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.context.c.W(java.lang.String, int):boolean");
    }

    public boolean W0() {
        return k8(EnumComponent.ALEXA_VOICE_SERVICE);
    }

    public boolean W1() {
        return Y1() && Z6(2);
    }

    public boolean W2() {
        return m8(EnumComponent.DEVICE);
    }

    public boolean W3() {
        return V(EnumComponent.HOMECARE_AVIRA_ISP.getName());
    }

    public boolean W4() {
        return (x7() && p7()) || (s3() && i3());
    }

    public boolean W5() {
        return V(EnumComponent.LOCATION_CUSTOM.getName());
    }

    public boolean W6() {
        return k8(EnumComponent.PORT_FORWARDING);
    }

    public boolean W7() {
        return X(EnumComponent.SPEED_TEST.getName(), 2);
    }

    public boolean W8() {
        return V(EnumComponent.WPS.getName());
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent.nameOf(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean X(@androidx.annotation.NonNull java.lang.String r3, int r4) {
        /*
            r2 = this;
            boolean r0 = super.X(r3, r4)
            r1 = 0
            if (r0 == 0) goto L_0x0014
            com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent.nameOf(r3)
            if (r3 == 0) goto L_0x0014
            boolean r3 = r3.isTargetComponentVersionUponAPPSupport(r4)
            if (r3 == 0) goto L_0x0014
            r1 = 1
        L_0x0014:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.context.c.X(java.lang.String, int):boolean");
    }

    public boolean X0() {
        return V(EnumComponent.ALEXA_VOICE_SERVICE.getName());
    }

    public boolean X1() {
        return k8(EnumComponent.CLIENT_FING);
    }

    public boolean X2() {
        if (Z2(3)) {
            return !this.f44351b.X(EnumComponent.DEVICE.getName(), 2);
        }
        return false;
    }

    public boolean X3() {
        return X(EnumComponent.HOMECARE_AVIRA.getName(), 3);
    }

    public boolean X4() {
        return (x7() && q7()) || (s3() && h3());
    }

    public boolean X5() {
        return V(EnumComponent.LOCATION_OPTIMIZE.getName());
    }

    public boolean X6() {
        return X(EnumComponent.PORT_FORWARDING.getName(), 2);
    }

    public boolean X7() {
        return V(EnumComponent.SPEED_TEST.getName());
    }

    public boolean X8(int i10) {
        return X(EnumComponent.WPS.getName(), i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Y0() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r3.f44351b
            java.util.List r0 = r0.j()
            java.util.Iterator r0 = r0.iterator()
        L_0x000a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0024
            java.lang.Object r1 = r0.next()
            com.tplink.apps.network.manager.model.GenericDevice r1 = (com.tplink.apps.network.manager.model.GenericDevice) r1
            boolean r2 = ld.b.s0(r1)
            if (r2 == 0) goto L_0x0022
            boolean r1 = ld.b.q0(r1)
            if (r1 != 0) goto L_0x000a
        L_0x0022:
            r0 = 0
            return r0
        L_0x0024:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.context.c.Y0():boolean");
    }

    public boolean Y1() {
        return V(EnumComponent.CLIENT_FING.getName());
    }

    public boolean Y2(int i10) {
        return W(EnumComponent.DEVICE.getName(), i10);
    }

    public boolean Y3() {
        return V(EnumComponent.HOMECARE_AVIRA.getName());
    }

    public boolean Y4() {
        return (x7() && r7()) || (s3() && j3());
    }

    public boolean Y5() {
        return V(EnumComponent.MAC_CLONE_CLIENT.getName());
    }

    public boolean Y6() {
        return V(EnumComponent.PP_STATE.getName());
    }

    public boolean Y7(int i10) {
        return W(EnumComponent.SPEED_TEST.getName(), i10);
    }

    public boolean Y8() {
        return b.F0(this.f44351b.p());
    }

    public boolean Z0() {
        return D0().isEmpty();
    }

    public boolean Z1() {
        return V(EnumComponent.CLIENT_IPV6.getName());
    }

    public boolean Z2(int i10) {
        return X(EnumComponent.DEVICE.getName(), i10);
    }

    public boolean Z3() {
        return W(EnumComponent.HOMECARE.getName(), 0);
    }

    public boolean Z4() {
        return (x7() && s7()) || (s3() && k3());
    }

    public boolean Z5() {
        return (t7() && k8(EnumComponent.MAC_CLONE)) || (m3() && k8(EnumComponent.DSL_MAC_CLONE));
    }

    public boolean Z6(int i10) {
        return X(EnumComponent.PP_STATE.getName(), i10);
    }

    public boolean Z7() {
        return b.X(this.f44351b);
    }

    public boolean Z8() {
        return V(EnumComponent.WAN_ISP.getName());
    }

    public boolean a1() {
        return k8(EnumComponent.AMAZON_FFS);
    }

    public boolean a2() {
        return V(EnumComponent.CLIENT_INTERFACE.getName());
    }

    public boolean a3() {
        return k8(EnumComponent.DHCP);
    }

    public boolean a4() {
        return l8(EnumComponent.HOMECARE_PARENTAL_CONTROL);
    }

    public boolean a5() {
        ProviderExtraBean y02 = y0();
        return y02 != null && !xd.b.i(y02.getProvider());
    }

    public boolean a6() {
        return t7() || m3();
    }

    public boolean a7() {
        return k8(EnumComponent.PREAMBLE_PUNCTURING);
    }

    public boolean a8() {
        return V(EnumComponent.CAPTIVE_PORTAL.getName());
    }

    public boolean a9() {
        return W(EnumComponent.WAN.getName(), 2) || s3();
    }

    @NonNull
    public h b() {
        return t.b();
    }

    public boolean b1() {
        return V(EnumComponent.AMAZON_FFS.getName());
    }

    public boolean b2() {
        return k8(EnumComponent.CLIENT_ISOLATION);
    }

    public boolean b3() {
        return V(EnumComponent.DHCP.getName());
    }

    public boolean b4() {
        return this.f44351b.X(EnumComponent.HOMECARE_PARENTAL_CONTROL.getName(), 2);
    }

    public boolean b5() {
        return b.t0(this.f44351b.p());
    }

    public boolean b6() {
        return V(EnumComponent.MANAGER.getName());
    }

    public boolean b7() {
        return V(EnumComponent.PREAMBLE_PUNCTURING.getName());
    }

    public boolean b8() {
        return V(EnumComponent.WIRELESS_MLO.getName());
    }

    public boolean b9() {
        return x7() || s3() || e5();
    }

    public boolean c1() {
        return V(EnumComponent.ANTIVIRUS_WHITE_LIST.getName());
    }

    public boolean c2() {
        return V(EnumComponent.CLIENT_ISOLATION.getName());
    }

    public boolean c3() {
        return V(EnumComponent.DIFFERENT_NICKNAME.getName());
    }

    public boolean c4() {
        return l8(EnumComponent.HOMECARE_PARENTAL_CONTROL_PRO);
    }

    public boolean c5() {
        return k8(EnumComponent.INTERNET_BACKUP);
    }

    public boolean c6() {
        return W(EnumComponent.MANAGER.getName(), 1);
    }

    public boolean c7() {
        return d7() || B1() || j1();
    }

    public boolean c8() {
        return V(EnumComponent.WIRELESS_6G_SYNC_MLO.getName());
    }

    public boolean c9() {
        return k8(EnumComponent.WIFI_ACCESS_CONTROL);
    }

    public boolean d1() {
        return V(EnumComponent.ANTIVIRUS_ALLOWED_WEBSITES.getName());
    }

    public boolean d2() {
        return V(EnumComponent.CLIENT_LEASE.getName());
    }

    public boolean d3() {
        return k8(EnumComponent.DOH_DOT);
    }

    public boolean d4() {
        return V(EnumComponent.HOMECARE_PARENTAL_CONTROL_PRO.getName());
    }

    public boolean d5() {
        return V(EnumComponent.INTERNET_BACKUP.getName());
    }

    public boolean d6() {
        return X(EnumComponent.MANAGER.getName(), 2);
    }

    public boolean d7() {
        return V(EnumComponent.QOS.getName());
    }

    public boolean d8() {
        return V(EnumComponent.VPN_CLIENT_SURF_SHARK.getName());
    }

    public boolean d9() {
        return V(EnumComponent.WIFI_ACCESS_CONTROL.getName());
    }

    @NonNull
    public i0 e() {
        return com.tplink.tmp.v1.d.b();
    }

    /* access modifiers changed from: protected */
    public void e0(@NonNull GenericNetwork genericNetwork, @NonNull Map<String, ? extends TmpGenericDevice> map) {
        GenericDevice genericDevice;
        List<GenericDevice> j10 = genericNetwork.j();
        for (GenericDevice next : j10) {
            next.setTmpDevice(n0(next, map));
        }
        for (TmpGenericDevice tmpGenericDevice : map.values()) {
            if (!xd.b.i(tmpGenericDevice.getDeviceId())) {
                Iterator<GenericDevice> it2 = j10.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        genericDevice = null;
                        break;
                    }
                    genericDevice = it2.next();
                    if (!tmpGenericDevice.getDeviceId().equalsIgnoreCase(genericDevice.getDeviceId())) {
                        if (tmpGenericDevice.getDeviceIdMd5().equalsIgnoreCase(genericDevice.getDeviceIdMd5())) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (genericDevice == null) {
                    genericNetwork.e(new GenericDevice((TDPGenericDevice) null, tmpGenericDevice));
                } else if (!genericDevice.hasTmpData()) {
                    genericDevice.setTmpDevice(tmpGenericDevice);
                    genericNetwork.e(genericDevice);
                }
            }
        }
        if (!map.isEmpty() && genericNetwork.a0(EnumComponent.DEVICE.getName(), 3)) {
            ArrayList arrayList = new ArrayList();
            for (GenericDevice next2 : j10) {
                if (!map.containsKey(next2.getDeviceIdMd5())) {
                    arrayList.add(next2);
                }
            }
            if (!arrayList.isEmpty()) {
                genericNetwork.d0(arrayList);
            }
        }
        genericNetwork.l0();
        this.f56184j = "";
        for (GenericDevice next3 : genericNetwork.j()) {
            if (b.j(next3) == EnumEasyMeshRole.ROLE_CONTROLLER) {
                this.f56184j = next3.getDeviceId();
            }
        }
    }

    public boolean e1() {
        return false;
    }

    public boolean e2() {
        return V(EnumComponent.CLIENT_LINK.getName());
    }

    public boolean e3() {
        return V(EnumComponent.DOH_DOT.getName());
    }

    public boolean e4() {
        return V(EnumComponent.HOMECARE_PARENTAL_CONTROL.getName());
    }

    public boolean e5() {
        return false;
    }

    public boolean e6() {
        return V(EnumComponent.MATTER.getName());
    }

    public boolean e7() {
        return V(EnumComponent.QUICK_SETUP_IPV6.getName());
    }

    public boolean e8() {
        return Z2(3) && !t3();
    }

    public boolean e9() {
        return V(EnumComponent.WIFI_SCHEDULE.getName());
    }

    public void f0(@Nullable String str) {
        if (!t3()) {
            super.f0(str);
        }
    }

    public boolean f1() {
        return l8(EnumComponent.AVIRA_ANTIVIRUS) || F3();
    }

    public boolean f2() {
        return k8(EnumComponent.CLIENT_MESH);
    }

    public boolean f3() {
        return k8(EnumComponent.DPI_QOS);
    }

    public boolean f4() {
        return this.f44351b.X(EnumComponent.HOMECARE_AVIRA.getName(), 8);
    }

    public boolean f5() {
        return V(EnumComponent.IOT_AUTOMATION.getName());
    }

    public boolean f6() {
        return V(EnumComponent.MESSAGE_CENTER.getName());
    }

    public boolean f7() {
        return V(EnumComponent.QS_SUPPORT_RE_MODEL.getName());
    }

    public boolean f8() {
        return V(EnumComponent.SYNCHRONIZE.getName());
    }

    public boolean f9() {
        return V(EnumComponent.VPN_CLIENT_WIRE_GUARD.getName());
    }

    public boolean g1() {
        return W(EnumComponent.AVIRA_ANTIVIRUS.getName(), 2);
    }

    public boolean g2() {
        return V(EnumComponent.CLIENT_MESH.getName());
    }

    public boolean g3() {
        return V(EnumComponent.DPI_QOS.getName());
    }

    public boolean g4() {
        return this.f44351b.X(EnumComponent.HOMECARE_AVIRA.getName(), 2);
    }

    public boolean g5() {
        return V(EnumComponent.IOT_BLE.getName());
    }

    public boolean g6() {
        return F0() == EnumOperationMode.MODE_MOBILE_5G;
    }

    public boolean g7() {
        if (f7()) {
            return true;
        }
        List<Integer> H0 = H0();
        return H0 != null && !H0.isEmpty() && H0.get(H0.size() - 1).intValue() >= 2;
    }

    public boolean g8() {
        return U(EnumComponent.SYSTEM_TIME.getName(), 2);
    }

    public boolean g9() {
        return V(EnumComponent.VPN_SERVER_WIRE_GUARD.getName());
    }

    public boolean h1() {
        return V(EnumComponent.AVIRA_ANTIVIRUS.getName()) || G3();
    }

    public boolean h2() {
        return k8(EnumComponent.CLIENT);
    }

    public boolean h3() {
        EnumComponent enumComponent = EnumComponent.DSL_WAN;
        return k8(enumComponent) || this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean h4() {
        return this.f44351b.X(EnumComponent.HOMECARE_AVIRA.getName(), 4);
    }

    public boolean h5() {
        return V(EnumComponent.IOT_CLIENT_INTERFACE.getName());
    }

    public boolean h6() {
        return F0() == EnumOperationMode.MODE_MOBILE_BRIDGE;
    }

    public boolean h7() {
        return V(EnumComponent.RADIO_FREQUENCY.getName());
    }

    public boolean h8() {
        return V(EnumComponent.SYSTEM_TIME.getName());
    }

    public boolean h9() {
        return V(EnumComponent.WIRELESS_11BE.getName());
    }

    public boolean i1() {
        return k8(EnumComponent.AVIRA_BANDWIDTH);
    }

    public boolean i2() {
        return this.f44351b.X(EnumComponent.IOT_SPACE.getName(), 2);
    }

    public boolean i3() {
        return this.f44351b.X(EnumComponent.DSL_WAN.getName(), 4);
    }

    public boolean i4() {
        return p1();
    }

    public boolean i5() {
        return k8(EnumComponent.IOT_CLIENT_MESH);
    }

    public boolean i6() {
        return k8(EnumComponent.MOBILE_CPE);
    }

    public boolean i7() {
        return k8(EnumComponent.RE_USB_CONTROL);
    }

    public boolean i8() {
        return (this.f44351b.Q() instanceof ld.a) && ((ld.a) this.f44351b.Q()).s() != null && "rise".equals(((ld.a) this.f44351b.Q()).s().getProvider());
    }

    public boolean i9() {
        return V(EnumComponent.WIRELESS_BAND_5G2.getName());
    }

    public boolean j1() {
        return V(EnumComponent.AVIRA_BANDWIDTH.getName());
    }

    public boolean j2() {
        if (!m2()) {
            return false;
        }
        if (!V(EnumComponent.IOT_SPACE.getName())) {
            return true;
        }
        return i2();
    }

    public boolean j3() {
        return this.f44351b.X(EnumComponent.DSL_WAN.getName(), 16);
    }

    public boolean j4() {
        return k8(EnumComponent.QOS);
    }

    public boolean j5() {
        return V(EnumComponent.IOT_CLIENT_MESH.getName());
    }

    public boolean j6() {
        return V(EnumComponent.MOBILE_CPE.getName());
    }

    public boolean j7() {
        return V(EnumComponent.RE_USB_CONTROL.getName());
    }

    public boolean j8(@NonNull EnumComponent enumComponent) {
        return this.f44351b.X(enumComponent.getName(), 4);
    }

    public boolean j9() {
        return V(EnumComponent.WIRELESS_BAND_6G2.getName());
    }

    public boolean k1() {
        return false;
    }

    public boolean k2() {
        return V(EnumComponent.CLIENT_SPEED.getName());
    }

    public boolean k3() {
        EnumComponent enumComponent = EnumComponent.DSL_WAN;
        return k8(enumComponent) || this.f44351b.X(enumComponent.getName(), 8);
    }

    public boolean k4() {
        return W(EnumComponent.QOS.getName(), 2);
    }

    public boolean k5() {
        return k8(EnumComponent.IOT_CLIENT);
    }

    public boolean k6() {
        return l8(EnumComponent.MONTHLY_REPORT);
    }

    public boolean k7() {
        return V(EnumComponent.REBOOT_SCHEDULE.getName());
    }

    public boolean k9() {
        return U0() && V(EnumComponent.WIRELESS_6G_SYNC_AFC.getName());
    }

    public boolean l1() {
        return l8(EnumComponent.DPI_BLOCK);
    }

    public boolean l2() {
        return V(EnumComponent.CLIENT.getName());
    }

    public boolean l3() {
        return k8(EnumComponent.DSL_LTE_BACKUP);
    }

    public boolean l4() {
        return W(EnumComponent.HOMECARE.getName(), 1);
    }

    public boolean l5() {
        return this.f44351b.X(EnumComponent.IOT_SPACE.getName(), 4);
    }

    public boolean l6() {
        return l8(EnumComponent.MONTHLY_REPORT_MGR);
    }

    public boolean l7() {
        return V(EnumComponent.REPLACE_FAP.getName());
    }

    public boolean l8(@NonNull EnumComponent enumComponent) {
        if (V(enumComponent.getName())) {
            return !j8(enumComponent);
        }
        return false;
    }

    public boolean l9() {
        return V(EnumComponent.WIRELESS_BAND_6G.getName());
    }

    public boolean m0() {
        return L2() && b.a0(this.f44351b);
    }

    public boolean m1() {
        return V(EnumComponent.DPI_BLOCK.getName());
    }

    public boolean m2() {
        return n8(EnumComponent.CLIENT);
    }

    public boolean m3() {
        return V(EnumComponent.DSL_MAC_CLONE.getName());
    }

    public boolean m4() {
        return n4() || Y3();
    }

    public boolean m5() {
        return V(EnumComponent.IOT_CLIENT.getName());
    }

    public boolean m6() {
        return V(EnumComponent.MONTHLY_REPORT_MGR.getName());
    }

    public boolean m7() {
        ProviderExtraBean y02 = y0();
        return y02 != null && "rise".equals(y02.getProvider());
    }

    public boolean m9() {
        return V(EnumComponent.WIRELESS_BAND.getName());
    }

    public boolean n1() {
        return l8(EnumComponent.AVIRA_FAMILY_CARE);
    }

    public boolean n2(int i10) {
        return X(EnumComponent.CLIENT.getName(), i10);
    }

    public boolean n3() {
        return F0() == EnumOperationMode.MODE_DSL_MODEM;
    }

    public boolean n4() {
        return V(EnumComponent.HOMECARE.getName());
    }

    public boolean n5() {
        return V(EnumComponent.IOT_LIGHT_STRIP.getName());
    }

    public boolean n6() {
        return V(EnumComponent.MONTHLY_REPORT.getName());
    }

    public boolean n7() {
        return k8(EnumComponent.ROUTE_STATIC);
    }

    public boolean n9() {
        return V(EnumComponent.CHANNEL_LIMITS.getName());
    }

    public boolean o0() {
        return b.P(this.f44351b.p()) > 1;
    }

    public boolean o1() {
        return l8(EnumComponent.AVIRA_FAMILY_CARE_PRO);
    }

    public boolean o2() {
        return k8(EnumComponent.COMBO_PORT);
    }

    public boolean o3() {
        return V(EnumComponent.DSL_QUICK_SETUP.getName());
    }

    public boolean o4() {
        return X(EnumComponent.HOMECARE_AVIRA.getName(), 5);
    }

    public boolean o5() {
        return false;
    }

    public boolean o6() {
        return j() != null && v0() > 1;
    }

    public boolean o7() {
        return V(EnumComponent.ROUTE_STATIC.getName());
    }

    public boolean o8() {
        return false;
    }

    public boolean o9() {
        return V(EnumComponent.WIRELESS_ENCRYPTION.getName());
    }

    public AccountRegionBean p0() {
        return b.a(this.f44351b);
    }

    public boolean p1() {
        return V(EnumComponent.AVIRA_FAMILY_CARE_PRO.getName());
    }

    public boolean p2() {
        return V(EnumComponent.COMBO_PORT.getName());
    }

    public boolean p3() {
        return V(EnumComponent.DSL_STATUS.getName());
    }

    public boolean p5() {
        return V(EnumComponent.IOT_PHILIPS_HUE.getName());
    }

    public boolean p6() {
        return X(EnumComponent.AVIRA_SCAN.getName(), 2);
    }

    public boolean p7() {
        return this.f44351b.X(EnumComponent.WAN.getName(), 4);
    }

    public boolean p8() {
        return k8(EnumComponent.TELEPHONY);
    }

    public boolean p9() {
        return V(EnumComponent.WIRELESS_GUEST_NETWORK_LIMIT.getName());
    }

    public String q0() {
        TCAccountBean d10 = this.f44350a.d();
        if (d10 != null) {
            String cloudUserName = d10.getCloudUserName();
            String w10 = this.f44351b.w();
            String H = this.f44351b.H();
            String str = H + "_" + w10;
            if (H != null && !H.isEmpty()) {
                w10 = str;
            }
            if (w10 != null && !w10.isEmpty()) {
                return cloudUserName + "_" + w10;
            }
        }
        return null;
    }

    public boolean q1() {
        return V(EnumComponent.AVIRA_FAMILY_CARE.getName());
    }

    public boolean q2() {
        return P() && (r2() || u7()) && !U8();
    }

    public boolean q3() {
        return V(EnumComponent.DSL_VLAN.getName());
    }

    public boolean q5() {
        return V(EnumComponent.IOT_SHORTCUT.getName());
    }

    public boolean q6() {
        return b.s0(this.f44351b.p());
    }

    public boolean q7() {
        EnumComponent enumComponent = EnumComponent.WAN;
        return k8(enumComponent) || this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean q8() {
        return V(EnumComponent.TELEPHONY.getName());
    }

    public boolean q9() {
        return V(EnumComponent.WIRELESS_IOT.getName());
    }

    public String r0() {
        return t3() ? this.f56184j : u().n() == null ? B() : u().n().getDeviceId();
    }

    public boolean r1() {
        return l8(EnumComponent.AVIRA_REPORT);
    }

    public boolean r2() {
        return V(EnumComponent.CONFIG_BACKUP.getName());
    }

    public boolean r3(int i10) {
        return X(EnumComponent.DSL_VLAN.getName(), i10);
    }

    public boolean r4() {
        return X(EnumComponent.HOMECARE_AVIRA.getName(), 4);
    }

    public boolean r5() {
        return V(EnumComponent.IOT_SPACE.getName());
    }

    public boolean r6() {
        return b.x0(this.f44351b.p());
    }

    public boolean r7() {
        return this.f44351b.X(EnumComponent.WAN.getName(), 16);
    }

    public boolean r8() {
        return V(EnumComponent.TIME_MACHINE.getName());
    }

    public boolean r9() {
        return V(EnumComponent.WIRELESS_ISOLATION.getName());
    }

    public int s0() {
        return this.f44351b.F().size();
    }

    public boolean s1() {
        return V(EnumComponent.AVIRA_REPORT.getName());
    }

    public boolean s2() {
        return this.f44351b.X(EnumComponent.SPEED_TEST.getName(), 2);
    }

    public boolean s3() {
        return V(EnumComponent.DSL_WAN.getName());
    }

    public boolean s4() {
        return F7(4);
    }

    public boolean s5() {
        if (!V(EnumComponent.IOT_SPACE.getName())) {
            return false;
        }
        if (!b6()) {
            return true;
        }
        return !l5();
    }

    public boolean s6() {
        return k8(EnumComponent.NETWORK_OPTIMIZATION);
    }

    public boolean s7() {
        EnumComponent enumComponent = EnumComponent.WAN;
        return k8(enumComponent) || this.f44351b.X(enumComponent.getName(), 8);
    }

    public boolean s8() {
        return b.E0(this.f44351b);
    }

    public boolean s9() {
        return V(EnumComponent.WIRELESS_NO_OWE.getName());
    }

    public TCMeshDeviceBean t0(List<TCMeshDeviceBean> list) {
        if (!N() && !M0() && j() != null) {
            String x10 = x();
            if (x10.isEmpty()) {
                return null;
            }
            int i10 = 0;
            TCMeshDeviceBean tCMeshDeviceBean = null;
            for (TCMeshDeviceBean next : list) {
                if (x10.equals(next.getGroupId())) {
                    i10++;
                    if (next.isZigbeeMaster()) {
                        tCMeshDeviceBean = next;
                    }
                }
            }
            if (i10 > this.f44351b.k()) {
                return tCMeshDeviceBean;
            }
        }
        return null;
    }

    public boolean t1() {
        return l8(EnumComponent.AVIRA_SCAN);
    }

    public boolean t2() {
        return F0() == EnumOperationMode.MODE_LTE || F0() == EnumOperationMode.MODE_MOBILE_5G;
    }

    public boolean t3() {
        return b.e0(this.f44351b);
    }

    public boolean t4() {
        return this.f44351b.X(EnumComponent.WIRELESS.getName(), 16);
    }

    public boolean t5() {
        return X(EnumComponent.IOT_TAPO.getName(), 3);
    }

    public boolean t6() {
        return V(EnumComponent.NETWORK_OPTIMIZATION.getName());
    }

    public boolean t7() {
        return V(EnumComponent.MAC_CLONE.getName());
    }

    public boolean t8() {
        return V(EnumComponent.TRAFFIC_USAGE.getName());
    }

    public boolean t9() {
        return k8(EnumComponent.WIRELESS);
    }

    @Deprecated
    public String u0() {
        TCAccountBean d10 = this.f44350a.d();
        if (d10 != null) {
            String cloudUserName = d10.getCloudUserName();
            String u10 = this.f44351b.u();
            String G = this.f44351b.G();
            String str = G + "_" + u10;
            if (!G.isEmpty()) {
                u10 = str;
            }
            if (u10 != null && !u10.isEmpty()) {
                return cloudUserName + "_" + u10;
            }
        }
        return null;
    }

    public boolean u1() {
        return k8(EnumComponent.AVIRA_SCAN);
    }

    public boolean u2() {
        return t2() || h6();
    }

    public boolean u3() {
        return V(EnumComponent.EASY_MESH_CONTROLLER.getName());
    }

    public boolean u4() {
        return this.f44351b.X(EnumComponent.WIRELESS.getName(), 2);
    }

    public boolean u5() {
        return V(EnumComponent.IOT_TPRA.getName());
    }

    public boolean u6() {
        return W(EnumComponent.NETWORK_OPTIMIZATION.getName(), 2);
    }

    public boolean u7() {
        return F0() == EnumOperationMode.MODE_ROUTER;
    }

    public boolean u8() {
        return V(EnumComponent.UPNP.getName());
    }

    public boolean u9() {
        return V(EnumComponent.WIRELESS.getName());
    }

    public int v0() {
        return this.f44351b.k();
    }

    public boolean v1() {
        return V(EnumComponent.AVIRA_SCAN.getName());
    }

    public boolean v2() {
        return k8(EnumComponent.DDNS);
    }

    public boolean v3() {
        return V(EnumComponent.EASY_MESH_QUICK_SETUP.getName());
    }

    public boolean v4() {
        return EnumInetConnectionType.HOTSPOT_BACKUP == b.s(this.f44351b.p());
    }

    public boolean v5() {
        return k8(EnumComponent.WIRELESS_IOT);
    }

    public boolean v6() {
        return V(EnumComponent.NETWORK_SEARCH.getName());
    }

    public boolean v7() {
        return V(EnumComponent.VLAN.getName());
    }

    public boolean v8() {
        return V(EnumComponent.FIRMWARE_AUTO.getName());
    }

    public boolean v9() {
        return m8(EnumComponent.WIRELESS);
    }

    public String w0() {
        String cloudUserName = this.f44350a.d().getCloudUserName();
        byte[] a10 = com.tplink.libtpnetwork.utils.k.a(cloudUserName);
        return a10 != null ? Base64.encodeToString(a10, 2) : cloudUserName;
    }

    public boolean w1() {
        return k8(EnumComponent.BACKHAUL_OPTIMIZATION);
    }

    public boolean w2() {
        return X(EnumComponent.DDNS.getName(), 2);
    }

    public boolean w3() {
        return k8(EnumComponent.EASY_MESH_CONTROLLER);
    }

    public boolean w4() {
        EnumComponent enumComponent = EnumComponent.HY_BAND_SEARCH;
        return V(enumComponent.getName()) && !this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean w5() {
        return V(EnumComponent.IOT_ZIGBEE.getName());
    }

    public boolean w6() {
        return V(EnumComponent.VPN_CLIENT_NORD_VPN.getName());
    }

    public boolean w7(int i10) {
        return X(EnumComponent.VLAN.getName(), i10);
    }

    public boolean w8() {
        return z8(4) && V(EnumComponent.FIRMWARE_RE.getName());
    }

    public boolean w9(int i10) {
        return W(EnumComponent.WIRELESS.getName(), i10);
    }

    public String x0() {
        String password = this.f44350a.d().getPassword();
        byte[] a10 = com.tplink.libtpnetwork.utils.k.a(password);
        return a10 != null ? Base64.encodeToString(a10, 2) : password;
    }

    public boolean x1() {
        return V(EnumComponent.BACKHAUL_OPTIMIZATION.getName());
    }

    public boolean x2(int i10) {
        return X(EnumComponent.DDNS.getName(), i10);
    }

    public boolean x3() {
        return u3() && !t3() && !Locale.US.getCountry().equals(this.f44350a.d().getCountryCode());
    }

    public boolean x4() {
        EnumComponent enumComponent = EnumComponent.HY_CELL_LOCK;
        return V(enumComponent.getName()) && !U(enumComponent.getName(), 2);
    }

    public boolean x5() {
        return V(EnumComponent.IOT_CLIENT_LINK.getName());
    }

    public boolean x6() {
        return k8(EnumComponent.OFDMA);
    }

    public boolean x7() {
        return V(EnumComponent.WAN.getName());
    }

    public boolean x8() {
        return z8(3);
    }

    public boolean x9(int i10) {
        return W(EnumComponent.WIRELESS.getName(), i10);
    }

    public ProviderExtraBean y0() {
        return b.p(this.f44351b);
    }

    public boolean y1() {
        return V(EnumComponent.BAND_SEARCH.getName());
    }

    public boolean y2() {
        return false;
    }

    public boolean y3() {
        return V(EnumComponent.ECO_MODE_ADVANCED.getName());
    }

    public boolean y4() {
        return M4() && z4() && B4();
    }

    public boolean y5() {
        return p5() || u5() || E5() || w5() || g5();
    }

    public boolean y6() {
        return V(EnumComponent.OFDMA.getName());
    }

    public boolean y7() {
        return V(EnumComponent.SAFE_SEARCH.getName());
    }

    public boolean y8() {
        return V(EnumComponent.FIRMWARE.getName());
    }

    public boolean y9() {
        return V(EnumComponent.WIRELESS_VLAN.getName());
    }

    public String z0() {
        return b.v(this.f44351b);
    }

    public boolean z1() {
        return k8(EnumComponent.WIRELESS_BANDWIDTH_ENHANCE);
    }

    public boolean z2() {
        return k8(EnumComponent.DSL_SETTING);
    }

    public boolean z3() {
        return W(EnumComponent.ECO_MODE_ADVANCED.getName(), 2);
    }

    public boolean z4() {
        EnumComponent enumComponent = EnumComponent.HY_CELLULAR_DATA;
        return V(enumComponent.getName()) && !this.f44351b.X(enumComponent.getName(), 2);
    }

    public boolean z5() {
        return w5();
    }

    public boolean z6() {
        return k8(EnumComponent.OFFLINE_DETECTION);
    }

    public boolean z7() {
        return l8(EnumComponent.SECURITY);
    }

    public boolean z8(int i10) {
        return X(EnumComponent.FIRMWARE.getName(), i10);
    }

    public boolean z9() {
        return V(EnumComponent.WIRELESS_WPA3.getName());
    }
}
