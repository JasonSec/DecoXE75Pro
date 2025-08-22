package com.tplink.tpm5.component.network.scaffold.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.security.homeshield.repository.l0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.n;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.repo.g;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceListResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.nbu.bean.billing.ServiceBean;
import com.tplink.nbu.bean.billing.SubscriptionGroup;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.antivirus.avira.di.SecurityModule;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.avs.repository.c;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.more.cpe.repository.r;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.f;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.repository.m;
import com.tplink.tpm5.component.more.hybridmesh.repository.i;
import com.tplink.tpm5.component.more.pin.repository.bo.SimStatus;
import com.tplink.tpm5.component.more.pp.repository.bo.AcceptPpInfo;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogUnreadResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailUnreadListResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.k1;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthSwitchSettingResult;
import com.tplink.tpm5.component.more.wireless.repository.e;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import com.tplink.tpm5.component.network.client.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientListResult;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.component.network.message.repository.bo.content.AutoPairContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.AutoUpdateContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.BlockModeContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2;
import com.tplink.tpm5.component.network.message.repository.p;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.IgnoreRequestParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.OwnerBonusParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.WhiteListParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareIgnoreRequestParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareOwnerBonusParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareWhiteListParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.j;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.o;
import yf.a;
import yf.d;

public class s1 extends h {
    private static final Set<String> E3 = new HashSet();
    private static final Set<String> E4 = new HashSet();
    private static final HashMap<String, Boolean> G5 = new HashMap<>();
    private static final HashMap<String, Set<String>> G6 = new HashMap<>();
    private static final Set<String> M3 = new HashSet();
    private static final Set<String> M4 = new HashSet();
    private static final HashMap<String, Integer> M5 = new HashMap<>();
    private static final int O2 = 8;
    private static final Set<String> S4 = new HashSet();
    public static final String V1 = "networkErrorGatewayDisconnect";
    private static final int V2 = 7;

    /* renamed from: b2  reason: collision with root package name */
    public static final String f75094b2 = "networkErrorGatewayNoneAvailable";

    /* renamed from: i2  reason: collision with root package name */
    public static final String f75095i2 = "networkErrorAccountDetected";

    /* renamed from: v2  reason: collision with root package name */
    public static final String f75096v2 = "networkErrorInternet";

    /* renamed from: w2  reason: collision with root package name */
    private static final int f75097w2 = 60;

    /* renamed from: w3  reason: collision with root package name */
    private static final int f75098w3 = 2;

    /* renamed from: x1  reason: collision with root package name */
    public static final String f75099x1 = "networkErrorInternetUnavailable";

    /* renamed from: x2  reason: collision with root package name */
    private static final int f75100x2 = 1;

    /* renamed from: y1  reason: collision with root package name */
    public static final String f75101y1 = "networkErrorUnreachable";

    /* renamed from: y2  reason: collision with root package name */
    private static final int f75102y2 = 5;
    private final com.tplink.tpm5.component.more.afc.repository.h A;
    private final MeshVPNClientRepository B;
    private final r C;
    private final i D;
    private final d0<Boolean> E = new d0<>();
    private final f0<ClientBean> F = new f0<>();
    private final f0<ClientBean> G = new f0<>();
    private final f0<WorkingModeResult> H = new f0<>();
    private final SingleLiveEvent<Boolean> I = new SingleLiveEvent<>();
    private final f0<String> J = new f0<>();
    private final d0<String> K = new d0<>();
    private boolean L = false;
    private boolean M = false;
    private boolean P = false;
    private b Q = null;
    private b S = null;
    private b W = null;
    private b X = null;
    private b Y = null;
    private b Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f75103b1 = false;

    /* renamed from: e  reason: collision with root package name */
    private final yf.b f75104e = yf.b.m();

    /* renamed from: f  reason: collision with root package name */
    private final d f75105f = d.l();

    /* renamed from: g  reason: collision with root package name */
    private final n f75106g;

    /* renamed from: h  reason: collision with root package name */
    private final TssAccountRepository f75107h;

    /* renamed from: i  reason: collision with root package name */
    private final com.tplink.libtpnetwork.mesh.repository.s1 f75108i;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f75109i1 = false;

    /* renamed from: j  reason: collision with root package name */
    private final p f75110j;

    /* renamed from: k  reason: collision with root package name */
    private final u0 f75111k;

    /* renamed from: l  reason: collision with root package name */
    private final k0 f75112l;

    /* renamed from: m  reason: collision with root package name */
    private final k1 f75113m;

    /* renamed from: n  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.voip.scaffold.repository.p f75114n;

    /* renamed from: o  reason: collision with root package name */
    private final m f75115o;

    /* renamed from: p  reason: collision with root package name */
    private final q f75116p;

    /* renamed from: q  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.hybridmesh.repository.b f75117q;

    /* renamed from: r  reason: collision with root package name */
    private final com.tplink.tpm5.component.smart.client.repository.r f75118r;

    /* renamed from: s  reason: collision with root package name */
    private final e f75119s;

    /* renamed from: t  reason: collision with root package name */
    private final MeshWirelessRepository f75120t;

    /* renamed from: u  reason: collision with root package name */
    private final com.tplink.tpm5.component.parentalcontrol.tm.repository.u0 f75121u;

    /* renamed from: v  reason: collision with root package name */
    private final n0 f75122v;

    /* renamed from: v1  reason: collision with root package name */
    private String f75123v1 = null;

    /* renamed from: w  reason: collision with root package name */
    private final l0 f75124w;

    /* renamed from: x  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.ecomode.advanced.repository.m f75125x;

    /* renamed from: y  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.report.tm.repository.d f75126y;

    /* renamed from: z  reason: collision with root package name */
    private final c f75127z;

    public s1(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        com.tplink.cloud.core.repository.b c10 = com.tplink.apps.network.cloud.c.c(this.f60585c.g());
        this.f75106g = (n) c10.a(NbuBillingIntegratedRepository.class);
        this.f75107h = (TssAccountRepository) c10.a(TssAccountRepository.class);
        g c11 = t.c(this.f60585c);
        this.f75111k = (u0) c11.a(this.f60585c, u0.class);
        this.f75112l = (k0) c11.a(this.f60585c, k0.class);
        this.f75110j = (p) c11.a(this.f60585c, p.class);
        this.f75108i = (com.tplink.libtpnetwork.mesh.repository.s1) c11.a(this.f60585c, com.tplink.libtpnetwork.mesh.repository.s1.class);
        this.f75115o = (m) c11.a(this.f60585c, m.class);
        this.f75113m = (k1) c11.a(this.f60585c, k1.class);
        this.f75114n = (com.tplink.tpm5.component.more.voip.scaffold.repository.p) c11.a(this.f60585c, com.tplink.tpm5.component.more.voip.scaffold.repository.p.class);
        this.f75116p = (q) c11.a(this.f60585c, q.class);
        this.f75117q = (com.tplink.tpm5.component.more.hybridmesh.repository.b) c11.a(this.f60585c, com.tplink.tpm5.component.more.hybridmesh.repository.b.class);
        this.f75118r = (com.tplink.tpm5.component.smart.client.repository.r) c11.a(this.f60585c, com.tplink.tpm5.component.smart.client.repository.r.class);
        this.f75119s = (e) c11.a(this.f60585c, e.class);
        this.f75120t = (MeshWirelessRepository) c11.a(this.f60585c, MeshWirelessRepository.class);
        this.f75121u = (com.tplink.tpm5.component.parentalcontrol.tm.repository.u0) c11.a(this.f60585c, com.tplink.tpm5.component.parentalcontrol.tm.repository.u0.class);
        this.f75122v = (n0) c11.a(this.f60585c, n0.class);
        this.f75125x = (com.tplink.tpm5.component.more.ecomode.advanced.repository.m) c11.a(this.f60585c, com.tplink.tpm5.component.more.ecomode.advanced.repository.m.class);
        this.f75126y = (com.tplink.tpm5.component.more.report.tm.repository.d) c11.a(this.f60585c, com.tplink.tpm5.component.more.report.tm.repository.d.class);
        this.f75127z = (c) c11.a(this.f60585c, c.class);
        this.A = (com.tplink.tpm5.component.more.afc.repository.h) c11.a(this.f60585c, com.tplink.tpm5.component.more.afc.repository.h.class);
        this.B = (MeshVPNClientRepository) c11.a(this.f60585c, MeshVPNClientRepository.class);
        this.C = (r) t.a(this.f60585c, r.class);
        this.D = (i) t.a(this.f60585c, i.class);
        this.f75124w = SecurityModule.f59697a.b(this.f60585c);
        g0();
        J0();
    }

    private void A1(List<TMPMessageBean> list) {
        ArrayList<TriggerNotifyContentV2> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (TMPMessageBean next : list) {
            if (!(next == null || next.getAutoInfantLoopContentV2() == null)) {
                arrayList.addAll(next.getAutoInfantLoopContentV2().getExecutedTaskList());
            }
        }
        List<AutomationTaskBean> D2 = ((com.tplink.tpm5.component.smart.smartaction.automation.repository.r) t.a(this.f60585c, com.tplink.tpm5.component.smart.smartaction.automation.repository.r.class)).D();
        for (TriggerNotifyContentV2 triggerNotifyContentV2 : arrayList) {
            if (!arrayList2.contains(triggerNotifyContentV2.getTaskId())) {
                arrayList2.add(triggerNotifyContentV2.getTaskId());
                Iterator<AutomationTaskBean> it2 = D2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    AutomationTaskBean next2 = it2.next();
                    if (next2.getTask_id().equals(triggerNotifyContentV2.getTaskId())) {
                        arrayList3.add(next2);
                        break;
                    }
                }
            }
        }
        if (!arrayList3.isEmpty()) {
            for (TMPMessageBean hasRead : list) {
                hasRead.setHasRead(true);
            }
            this.f75110j.n0();
            this.f75104e.n(new a(yf.e.f68400r, arrayList3, (int) yf.e.f68397p0), yf.e.f68397p0);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A3() {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r5.Q1()
            if (r1 == 0) goto L_0x0014
            com.tplink.tpm5.component.more.cpe.repository.q r1 = r5.f75116p
            io.reactivex.z r1 = r1.F()
            r0.add(r1)
        L_0x0014:
            boolean r1 = r5.k2()
            if (r1 == 0) goto L_0x0023
            com.tplink.tpm5.component.more.hybridmesh.repository.b r1 = r5.f75117q
            io.reactivex.z r1 = r1.F()
            r0.add(r1)
        L_0x0023:
            boolean r1 = r5.t2()
            if (r1 == 0) goto L_0x0032
            com.tplink.tpm5.component.more.cpe.repository.r r1 = r5.C
            io.reactivex.z r1 = r1.g()
            r0.add(r1)
        L_0x0032:
            boolean r1 = r5.j2()
            if (r1 == 0) goto L_0x0041
            com.tplink.tpm5.component.more.hybridmesh.repository.i r1 = r5.D
            io.reactivex.z r1 = r1.g()
            r0.add(r1)
        L_0x0041:
            r1 = 1
            io.reactivex.z r0 = io.reactivex.z.mergeDelayError(r0, (int) r1)
            r0.subscribe()
            r5.d4()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.q8()
            if (r1 == 0) goto L_0x006e
            com.tplink.tpm5.component.more.voip.scaffold.repository.k1 r1 = r5.f75113m
            r2 = 10
            io.reactivex.z r1 = r1.C(r2)
            r0.add(r1)
            com.tplink.tpm5.component.more.voip.scaffold.repository.p r1 = r5.f75114n
            r2 = 2
            io.reactivex.z r1 = r1.F(r2)
            r0.add(r1)
        L_0x006e:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.d9()
            if (r1 == 0) goto L_0x0088
            com.tplink.tpm5.component.network.client.repository.k0 r1 = r5.f75112l
            io.reactivex.z r1 = r1.i0()
            com.tplink.tpm5.component.network.scaffold.viewmodel.j1 r2 = new com.tplink.tpm5.component.network.scaffold.viewmodel.j1
            r2.<init>(r5)
            io.reactivex.z r1 = r1.map(r2)
            r0.add(r1)
        L_0x0088:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.z3()
            if (r1 == 0) goto L_0x009a
            com.tplink.tpm5.component.more.ecomode.advanced.repository.m r1 = r5.f75125x
            io.reactivex.z r1 = r1.v()
        L_0x0096:
            r0.add(r1)
            goto L_0x00be
        L_0x009a:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.y3()
            if (r1 == 0) goto L_0x00be
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            com.tplink.apps.network.manager.model.GenericNetwork r1 = r1.u()
            boolean r1 = ld.b.g0(r1)
            if (r1 == 0) goto L_0x00be
            com.tplink.tpm5.component.more.ecomode.advanced.repository.m r1 = r5.f75125x
            io.reactivex.z r1 = r1.v()
            r0.add(r1)
            com.tplink.tpm5.component.more.ecomode.advanced.repository.m r1 = r5.f75125x
            io.reactivex.z r1 = r1.x()
            goto L_0x0096
        L_0x00be:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.X0()
            if (r1 == 0) goto L_0x00cf
            com.tplink.tpm5.component.more.avs.repository.c r1 = r5.f75127z
            io.reactivex.z r1 = r1.j()
            r0.add(r1)
        L_0x00cf:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.k9()
            if (r1 == 0) goto L_0x00e8
            com.tplink.tpm5.component.more.afc.repository.h r1 = r5.A
            boolean r1 = r1.r()
            if (r1 == 0) goto L_0x00e8
            com.tplink.tpm5.component.more.afc.repository.h r1 = r5.A
            io.reactivex.z r1 = r1.l()
            r0.add(r1)
        L_0x00e8:
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.h0 r2 = io.reactivex.schedulers.b.d()
            r3 = 1
            io.reactivex.z r1 = io.reactivex.z.timer(r3, r1, r2)
            com.tplink.tpm5.component.network.scaffold.viewmodel.k1 r2 = new com.tplink.tpm5.component.network.scaffold.viewmodel.k1
            r2.<init>(r0)
            io.reactivex.z r0 = r1.flatMap(r2)
            io.reactivex.disposables.b r0 = r0.subscribe()
            r5.Y = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scaffold.viewmodel.s1.A3():void");
    }

    private void B1(List<TMPMessageBean> list) {
        boolean z10;
        BlockModeContent blockModeContent;
        if (this.f60585c.I1()) {
            Iterator<TMPMessageBean> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    blockModeContent = null;
                    break;
                }
                TMPMessageBean next = it2.next();
                if (!next.isHasRead() && next.getMessageType() == EnumTMPMessageType.BLOCK_MODE_ALERT && next.getBlockModeContent() != null) {
                    blockModeContent = next.getBlockModeContent();
                    z10 = true;
                    next.setHasRead(true);
                    break;
                }
            }
            if (z10) {
                this.f75110j.n0();
            }
            if (blockModeContent != null && blockModeContent.getDeviceList() != null && !blockModeContent.getDeviceList().isEmpty()) {
                this.f75104e.n(new a(yf.e.J, blockModeContent.getDeviceList()), yf.e.f68391m0);
            }
        }
    }

    /* access modifiers changed from: private */
    public void C1(List<TMPMessageBean> list) {
        if (list != null) {
            ArrayList<TMPMessageBean> arrayList = new ArrayList<>(list);
            ArrayList arrayList2 = new ArrayList();
            for (TMPMessageBean tMPMessageBean : arrayList) {
                if (tMPMessageBean != null) {
                    arrayList2.add(tMPMessageBean);
                }
            }
            m1(arrayList2);
            z1(arrayList2);
            B1(arrayList2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(GenericNetwork genericNetwork) {
        String b02 = this.f75108i.b0();
        if (b02 != null) {
            this.f75104e.n(new a(yf.e.f68398q, b02), 400);
        }
        if (genericNetwork.S()) {
            x1();
            k0();
            i4();
            u4();
            m0();
            l0();
        }
        this.J.q(p4(genericNetwork));
    }

    @NonNull
    private WirelessBandwidthSwitchBean D0() {
        Integer num;
        WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean = new WirelessBandwidthSwitchBean((Integer) 80);
        int k10 = this.f75119s.k();
        if (k10 > 0) {
            wirelessBandwidthSwitchBean.setAutoChannel(Boolean.FALSE);
            num = Integer.valueOf(k10);
        } else {
            wirelessBandwidthSwitchBean.setAutoChannel(Boolean.TRUE);
            num = null;
        }
        wirelessBandwidthSwitchBean.setChannel(num);
        return wirelessBandwidthSwitchBean;
    }

    /* access modifiers changed from: private */
    public void D1(ClientBean clientBean) {
        yf.b bVar;
        a aVar;
        int i10;
        if (clientBean != null && !com.tplink.tpm5.util.extensions.b.M(clientBean, getApplication().getApplicationContext())) {
            if (this.f75112l.Y0(clientBean)) {
                bVar = this.f75104e;
                aVar = new a(yf.e.f68412x, clientBean);
                i10 = 150;
            } else {
                List<OwnerBean> f12 = f1(clientBean);
                List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> g12 = g1(clientBean);
                List<HomeCareOwnerBean> e12 = e1(clientBean);
                if ((f12 != null && !f12.isEmpty()) || ((g12 != null && !g12.isEmpty()) || (e12 != null && !e12.isEmpty()))) {
                    bVar = this.f75104e;
                    aVar = new a(yf.e.f68414y, clientBean);
                    i10 = 130;
                } else {
                    return;
                }
            }
            bVar.n(aVar, i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(LiveData liveData, NetworkConnectionResult networkConnectionResult) {
        if (networkConnectionResult != NetworkConnectionResult.RESET) {
            if (networkConnectionResult == NetworkConnectionResult.CONNECTED) {
                x1();
                G1();
            } else {
                this.f75104e.n((a<?>) null, yf.e.f68395o0);
            }
            String o42 = o4(networkConnectionResult);
            this.f75123v1 = o42;
            if (o42 == null) {
                if (this.f60585c.w().f() != null) {
                    this.J.q(p4(this.f60585c.w().f()));
                }
                if (liveData.f() == null) {
                    liveData = this.J;
                }
                o0(liveData);
                return;
            }
            this.K.q(o42);
        }
    }

    private void E1(@NonNull AfcSettingBean afcSettingBean) {
        List<String> afcDeviceIdList = afcSettingBean.getAfcDeviceIdList();
        if (!afcDeviceIdList.isEmpty()) {
            Set<String> F0 = F0();
            ArrayList arrayList = new ArrayList();
            for (GenericDevice next : this.f60585c.i()) {
                if (!F0.contains(next.getDeviceId()) && afcDeviceIdList.contains(next.getDeviceId()) && OnboardingDeviceModel.fromModelOrDefault(next.getDeviceModel()).isOutdoor()) {
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                this.f75104e.n(new a(yf.e.R, arrayList), 50);
            }
        }
    }

    @NonNull
    private Set<String> F0() {
        Set<String> set = G6.get(this.f60585c.C());
        return set == null ? new HashSet() : set;
    }

    private void F1(q qVar, CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        if (cpeInternetBriefInfoBean != null) {
            if (!(cpeInternetBriefInfoBean.getDataRoaming() != null && cpeInternetBriefInfoBean.getRoamingStatus() != null && !cpeInternetBriefInfoBean.getDataRoaming().booleanValue() && cpeInternetBriefInfoBean.getRoamingStatus().booleanValue())) {
                this.f75105f.k(new a(yf.e.C0, null), 0);
            } else if (qVar.o0()) {
                this.f75105f.n(new a(yf.e.C0, this.f60585c.z()), 0);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(List list) {
        n1(this.f75127z, list);
    }

    private void G1() {
        yf.b bVar;
        a aVar;
        if (this.f60585c.y0() != null) {
            String str = this.f60585c.z() + "bridge";
            String str2 = this.f60585c.z() + "router";
            Set<String> set = M4;
            if (!set.contains(str) && v2() && this.f60585c.m0() && this.f60585c.N3() && this.f60585c.Q0()) {
                bVar = this.f75104e;
                aVar = new a(yf.e.K, Boolean.FALSE);
            } else if (set.contains(str2) || !this.f60585c.L2() || !this.f60585c.m0() || !this.f60585c.O3() || !this.f60585c.u7()) {
                this.f75104e.k(new a(yf.e.K, null), 0);
                return;
            } else {
                bVar = this.f75104e;
                aVar = new a(yf.e.K, Boolean.TRUE);
            }
            bVar.n(aVar, yf.e.f68371c0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(WirelessInfoBean wirelessInfoBean) {
        J1(this.A.m().f());
    }

    private void H0() {
        if (this.f60585c.x3()) {
            ((com.tplink.tpm5.component.more.easymesh.repository.d) t.a(this.f60585c, com.tplink.tpm5.component.more.easymesh.repository.d.class)).i().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    /* access modifiers changed from: private */
    public void H1(VPNClientInfoBean vPNClientInfoBean) {
        if (z2(vPNClientInfoBean, this.B.g0())) {
            this.f75105f.n(new a(yf.e.L0, vPNClientInfoBean.getClientAccess() == null ? "all" : vPNClientInfoBean.getClientAccess().getType()), 0);
        } else {
            this.f75105f.k(new a(yf.e.L0, null), 0);
        }
    }

    private void I1() {
        SingleLiveEvent<Boolean> singleLiveEvent;
        Boolean bool;
        if (!this.A.s()) {
            this.A.C();
            singleLiveEvent = this.I;
            bool = Boolean.TRUE;
        } else {
            HashMap<String, Integer> hashMap = M5;
            if (this.A.q(hashMap.get(this.f60585c.C()))) {
                hashMap.put(this.f60585c.C(), Integer.valueOf(this.A.o()));
                singleLiveEvent = this.I;
                bool = Boolean.FALSE;
            } else {
                return;
            }
        }
        singleLiveEvent.q(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(Throwable th2) throws Exception {
        this.f75119s.C(true);
    }

    private void J0() {
        this.f75112l.B0().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new x(this)).subscribe();
    }

    /* access modifiers changed from: private */
    public void J1(AfcSettingBean afcSettingBean) {
        if (afcSettingBean != null && this.f75120t.A0() && this.f60585c.k9() && this.A.r()) {
            if (afcSettingBean.isWireless6gSyncAfc("gw")) {
                if (afcSettingBean.isAfcFailure() && this.A.n() > -1) {
                    this.f75105f.n(new a(yf.e.K0, afcSettingBean), 50);
                    return;
                }
            } else if (afcSettingBean.isWireless6gSyncAfc("re")) {
                w0();
                if (!afcSettingBean.isEnable()) {
                    E1(afcSettingBean);
                    return;
                } else if (afcSettingBean.isAfcFailure()) {
                    I1();
                    return;
                } else {
                    return;
                }
            }
        }
        w0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 J2(androidx.core.util.n nVar, Boolean bool) throws Exception {
        z<BandwidthSwitchSettingResult> zVar;
        if (!Boolean.FALSE.equals(bool)) {
            return z.empty();
        }
        if (P1()) {
            WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean = new WirelessBandwidthSwitchBean();
            wirelessBandwidthSwitchBean.setChannelWidth5G(D0());
            zVar = this.f75119s.y(wirelessBandwidthSwitchBean);
            if (((Integer) nVar.f9452a).intValue() == 80 && wirelessBandwidthSwitchBean.getChannelWidth5G().getChannel() != null) {
                nVar = new androidx.core.util.n((Integer) nVar.f9452a, wirelessBandwidthSwitchBean.getChannelWidth5G().getChannel());
            }
        } else {
            zVar = this.f75119s.x(80);
        }
        this.f75105f.n(new a(yf.e.I0, nVar), 0);
        return zVar.doOnError(new k0(this));
    }

    private String K0() {
        return this.f60585c.X3() ? "3" : this.f60585c.V3() ? "2" : TerminalMeta.ANDROID;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2() throws Exception {
        this.F.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(ClientBean clientBean, Throwable th2) throws Exception {
        this.F.n(clientBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean M2(AcceptPpInfo acceptPpInfo, Boolean bool) throws Exception {
        String z10 = this.f60585c.z();
        if ((acceptPpInfo == null || !acceptPpInfo.isAlreadyAcceptFingPp()) && bool.booleanValue()) {
            Set<String> set = S4;
            if (!set.contains(z10)) {
                this.f75104e.n(new a(yf.e.N, Boolean.TRUE), 115);
                set.add(z10);
            }
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 N2(Long l10) throws Exception {
        return ((com.tplink.tpm5.component.account.subscription.repository.a) t.a(this.f60585c, com.tplink.tpm5.component.account.subscription.repository.a.class)).g().d1().retry(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(String str) {
        if (this.f75123v1 == null) {
            this.K.q(str);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CpeInternetBriefInfoBean P2(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (CpeInternetBriefInfoBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean Q2(k kVar) {
        return Boolean.valueOf((kVar == null || kVar.c() == null) ? false : true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(Boolean bool) throws Exception {
        this.P = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CpeInternetBriefInfoBean S2(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (CpeInternetBriefInfoBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g T2(LiveData liveData) throws Exception {
        return (liveData.f() == null || ((k) liveData.f()).c() == null) ? this.f75126y.j() : io.reactivex.a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(List list) throws Exception {
        com.tplink.tpm5.component.analysis.p.t().G1(this.f60585c, list);
    }

    private boolean U3(ProductGroupInfoBean productGroupInfoBean) {
        if (this.L || this.f60585c.m7() || productGroupInfoBean == null || productGroupInfoBean.getState() != 1 || productGroupInfoBean.getSupportedDevices() == null || productGroupInfoBean.getSupportedDevices().isEmpty()) {
            return false;
        }
        for (ServiceBean.ServiceDeviceBean state : productGroupInfoBean.getSupportedDevices()) {
            if (state.getState() == 1) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 V2(Long l10) throws Exception {
        com.tplink.tpm5.component.more.report.tm.repository.d dVar = this.f75126y;
        Objects.requireNonNull(dVar);
        return z.fromCallable(new ci.h(dVar)).flatMapCompletable(new y(this)).o(this.f75126y.h()).doOnNext(new z(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 W2(Long l10) throws Exception {
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.f6()) {
            arrayList.add(this.f75110j.H(true));
        }
        if (this.f60585c.m9() && this.f60585c.C1()) {
            arrayList.add(this.f75119s.i());
        }
        if (this.f60585c.O8() && this.B.Y().f() == null) {
            arrayList.add(this.B.W());
        }
        return z.mergeDelayError(arrayList, 1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(Boolean bool) throws Exception {
        yf.b bVar;
        a aVar;
        if (this.f60585c.Q3()) {
            if (!e2()) {
                if (!E3.contains(this.f60585c.z()) && !Boolean.FALSE.equals(bool)) {
                    bVar = this.f75104e;
                    aVar = new a(yf.e.f68386k, Boolean.TRUE);
                }
            } else if (this.f60585c.r6() && this.f75115o.e0()) {
                bVar = this.f75104e;
                aVar = new a(yf.e.f68386k, Boolean.FALSE);
            }
            bVar.n(aVar, yf.e.f68395o0);
            return;
        }
        this.f75104e.n((a<?>) null, yf.e.f68395o0);
    }

    private boolean Y1() {
        if (this.f75125x.w().f() == null || this.f75125x.w().f().c() == null) {
            return false;
        }
        return ((EcoModeAdvancedBean) this.f75125x.w().f().c()).isEcoAutoEnable();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(ClientListResult clientListResult) throws Exception {
        this.G.n(null);
    }

    private void Y3() {
        b4();
        this.Z = this.f75108i.j1().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2() throws Exception {
        this.f75112l.l0().doOnNext(new n0(this)).subscribe();
    }

    private void Z3() {
        if (p2()) {
            this.f75107h.a3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(ClientBean clientBean, Throwable th2) throws Exception {
        this.G.n(clientBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(OwnerBean ownerBean, ClientBean clientBean) throws Exception {
        t4(ownerBean.getClientList(), ownerBean.getOwnerId(), Collections.singletonList(clientBean.getMac()));
        this.G.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(ClientBean clientBean, Throwable th2) throws Exception {
        this.G.n(clientBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(HomeCareOwnerBean homeCareOwnerBean, ClientBean clientBean) throws Exception {
        t4(homeCareOwnerBean.getClientList(), homeCareOwnerBean.getOwnerId(), Collections.singletonList(clientBean.getMac()));
        this.G.n(null);
    }

    private boolean e2() {
        for (GenericDevice next : this.f60585c.i()) {
            if (!next.isMasterDevice() && ld.b.q0(next) && x2(next)) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(ClientBean clientBean, Throwable th2) throws Exception {
        this.G.n(clientBean);
    }

    private void f0() {
        LiveData<Y> b10 = r0.b(((TcMFAIntegratedRepository) com.tplink.apps.network.cloud.c.c(this.f60392b).a(TcMFAIntegratedRepository.class)).Q1(), new c0(this));
        this.K.r(this.f60585c.w(), new d0(this));
        this.K.r(this.f60585c.v(), new e0(this, b10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean f3(Object obj) throws Exception {
        List<ClientAccessBean> w02;
        if (obj != null && (w02 = this.f75112l.w0()) != null && !w02.isEmpty() && this.P) {
            this.f75104e.n(new a(yf.e.I, Boolean.TRUE), 140);
        }
        return Boolean.TRUE;
    }

    private void g0() {
        f0();
        this.E.r(this.f75110j.I(), new q0(this));
        this.E.r(this.f75106g.e(), new t0(this));
        g c10 = t.c(this.f60585c);
        this.E.r(((c0) c10.a(this.f60585c, c0.class)).M(), new u0(this));
        f fVar = (f) c10.a(this.f60585c, f.class);
        this.E.r(fVar.k(), new v0(this, fVar));
        this.E.r(this.f75127z.l(), new x0(this));
        this.E.r(this.A.m(), new y0(this));
        this.E.r(this.f75120t.m0(), new z0(this));
        this.E.r(this.f75119s.p(), new a1(this));
        q qVar = (q) t.a(this.f60585c, q.class);
        this.E.r(qVar.E(), new b1(this, qVar));
        this.E.r(this.f75110j.D(), new c1(this));
        this.E.r(this.f75124w.O(), new r0(this));
        this.E.r(this.B.Y(), new s0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3() throws Exception {
        this.E.n(Boolean.TRUE);
        Y3();
        A3();
    }

    private void i0(androidx.core.util.n<Integer, Integer> nVar) {
        this.f75119s.l().flatMap(new q1(this, nVar)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o i3(long j10, Throwable th2) throws Exception {
        return m2(th2) ? j.m2(th2) : j.w3(Boolean.TRUE).E1(60 - j10, TimeUnit.SECONDS, io.reactivex.schedulers.b.i());
    }

    private void i4() {
        if (!this.f75109i1 && this.f60585c.f4()) {
            this.f75109i1 = true;
            com.tplink.tpm5.component.analysis.p.t().e0(this.f60585c.r(), this.f60585c.m(), this.f60585c.l(), this.f60585c.s(), K0());
        }
    }

    private void j0(ClientBean clientBean) {
        this.f75112l.U(Collections.singletonList(new ClientBlockBean(clientBean.getMac(), clientBean.getName(), clientBean.getClientType()))).L0(new t(this), new u(this, clientBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o j3(long j10, j jVar) throws Exception {
        return jVar.s2(new w(this, j10));
    }

    private void k0() {
        if (!this.M && this.f60585c.Y3()) {
            this.M = true;
            ((com.tplink.tpm5.component.account.subscription.repository.a) t.a(this.f60585c, com.tplink.tpm5.component.account.subscription.repository.a.class)).f().B0(1).J0();
        }
    }

    private void l0() {
        if (this.f60585c.F3()) {
            this.f75124w.Z().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(b bVar) throws Exception {
        this.E.n(Boolean.FALSE);
    }

    private void m0() {
        if (this.f60585c.W1() && !this.f60585c.X1()) {
            com.tplink.tpm5.component.more.pp.repository.e eVar = (com.tplink.tpm5.component.more.pp.repository.e) t.c(this.f60585c).a(this.f60585c, com.tplink.tpm5.component.more.pp.repository.e.class);
            z.zip(eVar.j(), eVar.m(), new r1(this)).subscribe();
        }
    }

    private void m1(List<TMPMessageBean> list) {
        HashSet hashSet = new HashSet();
        long j10 = -1;
        boolean z10 = false;
        for (TMPMessageBean next : list) {
            AutoPairContent autoPairContent = next.getAutoPairContent();
            if (next.getMessageType() == EnumTMPMessageType.AUTO_PAIR && autoPairContent != null && !next.isHasRead()) {
                autoPairContent.isTimeout();
                if (next.getTimestamp() >= j10) {
                    autoPairContent.getTotal();
                    autoPairContent.getSuccess();
                    j10 = next.getTimestamp();
                }
                if (autoPairContent.getAddedMac() != null && autoPairContent.getSuccess() > 0) {
                    hashSet.add(autoPairContent.getAddedMac());
                }
                next.setHasRead(true);
                z10 = true;
            }
            AutoUpdateContent autoUpdateContent = next.getAutoUpdateContent();
            if (next.getMessageType() == EnumTMPMessageType.AUTO_UPDATE && autoUpdateContent != null && !next.isHasRead()) {
                k f10 = this.f75115o.t().f();
                if (f10 == null || f10.c() == null) {
                    this.f75115o.s().subscribe();
                } else {
                    if (next.getTimestamp() >= j10) {
                        j10 = next.getTimestamp();
                    }
                    next.setHasRead(true);
                    this.f75104e.n(new a(yf.e.f68410w, autoUpdateContent), 500);
                    z10 = true;
                }
            }
        }
        if (z10) {
            this.f75110j.m0(false);
        }
        List<GenericDevice> F2 = this.f60585c.u().F();
        HashSet hashSet2 = new HashSet();
        for (GenericDevice next2 : F2) {
            if (hashSet.contains(next2.getDeviceMac())) {
                hashSet2.add(next2.getDeviceMac());
            }
        }
        if (!hashSet2.isEmpty()) {
            this.f75104e.n(new a(yf.e.f68402s, hashSet2), 300);
        }
    }

    private boolean m2(Throwable th2) {
        this.E.n(null);
        return ta.a.f(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(b bVar) throws Exception {
        this.H.q(null);
    }

    private void m4(String str) {
        com.tplink.tpm5.component.analysis.p.t().u1(str, this.f60585c);
    }

    private void n0() {
        if (this.f60585c.X3() || g2()) {
            this.X = z.timer(7, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new p(this)).subscribe();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0034 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:5:0x0014  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void n1(com.tplink.tpm5.component.more.avs.repository.c r6, java.util.List<com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean> r7) {
        /*
            r5 = this;
            if (r7 != 0) goto L_0x0003
            return
        L_0x0003:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            java.util.Iterator r7 = r0.iterator()
        L_0x000c:
            boolean r0 = r7.hasNext()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0034
            java.lang.Object r0 = r7.next()
            com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean r0 = (com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean) r0
            java.lang.String r3 = r0.getStatus()
            java.lang.String r4 = "notLogin"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x0032
            java.lang.String r3 = "enabling"
            java.lang.String r0 = r0.getStatus()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x000c
        L_0x0032:
            r7 = r1
            goto L_0x0035
        L_0x0034:
            r7 = r2
        L_0x0035:
            com.tplink.libtpnetwork.mesh.context.c r0 = r5.f60585c
            java.lang.String r0 = r0.z()
            java.lang.String r3 = "text_flag_avs_guide"
            if (r7 == 0) goto L_0x006d
            java.util.Set<java.lang.String> r7 = M3
            boolean r4 = r7.contains(r0)
            if (r4 != 0) goto L_0x005c
            yf.b r2 = r5.f75104e
            yf.a r3 = new yf.a
            java.lang.String r4 = "dialog_avs_guide"
            r3.<init>(r4, r0)
            r4 = 1050(0x41a, float:1.471E-42)
            r2.n(r3, r4)
            r6.r(r1)
            r7.add(r0)
            goto L_0x0078
        L_0x005c:
            boolean r6 = r6.p()
            if (r6 == 0) goto L_0x0078
            yf.d r6 = r5.f75105f
            yf.a r7 = new yf.a
            r7.<init>(r3, r0)
            r6.n(r7, r2)
            goto L_0x0078
        L_0x006d:
            yf.d r6 = r5.f75105f
            yf.a r7 = new yf.a
            r0 = 0
            r7.<init>(r3, r0)
            r6.k(r7, r2)
        L_0x0078:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scaffold.viewmodel.s1.n1(com.tplink.tpm5.component.more.avs.repository.c, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(Throwable th2) throws Exception {
        f0<WorkingModeResult> f0Var;
        WorkingModeResult workingModeResult;
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3301) {
            f0Var = this.H;
            workingModeResult = new WorkingModeResult(-1);
        } else {
            f0Var = this.H;
            workingModeResult = new WorkingModeResult(0);
        }
        f0Var.n(workingModeResult);
    }

    private void n4(boolean z10) {
        if (z10) {
            m4("gateway_disconnect");
        } else {
            com.tplink.tpm5.component.analysis.p.t().o("network");
        }
    }

    private void o0(LiveData<String> liveData) {
        this.K.s(liveData);
        this.K.r(liveData, new f1(this));
    }

    private void o1(k<WirelessBandwidthSwitchBean> kVar) {
        if (this.f60585c.C1() && kVar != null && kVar.c() != null) {
            androidx.core.util.n<Integer, Integer> n10 = this.f75119s.n();
            if (this.f75119s.B((Integer) n10.f9452a, (Integer) n10.f9453b)) {
                i0(n10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List o3(List list) throws Exception {
        return list;
    }

    private String o4(NetworkConnectionResult networkConnectionResult) {
        if (networkConnectionResult == NetworkConnectionResult.INTERNET_UNAVAILABLE) {
            m4("internet_unavailable");
            return f75099x1;
        } else if (networkConnectionResult == NetworkConnectionResult.UNREACHABLE) {
            m4("unreachable");
            return f75101y1;
        } else if (networkConnectionResult != NetworkConnectionResult.CONNECTED) {
            return null;
        } else {
            boolean K2 = this.f60585c.K();
            boolean R3 = this.f60585c.R3();
            n4(K2);
            if (K2 && R3) {
                return f75094b2;
            }
            if (K2) {
                return V1;
            }
            return null;
        }
    }

    /* access modifiers changed from: private */
    public void p1(k<WirelessBandwidthSwitchBean> kVar) {
        WirelessBandwidthSwitchBean c10;
        if (kVar != null && (c10 = kVar.c()) != null) {
            if (!this.f60585c.C1()) {
                this.f75105f.k(new a(yf.e.H0, null), 0);
            } else if (P1()) {
                r1(c10);
            } else {
                s1(c10);
            }
            o1(kVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(List list, List list2) throws Exception {
        com.tplink.tpm5.component.analysis.p.t().R(this.f60585c.r(), this.f60585c.m(), this.f60585c.l(), list2, list);
    }

    private String p4(GenericNetwork genericNetwork) {
        NetworkConnectionResult f10 = this.f60585c.v().f();
        if (f10 != NetworkConnectionResult.CONNECTED) {
            return o4(f10);
        }
        GenericDevice p10 = genericNetwork.p();
        boolean z10 = true;
        if (ld.b.s0(p10) && !ld.b.F0(p10) && ((!R1() || !ld.b.y0(p10)) && !i2() && !k2())) {
            z10 = true ^ ld.b.z(genericNetwork).isEmpty();
        }
        if (!z10 || !n2()) {
            return null;
        }
        return f75096v2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List q3(List list) throws Exception {
        return list;
    }

    /* access modifiers changed from: private */
    public String q4(Boolean bool) {
        if (bool == null && L1()) {
            G3(false, false);
            return null;
        } else if (!Boolean.FALSE.equals(bool)) {
            return null;
        } else {
            G3(true, false);
            return f75095i2;
        }
    }

    private void r1(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        boolean z10 = true;
        boolean z11 = wirelessBandwidthSwitchBean.getChannelWidth2G4() != null && wirelessBandwidthSwitchBean.getChannelWidth2G4().getNotice().booleanValue();
        boolean z12 = wirelessBandwidthSwitchBean.getChannelWidth6G() != null && wirelessBandwidthSwitchBean.getChannelWidth6G().getNotice().booleanValue();
        if (wirelessBandwidthSwitchBean.getChannelWidth5G() == null || wirelessBandwidthSwitchBean.getChannelWidth5G().getChannelWidthDown5GNotice() == 0) {
            z10 = false;
        }
        Integer num = null;
        if (z11 || z12 || z10) {
            HashMap hashMap = new HashMap();
            hashMap.put("notice2G4", z11 ? wirelessBandwidthSwitchBean.getChannelWidth2G4().getBandwidth() : null);
            hashMap.put("notice6G", z12 ? wirelessBandwidthSwitchBean.getChannelWidth6G().getBandwidth() : null);
            if (z10) {
                num = wirelessBandwidthSwitchBean.getChannelWidth5G().getBandwidth();
            }
            hashMap.put("notice5G", num);
            String z13 = this.f60585c.z();
            Set<String> set = E4;
            if (!set.contains(z13)) {
                this.f75105f.n(new a(yf.e.H0, hashMap), 0);
                set.add(z13);
                com.tplink.tpm5.component.analysis.p.t().r0(wirelessBandwidthSwitchBean);
                return;
            }
            return;
        }
        this.f75105f.k(new a(yf.e.H0, null), 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(List list) throws Exception {
        com.tplink.tpm5.component.analysis.p.t().D0(this.f60585c.r(), this.f60585c.m(), this.f60585c.l(), list);
    }

    private void s1(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        d dVar;
        a aVar;
        if (!(wirelessBandwidthSwitchBean.getNotice() != null && wirelessBandwidthSwitchBean.getNotice().booleanValue()) || Boolean.TRUE.equals(wirelessBandwidthSwitchBean.getSwitchLimit())) {
            dVar = this.f75105f;
            aVar = new a(yf.e.H0, null);
        } else {
            int bandwidth = wirelessBandwidthSwitchBean.isBandwidthUnselectableAdjustNotice() ? wirelessBandwidthSwitchBean.getBandwidth() : (wirelessBandwidthSwitchBean.getBandwidth() == null || wirelessBandwidthSwitchBean.getBandwidth().intValue() != 80) ? null : 0;
            if (bandwidth != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("notice5G", bandwidth);
                String z10 = this.f60585c.z();
                Set<String> set = E4;
                if (!set.contains(z10)) {
                    this.f75105f.n(new a(yf.e.H0, hashMap), 0);
                    set.add(z10);
                    return;
                }
                return;
            }
            dVar = this.f75105f;
            aVar = new a(yf.e.H0, null);
        }
        dVar.k(aVar, 0);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List s3(List list) throws Exception {
        return list;
    }

    /* access modifiers changed from: private */
    /* renamed from: t1 */
    public void H2(q qVar, k<CpeInternetBriefInfoBean> kVar) {
        CpeInternetBriefInfoBean c10 = kVar == null ? null : kVar.c();
        if (c10 != null) {
            if ((!SimStatus.READY.equals(c10.getSimStatus()) && !SimStatus.PIN_VERIFIED.equals(c10.getSimStatus())) || !Boolean.TRUE.equals(c10.getLocationOptimize())) {
                this.f75105f.k(new a(yf.e.D0, null), 0);
            } else if (qVar.n0()) {
                this.f75105f.n(new a(yf.e.D0, this.f60585c.z()), 0);
            }
            F1(qVar, c10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(DeviceIotTssBean deviceIotTssBean, List list) throws Exception {
        com.tplink.tpm5.component.analysis.p.t().P(this.f60585c.r(), this.f60585c.m(), this.f60585c.l(), list, Collections.singletonList(deviceIotTssBean));
    }

    private void t4(List<String> list, String str, List<String> list2) {
        for (String contains : list2) {
            ClientBean clientBean = new ClientBean();
            clientBean.setOwnerId(list.contains(contains) ? str : "");
            this.f75112l.j2(clientBean);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: u1 */
    public void E2(f fVar, k<DDNSSettingBean> kVar) {
        DDNSSettingBean c10;
        if (kVar != null && (c10 = kVar.c()) != null && c10.isDdnsEnable() && c10.isApChanged() && c10.getDDNSInfo() != null) {
            if ((DDNSInfoBean.DDNSMode.TP_LINK.equals(c10.getDDNSInfo().getMode()) || c10.getDDNSInfo().getMode() == null) && fVar.m()) {
                this.f75104e.n(new a(yf.e.f68396p, Boolean.TRUE), yf.e.f68393n0);
                fVar.t(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List u3(List list) throws Exception {
        return list;
    }

    private void u4() {
        if (this.f75115o.P()) {
            this.f75105f.n(new a(yf.e.J0, Boolean.TRUE), yf.e.f68373d0);
        }
    }

    /* access modifiers changed from: private */
    public void v1(k<DeviceListResult> kVar) {
        if (kVar != null && kVar.j()) {
            o1(this.f75119s.p().f());
        }
    }

    private boolean v2() {
        return this.f60585c.L2() || this.f60585c.C9() || this.f60585c.V5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(List list) throws Exception {
        com.tplink.tpm5.component.analysis.p.t().c1(this.f60585c.r(), this.f60585c.m(), this.f60585c.l(), list, true);
    }

    private void w0() {
        this.f75105f.k(new a(yf.e.K0, null), 0);
    }

    /* access modifiers changed from: private */
    public void w1(Boolean bool) {
        if (this.f60585c.F3() && bool == null) {
            this.f75104e.n(new a(yf.e.M, Boolean.TRUE), 120);
        }
    }

    private void x1() {
        this.f75108i.h1().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new q(this));
    }

    private boolean x2(GenericDevice genericDevice) {
        if (OnboardingDeviceModel.fromModelOrDefault(genericDevice.getDeviceModel()).isOutdoor()) {
            return false;
        }
        if (this.f60585c.Z2(4)) {
            return ld.b.p0(genericDevice);
        }
        return true;
    }

    private void x3(OwnerBean ownerBean, ClientBean clientBean) {
        List<String> clientList = ownerBean.getClientList();
        clientList.add(clientBean.getMac());
        this.f75111k.y2(new OwnerBean(ownerBean.getOwnerId(), clientList)).L0(new f0(this, ownerBean, clientBean), new g0(this, clientBean));
    }

    /* access modifiers changed from: private */
    public void y1(k<Map<String, ProductGroupInfoBean>> kVar) {
        Map c10 = kVar == null ? null : kVar.c();
        if (c10 != null && !c10.values().isEmpty()) {
            if (U3((ProductGroupInfoBean) c10.get("HOMECARE_PRO")) || U3((ProductGroupInfoBean) c10.get(SubscriptionGroup.HOMESHIELD_SECURITY)) || U3((ProductGroupInfoBean) c10.get(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL)) || U3((ProductGroupInfoBean) c10.get(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS))) {
                this.f75104e.n(new a(yf.e.f68388l, Boolean.TRUE), 1100);
            } else {
                this.f75104e.k(new a(yf.e.f68388l, null), 0);
            }
            this.L = true;
        }
    }

    private void y3(HomeCareOwnerBean homeCareOwnerBean, ClientBean clientBean) {
        List<String> clientList = homeCareOwnerBean.getClientList();
        clientList.add(clientBean.getMac());
        this.f75122v.O1(new HomeCareOwnerBean(homeCareOwnerBean.getOwnerId(), clientList)).L0(new r(this, homeCareOwnerBean, clientBean), new s(this, clientBean));
    }

    private void z1(List<TMPMessageBean> list) {
        if (this.f60585c.m5()) {
            ArrayList arrayList = new ArrayList();
            for (TMPMessageBean next : list) {
                if (!next.isHasRead() && next.getMessageType() == EnumTMPMessageType.AUTOMATION_INFANT_LOOP) {
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                A1(arrayList);
            } else {
                td.a.l("repeat auto", "message empty");
            }
        }
    }

    private boolean z2(VPNClientInfoBean vPNClientInfoBean, boolean z10) {
        return this.f60585c.O8() && vPNClientInfoBean != null && vPNClientInfoBean.isVPNClientKillEnable(z10);
    }

    public LiveData<k<AutoUpdateBean>> A0() {
        return this.f75115o.t();
    }

    public boolean A2() {
        return this.f60585c.e9() && "band24_off".equals(this.f60585c.J0());
    }

    public LiveData<ClientBean> B0() {
        return this.F;
    }

    public boolean B2() {
        return this.A.n() == 0;
    }

    public void B3() {
        Y3();
        H0();
        R0();
    }

    public LiveData<k<CallLogUnreadResult>> C0() {
        return this.f75114n.E();
    }

    public void C3() {
        A3();
        D3(60);
    }

    public void D3(long j10) {
        Z3();
        e4();
        this.Q = io.reactivex.a.Y0(j10, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).l(this.f75108i.W0(getApplication())).L(new h1(this)).F0(new n1(this, j10)).z0(new o1(j10)).R(new p1(this)).J0();
    }

    public LiveData<CpeInternetBriefInfoBean> E0() {
        return r0.b(this.f75116p.E(), new h0());
    }

    public void E3() {
        this.f75110j.l0();
    }

    public void F3(String str, int i10) {
        io.reactivex.a R2;
        if (h2()) {
            R2 = this.f75122v.i2(new HomeCareOwnerBonusParams(str, i10));
        } else if (N1()) {
            R2 = this.f75111k.R2(new OwnerBonusParams(str, i10));
        } else {
            return;
        }
        R2.J0();
    }

    public MeshOnboardingAttachmentBean G0() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(OnboardingDeviceModel.M5);
        meshOnboardingAttachmentBean.setReOnBoarding(true);
        meshOnboardingAttachmentBean.setEasyMeshSetup(true);
        meshOnboardingAttachmentBean.setMultiEasyMeshDevice(this.f60585c.o6());
        return meshOnboardingAttachmentBean;
    }

    public void G3(boolean z10, boolean z11) {
        this.f75103b1 = z10;
        if (!z10 && z11) {
            ((TcMFAIntegratedRepository) com.tplink.apps.network.cloud.c.c(this.f60392b).a(TcMFAIntegratedRepository.class)).A3((Boolean) null, (Boolean) null, Boolean.TRUE);
        }
    }

    public void H3(String str) {
        this.f75110j.q0(str);
    }

    public LiveData<Boolean> I0() {
        return r0.b(this.f75125x.w(), new b0());
    }

    public void I3(String str, int i10) {
        this.f75110j.r0(str, i10);
    }

    public void J3() {
        this.f75112l.q2();
        this.P = false;
    }

    public void K1(String str, String str2) {
        io.reactivex.a r12;
        if (h2()) {
            r12 = this.f75122v.U0(new HomeCareIgnoreRequestParams(str, str2));
        } else if (N1()) {
            r12 = this.f75111k.r1(new IgnoreRequestParams(str, str2));
        } else {
            return;
        }
        r12.J0();
    }

    public void K3() {
        E3.add(this.f60585c.z());
    }

    public LiveData<CpeInternetBriefInfoBean> L0() {
        return r0.b(this.f75117q.E(), new w0());
    }

    public boolean L1() {
        return this.f75103b1;
    }

    public void L3(boolean z10) {
        CpeInternetInfoBean cpeInternetInfoBean = new CpeInternetInfoBean();
        cpeInternetInfoBean.setMobileData(Boolean.valueOf(z10));
        this.f75116p.R0(cpeInternetInfoBean).J0();
    }

    public List<IotClientBean> M0() {
        return this.f75118r.K();
    }

    public boolean M1() {
        return !EnumOperationMode.MODE_MOBILE_BRIDGE.equals(d1());
    }

    public void M3(boolean z10) {
        G5.put(this.f60585c.z(), Boolean.valueOf(z10));
    }

    public LiveData<List<IotClientBean>> N0() {
        return this.f75118r.b0();
    }

    public boolean N1() {
        return this.f60585c.q1() || this.f60585c.p1();
    }

    public void N3() {
        ((com.tplink.tpm5.component.more.workingmode.repository.j) t.a(this.f60585c, com.tplink.tpm5.component.more.workingmode.repository.j.class)).O().J0();
    }

    public LiveData<TDPMeshDevice> O0() {
        return this.f75108i.c0();
    }

    public boolean O1() {
        return this.f60585c.q2();
    }

    public void O3(boolean z10) {
        this.f75115o.c0(z10);
    }

    public MeshOnboardingAttachmentBean P0() {
        return this.f75120t.h0();
    }

    public boolean P1() {
        return this.f60585c.D1(2);
    }

    public void P3(String str, long j10) {
        this.f75115o.d0(str, j10);
    }

    public LiveData<ClientBean> Q0() {
        return this.G;
    }

    public boolean Q1() {
        return (this.f60585c.S1() && this.f60585c.j6() && this.f60585c.u2()) || this.f60585c.b5();
    }

    public void Q3(@NonNull String str) {
        this.f75107h.Y2(str);
    }

    public void R0() {
        if (this.f60585c.n6()) {
            g4();
            this.W = z.timer(8, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new m0(this)).subscribe();
        }
    }

    public boolean R1() {
        return Q1() || k2();
    }

    public void R3(String str, boolean z10) {
        this.f75110j.t0(str, z10);
    }

    public GenericNetwork S0() {
        return this.f60585c.u();
    }

    public boolean S1() {
        NetworkConnectionResult f10 = this.f60585c.v().f();
        return this.f75108i.isTMPAvailable() && (f10 == NetworkConnectionResult.CONNECTED || f10 == NetworkConnectionResult.RESET);
    }

    public void S3(EnumOperationMode enumOperationMode) {
        z<WorkingModeResult> doOnSubscribe = ((com.tplink.tpm5.component.more.workingmode.repository.j) t.a(this.f60585c, com.tplink.tpm5.component.more.workingmode.repository.j.class)).P(enumOperationMode).doOnSubscribe(new i0(this));
        f0<WorkingModeResult> f0Var = this.H;
        Objects.requireNonNull(f0Var);
        doOnSubscribe.subscribe(new com.tplink.tpm5.component.more.firmware.viewmodel.c(f0Var), new j0(this));
    }

    public OnboardingDeviceModel T0() {
        return OnboardingDeviceModel.fromCloudModelOrDefault(this.f60585c.j() != null ? this.f60585c.j().getDeviceModel() : null);
    }

    public boolean T1() {
        return this.f60585c.s2();
    }

    public void T3(boolean z10) {
        StringBuilder sb2;
        String str;
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append(this.f60585c.z());
            str = "router";
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f60585c.z());
            str = "bridge";
        }
        sb2.append(str);
        M4.add(sb2.toString());
    }

    public LiveData<String> U0() {
        return this.J;
    }

    public boolean U1() {
        return this.f60585c.t3();
    }

    public String V0() {
        return this.f60585c.B();
    }

    public boolean V1() {
        return this.f60585c.x3();
    }

    public void V3(String str) {
        this.f75104e.g();
        this.f75105f.n(new a(yf.e.E0, str), 0);
    }

    public void W0() {
        c4();
        this.S = z.timer(5, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new v(this)).subscribe();
    }

    public boolean W1() {
        if (this.f60585c.z3()) {
            return Y1();
        }
        if (X1()) {
            return ld.b.g0(this.f60585c.u());
        }
        return false;
    }

    public void W3() {
        this.f75104e.g();
    }

    public LiveData<Boolean> X0() {
        return this.E;
    }

    public boolean X1() {
        return this.f60585c.y3();
    }

    public void X3() {
        this.f75105f.g();
    }

    public LiveData<String> Y0() {
        return this.K;
    }

    public LiveData<Boolean> Z0() {
        return this.f75110j.M();
    }

    public boolean Z1() {
        return b2() && ld.b.h0(this.f60585c.u()) && a2();
    }

    public LiveData<Boolean> a1() {
        return this.f75108i.f0();
    }

    public boolean a2() {
        return this.f75108i.j0();
    }

    public void a4() {
        b bVar = this.X;
        if (bVar != null && !bVar.isDisposed()) {
            this.X.dispose();
            this.X = null;
        }
    }

    public LiveData<a<?>> b1() {
        return this.f75104e.l();
    }

    public boolean b2() {
        return this.f60585c.B3();
    }

    public void b4() {
        b bVar = this.Z;
        if (bVar != null && !bVar.isDisposed()) {
            this.Z.dispose();
            this.Z = null;
        }
        this.f75108i.V();
    }

    public LiveData<a<?>> c1() {
        return this.f75105f.m();
    }

    public boolean c2() {
        return this.f75120t.w0();
    }

    public void c4() {
        b bVar = this.S;
        if (bVar != null && !bVar.isDisposed()) {
            this.S.dispose();
            this.S = null;
        }
    }

    public EnumOperationMode d1() {
        return this.f60585c.F0();
    }

    public boolean d2() {
        return this.f75120t.x0();
    }

    public void d4() {
        b bVar = this.Y;
        if (bVar != null && !bVar.isDisposed()) {
            this.Y.dispose();
            this.Y = null;
        }
    }

    public List<HomeCareOwnerBean> e1(ClientBean clientBean) {
        return this.f75112l.S0(this.f75122v.E0(), clientBean);
    }

    public void e4() {
        b bVar = this.Q;
        if (bVar != null && !bVar.isDisposed()) {
            this.Q.dispose();
            this.Q = null;
        }
    }

    public List<OwnerBean> f1(ClientBean clientBean) {
        return this.f75112l.U0(this.f75111k.X0(), clientBean);
    }

    public boolean f2() {
        return this.f60585c.U3();
    }

    public void f4() {
        this.f75107h.C2();
        e4();
        b4();
        g4();
        c4();
        d4();
        a4();
    }

    public List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> g1(ClientBean clientBean) {
        return this.f75112l.V0(this.f75121u.F0(), clientBean);
    }

    public boolean g2() {
        return h2() || this.f60585c.s4();
    }

    public void g4() {
        b bVar = this.W;
        if (bVar != null && !bVar.isDisposed()) {
            this.W.dispose();
            this.W = null;
        }
    }

    public void h0(String str, String str2) {
        io.reactivex.a c02;
        if (h2()) {
            c02 = this.f75122v.U(new HomeCareWhiteListParams(str, new ArrayList(Collections.singletonList(str2))));
        } else if (N1()) {
            c02 = this.f75111k.c0(new WhiteListParams(str, new ArrayList(Collections.singletonList(str2))));
        } else {
            return;
        }
        c02.J0();
    }

    public MeshOnboardingAttachmentBean h1() {
        return new MeshOnboardingAttachmentBean(OnboardingDeviceModel.fromModelOrDefault(this.f60585c.r()), this.f60585c.F0());
    }

    public boolean h2() {
        return this.f60585c.e4() || this.f60585c.d4();
    }

    public void h4(List<DeviceTssBean> list, List<DeviceTssBean> list2) {
        z.fromCallable(new a0(list)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new l0(this, list2));
    }

    public LiveData<k<VoiceMailUnreadListResult>> i1() {
        return this.f75113m.J();
    }

    public boolean i2() {
        return this.f60585c.v4();
    }

    public LiveData<Boolean> j1() {
        return this.I;
    }

    public boolean j2() {
        return this.f60585c.F4();
    }

    public void j4(List<DeviceTssBean> list) {
        z.fromCallable(new g1(list)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new i1(this));
    }

    public LiveData<WorkingModeResult> k1() {
        return this.H;
    }

    public boolean k2() {
        return this.f60585c.y4() && this.f60585c.I4();
    }

    public void k4(List<DeviceIotTssBean> list, DeviceIotTssBean deviceIotTssBean) {
        z.fromCallable(new d1(list)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new e1(this, deviceIotTssBean));
    }

    public void l1(ClientBean clientBean) {
        if (h2()) {
            List<HomeCareOwnerBean> S0 = this.f75112l.S0(this.f75122v.E0(), clientBean);
            if (S0 != null && !S0.isEmpty()) {
                y3(S0.get(0), clientBean);
            }
        } else if (N1()) {
            List<OwnerBean> U0 = this.f75112l.U0(this.f75111k.X0(), clientBean);
            if (U0 != null && !U0.isEmpty()) {
                x3(U0.get(0), clientBean);
            }
        } else {
            List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> V0 = this.f75112l.V0(this.f75121u.F0(), clientBean);
            if (V0 != null && !V0.isEmpty()) {
                w3(V0.get(0).getOwnerId(), clientBean);
            }
        }
    }

    public boolean l2() {
        return this.f60585c.m5();
    }

    public void l4(List<DeviceIotTssBean> list) {
        z.fromCallable(new o0(list)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new p0(this));
    }

    public boolean n2() {
        Boolean bool = G5.get(this.f60585c.z());
        return bool == null || bool.booleanValue();
    }

    public boolean o2() {
        return this.f60585c.q6();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        f4();
    }

    public void p0() {
        this.f75119s.z();
    }

    public boolean p2() {
        return this.f60585c.P();
    }

    public void q0(Integer num, Integer num2, Integer num3) {
        WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean = new WirelessBandwidthSwitchBean();
        if (num != null) {
            wirelessBandwidthSwitchBean.setChannelWidth2G4(new WirelessBandwidthSwitchBean(Boolean.FALSE));
        }
        if (num3 != null) {
            wirelessBandwidthSwitchBean.setChannelWidth5G(new WirelessBandwidthSwitchBean(Boolean.FALSE));
        }
        if (num2 != null) {
            wirelessBandwidthSwitchBean.setChannelWidth6G(new WirelessBandwidthSwitchBean(Boolean.FALSE));
        }
        this.f75119s.y(wirelessBandwidthSwitchBean).subscribe();
    }

    public void q1(ClientBean clientBean) {
        j0(clientBean);
    }

    public boolean q2() {
        return this.f75115o.P();
    }

    public void r0() {
        this.f75110j.s0(false);
    }

    public boolean r2() {
        return this.f60585c.d7();
    }

    public void r4(@NonNull List<GenericDevice> list) {
        Set<String> F0 = F0();
        for (GenericDevice deviceId : list) {
            F0.add(deviceId.getDeviceId());
        }
        G6.put(this.f60585c.C(), F0);
    }

    public void s0() {
        this.f75119s.A(false).subscribe();
    }

    public boolean s2() {
        return this.f60585c.g7();
    }

    public void s4(boolean z10) {
        this.A.F(z10);
    }

    public void t0() {
        this.f75127z.r(false);
    }

    public boolean t2() {
        return this.f60585c.h7();
    }

    public void u0() {
        ((q) t.a(this.f60585c, q.class)).T0(false);
    }

    public boolean u2() {
        return this.f60585c.z7();
    }

    public void v0() {
        ((q) t.a(this.f60585c, q.class)).U0(false);
    }

    public void v4() {
        this.f75108i.u1();
    }

    public boolean w2() {
        return this.f60585c.X7();
    }

    public void w3(String str, ClientBean clientBean) {
        this.f75121u.a0(str, Collections.singletonList(new OwnerClientBean(clientBean.getMac(), clientBean.getName(), EnumTMPClientType.value(clientBean.getClientType())))).M(new l1(this)).O(new m1(this, clientBean)).J0();
    }

    public void x0() {
        W0();
        n0();
    }

    @NonNull
    public androidx.core.util.n<Integer, String> y0(@NonNull List<String> list) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : this.f60585c.i()) {
            if (list.contains(next.getDeviceId()) && OnboardingDeviceModel.fromModelOrDefault(next.getDeviceModel()).isOutdoor()) {
                arrayList.add(next);
            }
        }
        int min = Math.min(2, arrayList.size());
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < min; i10++) {
            if (i10 == min - 1) {
                str = ((GenericDevice) arrayList.get(i10)).getDeviceNickname();
            } else {
                sb2.append(((GenericDevice) arrayList.get(i10)).getDeviceNickname());
                str = ", ";
            }
            sb2.append(str);
        }
        if (arrayList.size() > 2) {
            sb2.append(getApplication().getString(R.string.mp_ad_afc_device_name_etc));
        }
        return new androidx.core.util.n<>(Integer.valueOf(arrayList.size()), sb2.toString());
    }

    public boolean y2() {
        return this.f60585c.t8();
    }

    public AfcSettingBean z0() {
        return this.A.m().f();
    }

    public Boolean z3() {
        List<Integer> H0;
        boolean z10 = true;
        if (!this.f60585c.f7() && (H0 = this.f60585c.H0()) != null && H0.size() == 1 && H0.contains(2)) {
            return null;
        }
        GenericNetwork u10 = this.f60585c.u();
        if (u10.p() == null) {
            return Boolean.FALSE;
        }
        if (xd.b.i(u10.p().getDeviceModel()) || xd.b.i(u10.G()) || xd.b.i(u10.I())) {
            return Boolean.FALSE;
        }
        WirelessHostBean l02 = this.f75120t.l0(MeshWirelessRepository.f70962i);
        if (l02 == null) {
            this.f75120t.n0().subscribe();
        }
        if (l02 == null) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
