package com.tplink.tpm5.component.more.afc.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcDeviceInfoBean;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.e;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001&B\u0011\b\u0007\u0012\u0006\u0010)\u001a\u00020'¢\u0006\u0004\b8\u00109J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J \u0010\u000b\u001a\u00020\n*\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J\u0018\u0010\u001a\u001a\u00020\u00162\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0018H\u0016J\b\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010\u001c\u001a\u00020\u000fH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J'\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\u0006\u0010\u001f\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\"J\b\u0010#\u001a\u00020\u0007H\u0016J\b\u0010$\u001a\u00020\fH\u0016J\b\u0010%\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020\u000fH\u0016R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010(R#\u0010/\u001a\n +*\u0004\u0018\u00010*0*8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010,\u001a\u0004\b-\u0010.R#\u00103\u001a\n +*\u0004\u0018\u000100008BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010,\u001a\u0004\b1\u00102R#\u00107\u001a\n +*\u0004\u0018\u000104048BX\u0002¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/tplink/tpm5/component/more/afc/repository/TopoAfcRepository;", "Lg4/a;", "Lcom/tplink/tpm5/component/more/afc/repository/bo/AfcSettingBean;", "Lcom/tplink/apps/data/advanced/more/afc/model/b;", "y", "Lcom/tplink/tpm5/component/more/afc/repository/bo/AfcDeviceInfoBean;", "", "", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "deviceMap", "Lcom/tplink/apps/data/advanced/more/afc/model/a;", "x", "", "code", "H", "", "D", "Landroidx/lifecycle/LiveData;", "k", "Lio/reactivex/z;", "m", "enable", "Lio/reactivex/a;", "n", "", "list", "c", "b", "g", "Lcom/tplink/apps/data/advanced/more/afc/model/c;", "h", "auto", "channel", "j", "(ZLjava/lang/Integer;)Lio/reactivex/z;", "f", "e", "d", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/afc/repository/h;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "A", "()Lcom/tplink/tpm5/component/more/afc/repository/h;", "meshAfcRepository", "Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "C", "()Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "meshWirelessRepository", "Lcom/tplink/tpm5/component/more/wireless/repository/e;", "B", "()Lcom/tplink/tpm5/component/more/wireless/repository/e;", "meshBandWidthRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoAfcRepository implements g4.a {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f61076e = new a((u) null);

    /* renamed from: f  reason: collision with root package name */
    private static final long f61077f = 1000;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final int f61078g = 2;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f61079a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f61080b = r.a(new TopoAfcRepository$meshAfcRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f61081c = r.a(new TopoAfcRepository$meshWirelessRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f61082d = r.a(new TopoAfcRepository$meshBandWidthRepository$2(this));

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0002XD¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0002XD¢\u0006\f\n\u0004\b\b\u0010\t\u0012\u0004\b\n\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/tpm5/component/more/afc/repository/TopoAfcRepository$a;", "", "", "MILLS_UNIT", "J", "getMILLS_UNIT$annotations", "()V", "", "VERSION_CODE_2", "I", "getVERSION_CODE_2$annotations", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }

        @JvmStatic
        private static /* synthetic */ void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TopoAfcRepository f61083a;

        public b(TopoAfcRepository topoAfcRepository) {
            this.f61083a = topoAfcRepository;
        }

        public final com.tplink.apps.data.advanced.more.afc.model.b apply(AfcSettingBean afcSettingBean) {
            AfcSettingBean afcSettingBean2 = afcSettingBean;
            if (afcSettingBean2 != null) {
                TopoAfcRepository topoAfcRepository = this.f61083a;
                f0.o(afcSettingBean2, "it");
                com.tplink.apps.data.advanced.more.afc.model.b s10 = topoAfcRepository.y(afcSettingBean2);
                if (s10 != null) {
                    return s10;
                }
            }
            return new com.tplink.apps.data.advanced.more.afc.model.b(false, false, new ArrayList());
        }
    }

    @Inject
    public TopoAfcRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f61079a = cVar;
    }

    private final h A() {
        return (h) this.f61080b.getValue();
    }

    /* access modifiers changed from: private */
    public final e B() {
        return (e) this.f61082d.getValue();
    }

    /* access modifiers changed from: private */
    public final MeshWirelessRepository C() {
        return (MeshWirelessRepository) this.f61081c.getValue();
    }

    private final boolean D() {
        AfcSettingBean f10;
        if (!this.f61079a.k9() || !A().r() || (f10 = A().m().f()) == null) {
            return false;
        }
        return f10.isWireless6gSyncAfc("gw");
    }

    /* access modifiers changed from: private */
    public static final void E(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F(boolean z10, boolean z11, TopoAfcRepository topoAfcRepository) {
        f0.p(topoAfcRepository, "this$0");
        if (!z10 && z11) {
            topoAfcRepository.C().n0().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public static final Integer G(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Integer) lVar.invoke(obj);
    }

    private final int H(int i10) {
        if (i10 == -1) {
            return -1;
        }
        if (i10 == 1000) {
            return 1000;
        }
        switch (i10) {
            case 1002:
                return 1002;
            case 1003:
                return 1003;
            case 1004:
                return 1004;
            case 1005:
                return 1005;
            case 1006:
                return 1006;
            case 1007:
                return 1007;
            case 1008:
                return 1008;
            default:
                return 1001;
        }
    }

    private final com.tplink.apps.data.advanced.more.afc.model.a x(AfcDeviceInfoBean afcDeviceInfoBean, Map<String, GenericDevice> map) {
        String str;
        GenericDevice genericDevice = map.get(afcDeviceInfoBean.getDeviceId());
        String str2 = null;
        OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(genericDevice != null ? genericDevice.getDeviceModel() : null);
        GenericDevice genericDevice2 = map.get(afcDeviceInfoBean.getDeviceId());
        int deviceLargeImageResource = fromModelOrDefault.getDeviceLargeImageResource(genericDevice2 != null ? ld.b.d(genericDevice2) : null);
        GenericDevice genericDevice3 = map.get(afcDeviceInfoBean.getDeviceId());
        if (genericDevice3 == null || (str = genericDevice3.getDeviceNickname()) == null) {
            str = "";
        }
        String str3 = str;
        String deviceId = afcDeviceInfoBean.getDeviceId();
        GenericDevice genericDevice4 = map.get(afcDeviceInfoBean.getDeviceId());
        boolean isMasterDevice = genericDevice4 != null ? genericDevice4.isMasterDevice() : false;
        Integer valueOf = Integer.valueOf(afcDeviceInfoBean.getChannel());
        Integer valueOf2 = Integer.valueOf(afcDeviceInfoBean.getPowerImprove());
        Long valueOf3 = Long.valueOf(afcDeviceInfoBean.getTimestamp() * f61077f);
        int H = H(afcDeviceInfoBean.getAfcState());
        GenericDevice genericDevice5 = map.get(afcDeviceInfoBean.getDeviceId());
        if (genericDevice5 != null) {
            str2 = genericDevice5.getDeviceModel();
        }
        return new com.tplink.apps.data.advanced.more.afc.model.a(deviceLargeImageResource, str3, deviceId, isMasterDevice, valueOf, valueOf2, valueOf3, H, OnboardingDeviceModel.fromModelOrDefault(str2).isOutdoor());
    }

    /* access modifiers changed from: private */
    public final com.tplink.apps.data.advanced.more.afc.model.b y(AfcSettingBean afcSettingBean) {
        Boolean hasSetAfc = afcSettingBean.hasSetAfc();
        f0.o(hasSetAfc, "hasSetAfc()");
        com.tplink.apps.data.advanced.more.afc.model.b bVar = new com.tplink.apps.data.advanced.more.afc.model.b(hasSetAfc.booleanValue(), afcSettingBean.isEnable(), new ArrayList());
        Collection afcDevices = afcSettingBean.getAfcDevices();
        if (!(afcDevices == null || afcDevices.isEmpty())) {
            Iterable i10 = this.f61079a.i();
            LinkedHashMap linkedHashMap = new LinkedHashMap(u.u(t0.j(v.Z(i10, 10)), 16));
            for (Object next : i10) {
                linkedHashMap.put(((GenericDevice) next).getDeviceId(), next);
            }
            for (AfcDeviceInfoBean next2 : afcSettingBean.getAfcDevices()) {
                f0.o(next2, "afcDevices");
                AfcDeviceInfoBean afcDeviceInfoBean = next2;
                List<com.tplink.apps.data.advanced.more.afc.model.a> f10 = bVar.f();
                if (f10 != null) {
                    f10.add(x(afcDeviceInfoBean, linkedHashMap));
                }
            }
        }
        return bVar;
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.advanced.more.afc.model.b z(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.advanced.more.afc.model.b) lVar.invoke(obj);
    }

    public boolean a() {
        return this.f61079a.T0();
    }

    public int b() {
        return this.f61079a.v0();
    }

    @NotNull
    public io.reactivex.a c(@Nullable List<String> list) {
        io.reactivex.a E = A().E(list);
        f0.o(E, "meshAfcRepository.updateAfcDevices(list)");
        return E;
    }

    @NotNull
    public String d() {
        String p10 = A().p();
        return p10 == null ? "" : p10;
    }

    public int e() {
        return 11;
    }

    @NotNull
    public String f() {
        return "https://www.tp-link.com/support/faq/4175/?app=deco";
    }

    public boolean g() {
        return !C().A0();
    }

    @NotNull
    public com.tplink.apps.data.advanced.more.afc.model.c h() {
        WirelessBandwidthSwitchBean channelWidth6G;
        if (!(B().o() == null || (channelWidth6G = B().o().getChannelWidth6G()) == null)) {
            for (WirelessBandwidthSwitchBean.SupportChannelWidthBean next : channelWidth6G.getSupportBandwidth()) {
                f0.o(next, "currentBandData.supportBandwidth");
                WirelessBandwidthSwitchBean.SupportChannelWidthBean supportChannelWidthBean = next;
                if (f0.g(supportChannelWidthBean.getBandwidth(), channelWidth6G.getBandwidth())) {
                    Collection supportChannel = supportChannelWidthBean.getSupportChannel();
                    if (!(supportChannel == null || supportChannel.isEmpty())) {
                        List<Integer> afcChannel = supportChannelWidthBean.getAfcChannel();
                        if (afcChannel == null) {
                            afcChannel = new ArrayList<>();
                        }
                        Integer channel = channelWidth6G.getChannel();
                        f0.o(channel, "currentBandData.channel");
                        int intValue = channel.intValue();
                        Boolean autoChannel = channelWidth6G.getAutoChannel();
                        f0.o(autoChannel, "currentBandData.autoChannel");
                        boolean booleanValue = autoChannel.booleanValue();
                        List<Integer> supportChannel2 = D() ? afcChannel : supportChannelWidthBean.getSupportChannel();
                        f0.o(supportChannel2, "if (isWireless6gSyncAfc(…bandDetail.supportChannel");
                        return new com.tplink.apps.data.advanced.more.afc.model.c(intValue, booleanValue, afcChannel, supportChannel2);
                    }
                }
            }
        }
        return new com.tplink.apps.data.advanced.more.afc.model.c(-1, true, new ArrayList(), new ArrayList());
    }

    @NotNull
    public z<Integer> j(boolean z10, @Nullable Integer num) {
        WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean = new WirelessBandwidthSwitchBean();
        WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean2 = new WirelessBandwidthSwitchBean();
        if (z10) {
            wirelessBandwidthSwitchBean2.setAutoChannel(Boolean.TRUE);
        } else {
            wirelessBandwidthSwitchBean2.setAutoChannel(Boolean.FALSE);
            wirelessBandwidthSwitchBean2.setChannel(num);
        }
        wirelessBandwidthSwitchBean.setChannelWidth6G(wirelessBandwidthSwitchBean2);
        z<R> map = B().y(wirelessBandwidthSwitchBean).map(new i(TopoAfcRepository$setChannelInfo$1.f61084a));
        f0.o(map, "meshBandWidthRepository.…t.countdown\n            }");
        return map;
    }

    @NotNull
    public LiveData<com.tplink.apps.data.advanced.more.afc.model.b> k() {
        LiveData<AfcSettingBean> m10 = A().m();
        f0.o(m10, "meshAfcRepository.afcInfoData");
        LiveData<com.tplink.apps.data.advanced.more.afc.model.b> b10 = r0.b(m10, new b(this));
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public z<com.tplink.apps.data.advanced.more.afc.model.b> m() {
        z<R> map = A().l().map(new l(new TopoAfcRepository$getAfcSettingInfo$1(this)));
        f0.o(map, "override fun getAfcSetti…p afcInfo\n        }\n    }");
        return map;
    }

    @NotNull
    public io.reactivex.a n(boolean z10) {
        AfcSettingBean f10 = A().m().f();
        boolean z11 = false;
        if (f10 != null && f10.isWireless6gSyncAfc("gw")) {
            z11 = true;
        }
        io.reactivex.a M = A().B(z10).R(new j(new TopoAfcRepository$setAfcSettingInfo$1(z10, z11, this))).M(new k(z10, z11, this));
        f0.o(M, "override fun setAfcSetti…    }\n            }\n    }");
        return M;
    }
}
