package com.tplink.tpm5.component.network.scaffold.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.core.view.p0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.feature.ecomode.advanced.view.EcoModeAdvancedCardFragment;
import com.tplink.apps.feature.ecomode.general.view.EcoModeGeneralCardFragment;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.apps.feature.security.homeshield.view.FSecurePrivacyPolicyFragment;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartClientListCardFragment;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartDetailActivity;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartGuideCardFragment;
import com.tplink.apps.feature.smart.onboarding.view.IoTOnboardingActivity;
import com.tplink.apps.feature.smart.onboarding.view.IotTssResultFragment;
import com.tplink.apps.feature.tss.view.TssFoundIoTDeviceFragment;
import com.tplink.apps.feature.tss.view.TssFoundLocalDeviceFragment;
import com.tplink.apps.feature.tss.view.TssFoundMeshDeviceFragment;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.antivirus.tm.view.SecurityCardFragment;
import com.tplink.tpm5.component.dashboard.bean.ExtraTimeRequestBean;
import com.tplink.tpm5.component.dashboard.bean.WebsiteAccessRequestBean;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import com.tplink.tpm5.component.dashboard.viewmodel.q;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.afc.view.AfcOutdoorReGuideSheetFragment;
import com.tplink.tpm5.component.more.avs.view.AvsActivity;
import com.tplink.tpm5.component.more.avs.view.AvsGuideFragment;
import com.tplink.tpm5.component.more.cpe.view.InternetSettingActivity;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import com.tplink.tpm5.component.more.firmware.view.FirmwareAutoUpdateActivity;
import com.tplink.tpm5.component.more.location.view.LocationOptimizeActivity;
import com.tplink.tpm5.component.more.pp.view.FingAuthorizeFragment;
import com.tplink.tpm5.component.more.scaffold.adapter.ToolsAdapter;
import com.tplink.tpm5.component.more.speedtest.view.SpeedTestActivity;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogUnreadResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailUnreadListResult;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.wireless.view.BandwidthSwitchSettingActivity;
import com.tplink.tpm5.component.more.wireless.view.ChannelWidthSwitchActivity;
import com.tplink.tpm5.component.more.wireless.view.WirelessGuestHomeActivity;
import com.tplink.tpm5.component.more.wireless.view.WirelessHomeActivity;
import com.tplink.tpm5.component.more.wireless.view.WirelessSettingActivity;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import com.tplink.tpm5.component.network.calllog.view.CallLogCardFragment;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.view.ClientAccessRequestFragment;
import com.tplink.tpm5.component.network.client.view.ClientListCardFragment;
import com.tplink.tpm5.component.network.client.view.ClientOwnerAviraActivity;
import com.tplink.tpm5.component.network.client.view.ClientOwnerHomeCareActivity;
import com.tplink.tpm5.component.network.client.view.JoinBlockModeFragment;
import com.tplink.tpm5.component.network.device.view.DeviceSetGatewayActivity;
import com.tplink.tpm5.component.network.device.view.DeviceTopologyCardFragment;
import com.tplink.tpm5.component.network.message.repository.bo.content.AutoUpdateContent;
import com.tplink.tpm5.component.network.message.view.ExtraTimeFragment;
import com.tplink.tpm5.component.network.message.view.MessageCenterActivity;
import com.tplink.tpm5.component.network.message.view.RepeatAutomationActivity;
import com.tplink.tpm5.component.network.message.view.WebAccessFragment;
import com.tplink.tpm5.component.network.qos.view.QoSCardFragment;
import com.tplink.tpm5.component.network.scaffold.view.NetworkAddDeviceFragment;
import com.tplink.tpm5.component.network.scaffold.view.card.EasyMeshAgentCardFragment;
import com.tplink.tpm5.component.network.scaffold.view.card.NetworkStatusCardFragment;
import com.tplink.tpm5.component.network.scaffold.view.modal.AutoPairEditNameFragment;
import com.tplink.tpm5.component.network.scaffold.view.modal.FirmwareAutoUpdateSuccessFragment;
import com.tplink.tpm5.component.network.scaffold.viewmodel.s1;
import com.tplink.tpm5.component.network.voicemail.view.VoicemailCardFragment;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.IgnoreRequestParams;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ClientOwnerActivity;
import com.tplink.tpm5.component.quicksetup.bean.MeshISPInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.tss.DecoTssResultFragment;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import dagger.hilt.android.AndroidEntryPoint;
import gk.ad;
import io.netty.util.internal.StringUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import sg.x;

@AndroidEntryPoint
public class NetworkScaffoldFragment extends d<ad> {
    private static final String E3 = "tip_firmware_upgrade_fail_power_down_lte";
    private static final String E4 = "tip_radar_adjust";
    private static final String G5 = "tip_add_to_profile_fail";
    private static final String G6 = "tip_outdoor_5g_bandwidth_down";
    private static final String I = NetworkStatusCardFragment.class.getName();
    private static final String J = EcoModeGeneralCardFragment.class.getName();
    private static final String K = EcoModeAdvancedCardFragment.class.getName();
    private static final String L = EasyMeshAgentCardFragment.class.getName();
    private static final String M = DeviceTopologyCardFragment.class.getName();
    private static final String M3 = "tip_avs_guide";
    private static final String M4 = "tip_location_optimize";
    private static final String M5 = "tip_wireless_6g_sync_afc";
    private static final String O2 = "tip_app_upgrade";
    private static final String P = ClientListCardFragment.class.getName();
    private static final String P7 = "tip_all_vpn_client_disconnected";
    private static final int P9 = 30000;
    private static final String Q = QoSCardFragment.class.getName();
    private static final String S = SecurityCardFragment.class.getName();
    private static final String S4 = "tip_add_block_fail";
    private static final String S7 = "tip_some_vpn_client_disconnected";
    private static final String V1 = "dialog_automation_infinite_loop";
    private static final String V2 = "tip_firmware_upgrade";
    private static final String W = VoicemailCardFragment.class.getName();
    private static final String X = CallLogCardFragment.class.getName();
    private static final String Y = SmartGuideCardFragment.class.getName();
    private static final String Z = SmartClientListCardFragment.class.getName();

    /* renamed from: b1  reason: collision with root package name */
    private static final String f74772b1 = ABTestTrialCardFragment.class.getName();

    /* renamed from: b2  reason: collision with root package name */
    private static final String f74773b2 = "dialog_auto_update_failed";

    /* renamed from: cc  reason: collision with root package name */
    private static sb.c f74774cc = null;

    /* renamed from: i1  reason: collision with root package name */
    private static final String f74775i1 = "dialog_gateway_update";

    /* renamed from: i2  reason: collision with root package name */
    private static final String f74776i2 = "dialog_home_shield_inactivated";

    /* renamed from: sa  reason: collision with root package name */
    private static final int f74777sa = 10;

    /* renamed from: v1  reason: collision with root package name */
    private static final String f74778v1 = "dialog_firmware_update";

    /* renamed from: v2  reason: collision with root package name */
    private static final String f74779v2 = "dialog_add_client_to_profile";

    /* renamed from: w2  reason: collision with root package name */
    private static final String f74780w2 = "dialog_add_client_to_blocklist";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f74781w3 = "tip_firmware_upgrade_fail_power_down_ewan";

    /* renamed from: x1  reason: collision with root package name */
    private static final String f74782x1 = "dialog_ddns";

    /* renamed from: x2  reason: collision with root package name */
    public static final String f74783x2 = "dialog_flag_switch_work_mode_front_bridge";

    /* renamed from: y1  reason: collision with root package name */
    private static final String f74784y1 = "dialog_hathway_wan_ip";

    /* renamed from: y2  reason: collision with root package name */
    public static final String f74785y2 = "dialog_flag_switch_work_mode_front_router";
    private boolean A = false;
    private boolean B = false;
    /* access modifiers changed from: private */
    public QsMasterResult C = null;
    private boolean D = false;
    /* access modifiers changed from: private */
    public final androidx.activity.result.g<Intent> E = A3();
    private final androidx.activity.result.g<Intent> F = x3();
    private n<String, Snackbar> G = null;
    private sb.c H;

    /* renamed from: q  reason: collision with root package name */
    private final Map<String, androidx.appcompat.app.c> f74786q = new HashMap(8);

    /* renamed from: r  reason: collision with root package name */
    private final androidx.activity.result.g<Intent> f74787r = registerForActivityResult(new b.n(), new m0(this));

    /* renamed from: s  reason: collision with root package name */
    private MenuItem f74788s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f74789t = false;

    /* renamed from: u  reason: collision with root package name */
    private ToolsAdapter f74790u;

    /* renamed from: v  reason: collision with root package name */
    private ad f74791v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public s1 f74792w;

    /* renamed from: x  reason: collision with root package name */
    private d1 f74793x;

    /* renamed from: y  reason: collision with root package name */
    private q f74794y;

    /* renamed from: z  reason: collision with root package name */
    private com.tplink.tpm5.component.network.scaffold.viewmodel.h f74795z;

    class a implements DecoTssResultFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f74796a;

        a(List list) {
            this.f74796a = list;
        }

        public void a(List<DeviceTssBean> list) {
            NetworkScaffoldFragment.this.E3(this.f74796a, list);
        }

        public void onDismiss() {
            NetworkScaffoldFragment.this.f74792w.W3();
        }
    }

    class b implements IotTssResultFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f74798a;

        b(List list) {
            this.f74798a = list;
        }

        public void a(DeviceIotTssBean deviceIotTssBean) {
            NetworkScaffoldFragment.this.G3(this.f74798a, deviceIotTssBean);
        }

        public void onDismiss() {
            NetworkScaffoldFragment.this.f74792w.W3();
        }
    }

    class c implements NetworkAddDeviceFragment.a {
        c() {
        }

        public void a() {
            if (NetworkScaffoldFragment.this.isAdded() && NetworkScaffoldFragment.this.getActivity() != null) {
                com.tplink.tpm5.component.quicksetup.view.common.d.h(NetworkScaffoldFragment.this.getActivity());
            }
        }

        public void b() {
            if (NetworkScaffoldFragment.this.isAdded() && NetworkScaffoldFragment.this.getActivity() != null) {
                MeshOnboardingAttachmentBean G0 = NetworkScaffoldFragment.this.f74792w.G0();
                MeshOnboardingActivity.H2(NetworkScaffoldFragment.this.getActivity(), NetworkScaffoldFragment.this.E, G0.getOnboardingDeviceModel(), G0);
            }
        }

        public void c() {
            if (NetworkScaffoldFragment.this.isAdded() && NetworkScaffoldFragment.this.getActivity() != null) {
                MeshOnboardingAttachmentBean P0 = NetworkScaffoldFragment.this.f74792w.P0();
                MeshOnboardingActivity.H2(NetworkScaffoldFragment.this.getActivity(), NetworkScaffoldFragment.this.E, P0.getOnboardingDeviceModel(), P0);
            }
        }

        public void d() {
            if (NetworkScaffoldFragment.this.isAdded() && NetworkScaffoldFragment.this.getActivity() != null) {
                com.tplink.tpm5.component.quicksetup.view.common.d.g(NetworkScaffoldFragment.this.getActivity(), NetworkScaffoldFragment.this.E, NetworkScaffoldFragment.this.C, false);
            }
        }
    }

    class d implements WebAccessFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f74801a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f74802b;

        d(String str, String str2) {
            this.f74801a = str;
            this.f74802b = str2;
        }

        public void a(String str) {
            NetworkScaffoldFragment.this.a6(this.f74801a, str, IgnoreRequestParams.RequestType.WEBSITE, this.f74802b);
            NetworkScaffoldFragment.this.f74792w.R3(this.f74802b, false);
        }

        public void b(String str) {
            NetworkScaffoldFragment.this.f74792w.h0(this.f74801a, str);
            NetworkScaffoldFragment.this.f74792w.R3(this.f74802b, true);
        }
    }

    class e extends Snackbar.a {
        e() {
        }

        /* renamed from: c */
        public void a(Snackbar snackbar, int i10) {
            super.a(snackbar, i10);
            NetworkScaffoldFragment.this.f74792w.t0();
        }
    }

    class f extends Snackbar.a {

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ Integer f74805k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Integer f74806l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Integer f74807m;

        f(Integer num, Integer num2, Integer num3) {
            this.f74805k = num;
            this.f74806l = num2;
            this.f74807m = num3;
        }

        /* renamed from: c */
        public void a(Snackbar snackbar, int i10) {
            super.a(snackbar, i10);
            NetworkScaffoldFragment.this.f74792w.q0(this.f74805k, this.f74806l, this.f74807m);
        }
    }

    class g extends d.v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Integer f74809e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Integer f74810f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Integer f74811g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(int i10, int i11, boolean z10, Integer num, Integer num2, Integer num3) {
            super(i10, i11, z10);
            this.f74809e = num;
            this.f74810f = num2;
            this.f74811g = num3;
        }

        public void onClick(View view) {
            if (NetworkScaffoldFragment.this.getActivity() == null) {
                NetworkScaffoldFragment.this.q3(NetworkScaffoldFragment.E4);
                return;
            }
            Class<WirelessSettingActivity> cls = WirelessSettingActivity.class;
            if (this.f74809e == null) {
                new Intent(NetworkScaffoldFragment.this.requireContext(), cls).putExtra("mode", 1);
                NetworkScaffoldFragment.this.O0(cls);
            } else if (this.f74810f == null && this.f74811g == null) {
                new Intent(NetworkScaffoldFragment.this.requireContext(), cls).putExtra("mode", 3);
                NetworkScaffoldFragment.this.O0(cls);
            } else {
                NetworkScaffoldFragment.this.O0(WirelessHomeActivity.class);
            }
        }
    }

    class h extends Snackbar.a {
        h() {
        }

        /* renamed from: c */
        public void a(Snackbar snackbar, int i10) {
            super.a(snackbar, i10);
            NetworkScaffoldFragment.this.f74792w.s0();
        }
    }

    class i extends Snackbar.a {
        i() {
        }

        /* renamed from: c */
        public void a(Snackbar snackbar, int i10) {
            super.a(snackbar, i10);
            NetworkScaffoldFragment.this.f74792w.u0();
        }
    }

    class j extends Snackbar.a {
        j() {
        }

        /* renamed from: c */
        public void a(Snackbar snackbar, int i10) {
            super.a(snackbar, i10);
            NetworkScaffoldFragment.this.f74792w.v0();
        }
    }

    class k extends Snackbar.a {
        k() {
        }

        /* renamed from: c */
        public void a(Snackbar snackbar, int i10) {
            super.a(snackbar, i10);
            NetworkScaffoldFragment.this.f74792w.X3();
        }
    }

    private androidx.activity.result.g<Intent> A3() {
        return registerForActivityResult(new b.n(), new v2(this));
    }

    private void A5(ClientBean clientBean) {
        if (getContext() != null && clientBean != null) {
            androidx.appcompat.app.c cVar = this.f74786q.get(f74780w2);
            if (cVar == null) {
                cVar = com.tplink.design.extentions.f.o(new x2.b(requireContext()).J(R.string.dashboard_new_device_joined).L(R.layout.layout_new_device_joined).r(R.string.common_cancel, new n2()).B(R.string.common_block, new o2(this, clientBean)), new p2(this, clientBean));
                cVar.setOnDismissListener(new q2(this));
                this.f74786q.put(f74780w2, cVar);
            }
            if (!cVar.isShowing()) {
                cVar.show();
            }
        }
    }

    private void B3() {
        if (this.f74792w.P1()) {
            Intent intent = new Intent(getActivity(), ChannelWidthSwitchActivity.class);
            intent.putExtra(ChannelWidthSwitchActivity.O2, 2);
            startActivity(intent);
        } else {
            O0(BandwidthSwitchSettingActivity.class);
        }
        q3(G6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B4(DialogInterface dialogInterface) {
        this.f74792w.W3();
        this.f74786q.remove("dialog_ddns");
    }

    private void B5(String str, View view, boolean z10, int i10) {
        int i11;
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0 u10 = childFragmentManager.u();
        Fragment s02 = childFragmentManager.s0(str);
        if (!z10) {
            if (s02 != null) {
                u10.B(s02);
            }
            view.setTag("");
            i11 = 8;
        } else if (view.getVisibility() != 0 || !str.equals(view.getTag())) {
            if (s02 == null || !s02.isAdded()) {
                td.a.e("ShowCardFragment", str);
                u10.g(i10, childFragmentManager.G0().a(requireContext().getClassLoader(), str), str);
            } else {
                u10.T(s02);
            }
            view.setTag(str);
            i11 = 0;
        } else {
            return;
        }
        view.setVisibility(i11);
        u10.r();
    }

    private void C3(ClientBean clientBean) {
        Intent intent = this.f74792w.h2() ? new Intent(requireActivity(), ClientOwnerHomeCareActivity.class) : this.f74792w.N1() ? new Intent(requireActivity(), ClientOwnerAviraActivity.class) : new Intent(requireActivity(), ClientOwnerActivity.class);
        Bundle bundle = new Bundle();
        if (clientBean != null) {
            bundle.putSerializable("client", clientBean);
            bundle.putString("samename", clientBean.getName());
        }
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ kotlin.d1 C4(String str) {
        if (!M5.equals(str)) {
            return null;
        }
        this.f74792w.s4(true);
        return null;
    }

    private void C5(n<Integer, Integer> nVar) {
        SpannableString spannableString;
        S s10;
        n<Integer, Integer> nVar2 = nVar;
        if (getContext() == null || nVar2 == null) {
            q3(G6);
            return;
        }
        String string = getString(R.string.wireless_goto_target_channel_settings, getString(R.string.mp_hs_security_norton_security_5g));
        if (((Integer) nVar2.f9452a).intValue() != 80 || (s10 = nVar2.f9453b) == null || ((Integer) s10).intValue() <= 0) {
            spannableString = com.tplink.tpm5.util.spannable.d.H().p(getContext(), R.string.wireless_bandwidth_switch_ca_bandwidth, string, false, nk.b.s(getContext()), nk.b.v(getContext()), new p1(this));
        } else {
            spannableString = com.tplink.tpm5.util.spannable.d.H().u(getContext(), R.string.wireless_bandwidth_switch_ca_channel, Integer.toString(((Integer) nVar2.f9453b).intValue()), string, true, nk.b.s(getContext()), nk.b.v(getContext()), nk.b.s(getContext()), nk.b.v(getContext()), 0, 0, (d.s) null, new o1(this));
        }
        I5(G6, spannableString);
        this.f74792w.p0();
    }

    private void D3(Integer num) {
        Class cls;
        if (num != null) {
            int intValue = num.intValue();
            if (intValue != 1) {
                if (intValue == 7 || intValue == 8) {
                    sk.c.k().v("CategoryNetwork", "ActionClick", "speedTest");
                    cls = SpeedTestActivity.class;
                } else if (intValue == 16) {
                    sk.c.k().v("CategoryNetwork", "ActionClick", "wifi");
                    cls = WirelessHomeActivity.class;
                } else if (intValue == 17) {
                    sk.c.k().v("CategoryNetwork", "ActionClick", "guest");
                    cls = WirelessGuestHomeActivity.class;
                } else {
                    return;
                }
                O0(cls);
                return;
            }
            T0("tplink://modular.platform/feature/traffic_usage/traffic_usage");
            sk.c.k().v("CategoryNetwork", "ActionClick", "trafficUsage");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ kotlin.d1 D4(Integer num, String str, TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.V(com.tplink.libtputility.platform.a.j(requireActivity()));
        aVar.E(true);
        aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_surface));
        aVar.O(num);
        aVar.Q(-2);
        aVar.T(new c2(this, str));
        return null;
    }

    private void D5(Map<String, Integer> map) {
        Integer num = map.get("notice2G4");
        Integer num2 = map.get("notice6G");
        Integer num3 = map.get("notice5G");
        String z32 = z3(num, num2, num3);
        if (z32 == null) {
            q3(E4);
            return;
        }
        I5(E4, y3(z32, num, num2, num3));
        ((Snackbar) this.G.f9453b).u(new f(num, num2, num3));
    }

    /* access modifiers changed from: private */
    public void E3(List<DeviceTssBean> list, List<DeviceTssBean> list2) {
        if (isAdded() && getActivity() != null) {
            MeshOnboardingAttachmentBean h12 = this.f74792w.h1();
            h12.setReOnBoarding(true);
            h12.setDeviceTssResult(list2);
            MeshOnboardingActivity.H2(getActivity(), this.E, h12.getOnboardingDeviceModel(), h12);
            this.f74792w.h4(list, list2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E4(ExtraTimeRequestBean extraTimeRequestBean, String str, int i10) {
        this.f74792w.F3(extraTimeRequestBean.getOwnerId(), i10);
        this.f74792w.I3(str, i10);
    }

    private void E5(Map<String, Integer> map) {
        if (getContext() != null && map != null && !map.isEmpty()) {
            if (this.f74792w.P1()) {
                D5(map);
            } else {
                j6(map);
            }
        }
    }

    /* access modifiers changed from: private */
    public void F3(TDPMeshDevice tDPMeshDevice) {
        OnboardingDeviceModel fromModelOrDefault;
        td.a.g("gotoISPOnBoarding", "isUserExitISPOnBoarding " + this.D);
        if (!this.D && tDPMeshDevice != null && tDPMeshDevice.getGroupName() != null && tDPMeshDevice.getExtraIsp() != null && (fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(tDPMeshDevice.getDeviceModel())) != null) {
            td.a.g("gotoISPOnBoarding", fromModelOrDefault.getModel());
            MeshOnboardingActivity.H2(requireActivity(), this.E, fromModelOrDefault, new MeshOnboardingAttachmentBean(new MeshISPInfoBean(fromModelOrDefault, tDPMeshDevice.getGroupName(), tDPMeshDevice.getExtraIsp().getProvider(), tDPMeshDevice.getExtraIsp().getDisplayName())));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F4() {
        this.f74792w.W3();
    }

    private void F5(Boolean bool) {
        if (isAdded() && Boolean.TRUE.equals(bool)) {
            Class<ClientAccessRequestFragment> cls = ClientAccessRequestFragment.class;
            ClientAccessRequestFragment clientAccessRequestFragment = (ClientAccessRequestFragment) getChildFragmentManager().s0(cls.getName());
            if (clientAccessRequestFragment == null) {
                clientAccessRequestFragment = ClientAccessRequestFragment.S3();
                clientAccessRequestFragment.setCancelable(false);
            }
            if (!clientAccessRequestFragment.isAdded()) {
                clientAccessRequestFragment.show(getChildFragmentManager(), cls.getName());
            }
            clientAccessRequestFragment.U3(new q1(this));
        }
    }

    /* access modifiers changed from: private */
    public void G3(List<DeviceIotTssBean> list, DeviceIotTssBean deviceIotTssBean) {
        if (isAdded() && getActivity() != null) {
            IoTOnboardingActivity.t2(getActivity(), this.F, Collections.singletonList(deviceIotTssBean));
            this.f74792w.k4(list, deviceIotTssBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G4() {
        this.f74792w.W3();
    }

    private void G5(GenericNetwork genericNetwork) {
        this.f74793x.b2(this, ((ad) this.f21616j).f80518t, genericNetwork, this.f74792w.W1());
    }

    private void H3() {
        Intent intent = new Intent(requireActivity(), MainActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, this.A);
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, this.B);
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.C);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H4(View view) {
        Intent intent = new Intent(requireContext(), CommonWebActivity.class);
        intent.putExtra("url", com.tplink.tpm5.b.C);
        requireContext().startActivity(intent);
    }

    private void H5(Boolean bool) {
        if (getContext() != null && bool != null && bool.booleanValue()) {
            androidx.appcompat.app.c cVar = this.f74786q.get("dialog_ddns");
            if (cVar == null) {
                cVar = new x2.b(getContext()).m(R.string.ddns_disable_notification_tip).B(R.string.common_ok, new r1()).y(new s1(this)).a();
                this.f74786q.put("dialog_ddns", cVar);
            }
            cVar.show();
        }
    }

    private void I3(List<AutomationTaskBean> list) {
        Intent intent = new Intent(getActivity(), RepeatAutomationActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("repeat_task", (Serializable) list);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I4(View view) {
        O0(FirmwareActivity.class);
    }

    private void I5(String str, CharSequence charSequence) {
        n<String, Snackbar> nVar = this.G;
        if (nVar == null || !xd.b.a((CharSequence) nVar.f9452a, str)) {
            n<String, Snackbar> a10 = n.a(str, TPSnackBar.p(((ad) this.f21616j).getRoot(), charSequence, new e2(this, M5.equals(str) ? Integer.valueOf(R.drawable.mp_svg_error_surface) : null, str)));
            this.G = a10;
            ((TextView) ((Snackbar) a10.f9453b).M().findViewById(R.id.snackbar_text)).setSingleLine(false);
            if (charSequence instanceof SpannableString) {
                com.tplink.design.extentions.f.j((Snackbar) this.G.f9453b);
            }
            ((Snackbar) this.G.f9453b).u(new k());
            return;
        }
        o6(str, charSequence);
    }

    private void J3(Intent intent) {
        if (intent != null) {
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g)) {
                this.B = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f)) {
                this.A = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h)) {
                this.C = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            }
            com.tplink.tpm5.component.quicksetup.view.common.d.g(getActivity(), this.E, this.C, !intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false));
        }
    }

    private void J5(List<DeviceTssBean> list) {
        if (!isAdded() || list == null || list.isEmpty()) {
            this.f74792w.W3();
            return;
        }
        Class<DecoTssResultFragment> cls = DecoTssResultFragment.class;
        if (getChildFragmentManager().s0(cls.getSimpleName()) == null) {
            DecoTssResultFragment L3 = DecoTssResultFragment.L3(list);
            L3.M3(new a(list));
            L3.show(getChildFragmentManager(), cls.getSimpleName());
            this.f74792w.Q3("Deco");
            this.f74792w.j4(list);
        }
    }

    /* access modifiers changed from: private */
    public void K3(ClientBean clientBean) {
        if (getContext() != null && clientBean != null) {
            I5(G5, com.tplink.tpm5.util.spannable.d.H().r(getContext(), getString(R.string.dashboard_new_device_add_fail), clientBean.getName(), getString(R.string.common_try_again), true, nk.b.t(this), nk.b.w(this), new k1(this, clientBean)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K4(DialogInterface dialogInterface) {
        this.f74792w.W3();
        this.f74786q.remove(f74784y1);
    }

    /* access modifiers changed from: private */
    public void K5(Boolean bool) {
        TPMaterialToolBar tPMaterialToolBar;
        String str;
        if (Boolean.TRUE.equals(bool)) {
            ((ad) this.f21616j).f80518t.f81576g.setNavigationIcon((int) R.drawable.layer_svg_nav_drawer_message_new);
            tPMaterialToolBar = ((ad) this.f21616j).f80518t.f81576g;
            str = com.tplink.design.util.accessibility.g.s(getString(R.string.sidebar_app_settings), getString(R.string.dashboard_network_unread));
        } else {
            ((ad) this.f21616j).f80518t.f81576g.setNavigationIcon((int) R.drawable.mp_svg_nav_drawer);
            tPMaterialToolBar = ((ad) this.f21616j).f80518t.f81576g;
            str = getString(R.string.sidebar_app_settings);
        }
        tPMaterialToolBar.setNavigationContentDescription((CharSequence) str);
    }

    private void L3(Intent intent) {
        if (intent != null) {
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g)) {
                this.B = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f)) {
                this.A = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h)) {
                this.C = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            }
        }
        H3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        n<String, Bundle> a10 = rf.a.a("selectDevice", a.c.f59474y, a.c.M3);
        U0((String) a10.f9452a, (Bundle) a10.f9453b);
    }

    private void L5(ExtraTimeRequestBean extraTimeRequestBean, String str) {
        ExtraTimeFragment A3 = ExtraTimeFragment.A3(extraTimeRequestBean.getOwnerName());
        A3.show(getChildFragmentManager(), ExtraTimeFragment.class.getName());
        A3.B3(new m2(this, extraTimeRequestBean, str));
    }

    /* access modifiers changed from: private */
    public void M3(ClientBean clientBean) {
        if (getContext() != null && clientBean != null) {
            I5(S4, com.tplink.tpm5.util.spannable.d.H().r(getContext(), getString(R.string.dashboard_new_device_block_fail), clientBean.getName(), getString(R.string.common_try_again), true, nk.b.t(this), nk.b.w(this), new d3(this, clientBean)));
        }
    }

    private void M5(ExtraTimeRequestBean extraTimeRequestBean, String str) {
        if (isAdded() && extraTimeRequestBean != null && this.f74792w.V0().equals(extraTimeRequestBean.getDeviceId())) {
            L5(extraTimeRequestBean, str);
        }
    }

    private void N3(Boolean bool) {
        if (bool == null) {
            s3();
            r3();
        } else if (bool.booleanValue()) {
            Y5();
        } else {
            X5();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N4(DialogInterface dialogInterface) {
        this.f74792w.W3();
        this.f74786q.remove("dialog_home_shield_inactivated");
    }

    private void N5() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.n0();
        if (childFragmentManager.s0("showFSecurePpSheet") == null) {
            FSecurePrivacyPolicyFragment.H3(true, AntivirusAnalysis.ACTION_DASHBOARD).show(childFragmentManager, "showFSecurePpSheet");
        }
    }

    /* access modifiers changed from: private */
    public void O3(Integer num) {
        g7.b bVar;
        long j10;
        g3 g3Var;
        if (num != null) {
            if (num.intValue() == Integer.MIN_VALUE) {
                this.f74791v.f80517s.G();
                bVar = J0();
                g3Var = new g3(this);
                j10 = pe.h.V;
            } else {
                bVar = J0();
                g3Var = new g3(this);
                j10 = 1500;
            }
            bVar.postDelayed(g3Var, j10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O4(View view) {
        this.f74792w.u0();
        O0(LocationOptimizeActivity.class);
        q3(M4);
    }

    private void O5(Boolean bool) {
        if (isAdded() && Boolean.TRUE.equals(bool)) {
            Class<FingAuthorizeFragment> cls = FingAuthorizeFragment.class;
            if (getChildFragmentManager().s0(cls.getSimpleName()) == null) {
                FingAuthorizeFragment H3 = FingAuthorizeFragment.H3(a.C0470a.f59135h5);
                H3.I3(new e1(this));
                H3.show(getChildFragmentManager(), cls.getSimpleName());
            }
        }
    }

    /* access modifiers changed from: private */
    public void P3(WorkingModeResult workingModeResult) {
        if (workingModeResult == null) {
            com.tplink.design.dialog.b.n(requireContext(), Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        int rebootTime = workingModeResult.getRebootTime();
        if (rebootTime == -1) {
            com.tplink.design.dialog.b.k(requireContext(), Integer.valueOf(R.string.common_failed), (CharSequence) null);
        } else if (rebootTime != 0) {
            Intent intent = new Intent(requireContext(), MainActivity.class);
            intent.putExtra("is_working_mode_reboot", true);
            intent.putExtra("is_reboot_from_dashboard", true);
            intent.putExtra("working_mode_reboot_time", workingModeResult.getRebootTime());
            intent.putExtra("working_mode_reboot_set_wan", workingModeResult.isNeedSetWan());
            intent.addFlags(67108864);
            startActivity(intent);
        } else {
            com.tplink.design.dialog.b.u(requireContext(), Integer.valueOf(R.string.common_succeeded), (CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P4(DialogInterface dialogInterface, int i10) {
        O0(FirmwareActivity.class);
    }

    private void P5(AutoUpdateContent autoUpdateContent) {
        Class<FirmwareAutoUpdateSuccessFragment> cls = FirmwareAutoUpdateSuccessFragment.class;
        if (getChildFragmentManager().s0(cls.getSimpleName()) == null) {
            FirmwareAutoUpdateSuccessFragment x32 = FirmwareAutoUpdateSuccessFragment.x3(autoUpdateContent);
            x32.y3(new t2(this));
            x32.show(getChildFragmentManager(), cls.getSimpleName());
        }
    }

    private void Q3(int i10, boolean z10) {
        FragmentContainerView fragmentContainerView;
        String str;
        switch (i10) {
            case R.id.ab_test_fcv:
                str = f74772b1;
                fragmentContainerView = this.f74791v.f80500b;
                break;
            case R.id.call_log_fcv:
                str = X;
                fragmentContainerView = this.f74791v.f80505g;
                break;
            case R.id.clients_fcv:
                str = P;
                fragmentContainerView = this.f74791v.f80508j;
                break;
            case R.id.device_fcv:
                str = M;
                fragmentContainerView = this.f74791v.f80509k;
                break;
            case R.id.device_status_fcv:
                str = I;
                fragmentContainerView = this.f74791v.f80510l;
                break;
            case R.id.easy_mesh_agent_fcv:
                str = L;
                fragmentContainerView = this.f74791v.f80511m;
                break;
            case R.id.eco_mode_advanced_fcv:
                str = K;
                fragmentContainerView = this.f74791v.f80512n;
                break;
            case R.id.eco_mode_fcv:
                str = J;
                fragmentContainerView = this.f74791v.f80513o;
                break;
            case R.id.qos_fcv:
                str = Q;
                fragmentContainerView = this.f74791v.f80519u;
                break;
            case R.id.smart_client_fcv:
                str = Z;
                fragmentContainerView = this.f74791v.f80520v;
                break;
            case R.id.smart_guide_fcv:
                str = Y;
                fragmentContainerView = this.f74791v.f80521w;
                break;
            case R.id.voice_mail_fcv:
                str = W;
                fragmentContainerView = this.f74791v.f80522x;
                break;
            default:
                str = S;
                fragmentContainerView = this.f74791v.f80501c;
                break;
        }
        B5(str, fragmentContainerView, z10, i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q4(DialogInterface dialogInterface) {
        this.f74786q.remove(f74778v1);
        this.f74792w.W3();
    }

    private void Q5(Boolean bool) {
        if (getContext() != null) {
            EnumOperationMode enumOperationMode = EnumOperationMode.MODE_MOBILE_5G;
            boolean z10 = enumOperationMode.equals(this.f74792w.d1()) || EnumOperationMode.MODE_LTE.equals(this.f74792w.d1());
            boolean q22 = this.f74792w.q2();
            String str = E3;
            if (!q22 || !Boolean.TRUE.equals(bool)) {
                if (!z10) {
                    str = f74781w3;
                }
                q3(str);
                return;
            }
            SpannableString p10 = com.tplink.tpm5.util.spannable.d.H().p(getContext(), z10 ? R.string.firmware_upgrade_power_down_lte_tip : R.string.firmware_upgrade_power_down_ewan_tip, getString(R.string.firmware_upgrade_show_guide_tip), true, nk.b.t(this), nk.b.w(this), new v(this));
            if (!z10) {
                str = f74781w3;
            }
            I5(str, p10);
            sk.c.k().u(a.b.P0, z10 ? enumOperationMode.equals(this.f74792w.d1()) ? a.C0470a.f59253y4 : a.C0470a.f59246x4 : a.C0470a.f59239w4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(z3.f fVar) {
        m5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R4(DialogInterface dialogInterface, int i10) {
        this.f74792w.K3();
        this.f74787r.b(new Intent(getContext(), DeviceSetGatewayActivity.class));
        dialogInterface.dismiss();
    }

    private void R5(Boolean bool) {
        if (getContext() != null) {
            if (Boolean.TRUE.equals(bool)) {
                I5(V2, com.tplink.tpm5.util.spannable.d.H().p(getContext(), R.string.update_fw_tip, getString(R.string.update_now_tip), true, nk.b.t(this), nk.b.w(this), new e3(this)));
            } else {
                q3(V2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(View view) {
        if (this.H == null) {
            this.H = new sb.c();
        }
        if (!this.H.b(sb.d.b("com/tplink/tpm5/component/network/scaffold/view/NetworkScaffoldFragment", "lambda$bindView$2", new Object[]{view}))) {
            D3((Integer) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S4(DialogInterface dialogInterface, int i10) {
        this.f74792w.K3();
        dialogInterface.dismiss();
    }

    private void S5(String str) {
        if (getContext() != null && str != null) {
            androidx.appcompat.app.c cVar = this.f74786q.get(f74784y1);
            if (cVar == null) {
                cVar = new x2.b(getContext()).m(R.string.quicksetup_hathway_ip_failed_hint).B(R.string.common_ok, new t1()).y(new u1(this)).a();
                this.f74786q.put(f74784y1, cVar);
            }
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(View view) {
        if (this.H == null) {
            this.H = new sb.c();
        }
        if (!this.H.b(sb.d.b("com/tplink/tpm5/component/network/scaffold/view/NetworkScaffoldFragment", "lambda$bindView$3", new Object[]{view}))) {
            int[] iArr = new int[2];
            this.f74791v.f80518t.f81576g.getLocationOnScreen(iArr);
            this.f74793x.W(Integer.valueOf(iArr[1]));
            this.f74791v.f80518t.f81571b.setExpanded(true);
            sk.c.k().v("CategoryNetwork", "ActionClick", a.c.R3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T4(DialogInterface dialogInterface, int i10) {
        this.f74792w.v4();
        dialogInterface.dismiss();
    }

    private void T5(Boolean bool) {
        if (getContext() != null) {
            if (bool == null || !bool.booleanValue()) {
                androidx.appcompat.app.c remove = this.f74786q.remove("dialog_home_shield_inactivated");
                if (remove != null) {
                    remove.dismiss();
                    return;
                }
                return;
            }
            View inflate = getLayoutInflater().inflate(R.layout.layout_alert_dlg_custom_title, (ViewGroup) null);
            androidx.appcompat.app.c cVar = this.f74786q.get("dialog_home_shield_inactivated");
            if (cVar == null) {
                cVar = new x2.b(getContext()).f(inflate).m(R.string.home_care_select_device_tip_new).B(R.string.common_select_network, new s0(this)).r(R.string.home_care_antivirus_not_now, new t0()).y(new u0(this)).d(false).a();
                this.f74786q.put("dialog_home_shield_inactivated", cVar);
            }
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(View view) {
        Intent intent = new Intent(requireContext(), WirelessSettingActivity.class);
        intent.putExtra("mode", 3);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U4(DialogInterface dialogInterface) {
        this.f74786q.remove(f74775i1);
        this.f74792w.W3();
    }

    private void U5(List<DeviceIotTssBean> list) {
        if (!isAdded() || list == null || list.isEmpty()) {
            this.f74792w.W3();
            return;
        }
        Class<IotTssResultFragment> cls = IotTssResultFragment.class;
        if (getChildFragmentManager().s0(cls.getSimpleName()) == null) {
            IotTssResultFragment Q2 = IotTssResultFragment.Q2(list);
            Q2.R2(new b(list));
            Q2.show(getChildFragmentManager(), cls.getSimpleName());
            this.f74792w.Q3("Tapo");
            this.f74792w.l4(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(ActivityResult activityResult) {
        if (getActivity() != null && activityResult.c() == IoTOnboardingActivity.f40989i2) {
            O0(SmartDetailActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V4(DialogInterface dialogInterface, int i10) {
        this.f74792w.J3();
        dialogInterface.dismiss();
    }

    private void V5(List<String> list) {
        if (isAdded() && list != null && !list.isEmpty()) {
            Class<JoinBlockModeFragment> cls = JoinBlockModeFragment.class;
            JoinBlockModeFragment joinBlockModeFragment = (JoinBlockModeFragment) getChildFragmentManager().s0(cls.getName());
            if (joinBlockModeFragment == null) {
                joinBlockModeFragment = JoinBlockModeFragment.D3(list);
                joinBlockModeFragment.setCancelable(false);
            }
            if (!joinBlockModeFragment.isAdded()) {
                joinBlockModeFragment.show(getChildFragmentManager(), cls.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3() {
        this.D = false;
    }

    private void W5(String str) {
        if (getContext() != null) {
            if (str != null) {
                I5(M4, com.tplink.tpm5.util.spannable.d.H().p(getContext(), R.string.update_location_optimize_tip, getString(R.string.common_view_details), true, nk.b.t(this), nk.b.w(this), new b1(this)));
                ((Snackbar) this.G.f9453b).u(new i());
                return;
            }
            q3(M4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == MeshOnboardingActivity.f76511y1) {
            L3(b10);
        } else if (c10 == MeshOnboardingActivity.V1) {
            J3(b10);
        } else if (c10 == MeshOnboardingActivity.f76505b2) {
            this.D = true;
            J0().postDelayed(new i2(this), pe.h.V);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X4(String str, String str2, String str3, DialogInterface dialogInterface, int i10) {
        this.f74792w.K1(str, str2);
        if (IgnoreRequestParams.RequestType.WEBSITE.equals(str2)) {
            this.f74792w.R3(str3, false);
        } else {
            this.f74792w.H3(str3);
        }
    }

    private void X5() {
        if (getContext() != null) {
            androidx.appcompat.app.c cVar = this.f74786q.get(f74778v1);
            if (cVar == null) {
                cVar = new x2.b(getContext()).n(getString(R.string.dashboard_need_to_update_master_device_firmware)).B(R.string.common_ok, new i1(this)).y(new j1(this)).d(false).a();
                this.f74786q.put(f74778v1, cVar);
            }
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(ClientBean clientBean, View view) {
        S s10;
        this.f74792w.l1(clientBean);
        n<String, Snackbar> nVar = this.G;
        if (nVar != null && (s10 = nVar.f9453b) != null && ((Snackbar) s10).S()) {
            ((Snackbar) this.G.f9453b).A();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y4(View view) {
        this.f74792w.v0();
        O0(InternetSettingActivity.class);
        q3(yf.e.C0);
    }

    private void Y5() {
        if (getContext() != null) {
            androidx.appcompat.app.c cVar = this.f74786q.get(f74775i1);
            if (cVar == null) {
                cVar = new x2.b(getContext()).J(R.string.fap_reselect_title).m(R.string.fap_reselect_message).B(R.string.fap_reselect, new w0(this)).r(R.string.btn_later, new x0(this)).u(R.string.fap_reselect_ignore, new y0(this)).y(new z0(this)).d(false).a();
                this.f74786q.put(f74775i1, cVar);
            }
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(ClientBean clientBean, View view) {
        S s10;
        this.f74792w.q1(clientBean);
        n<String, Snackbar> nVar = this.G;
        if (nVar != null && (s10 = nVar.f9453b) != null && ((Snackbar) s10).S()) {
            ((Snackbar) this.G.f9453b).A();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z4(String str, boolean z10, DialogInterface dialogInterface) {
        this.f74786q.remove(str);
        this.f74792w.T3(z10);
        this.f74792w.W3();
    }

    /* access modifiers changed from: private */
    public void Z5() {
        if (getContext() != null) {
            new x2.b(requireActivity()).J(R.string.request_is_not_being_processed).m(R.string.request_not_processed_tip).B(R.string.common_got_it_normal, new a1(this)).O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            s3();
            Intent intent = new Intent(getContext(), MainActivity.class);
            intent.putExtra("is_set_gateway", activityResult.b().getBooleanExtra("is_set_gateway", false));
            intent.putExtra("new_gateway_id", activityResult.b().getStringExtra("new_gateway_id"));
            intent.addFlags(67108864);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a5(EnumOperationMode enumOperationMode, DialogInterface dialogInterface, int i10) {
        e6(enumOperationMode);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b5(DialogInterface dialogInterface, int i10) {
        this.f74792w.N3();
        dialogInterface.dismiss();
    }

    private void b6(String str) {
        if (getContext() != null) {
            if (str != null) {
                I5(yf.e.C0, com.tplink.tpm5.util.spannable.d.H().p(getContext(), R.string.dashboard_sim_status_roaming, getString(R.string.common_view_details), true, nk.b.t(this), nk.b.w(this), new z2(this)));
                ((Snackbar) this.G.f9453b).u(new j());
                return;
            }
            q3(yf.e.C0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(int i10, ClientBean clientBean, DialogInterface dialogInterface, int i11) {
        if (i10 == 1) {
            this.f74792w.l1(clientBean);
        } else if (i10 > 1) {
            C3(clientBean);
        } else {
            return;
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c5(EnumOperationMode enumOperationMode, DialogInterface dialogInterface, int i10) {
        this.f74792w.S3(enumOperationMode);
        sk.c.k().u(a.b.T0, enumOperationMode == EnumOperationMode.MODE_AP ? a.C0470a.S4 : a.C0470a.T4);
        dialogInterface.dismiss();
    }

    private void c6(String str, int i10, int i11, EnumOperationMode enumOperationMode, boolean z10) {
        if (this.f74786q.containsKey(str)) {
            yf.b.m().k(new yf.a(yf.e.K, null), 0);
            return;
        }
        androidx.appcompat.app.c cVar = this.f74786q.get(str);
        if (cVar == null) {
            cVar = new x2.b(requireContext()).J(i10).m(i11).y(new f2(this, str, z10)).B(R.string.delta_device_switch, new g2(this, enumOperationMode)).r(R.string.common_cancel, new h2(this)).d(false).a();
            this.f74786q.put(str, cVar);
        }
        cVar.show();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(int i10, String str, ClientBean clientBean, androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(R.id.new_device_tv);
        TextView textView2 = (TextView) cVar.findViewById(R.id.new_device_name_tv);
        TextView textView3 = (TextView) cVar.findViewById(R.id.new_device_mac_tv);
        ImageView imageView = (ImageView) cVar.findViewById(R.id.new_device_iv);
        textView.setText(i10 == 1 ? getString(R.string.dashboard_new_device_joined_profile_tip, str, str) : i10 > 1 ? getString(R.string.dashboard_new_device_joined_profiles_tip) : "");
        imageView.setImageResource(com.tplink.tpm5.util.extensions.b.q(clientBean.getClientType()));
        textView2.setText(clientBean.getName());
        textView3.setText(clientBean.getMac());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d5(DialogInterface dialogInterface, int i10) {
        this.f74792w.W3();
        dialogInterface.dismiss();
    }

    private void d6(Boolean bool) {
        if (bool != null && getContext() != null && isAdded()) {
            if (this.f74794y.O()) {
                t3(bool);
            } else if (bool.booleanValue()) {
                c6(f74785y2, R.string.delta_device_switch_to_ap_mode, R.string.delta_device_create_new_network_for_ap_mode, EnumOperationMode.MODE_AP, bool.booleanValue());
            } else {
                c6(f74783x2, R.string.delta_device_switch_to_router_mode, R.string.delta_device_switch_to_route_mode_tips, EnumOperationMode.MODE_ROUTER, bool.booleanValue());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(DialogInterface dialogInterface) {
        this.f74786q.remove(f74779v2);
        this.f74792w.W3();
        this.f74792w.E3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e5(View view) {
        startActivity(new Intent(requireContext(), VPNClientActivity.class));
    }

    private void e6(EnumOperationMode enumOperationMode) {
        if (getContext() != null) {
            new x2.b(requireContext()).d(false).m(R.string.delta_device_switching_mode_message).B(R.string.common_reboot, new l1(this, enumOperationMode)).r(R.string.common_cancel, new m1(this)).O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4() {
        this.f74792w.W3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f5(View view) {
        O0(BandwidthSwitchSettingActivity.class);
    }

    private void f6(List<TssDeviceBean> list, String str) {
        if (!isAdded() || list == null || list.isEmpty()) {
            this.f74792w.W3();
        } else if (getChildFragmentManager().s0(str) == null) {
            if ("Tapo".equals(str)) {
                TssFoundIoTDeviceFragment.V3(list).show(getChildFragmentManager(), "Tapo");
            } else {
                (list.get(0).getLocalDevice() ? TssFoundLocalDeviceFragment.V3(list) : TssFoundMeshDeviceFragment.m4(list)).show(getChildFragmentManager(), str);
            }
            this.f74792w.Q3(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        Intent intent = new Intent(requireContext(), WirelessSettingActivity.class);
        intent.putExtra("mode", 3);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g5(View view) {
        O0(BandwidthSwitchSettingActivity.class);
    }

    private void g6(String str) {
        if (getContext() != null && str != null) {
            boolean equals = "all".equals(str);
            I5(equals ? P7 : S7, com.tplink.tpm5.util.spannable.d.H().p(getContext(), equals ? R.string.vpn_all_the_clients_disconnected_tip : R.string.vpn_some_clients_disconnected_tip, getString(R.string.common_view_details), true, nk.b.t(this), nk.b.w(this), new d1(this)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ kotlin.d1 h4(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.V(com.tplink.libtputility.platform.a.j(requireActivity()));
        aVar.S(10);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h5(String str) {
        G5(this.f74792w.S0());
        r6(Boolean.TRUE);
        this.f74791v.f80506h.setVisibility(this.f74793x.K0().size() <= 1 ? 8 : 0);
    }

    private void h6(String str, String str2, String str3, String str4) {
        WebAccessFragment C3 = WebAccessFragment.C3(str2, str3);
        C3.show(getChildFragmentManager(), WebAccessFragment.class.getName());
        C3.E3(new d(str, str4));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        ExtensionsKt.w(getActivity());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i5(Boolean bool) {
        u3();
    }

    private void i6(WebsiteAccessRequestBean websiteAccessRequestBean, String str) {
        if (isAdded() && websiteAccessRequestBean != null && this.f74792w.V0().equals(websiteAccessRequestBean.getDeviceId())) {
            h6(websiteAccessRequestBean.getOwnerId(), websiteAccessRequestBean.getOwnerName(), websiteAccessRequestBean.getWebsite(), str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(DialogInterface dialogInterface) {
        this.f74792w.W3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j5(Boolean bool) {
        r6(Boolean.TRUE);
    }

    private void j6(Map<String, Integer> map) {
        SpannableString spannableString;
        Integer num = map.get("notice5G");
        if (num != null) {
            if (num.intValue() != 0) {
                spannableString = com.tplink.tpm5.util.spannable.d.H().i(getContext(), R.string.wireless_bandwidth_add_deco_no_note, num.intValue(), getString(R.string.common_go_to_settings), true, nk.b.t(this), nk.b.w(this), new x2(this));
            } else {
                spannableString = com.tplink.tpm5.util.spannable.d.H().p(getContext(), R.string.channel_width_radar_adjust, getString(R.string.common_go_to_settings), true, nk.b.t(this), nk.b.w(this), new y2(this));
            }
            I5(E4, spannableString);
            ((Snackbar) this.G.f9453b).u(new h());
            return;
        }
        q3(E4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(View view) {
        if (this.H == null) {
            this.H = new sb.c();
        }
        if (!this.H.b(sb.d.b("com/tplink/tpm5/component/network/scaffold/view/NetworkScaffoldFragment", "lambda$showAutoUpdateDialog$43", new Object[]{view}))) {
            O0(FirmwareActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k5(Boolean bool) {
        p3();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void k6(com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean r4) {
        /*
            r3 = this;
            java.lang.String r0 = "tip_wireless_6g_sync_afc"
            if (r4 != 0) goto L_0x0008
            r3.q3(r0)
            return
        L_0x0008:
            android.content.Context r1 = r3.getContext()
            if (r1 != 0) goto L_0x000f
            return
        L_0x000f:
            com.tplink.tpm5.component.network.scaffold.viewmodel.s1 r1 = r3.f74792w
            boolean r1 = r1.B2()
            r2 = 0
            if (r1 == 0) goto L_0x0020
            r4 = 2131961082(0x7f1324fa, float:1.955885E38)
        L_0x001b:
            android.text.SpannableString r4 = r3.v3(r4)
            goto L_0x0039
        L_0x0020:
            boolean r1 = r4.isCurrentLocationError()
            if (r1 == 0) goto L_0x002a
            r4 = 2131961068(0x7f1324ec, float:1.9558822E38)
            goto L_0x001b
        L_0x002a:
            boolean r1 = r4.isAfcPartialFailure()
            if (r1 == 0) goto L_0x0035
            r3.t5(r4, r2)
            r4 = 0
            goto L_0x0039
        L_0x0035:
            r4 = 2131961071(0x7f1324ef, float:1.9558829E38)
            goto L_0x001b
        L_0x0039:
            if (r4 == 0) goto L_0x0044
            r3.I5(r0, r4)
            com.tplink.tpm5.component.network.scaffold.viewmodel.s1 r4 = r3.f74792w
            r4.s4(r2)
            goto L_0x0047
        L_0x0044:
            r3.q3(r0)
        L_0x0047:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scaffold.view.NetworkScaffoldFragment.k6(com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(View view) {
        if (this.H == null) {
            this.H = new sb.c();
        }
        if (!this.H.b(sb.d.b("com/tplink/tpm5/component/network/scaffold/view/NetworkScaffoldFragment", "lambda$showAutoUpdateDialog$44", new Object[]{view}))) {
            startActivity(new Intent(getContext(), FirmwareAutoUpdateActivity.class));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l5(Boolean bool) {
        t5(this.f74792w.z0(), Boolean.TRUE.equals(bool));
    }

    private void l6() {
        this.f74792w.U0().j(getViewLifecycleOwner(), new g0(this));
        this.f74792w.Y0().j(getViewLifecycleOwner(), new y(this));
        this.f74792w.Z0().j(getViewLifecycleOwner(), new a0(this));
        this.f74792w.I0().j(getViewLifecycleOwner(), new b0(this));
        this.f74792w.X0().j(getViewLifecycleOwner(), new c0(this));
        this.f74793x.N0().j(getViewLifecycleOwner(), new d0(this));
        this.f74792w.i1().j(getViewLifecycleOwner(), new e0(this));
        this.f74792w.C0().j(getViewLifecycleOwner(), new f0(this));
        this.f74792w.a1().j(getViewLifecycleOwner(), new h0(this));
        this.f74792w.O0().j(getViewLifecycleOwner(), new i0(this));
        this.f74792w.c1().j(getViewLifecycleOwner(), new r0(this));
        this.f74792w.b1().j(getViewLifecycleOwner(), new c1(this));
        this.f74793x.C0().j(getViewLifecycleOwner(), new n1(this));
        this.f74792w.N0().j(getViewLifecycleOwner(), new y1(this));
        this.f74793x.B0().j(getViewLifecycleOwner(), new j2(this));
        this.f74792w.B0().j(getViewLifecycleOwner(), new u2(this));
        this.f74792w.Q0().j(getViewLifecycleOwner(), new f3(this));
        this.f74792w.k1().j(getViewLifecycleOwner(), new h3(this));
        this.f74793x.o0().j(this, new w(this));
        this.f74792w.j1().j(getViewLifecycleOwner(), new x(this));
        this.f74795z.l().j(getViewLifecycleOwner(), new z(this));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void m4(androidx.appcompat.app.c cVar, View view) {
        if (f74774cc == null) {
            f74774cc = new sb.c();
        }
        if (!f74774cc.b(sb.d.b("com/tplink/tpm5/component/network/scaffold/view/NetworkScaffoldFragment", "lambda$showAutoUpdateDialog$45", new Object[]{view}))) {
            cVar.dismiss();
        }
    }

    private void m5() {
        td.a.e("refreshNetwork", "refreshNetwork " + this.f74792w.S1());
        if (this.f74792w.S1()) {
            n5();
        } else {
            this.f74793x.b0();
        }
    }

    /* access modifiers changed from: private */
    public void m6(Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        if (!bool2.equals(bool)) {
            com.tplink.libtpinappmessaging.core.h.b0().H(IAMPageId.PAGE_HOME, this.f74791v.f80504f);
        }
        Q3(R.id.ab_test_fcv, bool2.equals(bool));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(androidx.appcompat.app.c cVar) {
        Button button = (Button) cVar.findViewById(R.id.update_now_btn);
        if (button != null) {
            button.setOnClickListener(new o0(this));
        }
        TextView textView = (TextView) cVar.findViewById(R.id.new_content_edit_tv);
        if (textView != null) {
            textView.setOnClickListener(new p0(this));
        }
        ImageView imageView = (ImageView) cVar.findViewById(R.id.update_close_iv);
        if (imageView != null) {
            imageView.setOnClickListener(new q0(cVar));
        }
    }

    private void n5() {
        this.f74792w.D3(0);
        for (Fragment next : getChildFragmentManager().I0()) {
            if (next instanceof CardViewFragment) {
                ((CardViewFragment) next).q1();
            }
        }
    }

    /* access modifiers changed from: private */
    public void n6(com.tplink.apps.extensions.resource.k<CallLogUnreadResult> kVar) {
        CallLogUnreadResult c10 = kVar != null ? kVar.c() : null;
        Q3(R.id.call_log_fcv, (c10 == null || c10.getCallLogList() == null || c10.getCallLogList().isEmpty()) ? false : true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(DialogInterface dialogInterface) {
        this.f74792w.W3();
        this.f74786q.remove(f74773b2);
    }

    private void o5() {
        int i10;
        ImmersiveCoordinatorLayout immersiveCoordinatorLayout;
        if (Build.VERSION.SDK_INT != 29 || !ExtensionsKt.N(requireActivity())) {
            immersiveCoordinatorLayout = this.f74791v.getRoot();
            i10 = R.drawable.bitmap_ill_network;
        } else {
            immersiveCoordinatorLayout = this.f74791v.getRoot();
            i10 = R.color.tpds_color_background;
        }
        immersiveCoordinatorLayout.setBackgroundResource(i10);
    }

    private void o6(String str, CharSequence charSequence) {
        if (this.G.f9453b != null && charSequence != null) {
            String charSequence2 = charSequence.toString();
            if (M5.equals(str)) {
                if (!charSequence2.contains(getString(R.string.wireless_afc_turn_on_failed_toast, getString(R.string.wireless_afc_goto_6g_network_setting)))) {
                    ((Snackbar) this.G.f9453b).Q0(charSequence);
                }
            }
        }
    }

    private void p3() {
        if (this.f74792w.O1()) {
            ((x) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(x.class)).z();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(List list, DialogInterface dialogInterface, int i10) {
        I3(list);
    }

    /* access modifiers changed from: private */
    public void p5(Integer num) {
        if (num != null) {
            this.f74791v.getRoot().setBackground((Drawable) null);
        } else {
            o5();
        }
    }

    /* access modifiers changed from: private */
    public void p6(Boolean bool) {
        this.f74789t = bool != null && bool.booleanValue();
        q6();
    }

    /* access modifiers changed from: private */
    public void q3(String str) {
        n<String, Snackbar> nVar = this.G;
        if (nVar != null && xd.b.a((CharSequence) nVar.f9452a, str)) {
            ((Snackbar) this.G.f9453b).A();
            this.G = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(DialogInterface dialogInterface) {
        this.f74792w.W3();
        this.f74786q.remove(V1);
    }

    private void q5() {
        if (isAdded() && getActivity() != null) {
            NetworkAddDeviceFragment networkAddDeviceFragment = new NetworkAddDeviceFragment();
            networkAddDeviceFragment.g4(new c());
            networkAddDeviceFragment.show(getParentFragmentManager(), NetworkAddDeviceFragment.class.getName());
        }
    }

    private void q6() {
        MenuItem menuItem = this.f74788s;
        if (menuItem != null) {
            menuItem.setIcon(this.f74789t ? R.drawable.layer_svg_nav_message_new : R.drawable.mp_svg_nav_message);
            MenuItem menuItem2 = this.f74788s;
            String[] strArr = new String[2];
            strArr[0] = getString(R.string.network_scaffold_message_menu_notifications_label);
            strArr[1] = this.f74789t ? getString(R.string.network_scaffold_message_menu_hint) : "";
            p0.p(menuItem2, com.tplink.design.util.accessibility.g.s(strArr));
        }
    }

    private void r3() {
        androidx.appcompat.app.c remove = this.f74786q.remove(f74778v1);
        if (remove != null) {
            remove.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(List list, androidx.appcompat.app.c cVar) {
        RecyclerView recyclerView = (RecyclerView) cVar.findViewById(R.id.automation_infinite_list);
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), 1, false);
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(new com.tplink.tpm5.component.dashboard.adapter.c(list));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void r5(com.tplink.tpm5.component.network.client.repository.bo.ClientBean r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            if (r0 == 0) goto L_0x00cf
            if (r7 != 0) goto L_0x000a
            goto L_0x00cf
        L_0x000a:
            com.tplink.tpm5.component.network.scaffold.viewmodel.s1 r0 = r6.f74792w
            boolean r0 = r0.h2()
            r1 = 0
            java.lang.String r2 = ""
            if (r0 == 0) goto L_0x0032
            com.tplink.tpm5.component.network.scaffold.viewmodel.s1 r0 = r6.f74792w
            java.util.List r0 = r0.e1(r7)
            if (r0 == 0) goto L_0x0075
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L_0x0075
            int r2 = r0.size()
            java.lang.Object r0 = r0.get(r1)
            com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean r0 = (com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean) r0
            java.lang.String r0 = r0.getName()
            goto L_0x0073
        L_0x0032:
            com.tplink.tpm5.component.network.scaffold.viewmodel.s1 r0 = r6.f74792w
            boolean r0 = r0.N1()
            if (r0 == 0) goto L_0x0057
            com.tplink.tpm5.component.network.scaffold.viewmodel.s1 r0 = r6.f74792w
            java.util.List r0 = r0.f1(r7)
            if (r0 == 0) goto L_0x0075
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L_0x0075
            int r2 = r0.size()
            java.lang.Object r0 = r0.get(r1)
            com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean r0 = (com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean) r0
            java.lang.String r0 = r0.getName()
            goto L_0x0073
        L_0x0057:
            com.tplink.tpm5.component.network.scaffold.viewmodel.s1 r0 = r6.f74792w
            java.util.List r0 = r0.g1(r7)
            if (r0 == 0) goto L_0x0075
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L_0x0075
            int r2 = r0.size()
            java.lang.Object r0 = r0.get(r1)
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r0 = (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean) r0
            java.lang.String r0 = r0.getName()
        L_0x0073:
            r1 = r2
            r2 = r0
        L_0x0075:
            java.util.Map<java.lang.String, androidx.appcompat.app.c> r0 = r6.f74786q
            java.lang.String r3 = "dialog_add_client_to_profile"
            java.lang.Object r0 = r0.get(r3)
            androidx.appcompat.app.c r0 = (androidx.appcompat.app.c) r0
            if (r0 != 0) goto L_0x00c6
            x2.b r0 = new x2.b
            android.content.Context r4 = r6.getContext()
            r0.<init>(r4)
            r4 = 2131953510(0x7f130766, float:1.9543493E38)
            x2.b r0 = r0.J(r4)
            r4 = 2131493635(0x7f0c0303, float:1.8610756E38)
            x2.b r0 = r0.L(r4)
            com.tplink.tpm5.component.network.scaffold.view.x1 r4 = new com.tplink.tpm5.component.network.scaffold.view.x1
            r4.<init>()
            r5 = 2131953038(0x7f13058e, float:1.9542536E38)
            x2.b r0 = r0.r(r5, r4)
            com.tplink.tpm5.component.network.scaffold.view.z1 r4 = new com.tplink.tpm5.component.network.scaffold.view.z1
            r4.<init>(r6, r1, r7)
            r5 = 2131953018(0x7f13057a, float:1.9542495E38)
            x2.b r0 = r0.B(r5, r4)
            com.tplink.tpm5.component.network.scaffold.view.a2 r4 = new com.tplink.tpm5.component.network.scaffold.view.a2
            r4.<init>(r6, r1, r2, r7)
            androidx.appcompat.app.c r0 = com.tplink.design.extentions.f.o(r0, r4)
            com.tplink.tpm5.component.network.scaffold.view.b2 r7 = new com.tplink.tpm5.component.network.scaffold.view.b2
            r7.<init>(r6)
            r0.setOnDismissListener(r7)
            java.util.Map<java.lang.String, androidx.appcompat.app.c> r7 = r6.f74786q
            r7.put(r3, r0)
        L_0x00c6:
            boolean r7 = r0.isShowing()
            if (r7 != 0) goto L_0x00cf
            r0.show()
        L_0x00cf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scaffold.view.NetworkScaffoldFragment.r5(com.tplink.tpm5.component.network.client.repository.bo.ClientBean):void");
    }

    /* access modifiers changed from: private */
    public void r6(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            boolean z10 = true;
            Q3(R.id.clients_fcv, true);
            Q3(R.id.antivirus_fcv, this.f74792w.u2());
            Q3(R.id.device_fcv, true);
            Q3(R.id.qos_fcv, this.f74792w.r2());
            boolean isEmpty = this.f74792w.M0().isEmpty();
            Q3(R.id.smart_guide_fcv, this.f74792w.l2() && isEmpty);
            if (!this.f74792w.l2() || isEmpty) {
                z10 = false;
            }
            Q3(R.id.smart_client_fcv, z10);
            Q3(R.id.eco_mode_fcv, this.f74792w.Z1());
            Q3(R.id.eco_mode_advanced_fcv, this.f74792w.W1());
            Q3(R.id.easy_mesh_agent_fcv, this.f74792w.U1());
            this.f74790u.p(w3());
        }
    }

    private void s3() {
        androidx.appcompat.app.c remove = this.f74786q.remove(f74775i1);
        if (remove != null) {
            remove.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(String str) {
        this.f74792w.V3(str);
    }

    private void s5(List<GenericDevice> list) {
        if (!isAdded() || list == null || list.isEmpty()) {
            this.f74792w.W3();
            return;
        }
        Class<AfcOutdoorReGuideSheetFragment> cls = AfcOutdoorReGuideSheetFragment.class;
        if (getChildFragmentManager().s0(cls.getName()) == null) {
            AfcOutdoorReGuideSheetFragment w32 = AfcOutdoorReGuideSheetFragment.w3(list);
            w32.x3(new r2(this));
            w32.show(getChildFragmentManager(), cls.getName());
            this.f74792w.r4(list);
        }
    }

    /* access modifiers changed from: private */
    public void s6(String str) {
        Q3(R.id.device_status_fcv, str != null);
    }

    private void t3(Boolean bool) {
        this.f74786q.remove(bool.booleanValue() ? f74785y2 : f74783x2);
        this.f74792w.T3(bool.booleanValue());
        this.f74792w.W3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(View view) {
        O0(AvsActivity.class);
    }

    private void t5(AfcSettingBean afcSettingBean, boolean z10) {
        if (getContext() != null && afcSettingBean != null) {
            n<Integer, String> y02 = this.f74792w.y0(afcSettingBean.getFailureAfcDeviceIdList());
            if (((Integer) y02.f9452a).intValue() > 0) {
                com.tplink.design.extentions.f.j(TPSnackBar.p(((ad) this.f21616j).getRoot(), com.tplink.tpm5.util.spannable.d.H().u(getContext(), z10 ? R.string.wireless_afc_failed_enable_6g : ((Integer) y02.f9452a).intValue() > 1 ? R.string.wireless_afc_multiple_devices_failure : R.string.wireless_afc_single_device_failure, (String) y02.f9453b, getString(R.string.wireless_afc_goto_6g_network_setting), true, nk.b.s(getContext()), nk.b.v(getContext()), nk.b.s(getContext()), nk.b.v(getContext()), 0, 0, (d.s) null, new v1(this)), new w1(this)));
            }
        }
    }

    /* access modifiers changed from: private */
    public void t6(yf.a<?> aVar) {
        List list;
        String str;
        if (aVar != null && aVar.b() != null) {
            String b10 = aVar.b();
            b10.hashCode();
            char c10 = 65535;
            switch (b10.hashCode()) {
                case -2083276413:
                    if (b10.equals(yf.e.f68400r)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1934034908:
                    if (b10.equals(yf.e.f68390m)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1309847196:
                    if (b10.equals(yf.e.f68414y)) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1115841800:
                    if (b10.equals(yf.e.f68412x)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -595084045:
                    if (b10.equals(yf.e.M)) {
                        c10 = 4;
                        break;
                    }
                    break;
                case -357703214:
                    if (b10.equals(yf.e.I)) {
                        c10 = 5;
                        break;
                    }
                    break;
                case -196159760:
                    if (b10.equals(yf.e.f68386k)) {
                        c10 = 6;
                        break;
                    }
                    break;
                case -166105214:
                    if (b10.equals(yf.e.K)) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 23249628:
                    if (b10.equals("dialog_ddns")) {
                        c10 = 8;
                        break;
                    }
                    break;
                case 194261006:
                    if (b10.equals(yf.e.J)) {
                        c10 = 9;
                        break;
                    }
                    break;
                case 509188063:
                    if (b10.equals("dialog_home_shield_inactivated")) {
                        c10 = 10;
                        break;
                    }
                    break;
                case 519014974:
                    if (b10.equals(yf.e.R)) {
                        c10 = 11;
                        break;
                    }
                    break;
                case 578114480:
                    if (b10.equals(yf.e.H)) {
                        c10 = 12;
                        break;
                    }
                    break;
                case 618696167:
                    if (b10.equals(yf.e.D)) {
                        c10 = StringUtil.CARRIAGE_RETURN;
                        break;
                    }
                    break;
                case 729749190:
                    if (b10.equals(yf.e.N)) {
                        c10 = 14;
                        break;
                    }
                    break;
                case 1094864454:
                    if (b10.equals(yf.e.f68398q)) {
                        c10 = 15;
                        break;
                    }
                    break;
                case 1117948926:
                    if (b10.equals(yf.e.C)) {
                        c10 = 16;
                        break;
                    }
                    break;
                case 1300190914:
                    if (b10.equals(yf.e.f68410w)) {
                        c10 = 17;
                        break;
                    }
                    break;
                case 1446792750:
                    if (b10.equals(yf.e.f68402s)) {
                        c10 = 18;
                        break;
                    }
                    break;
                case 1640136285:
                    if (b10.equals(yf.e.E)) {
                        c10 = 19;
                        break;
                    }
                    break;
                case 1685467971:
                    if (b10.equals(yf.e.f68406u)) {
                        c10 = 20;
                        break;
                    }
                    break;
                case 1767243695:
                    if (b10.equals(yf.e.f68408v)) {
                        c10 = 21;
                        break;
                    }
                    break;
                case 1872938964:
                    if (b10.equals(yf.e.F)) {
                        c10 = 22;
                        break;
                    }
                    break;
                case 1883258311:
                    if (b10.equals(yf.e.G)) {
                        c10 = 23;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    x5((List) aVar.a());
                    return;
                case 1:
                    y5((String) aVar.a());
                    return;
                case 2:
                    r5((ClientBean) aVar.a());
                    return;
                case 3:
                    A5((ClientBean) aVar.a());
                    return;
                case 4:
                    N5();
                    return;
                case 5:
                    F5((Boolean) aVar.a());
                    return;
                case 6:
                    N3((Boolean) aVar.a());
                    return;
                case 7:
                    d6((Boolean) aVar.a());
                    return;
                case 8:
                    H5((Boolean) aVar.a());
                    return;
                case 9:
                    V5((List) aVar.a());
                    return;
                case 10:
                    T5((Boolean) aVar.a());
                    return;
                case 11:
                    s5((List) aVar.a());
                    return;
                case 12:
                    list = (List) aVar.a();
                    str = "Aginet";
                    break;
                case 13:
                    U5((List) aVar.a());
                    return;
                case 14:
                    O5((Boolean) aVar.a());
                    return;
                case 15:
                    S5((String) aVar.a());
                    return;
                case 16:
                    J5((List) aVar.a());
                    return;
                case 17:
                    w5((AutoUpdateContent) aVar.a());
                    return;
                case 18:
                    v5((Set) aVar.a());
                    return;
                case 19:
                    list = (List) aVar.a();
                    str = "Deco";
                    break;
                case 20:
                    M5((ExtraTimeRequestBean) aVar.a(), aVar.c());
                    return;
                case 21:
                    i6((WebsiteAccessRequestBean) aVar.a(), aVar.c());
                    return;
                case 22:
                    list = (List) aVar.a();
                    str = "Tapo";
                    break;
                case 23:
                    list = (List) aVar.a();
                    str = "Archer";
                    break;
                default:
                    return;
            }
            f6(list, str);
        }
    }

    /* access modifiers changed from: private */
    public void u3() {
        boolean g02 = this.f74791v.f80517s.g0();
        this.f74791v.f80517s.w();
        if (g02) {
            this.f74791v.f80517s.announceForAccessibility(getString(R.string.network_scaffold_refreshed_announce));
        }
    }

    private void u5(Boolean bool) {
        if (getContext() != null) {
            if (Boolean.TRUE.equals(bool)) {
                I5(O2, com.tplink.tpm5.util.spannable.d.H().p(getContext(), R.string.update_app_tip, getString(R.string.update_now_tip), true, nk.b.t(this), nk.b.w(this), new w2(this)));
            } else {
                q3(O2);
            }
        }
    }

    /* access modifiers changed from: private */
    public void u6(yf.a<?> aVar) {
        if (aVar != null && aVar.b() != null) {
            String b10 = aVar.b();
            b10.hashCode();
            boolean z10 = false;
            char c10 = 65535;
            switch (b10.hashCode()) {
                case -2077123589:
                    if (b10.equals(yf.e.C0)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1368570119:
                    if (b10.equals(yf.e.F0)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1354422630:
                    if (b10.equals(yf.e.E0)) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1334100634:
                    if (b10.equals(yf.e.D0)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -1022965463:
                    if (b10.equals(yf.e.I0)) {
                        c10 = 4;
                        break;
                    }
                    break;
                case -712930205:
                    if (b10.equals(yf.e.L0)) {
                        c10 = 5;
                        break;
                    }
                    break;
                case -255757679:
                    if (b10.equals(yf.e.J0)) {
                        c10 = 6;
                        break;
                    }
                    break;
                case -122112155:
                    if (b10.equals(yf.e.G0)) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 10057556:
                    if (b10.equals(yf.e.H0)) {
                        c10 = 8;
                        break;
                    }
                    break;
                case 1429574521:
                    if (b10.equals(yf.e.K0)) {
                        c10 = 9;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    b6((String) aVar.a());
                    return;
                case 1:
                    if (aVar.a() != null) {
                        this.f74793x.p2(((Integer) aVar.a()).intValue());
                    }
                    if (aVar.a() != null) {
                        z10 = true;
                    }
                    u5(Boolean.valueOf(z10));
                    return;
                case 2:
                    z5((String) aVar.a());
                    return;
                case 3:
                    W5((String) aVar.a());
                    return;
                case 4:
                    C5((n) aVar.a());
                    return;
                case 5:
                    g6((String) aVar.a());
                    return;
                case 6:
                    if (aVar.a() != null) {
                        z10 = true;
                    }
                    Q5(Boolean.valueOf(z10));
                    return;
                case 7:
                    if (aVar.a() != null) {
                        Map map = (Map) aVar.a();
                        if (!map.isEmpty()) {
                            this.f74792w.O3(true);
                            for (Map.Entry entry : map.entrySet()) {
                                this.f74792w.P3((String) entry.getKey(), ((Long) entry.getValue()).longValue());
                            }
                        }
                    }
                    if (aVar.a() != null) {
                        z10 = true;
                    }
                    R5(Boolean.valueOf(z10));
                    return;
                case 8:
                    E5((Map) aVar.a());
                    return;
                case 9:
                    k6((AfcSettingBean) aVar.a());
                    return;
                default:
                    return;
            }
        }
    }

    private SpannableString v3(int i10) {
        if (getContext() == null) {
            return new SpannableString("");
        }
        return com.tplink.tpm5.util.spannable.d.H().p(getContext(), i10, getString(R.string.wireless_afc_goto_6g_network_setting), true, nk.b.t(this), nk.b.w(this), new h1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(ClientBean clientBean, DialogInterface dialogInterface, int i10) {
        this.f74792w.q1(clientBean);
    }

    private void v5(Set<String> set) {
        if (isAdded() && set != null && !set.isEmpty()) {
            Class<AutoPairEditNameFragment> cls = AutoPairEditNameFragment.class;
            if (getChildFragmentManager().s0(cls.getSimpleName()) == null) {
                AutoPairEditNameFragment C3 = AutoPairEditNameFragment.C3(set);
                C3.D3(new n0(this));
                C3.show(getChildFragmentManager(), cls.getSimpleName());
            }
        }
    }

    /* access modifiers changed from: private */
    public void v6(List<IotClientBean> list) {
        ArrayList arrayList;
        if (this.f74792w.l2()) {
            if (list == null) {
                arrayList = new ArrayList();
            }
            Q3(R.id.smart_guide_fcv, arrayList.isEmpty());
            Q3(R.id.smart_client_fcv, !arrayList.isEmpty());
        }
    }

    private List<Integer> w3() {
        if (this.f74792w.U1()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f74792w.y2()) {
            arrayList.add(1);
        }
        if (this.f74792w.w2()) {
            arrayList.add(Integer.valueOf(this.f74792w.T1() ? 8 : 7));
        }
        arrayList.add(16);
        if (this.f74792w.f2()) {
            arrayList.add(17);
        }
        return arrayList.size() >= 2 ? arrayList.subList(0, 2) : Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(ClientBean clientBean, androidx.appcompat.app.c cVar) {
        ((TextView) cVar.findViewById(R.id.new_device_tv)).setText(getString(R.string.dashboard_new_device_joined_block_tip));
        ((ImageView) cVar.findViewById(R.id.new_device_iv)).setImageResource(com.tplink.tpm5.util.extensions.b.q(clientBean.getClientType()));
        ((TextView) cVar.findViewById(R.id.new_device_name_tv)).setText(clientBean.getName());
        ((TextView) cVar.findViewById(R.id.new_device_mac_tv)).setText(clientBean.getMac());
    }

    private void w5(AutoUpdateContent autoUpdateContent) {
        int i10;
        int i11;
        if (getContext() != null && autoUpdateContent != null) {
            if (autoUpdateContent.isSuccess()) {
                P5(autoUpdateContent);
                return;
            }
            androidx.appcompat.app.c cVar = this.f74786q.get(f74773b2);
            if (cVar == null) {
                AutoUpdateBean autoUpdateBean = this.f74792w.A0().f() != null ? (AutoUpdateBean) this.f74792w.A0().f().c() : null;
                if (autoUpdateBean == null || autoUpdateBean.getTimeBegin() == null || autoUpdateBean.getTimeEnd() == null) {
                    i11 = 180;
                    i10 = 300;
                } else {
                    i11 = autoUpdateBean.getTimeBegin().intValue();
                    i10 = autoUpdateBean.getTimeEnd().intValue();
                }
                View inflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_firmware_auto_update_failed, (ViewGroup) null);
                ((TextView) inflate.findViewById(R.id.new_content_tv)).setText(jk.a.I(getContext(), i11 / 60) + " - " + jk.a.I(getContext(), i10 / 60));
                cVar = com.tplink.design.extentions.f.o(new x2.b(getContext()).M(inflate).d(false), new f1(this));
                cVar.setOnDismissListener(new g1(this));
                this.f74786q.put(f74773b2, cVar);
            }
            sk.c.k().u(a.b.G, a.C0470a.A4);
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public void w6(com.tplink.apps.extensions.resource.k<VoiceMailUnreadListResult> kVar) {
        VoiceMailUnreadListResult c10 = kVar != null ? kVar.c() : null;
        Q3(R.id.voice_mail_fcv, (c10 == null || c10.getVoiceMailList() == null || c10.getVoiceMailList().isEmpty()) ? false : true);
    }

    private androidx.activity.result.g<Intent> x3() {
        return registerForActivityResult(new b.n(), new d2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(DialogInterface dialogInterface) {
        this.f74786q.remove(f74780w2);
        this.f74792w.W3();
        this.f74792w.E3();
    }

    private SpannableString y3(String str, Integer num, Integer num2, Integer num3) {
        String str2 = str + " %s";
        String string = getString(R.string.common_go_to_settings);
        int indexOf = str2.indexOf("%s");
        SpannableString spannableString = new SpannableString(String.format(str2, new Object[]{string}));
        spannableString.setSpan(new g(ik.b.c(requireContext(), nk.b.t(this)), ik.b.c(requireContext(), nk.b.w(this)), true, num2, num, num3), indexOf, string.length() + indexOf, 33);
        return spannableString;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(View view) {
        B3();
    }

    private void y5(String str) {
        if (isAdded()) {
            Class<AvsGuideFragment> cls = AvsGuideFragment.class;
            AvsGuideFragment avsGuideFragment = (AvsGuideFragment) getChildFragmentManager().s0(cls.getName());
            if (str != null) {
                if (avsGuideFragment == null) {
                    AvsGuideFragment avsGuideFragment2 = new AvsGuideFragment();
                    avsGuideFragment2.z3(new v0(this, str));
                    avsGuideFragment2.show(getChildFragmentManager(), cls.getName());
                }
            } else if (avsGuideFragment != null) {
                avsGuideFragment.dismissAllowingStateLoss();
            }
        }
    }

    private String z3(Integer num, Integer num2, Integer num3) {
        int i10 = num != null ? 1 : 0;
        if (num2 != null) {
            i10++;
        }
        if (num3 != null) {
            i10++;
        }
        if (i10 == 1) {
            if (num != null) {
                return getString(R.string.wireless_channel_width_down_tip_single, getString(R.string.wireless_band_2_4), String.valueOf(num));
            }
            Object[] objArr = new Object[2];
            if (num2 != null) {
                objArr[0] = getString(R.string.wireless_band_6);
                objArr[1] = String.valueOf(num2);
                return getString(R.string.wireless_channel_width_down_tip_single, objArr);
            }
            objArr[0] = getString(R.string.wireless_band_5);
            objArr[1] = String.valueOf(num3);
            return getString(R.string.wireless_channel_width_down_tip_single, objArr);
        } else if (i10 == 2) {
            if (num == null) {
                return getString(R.string.wireless_channel_width_down_tip_double, getString(R.string.wireless_band_5), String.valueOf(num3), getString(R.string.wireless_band_6), String.valueOf(num2));
            } else if (num2 == null) {
                return getString(R.string.wireless_channel_width_down_tip_double, getString(R.string.wireless_band_2_4), String.valueOf(num), getString(R.string.wireless_band_5), String.valueOf(num3));
            } else {
                return getString(R.string.wireless_channel_width_down_tip_double, getString(R.string.wireless_band_2_4), String.valueOf(num), getString(R.string.wireless_band_6), String.valueOf(num2));
            }
        } else if (i10 != 3) {
            return null;
        } else {
            return getString(R.string.wireless_channel_width_down_tip_all, String.valueOf(num), String.valueOf(num3), String.valueOf(num2));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(View view) {
        B3();
    }

    private void z5(String str) {
        if (getContext() != null) {
            if (str != null) {
                I5(M3, com.tplink.tpm5.util.spannable.d.H().p(getContext(), R.string.update_avs_tip, getString(R.string.update_enable_now_tip), true, nk.b.t(this), nk.b.w(this), new s2(this)));
                ((Snackbar) this.G.f9453b).u(new e());
                return;
            }
            q3(M3);
        }
    }

    /* access modifiers changed from: package-private */
    public void a6(String str, String str2, String str3, String str4) {
        if (getContext() != null) {
            new x2.b(requireContext()).n(getString(R.string.home_care_refuse_request_today_content, str2, str2)).r(R.string.common_cancel, new k2()).B(R.string.decline_all_requests, new l2(this, str, str3, str4)).O();
        }
    }

    public void f1() {
        this.f74792w.f4();
        this.f74794y.y();
    }

    public void g1() {
        super.g1();
        j1(this.f74791v.f80518t.f81576g);
        this.f74792w.C3();
        this.f74792w.x0();
        if (S0()) {
            p3();
            o5();
            this.f74792w.B3();
            return;
        }
        this.f74792w.D3(2);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f74792w = (s1) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(s1.class);
        this.f74793x = (d1) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(d1.class);
        this.f74794y = (q) new w0((a1) requireParentFragment(), (w0.b) new com.tplink.tpm5.component.core.i(requireParentFragment())).a(q.class);
        this.f74795z = (com.tplink.tpm5.component.network.scaffold.viewmodel.h) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(com.tplink.tpm5.component.network.scaffold.viewmodel.h.class);
        l6();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o3 */
    public ad q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ad d10 = ad.d(layoutInflater, viewGroup, false);
        this.f74791v = d10;
        d10.f80518t.f81576g.setNavigationContentDescription((CharSequence) getString(R.string.sidebar_app_settings));
        this.f74791v.f80517s.P(new j0(this));
        this.f74791v.f80514p.setLayoutManager(com.tplink.design.util.accessibility.g.E(requireContext()) ? new GridLayoutManager(getContext(), 1) : new GridLayoutManager(getContext(), 2));
        ToolsAdapter toolsAdapter = new ToolsAdapter();
        this.f74790u = toolsAdapter;
        this.f74791v.f80514p.setAdapter(toolsAdapter);
        this.f74790u.o(new k0(this));
        this.f74791v.f80506h.setOnClickListener(new l0(this));
        com.tplink.design.util.accessibility.g.g(this.f74791v.f80506h).g();
        com.tplink.libtpinappmessaging.core.h.b0().H(IAMPageId.PAGE_HOME, this.f74791v.f80504f);
        return this.f74791v;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.menu_dashboard_network, menu);
        MenuItem findItem = menu.findItem(R.id.menu_message);
        this.f74788s = findItem;
        findItem.setTitle("");
        q6();
    }

    public void onDestroyView() {
        for (Map.Entry next : this.f74786q.entrySet()) {
            if (next.getValue() != null) {
                ((androidx.appcompat.app.c) next.getValue()).dismiss();
            }
        }
        this.f74786q.clear();
        super.onDestroyView();
        d1 d1Var = this.f74793x;
        if (d1Var != null) {
            d1Var.V(this);
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        this.f74793x.W((Integer) null);
        if (menuItem.getItemId() == R.id.menu_message) {
            sk.c.k().v("CategoryNetwork", "ActionClick", a.c.V3);
            this.f74789t = false;
            this.f74792w.r0();
            menuItem.setIcon(R.drawable.mp_svg_nav_message);
            startActivity(new Intent(getActivity(), MessageCenterActivity.class));
            return true;
        } else if (menuItem.getItemId() == R.id.menu_add) {
            q5();
            sk.c.k().v("CategoryNetwork", "ActionClick", a.c.W3);
            return true;
        } else {
            if (menuItem.getItemId() == 16908332) {
                sk.c.k().v("CategoryNetwork", "ActionClick", a.c.X3);
            }
            return super.onOptionsItemSelected(menuItem);
        }
    }

    public void x5(List<AutomationTaskBean> list) {
        if (getContext() == null || list == null || list.isEmpty()) {
            androidx.appcompat.app.c remove = this.f74786q.remove(V1);
            if (remove != null) {
                remove.dismiss();
            }
        } else if (this.f74786q.get(V1) == null) {
            this.f74786q.put(V1, com.tplink.design.extentions.f.o(new x2.b(getContext()).m(R.string.m6_automation_repeat_task_tip).B(R.string.m6_message_center_infinite_automation_view, new a3(this, list)).r(R.string.quicksetup_signal_ignore, (DialogInterface.OnClickListener) null).y(new b3(this)).d(false).L(R.layout.layout_message_auto_infinite_list), new c3(this, list)));
        }
    }
}
