package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.security.homeshield.model.o;
import com.tplink.apps.data.security.homeshield.repository.n0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean;
import gm.l;
import io.reactivex.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import oj.s;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b0\u00101J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u001a\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0010\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\u0006\u0010\u0013\u001a\u00020\rH\u0016J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\u0016\u0010\u001c\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R#\u0010'\u001a\n #*\u0004\u0018\u00010\"0\"8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b%\u0010&R#\u0010+\u001a\n #*\u0004\u0018\u00010(0(8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b)\u0010*R#\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108BX\u0002¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/reposity/TopoScanRepository;", "Lcom/tplink/apps/data/security/homeshield/repository/n0;", "Lcom/tplink/tpm5/component/network/scan/repository/bo/AviraScanResult;", "aviraScanResult", "u", "Lcom/tplink/tpm5/component/network/scan/repository/bo/WifiPwdStrengthBean;", "pswBean", "Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessInfoBean;", "wirelessInfo", "Lkotlin/d1;", "v", "w", "", "", "f", "h", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/security/homeshield/model/o;", "b", "scanType", "Lio/reactivex/z;", "j", "", "delay", "i", "Lio/reactivex/a;", "g", "clientsMac", "e", "c", "Lcom/tplink/libtpnetwork/mesh/context/c;", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Loj/s;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "q", "()Loj/s;", "meshScanRepository", "Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "r", "()Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "meshWirelessRepository", "d", "s", "()Landroidx/lifecycle/LiveData;", "securityScanData", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoScanRepository implements n0 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f59720a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f59721b = r.a(new TopoScanRepository$meshScanRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f59722c = r.a(new TopoScanRepository$meshWirelessRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f59723d = r.a(new TopoScanRepository$securityScanData$2(this));

    @Inject
    public TopoScanRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f59720a = cVar;
    }

    /* access modifiers changed from: private */
    public static final o p(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (o) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final s q() {
        return (s) this.f59721b.getValue();
    }

    private final MeshWirelessRepository r() {
        return (MeshWirelessRepository) this.f59722c.getValue();
    }

    private final LiveData<o> s() {
        return (LiveData) this.f59723d.getValue();
    }

    /* access modifiers changed from: private */
    public static final o t(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (o) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = r0.f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult u(com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult r15) {
        /*
            r14 = this;
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r0 = r14.r()
            androidx.lifecycle.LiveData r0 = r0.p0()
            r1 = 0
            if (r0 == 0) goto L_0x001a
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            if (r0 == 0) goto L_0x001a
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r0 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean) r0
            goto L_0x001b
        L_0x001a:
            r0 = r1
        L_0x001b:
            if (r0 == 0) goto L_0x0022
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r2 = r0.getAnyWirelessHost()
            goto L_0x0023
        L_0x0022:
            r2 = r1
        L_0x0023:
            if (r2 == 0) goto L_0x002e
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r2 = r0.getAnyWirelessHost()
            java.lang.String r2 = r2.getPassword()
            goto L_0x002f
        L_0x002e:
            r2 = r1
        L_0x002f:
            if (r0 == 0) goto L_0x0036
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r3 = r0.getWirelessHost6G()
            goto L_0x0037
        L_0x0036:
            r3 = r1
        L_0x0037:
            if (r3 == 0) goto L_0x0042
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r3 = r0.getWirelessHost6G()
            java.lang.String r3 = r3.getPassword()
            goto L_0x0043
        L_0x0042:
            r3 = r1
        L_0x0043:
            if (r0 == 0) goto L_0x004a
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r4 = r0.getAnyWirelessIoT()
            goto L_0x004b
        L_0x004a:
            r4 = r1
        L_0x004b:
            if (r4 == 0) goto L_0x0056
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r4 = r0.getAnyWirelessIoT()
            java.lang.String r4 = r4.getPassword()
            goto L_0x0057
        L_0x0056:
            r4 = r1
        L_0x0057:
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r5 = r14.r()
            androidx.lifecycle.LiveData r5 = r5.s0()
            java.lang.Object r5 = r5.f()
            com.tplink.apps.extensions.resource.k r5 = (com.tplink.apps.extensions.resource.k) r5
            if (r5 == 0) goto L_0x0074
            java.lang.Object r5 = r5.c()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean r5 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean) r5
            if (r5 == 0) goto L_0x0074
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean r5 = r5.getMlo()
            goto L_0x0075
        L_0x0074:
            r5 = r1
        L_0x0075:
            if (r5 == 0) goto L_0x007c
            java.lang.String r6 = r5.getPassword()
            goto L_0x007d
        L_0x007c:
            r6 = r1
        L_0x007d:
            if (r15 == 0) goto L_0x008a
            com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityBean r7 = r15.getNetworkSecurityInfo()
            if (r7 == 0) goto L_0x008a
            com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityBean r7 = r7.copy()
            goto L_0x008b
        L_0x008a:
            r7 = r1
        L_0x008b:
            if (r7 == 0) goto L_0x0092
            java.util.List r8 = r7.getWifiPwdStrengthList()
            goto L_0x0093
        L_0x0092:
            r8 = r1
        L_0x0093:
            if (r8 == 0) goto L_0x00dd
            java.util.List r8 = r7.getWifiPwdStrengthList()
            java.util.Iterator r8 = r8.iterator()
        L_0x009d:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x00dd
            java.lang.Object r9 = r8.next()
            com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean r9 = (com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean) r9
            if (r9 != 0) goto L_0x00ac
            goto L_0x009d
        L_0x00ac:
            if (r3 == 0) goto L_0x00cc
            java.lang.String r10 = r9.getBand()
            if (r10 == 0) goto L_0x00cc
            java.lang.String r10 = r9.getBand()
            java.lang.String r11 = "bean.band"
            kotlin.jvm.internal.f0.o(r10, r11)
            r11 = 0
            r12 = 2
            java.lang.String r13 = "6G"
            boolean r10 = kotlin.text.StringsKt__StringsKt.V2(r10, r13, r11, r12, r1)
            if (r10 == 0) goto L_0x00cc
            com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r10 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.r(r3)
            goto L_0x00d2
        L_0x00cc:
            if (r2 == 0) goto L_0x00d9
            com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r10 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.r(r2)
        L_0x00d2:
            int r10 = r10.getMinValue()
            r9.setStrength(r10)
        L_0x00d9:
            r14.v(r9, r0)
            goto L_0x009d
        L_0x00dd:
            if (r7 == 0) goto L_0x00e4
            java.util.List r2 = r7.getMloWifiPwdStrengthList()
            goto L_0x00e5
        L_0x00e4:
            r2 = r1
        L_0x00e5:
            if (r2 == 0) goto L_0x011b
            java.util.List r2 = r7.getMloWifiPwdStrengthList()
            java.util.Iterator r2 = r2.iterator()
        L_0x00ef:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x011b
            java.lang.Object r3 = r2.next()
            com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean r3 = (com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean) r3
            if (r3 == 0) goto L_0x010a
            if (r6 == 0) goto L_0x010a
            com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r8 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.r(r6)
            int r8 = r8.getMinValue()
            r3.setStrength(r8)
        L_0x010a:
            if (r3 == 0) goto L_0x00ef
            if (r5 == 0) goto L_0x0113
            boolean r8 = r5.isEnable()
            goto L_0x0117
        L_0x0113:
            boolean r8 = r3.isEnable()
        L_0x0117:
            r3.setEnable(r8)
            goto L_0x00ef
        L_0x011b:
            if (r7 == 0) goto L_0x0122
            java.util.List r2 = r7.getIotWifiPwdStrengthList()
            goto L_0x0123
        L_0x0122:
            r2 = r1
        L_0x0123:
            if (r2 == 0) goto L_0x0159
            java.util.List r2 = r7.getIotWifiPwdStrengthList()
            java.util.Iterator r2 = r2.iterator()
        L_0x012d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0159
            java.lang.Object r3 = r2.next()
            com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean r3 = (com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean) r3
            if (r3 == 0) goto L_0x0148
            if (r4 == 0) goto L_0x0148
            com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r5 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.r(r4)
            int r5 = r5.getMinValue()
            r3.setStrength(r5)
        L_0x0148:
            if (r3 == 0) goto L_0x012d
            if (r0 == 0) goto L_0x0151
            boolean r5 = r0.isIoTEnable()
            goto L_0x0155
        L_0x0151:
            boolean r5 = r3.isEnable()
        L_0x0155:
            r3.setEnable(r5)
            goto L_0x012d
        L_0x0159:
            if (r7 == 0) goto L_0x015f
            java.util.List r1 = r7.getGuestNetworkStrengthList()
        L_0x015f:
            if (r1 == 0) goto L_0x0182
            java.util.List r1 = r7.getGuestNetworkStrengthList()
            java.util.Iterator r1 = r1.iterator()
        L_0x0169:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0182
            java.lang.Object r2 = r1.next()
            com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean r2 = (com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean) r2
            if (r2 == 0) goto L_0x0169
            java.lang.String r3 = r2.getBand()
            if (r3 != 0) goto L_0x017e
            goto L_0x0169
        L_0x017e:
            r14.w(r2, r0)
            goto L_0x0169
        L_0x0182:
            if (r15 == 0) goto L_0x0187
            r15.setNetworkSecurityInfo(r7)
        L_0x0187:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.antivirus.avira.reposity.TopoScanRepository.u(com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult):com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult");
    }

    private final void v(WifiPwdStrengthBean wifiPwdStrengthBean, WirelessInfoBean wirelessInfoBean) {
        WirelessHostBean anyWirelessHost;
        boolean isEnable;
        if (wifiPwdStrengthBean.getBand() != null) {
            String band = wifiPwdStrengthBean.getBand();
            f0.o(band, "pswBean.band");
            if (!StringsKt__StringsKt.V2(band, "6G", false, 2, (Object) null)) {
                String band2 = wifiPwdStrengthBean.getBand();
                f0.o(band2, "pswBean.band");
                if (!StringsKt__StringsKt.V2(band2, "2.4G", false, 2, (Object) null)) {
                    String band3 = wifiPwdStrengthBean.getBand();
                    f0.o(band3, "pswBean.band");
                    if (StringsKt__StringsKt.V2(band3, "5G", false, 2, (Object) null)) {
                        if (wirelessInfoBean != null) {
                            isEnable = wirelessInfoBean.isWirelessHostBand5GEnable();
                            wifiPwdStrengthBean.setEnable(isEnable);
                        }
                    } else if (!(wirelessInfoBean == null || (anyWirelessHost = wirelessInfoBean.getAnyWirelessHost()) == null)) {
                        isEnable = anyWirelessHost.isEnable();
                        wifiPwdStrengthBean.setEnable(isEnable);
                    }
                } else if (wirelessInfoBean != null) {
                    isEnable = wirelessInfoBean.isWirelessHostBand2G4Enable();
                    wifiPwdStrengthBean.setEnable(isEnable);
                }
            } else if (wirelessInfoBean != null) {
                isEnable = wirelessInfoBean.isWirelessHostBand6GEnable();
                wifiPwdStrengthBean.setEnable(isEnable);
            }
            isEnable = wifiPwdStrengthBean.isEnable();
            wifiPwdStrengthBean.setEnable(isEnable);
        }
    }

    private final void w(WifiPwdStrengthBean wifiPwdStrengthBean, WirelessInfoBean wirelessInfoBean) {
        WirelessGuestBean anyWirelessGuest;
        boolean isEnable;
        String band = wifiPwdStrengthBean.getBand();
        f0.o(band, "pswBean.band");
        if (!StringsKt__StringsKt.V2(band, "6G", false, 2, (Object) null)) {
            String band2 = wifiPwdStrengthBean.getBand();
            f0.o(band2, "pswBean.band");
            if (!StringsKt__StringsKt.V2(band2, "2.4G", false, 2, (Object) null)) {
                String band3 = wifiPwdStrengthBean.getBand();
                f0.o(band3, "pswBean.band");
                if (StringsKt__StringsKt.V2(band3, "5G", false, 2, (Object) null)) {
                    if (wirelessInfoBean != null) {
                        isEnable = wirelessInfoBean.isWirelessGuestBand5GEnable();
                        wifiPwdStrengthBean.setEnable(isEnable);
                    }
                } else if (!(wirelessInfoBean == null || (anyWirelessGuest = wirelessInfoBean.getAnyWirelessGuest()) == null)) {
                    isEnable = anyWirelessGuest.isEnable();
                    wifiPwdStrengthBean.setEnable(isEnable);
                }
            } else if (wirelessInfoBean != null) {
                isEnable = wirelessInfoBean.isWirelessGuestBand2G4Enable();
                wifiPwdStrengthBean.setEnable(isEnable);
            }
        } else if (wirelessInfoBean != null) {
            isEnable = wirelessInfoBean.isWirelessGuestBand6GEnable();
            wifiPwdStrengthBean.setEnable(isEnable);
        }
        isEnable = wifiPwdStrengthBean.isEnable();
        wifiPwdStrengthBean.setEnable(isEnable);
    }

    @NotNull
    public LiveData<o> b() {
        return s();
    }

    @NotNull
    public a c() {
        a h02 = q().h0();
        f0.o(h02, "meshScanRepository.stopAviraScan()");
        return h02;
    }

    @NotNull
    public a e(@NotNull List<String> list) {
        f0.p(list, "clientsMac");
        a d02 = q().d0(list);
        f0.o(d02, "meshScanRepository.start…tSecurityScan(clientsMac)");
        return d02;
    }

    @NotNull
    public List<String> f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("firmware_ver");
        if (this.f59720a.X6()) {
            arrayList.add("port_forwarding");
        }
        if (this.f59720a.y2()) {
            arrayList.add("dmz");
        }
        return arrayList;
    }

    @NotNull
    public a g() {
        a g02 = q().g0();
        f0.o(g02, "meshScanRepository.startNetworkSecurityScan()");
        return g02;
    }

    @NotNull
    public List<String> h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("wifi_password");
        if (this.f59720a.u9()) {
            arrayList.add("guest_network");
        }
        if (this.f59720a.p6()) {
            arrayList.add("wireless_encryption");
            if (this.f59720a.q9()) {
                arrayList.add("wireless_encryption_iot");
                arrayList.add("wifi_password_iot");
            }
            if (this.f59720a.b8()) {
                arrayList.add("wireless_encryption_mlo");
                arrayList.add("wifi_password_mlo");
            }
            if (this.f59720a.l9()) {
                arrayList.add("wireless_encryption_6g");
                arrayList.add("wifi_password_6g");
                arrayList.add("guest_network_6g");
            }
        }
        return arrayList;
    }

    @NotNull
    public z<o> i(@NotNull String str, long j10) {
        f0.p(str, "scanType");
        z<R> map = q().a0(str, j10).map(new v0(TopoScanRepository$pollingAviraScanInfo$1.f59725a));
        f0.o(map, "meshScanRepository.polli…it.asSecurityScanInfo() }");
        return map;
    }

    @NotNull
    public z<o> j(@NotNull String str) {
        f0.p(str, "scanType");
        z<R> map = q().A(str).map(new u0(TopoScanRepository$getAviraScanInfo$1.f59724a));
        f0.o(map, "meshScanRepository.getAv…it.asSecurityScanInfo() }");
        return map;
    }
}
