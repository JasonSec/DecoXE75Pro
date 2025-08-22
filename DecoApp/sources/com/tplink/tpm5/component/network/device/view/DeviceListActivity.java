package com.tplink.tpm5.component.network.device.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.extentions.f;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.DeviceTopologyAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.configbackup.view.DeleteNetworkBackupFragment;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkType;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.WanPortType;
import com.tplink.tpm5.component.more.fixedwanport.view.AutoWanPortActivity;
import com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshActivity;
import com.tplink.tpm5.component.more.internetbackup.view.InternetBackupActivity;
import com.tplink.tpm5.component.more.internetbackup.view.InternetBackupModeActivity;
import com.tplink.tpm5.component.more.pin.repository.bo.SimStatus;
import com.tplink.tpm5.component.more.workingmode.view.BackupActivity;
import com.tplink.tpm5.component.network.device.adapter.f0;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.view.DeleteNetworkTipFragment;
import com.tplink.tpm5.component.network.device.viewmodel.DeviceTopologyHelper;
import com.tplink.tpm5.component.network.device.viewmodel.x2;
import com.tplink.tpm5.component.network.scaffold.viewmodel.s1;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.h2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.d1;

public class DeviceListActivity extends BaseActivity {
    private static final String E4 = "new_gateway_id";
    private static final String M3 = "is_set_gateway";
    private static final String M4 = "is_working_mode_reboot";
    private static final String S4 = "working_mode_reboot_time";
    private sb.c E3;
    private final g<Intent> O2 = u3();
    /* access modifiers changed from: private */
    public h2 Q;
    /* access modifiers changed from: private */
    public x2 S;
    private int V1 = 0;
    private int V2 = -1;
    private boolean W = false;
    boolean X = false;
    private g<Intent> Y;
    private f0 Z;

    /* renamed from: b1  reason: collision with root package name */
    private final List<String> f73399b1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private boolean f73400b2 = false;

    /* renamed from: i1  reason: collision with root package name */
    private int f73401i1 = 1;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f73402i2 = true;

    /* renamed from: v1  reason: collision with root package name */
    private FragmentManager f73403v1;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public AppBarStateChangeListener.State f73404v2 = AppBarStateChangeListener.State.EXPANDED;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f73405w2 = false;

    /* renamed from: w3  reason: collision with root package name */
    private int f73406w3 = 1;

    /* renamed from: x1  reason: collision with root package name */
    private lj.a f73407x1;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f73408x2 = false;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public MenuItem f73409y1;

    /* renamed from: y2  reason: collision with root package name */
    private QsMasterResult f73410y2 = null;

    class a implements f0.a {
        a() {
        }

        public void a(View view) {
            DeviceListActivity.this.z3((DeviceInfoItem) view.getTag());
        }

        public void b(DeviceInfoItem deviceInfoItem) {
            if (deviceInfoItem != null) {
                DeviceListActivity.this.S.L(deviceInfoItem.getDeviceId(), deviceInfoItem.getDeviceMac());
            }
        }
    }

    class b implements DeleteNetworkBackupFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f73413a;

        b(androidx.appcompat.app.c cVar) {
            this.f73413a = cVar;
        }

        public void a(boolean z10) {
            DeviceListActivity deviceListActivity = DeviceListActivity.this;
            deviceListActivity.X = !z10;
            deviceListActivity.A4(this.f73413a);
        }

        public void onDismiss() {
            DeviceListActivity.this.S.T2(false);
            DeviceListActivity.this.S.P2();
        }
    }

    class c implements DeleteNetworkTipFragment.a {
        c() {
        }

        public void a() {
            DeviceListActivity.this.S.N();
        }

        public void b() {
            DeviceListActivity.this.A3();
        }
    }

    /* access modifiers changed from: private */
    public void A3() {
        if (!this.S.X1()) {
            M4();
        } else if (!this.S.F1()) {
            P4();
        } else if (this.S.a2()) {
            R4();
        } else {
            MeshOnboardingAttachmentBean a12 = this.S.a1();
            MeshOnboardingActivity.H2(this, this.O2, a12.getOnboardingDeviceModel(), a12);
        }
    }

    /* access modifiers changed from: private */
    public void A4(androidx.appcompat.app.c cVar) {
        cVar.dismiss();
        DeleteNetworkTipFragment O22 = DeleteNetworkTipFragment.O2(this.S.G1(), this.S.X1());
        O22.P2(new c());
        O22.show(B0(), DeleteNetworkTipFragment.class.getName());
    }

    private void B3() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(32768);
        startActivity(intent);
        p.t().o0(a.d.f59606u);
    }

    /* access modifiers changed from: private */
    public void B4(DeviceInfoItem deviceInfoItem) {
        if (deviceInfoItem.getMoreDeviceItemList() == null) {
            z3(deviceInfoItem);
        } else {
            K4(deviceInfoItem.getMoreDeviceItemList());
        }
    }

    private void C3() {
        Intent intent = new Intent(this, MainActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, this.f73405w2);
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, this.f73408x2);
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f73410y2);
        intent.putExtras(bundle);
        startActivity(intent);
        finish();
    }

    private void C4(lj.a aVar, int i10) {
        x4(aVar, i10);
    }

    private void D3(Intent intent) {
        if (intent != null) {
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g)) {
                this.f73408x2 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f)) {
                this.f73405w2 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h)) {
                this.f73410y2 = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            }
            d.g(this, this.O2, this.f73410y2, !intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false));
        }
    }

    private void D4() {
        this.S.S2(true);
        sk.c.k().v(a.b.f59274e, a.C0470a.f59248y, "list");
        this.S.R2(this.f73399b1);
        this.Q.f82284x.setText(R.string.common_show_map);
        this.Q.f82284x.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.svg_network_map, 0, 0, 0);
        this.Q.f82277q.setVisibility(0);
        this.Q.f82268h.setVisibility(8);
        this.Q.f82272l.setVisibility(8);
        this.Q.f82283w.setBackground((Drawable) null);
    }

    private void E3(Intent intent) {
        if (intent != null) {
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g)) {
                this.f73408x2 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f)) {
                this.f73405w2 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h)) {
                this.f73410y2 = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            }
        }
        C3();
    }

    private void E4() {
        sk.c.k().v(a.b.f59274e, a.C0470a.f59248y, a.c.f59462w);
        this.S.S2(false);
        this.S.V2();
        this.Q.f82262b.setExpanded(true);
        this.Q.f82277q.setVisibility(8);
        this.Q.f82268h.setVisibility(0);
        w4();
        this.Q.f82284x.setText(R.string.common_show_list);
        this.Q.f82284x.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.svg_network_list, 0, 0, 0);
        if (this.f73401i1 > 3) {
            this.Q.f82272l.setVisibility(0);
        } else {
            this.Q.f82272l.setVisibility(8);
        }
        this.Q.f82283w.setBackgroundResource(R.drawable.bitmap_topology_bg);
    }

    private void F3() {
        if (this.S.a2()) {
            Q4();
            sk.c.k().u("CategoryEcoMode", a.C0470a.f59148j4);
            return;
        }
        y4();
    }

    private void F4() {
        f.o(new x2.b(this).L(R.layout.layout_device_menu_dialog), new n2(this));
    }

    private void G3(lj.a aVar, int i10, Bundle bundle) {
        Fragment fragment;
        if (aVar.c()) {
            fragment = this.f73403v1.G0().a(getClassLoader(), NetworkSpeedFragment.class.getName());
            if (this.S.E1() && !P3(aVar)) {
                g3(i10);
            }
        } else {
            bundle.putSerializable(DeviceStatusFragment.f73444u, this.S.t0(EnumDeviceInternetErrorType.INTERNET_WELL, i10));
            fragment = this.f73403v1.G0().a(getClassLoader(), DeviceStatusFragment.class.getName());
        }
        if (this.f73400b2) {
            j3();
        }
        u4(i10, ld.b.t(aVar.a()), bundle, fragment);
    }

    /* access modifiers changed from: private */
    public void G4(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        com.tplink.design.dialog.b.d();
        if (num.intValue() != 1) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra(M4, true);
            intent.putExtra(S4, num);
            intent.addFlags(67108864);
            startActivity(intent);
            return;
        }
        nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
    }

    private void H3() {
        Class cls;
        if (this.S.V1()) {
            cls = InternetBackupModeActivity.class;
        } else if (this.S.R1()) {
            cls = InternetBackupActivity.class;
        } else if (this.S.O1()) {
            cls = HybridMeshActivity.class;
        } else {
            if (this.S.y1()) {
                cls = BackupActivity.class;
            }
            sk.c.k().v(a.b.f59270c1, a.C0470a.A5, new InternetBackupAnalysisBean(InternetBackupAnalysisBean.ENTRANCE_TROUBLE_SHOOTING).toString());
        }
        K1(cls);
        sk.c.k().v(a.b.f59270c1, a.C0470a.A5, new InternetBackupAnalysisBean(InternetBackupAnalysisBean.ENTRANCE_TROUBLE_SHOOTING).toString());
    }

    /* access modifiers changed from: private */
    public void H4(boolean z10) {
        new x2.b(this).J(R.string.device_isp_status_bind_failed_title).m(R.string.device_isp_status_bind_failed_message).r(R.string.common_ok, new p2(this, z10)).O();
    }

    private void I3(GenericNetwork genericNetwork, GenericDevice genericDevice, String str, int i10, int i11, GenericDevice genericDevice2) {
        if (this.f73400b2) {
            str = getString(R.string.wifi_schedule_device_title);
        }
        X4();
        J3(i10);
        if (!this.S.t1() || this.V1 == 2) {
            this.Q.f82281u.setText(str);
            this.Q.f82280t.setVisibility(8);
            this.Q.f82279s.setVisibility(8);
        }
        int i12 = this.V1;
        if ((i12 == 1 || i12 == 4) && genericDevice2 != null) {
            x4((this.S.B1() || genericDevice2.hasTmpData() || genericDevice2.hasCloudData()) ? new lj.a(genericDevice2, this.V1, true) : new lj.a(genericDevice2, this.V1), i11);
        } else {
            C4((this.S.B1() || genericDevice.hasTmpData() || genericDevice.hasCloudData()) ? new lj.a(genericDevice, this.V1, true) : new lj.a(genericDevice, this.V1), i11);
        }
        genericNetwork.j();
        d5(i11, genericNetwork.j().size());
    }

    private void I4() {
        int i10 = 0;
        this.Q.f82273m.setVisibility(0);
        this.Q.f82274n.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.internet_backup_internet_access_via_hotspot_tip, getString(this.S.V1() ? R.string.internet_backup_hotspot_backup_title : R.string.internet_backup_title), true, nk.b.h(this), nk.b.h(this), new o2(this)));
        TextView textView = this.Q.f82275o;
        if (!this.S.J1()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        this.S.Y2();
    }

    private void J3(int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        if (this.V1 == 2 && i10 == 1) {
            tPTwoLineItemView = this.Q.f82267g;
            i11 = 0;
        } else {
            tPTwoLineItemView = this.Q.f82267g;
            i11 = 8;
        }
        tPTwoLineItemView.setVisibility(i11);
    }

    /* access modifiers changed from: private */
    public void J4(CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        String str;
        TextView textView;
        if (cpeInternetBriefInfoBean != null && this.S.t1()) {
            if (this.V1 != 3) {
                this.Q.f82268h.o0(cpeInternetBriefInfoBean.isCpeSignalWeak());
                this.Z.A(cpeInternetBriefInfoBean.isCpeSignalWeak());
            }
            if (this.V1 != 2) {
                if (SimStatus.NO_SIM.equals(cpeInternetBriefInfoBean.getSimStatus()) || SimStatus.PIN_LOCK.equals(cpeInternetBriefInfoBean.getSimStatus()) || SimStatus.PUK_LOCK.equals(cpeInternetBriefInfoBean.getSimStatus()) || "blocked".equals(cpeInternetBriefInfoBean.getSimStatus()) || this.V1 == 3) {
                    this.Q.f82281u.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.svg_network_error, 0, 0, 0);
                    this.Q.f82281u.setText(R.string.no_internet_connection);
                    this.Q.f82279s.setVisibility(8);
                    this.Q.f82280t.setVisibility(8);
                    return;
                }
                boolean z10 = true;
                if (cpeInternetBriefInfoBean.getOperator() == null || cpeInternetBriefInfoBean.getOperator().getAlphaShort() == null) {
                    textView = this.Q.f82281u;
                    str = getString(R.string.common_no_info);
                } else {
                    textView = this.Q.f82281u;
                    str = getString(R.string.common_brackets_placeholder_format, new Object[]{cpeInternetBriefInfoBean.getOperator().getAlphaShort(), t3(cpeInternetBriefInfoBean.getNetworkType())});
                }
                textView.setText(str);
                if (!SimStatus.PIN_VERIFIED.equals(cpeInternetBriefInfoBean.getSimStatus()) && !SimStatus.READY.equals(cpeInternetBriefInfoBean.getSimStatus())) {
                    z10 = false;
                }
                this.Q.f82281u.setCompoundDrawablesRelativeWithIntrinsicBounds(w3("nr".equals(cpeInternetBriefInfoBean.getNetworkType()), z10), 0, 0, 0);
                this.Q.f82280t.setVisibility(0);
                if (cpeInternetBriefInfoBean.getSignalStrengthLte() == null && cpeInternetBriefInfoBean.getSignalStrengthNr() == null) {
                    this.Q.f82279s.setVisibility(8);
                    this.Q.f82280t.setText((CharSequence) null);
                    c5(cpeInternetBriefInfoBean.getSignalStrength());
                    return;
                }
                this.Q.f82279s.setVisibility(0);
                this.Q.f82280t.setText(R.string.internet_network_type_lte);
                a5(cpeInternetBriefInfoBean.getSignalStrengthLte());
                b5(cpeInternetBriefInfoBean.getSignalStrengthNr(), z10);
            }
        }
    }

    /* access modifiers changed from: private */
    public void K3(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            this.Q.f82282v.w();
        }
    }

    private void K4(List<DeviceInfoItem> list) {
        DeviceMoreFragment.P2(list, this.f73400b2).show(this.f73403v1, DeviceMoreFragment.class.getName());
    }

    private void L3() {
        T4();
        this.Q.f82282v.p0(true);
        this.Q.f82283w.post(new u2(this));
    }

    /* access modifiers changed from: private */
    public void L4(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.o(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        com.tplink.design.dialog.b.d();
        if (num.intValue() != 0) {
            nk.b.D(getString(R.string.dashboard_delete_this_network_failed), this.Q.getRoot());
            return;
        }
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("is_delete_network", true);
        intent.addFlags(67108864);
        startActivity(intent);
        finish();
    }

    private void M3() {
        this.Q.f82274n.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        this.Q.f82275o.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        this.Q.f82275o.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.internet_backup_fixed_wan_port_tip, getString(R.string.internet_backup_fixed_wan_port), true, nk.b.h(this), nk.b.h(this), new g2(this)));
    }

    private void M4() {
        new x2.b(this).m(R.string.network_no_permission_add_device).B(R.string.common_got_it_lowercase, new e2()).O();
    }

    private void N3() {
        this.S.q0();
        this.Q.f82284x.setOnClickListener(new q2(this));
        HashMap hashMap = new HashMap();
        hashMap.put(DeviceTopologyHelper.f73738l, Boolean.valueOf(this.S.B1()));
        hashMap.put(DeviceTopologyHelper.f73739m, Boolean.valueOf(this.S.T1()));
        hashMap.put(DeviceTopologyHelper.f73740n, Boolean.valueOf(this.S.b2()));
        f0 f0Var = new f0(this, new ArrayList(), this.S.u1(), hashMap);
        this.Z = f0Var;
        f0Var.setHasStableIds(true);
        this.Q.f82278r.setAdapter(this.Z);
        this.Z.u(new a());
        this.Q.f82282v.P(new r2(this));
        this.Q.f82268h.setOnClickListener(new s2(this));
        this.Q.f82272l.setOnClickListener(new t2(this));
        this.Q.f82262b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                AppBarStateChangeListener.State unused = DeviceListActivity.this.f73404v2 = state;
                if (DeviceListActivity.this.Q.f82283w.isNestedScrollingEnabled()) {
                    float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                    if (abs == 0.0f) {
                        DeviceListActivity.this.Q.f82285y.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
                        if (DeviceListActivity.this.f73409y1 != null) {
                            DeviceListActivity.this.f73409y1.setIcon(R.drawable.mp_svg_nav_more);
                        }
                    } else {
                        if (DeviceListActivity.this.f73409y1 != null) {
                            DeviceListActivity.this.f73409y1.setIcon(R.drawable.mp_svg_nav_more_surface);
                        }
                        DeviceListActivity.this.Q.f82285y.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start_surface);
                    }
                    DeviceListActivity.this.Q.f82265e.setAlpha(abs);
                    DeviceListActivity.this.Q.f82264d.setAlpha(abs);
                }
            }
        });
        M3();
        com.tplink.design.util.accessibility.g.g(this.Q.f82284x).g();
        com.tplink.design.util.accessibility.g.g(this.Q.f82281u).m(true);
    }

    private void N4() {
        x2.b bVar = new x2.b(this);
        bVar.m(R.string.dashboard_reboot_all_devices_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_reboot, new h2(this));
        bVar.O();
    }

    private boolean O3(GenericDevice genericDevice) {
        return genericDevice.isMasterDevice() || (genericDevice.getDeviceId() != null && genericDevice.getDeviceId().equals(this.S.e0()));
    }

    private void O4() {
        new x2.b(this).m(R.string.m6_device_detail_unable_remove_network_notice).r(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private boolean P3(lj.a aVar) {
        int b10 = aVar.b();
        return b10 == 4 || b10 == 1;
    }

    private void P4() {
        new x2.b(this).m(R.string.quicksetup_add_new_device_no_wireless).B(R.string.common_ok, new l1()).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            k3(b10);
        }
    }

    private void Q4() {
        new x2.b(this).m(R.string.wifi_schedule_cannot_change_network_owner).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.wifi_schedule_go_to_set, new w1(this)).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == MeshOnboardingActivity.f76511y1) {
            E3(b10);
        } else if (c10 == MeshOnboardingActivity.V1) {
            D3(b10);
        }
    }

    private void R4() {
        new x2.b(this).m(R.string.network_wifi_schedule_effect_replace_main_deco).B(R.string.wifi_schedule_go_to_set, new b2(this)).r(R.string.common_cancel, new c2()).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(View view) {
        K1(AutoWanPortActivity.class);
    }

    private void S4() {
        this.S.i0().j(this, new m1(this));
        this.S.b1().j(this, new r1(this));
        this.S.c1().j(this, new s1(this));
        this.S.o0().j(this, new t1(this));
        this.S.l0().j(this, new u1(this));
        this.S.S0().j(this, new v1(this));
        this.S.r0().j(this, new x1(this));
        this.S.s0().j(this, new y1(this));
        this.S.g0().j(this, new z1(this));
        this.S.W0().j(this, new z1(this));
        this.S.p0().j(this, new n1(this));
        this.S.o1().j(this, new o1(this));
        this.S.b0().j(this, new p1(this));
        if (this.S.I1()) {
            this.S.U0().j(this, new q1(this));
        } else {
            this.Q.f82275o.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceListActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.z1()) {
                E4();
            } else {
                D4();
            }
        }
    }

    private void T4() {
        if (this.S.z1()) {
            D4();
        } else {
            E4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(z3.f fVar) {
        this.S.P2();
    }

    /* access modifiers changed from: private */
    public void U4(GenericNetwork genericNetwork) {
        if (genericNetwork != null && this.f73404v2 == AppBarStateChangeListener.State.EXPANDED) {
            Y4(genericNetwork);
            this.W = genericNetwork.V();
            List<GenericDevice> j10 = genericNetwork.j();
            List<DeviceInfoItem> m32 = m3(j10);
            this.Q.f82268h.t0(!s1.f75099x1.equals(this.S.d0()) && !s1.f75101y1.equals(this.S.d0()));
            if (j10 != null) {
                this.Z.y(m32, this.S.u1(), this.f73400b2);
                lj.c n32 = n3(m32);
                this.f73401i1 = j10.size();
                HashMap hashMap = new HashMap();
                hashMap.put(DeviceTopologyHelper.f73738l, Boolean.valueOf(this.S.B1()));
                hashMap.put(DeviceTopologyHelper.f73739m, Boolean.valueOf(this.S.T1()));
                hashMap.put(DeviceTopologyHelper.f73740n, Boolean.valueOf(this.S.b2()));
                this.Q.f82268h.q0(n32, false, this.S.u1(), m32.size(), this.f73400b2, hashMap, m32);
                this.Q.f82265e.setAlpha(1.0f);
                this.Q.f82264d.setAlpha(1.0f);
                f3(j10);
                if (this.f73402i2) {
                    T4();
                    this.Q.f82284x.setVisibility(0);
                } else {
                    D4();
                    this.Q.f82284x.setVisibility(8);
                }
                if (this.S.s0().f() != null) {
                    this.Z.C(this.S.s0().f());
                }
                this.Q.f82283w.post(new u2(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceListActivity", "lambda$initView$2", new Object[]{view}))) {
            K1(DeviceFullScreenActivity.class);
        }
    }

    private void V4() {
        if (this.S.L1()) {
            I4();
        } else {
            W4(Boolean.TRUE.equals(this.S.b0().f()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(DialogInterface dialogInterface, int i10) {
        sk.c.k().u(a.b.f59274e, a.C0470a.C);
        this.S.O();
    }

    private void W4(boolean z10) {
        if (this.S.r1() && !this.S.W1() && z10) {
            this.Q.f82273m.setVisibility(0);
            this.Q.f82274n.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.internet_backup_use_hotspot_access_internet_tip, getString(p3()), true, nk.b.h(this), nk.b.h(this), new v2(this)));
            this.Q.f82275o.setVisibility(8);
            this.S.Y2();
        } else if (this.S.L1()) {
            I4();
        } else {
            this.Q.f82273m.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(androidx.appcompat.app.c cVar, View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceListActivity", "lambda$showDeviceMenuDialog$17", new Object[]{view}))) {
            cVar.dismiss();
            if (this.S.A1()) {
                onPageReadOnly(this.Q.getRoot());
                return;
            }
            this.Y.b(new Intent(this, DeviceSetGatewayActivity.class));
        }
    }

    private void X4() {
        this.Q.f82264d.setBackgroundResource(r3(this.V1));
        this.Q.f82264d.setAlpha(1.0f);
        this.Q.f82265e.setAlpha(1.0f);
        if (!this.S.t1()) {
            this.Q.f82281u.setCompoundDrawablesRelativeWithIntrinsicBounds(s3(this.V1), 0, 0, 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(androidx.appcompat.app.c cVar, View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceListActivity", "lambda$showDeviceMenuDialog$18", new Object[]{view}))) {
            cVar.dismiss();
            if (!this.S.X1() || this.S.A1()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                F3();
            }
        }
    }

    private void Y4(GenericNetwork genericNetwork) {
        String string;
        String str;
        GenericNetwork genericNetwork2;
        DeviceListActivity deviceListActivity;
        GenericDevice genericDevice;
        String str2;
        GenericDevice n10 = genericNetwork.n();
        if (n10 != null) {
            int i10 = 0;
            int i11 = 0;
            GenericDevice genericDevice2 = null;
            V4();
            if (s1.f75099x1.equals(this.S.d0()) || s1.f75101y1.equals(this.S.d0())) {
                string = getString(R.string.dashboard_unable_connect_deco_title);
                this.V1 = 2;
            } else if (s1.V1.equals(this.S.d0()) || s1.f75094b2.equals(this.S.d0())) {
                string = getString(R.string.dashboard_unable_find_main_deco_title);
                this.V1 = 3;
            } else if (this.S.L1()) {
                string = getString(R.string.internet_backup_internet_access_by_hotspot);
                this.V1 = 5;
            } else if (!ld.b.s0(n10) || ld.b.F0(n10)) {
                String string2 = getString(R.string.no_internet_connection);
                this.V1 = 3;
                this.Q.f82280t.setVisibility(8);
                this.Q.f82279s.setVisibility(8);
                this.f73400b2 = false;
                deviceListActivity = this;
                genericNetwork2 = genericNetwork;
                str = string2;
                i10 = 0;
                i11 = 0;
                deviceListActivity.I3(genericNetwork2, n10, str, i10, i11, genericDevice2);
            } else {
                this.f73400b2 = ld.b.G0(genericNetwork);
                List<GenericDevice> z10 = ld.b.z(genericNetwork);
                List<GenericDevice> y10 = ld.b.y(genericNetwork);
                List<GenericDevice> A = ld.b.A(genericNetwork);
                if (!z10.isEmpty()) {
                    if (z10.size() > 1) {
                        str = getString(ld.b.V(genericNetwork) ? R.string.network_easy_mesh_device_status_offline_plural : R.string.network_device_status_offline_plural, new Object[]{Integer.valueOf(z10.size())});
                    } else {
                        GenericDevice genericDevice3 = z10.get(0);
                        Z4(genericDevice3);
                        str = getString(R.string.network_device_status_offline_singular, new Object[]{getString(R.string.common_double_quotation_mark, new Object[]{genericDevice3.getDeviceNickname()})});
                    }
                    i11 = z10.size();
                    this.V1 = 2;
                    genericDevice2 = null;
                    deviceListActivity = this;
                    genericNetwork2 = genericNetwork;
                    i10 = i11;
                } else if (!y10.isEmpty()) {
                    genericDevice2 = y10.get(0);
                    String string3 = getString(R.string.network_device_status_looks_well);
                    this.V1 = 4;
                    i11 = y10.size();
                    deviceListActivity = this;
                    genericNetwork2 = genericNetwork;
                    str = string3;
                    i10 = 0;
                } else if (!A.isEmpty()) {
                    genericDevice = A.get(0);
                    str2 = getString(R.string.network_device_status_looks_well);
                    this.V1 = 1;
                    i11 = A.size();
                    deviceListActivity = this;
                    genericNetwork2 = genericNetwork;
                    genericDevice2 = genericDevice;
                } else {
                    str = getString(R.string.network_device_status_looks_well);
                    this.V1 = 0;
                    genericDevice2 = null;
                    i10 = 0;
                    deviceListActivity = this;
                    genericNetwork2 = genericNetwork;
                }
                deviceListActivity.I3(genericNetwork2, n10, str, i10, i11, genericDevice2);
            }
            this.Q.f82280t.setVisibility(8);
            this.Q.f82279s.setVisibility(8);
            this.f73400b2 = false;
            genericDevice = null;
            deviceListActivity = this;
            genericNetwork2 = genericNetwork;
            str2 = string;
            i10 = 0;
            i11 = 0;
            genericDevice2 = genericDevice;
            deviceListActivity.I3(genericNetwork2, n10, str, i10, i11, genericDevice2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(androidx.appcompat.app.c cVar, View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceListActivity", "lambda$showDeviceMenuDialog$19", new Object[]{view}))) {
            if (this.X || !this.S.v1()) {
                A4(cVar);
                return;
            }
            this.S.U2();
            this.S.V2();
            DeleteNetworkBackupFragment deleteNetworkBackupFragment = new DeleteNetworkBackupFragment();
            deleteNetworkBackupFragment.H3(new b(cVar));
            deleteNetworkBackupFragment.show(B0(), DeleteNetworkBackupFragment.class.getName());
        }
    }

    private void Z4(GenericDevice genericDevice) {
        this.Q.f82267g.getTitle().setText(genericDevice.getDeviceNickname());
        this.Q.f82267g.getContent().setText(getString(R.string.message_new_device_content_mac, new Object[]{genericDevice.getDeviceMac()}));
        this.Q.f82267g.getStartIcon().setVisibility(0);
        if (genericDevice.isAgentDevice()) {
            TPResUpdateUtils.d(this.Q.f82267g.getContext(), com.tplink.tpm5.util.extensions.b.d(genericDevice), new f2(this));
            return;
        }
        this.Q.f82267g.setStartIcon(OnboardingDeviceModel.fromCloudModelOrDefault(genericDevice.getDeviceModel()).getDeviceLargeImageResource(ld.b.d(genericDevice)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(androidx.appcompat.app.c cVar, View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceListActivity", "lambda$showDeviceMenuDialog$20", new Object[]{view}))) {
            cVar.dismiss();
            if (this.S.A1()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                N4();
            }
        }
    }

    private void a5(Integer num) {
        TextView textView;
        int i10;
        if (num == null) {
            this.Q.f82280t.setVisibility(8);
            return;
        }
        if (num.intValue() == -1) {
            textView = this.Q.f82280t;
            i10 = R.drawable.svg_signal_white_error;
        } else if (num.intValue() == 0) {
            textView = this.Q.f82280t;
            i10 = R.drawable.svg_signal_white_weak;
        } else {
            this.Q.f82280t.setCompoundDrawablesRelativeWithIntrinsicBounds(v3((num.intValue() - 1) / 20), 0, 0, 0);
            return;
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, 0, 0, 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(R.id.device_gateway_set_tv);
        TextView textView2 = (TextView) cVar.findViewById(R.id.change_owner_tv);
        int i10 = 0;
        if (textView != null) {
            textView.setVisibility((!this.S.C1() || !this.S.P1() || this.S.U1() || this.S.E1()) ? 8 : 0);
            textView.setOnClickListener(new j2(this, cVar));
        }
        if (textView2 != null) {
            if (!this.S.Y1()) {
                i10 = 8;
            }
            textView2.setVisibility(i10);
            textView2.setOnClickListener(new k2(this, cVar));
        }
        TextView textView3 = (TextView) cVar.findViewById(R.id.network_delete_tv);
        if (textView3 != null) {
            textView3.setOnClickListener(new l2(this, cVar));
        }
        TextView textView4 = (TextView) cVar.findViewById(R.id.reboot_devices_tv);
        if (textView4 != null) {
            textView4.setOnClickListener(new m2(this, cVar));
        }
    }

    private void b5(Integer num, boolean z10) {
        TextView textView;
        int i10;
        if (num == null) {
            this.Q.f82279s.setVisibility(8);
            return;
        }
        if (num.intValue() == -1) {
            textView = this.Q.f82279s;
            i10 = R.drawable.svg_signal_white_error;
        } else if (num.intValue() == 0) {
            textView = this.Q.f82279s;
            i10 = R.drawable.svg_signal_white_weak;
        } else {
            this.Q.f82279s.setCompoundDrawablesRelativeWithIntrinsicBounds(v3((num.intValue() - 1) / 20), 0, 0, 0);
            return;
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, 0, 0, 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(boolean z10, DialogInterface dialogInterface, int i10) {
        if (z10) {
            B3();
        }
    }

    private void c5(Integer num) {
        if (num == null) {
            this.Q.f82280t.setCompoundDrawablesRelativeWithIntrinsicBounds(v3(-1), 0, 0, 0);
        } else {
            this.Q.f82280t.setCompoundDrawablesRelativeWithIntrinsicBounds(v3((num.intValue() - 1) / 20), 0, 0, 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        K1(InternetBackupActivity.class);
        sk.c.k().v(a.b.f59270c1, a.C0470a.A5, new InternetBackupAnalysisBean(InternetBackupAnalysisBean.ENTRANCE_TROUBLE_SHOOTING).toString());
    }

    private void d5(int i10, int i11) {
        sk.c.k().v(a.b.f59274e, a.C0470a.f59241x, rd.b.a().z(new DeviceTopologyAnalysisBean(this.V1, i10, i11)));
    }

    private void f3(List<GenericDevice> list) {
        this.f73399b1.clear();
        for (GenericDevice next : list) {
            if (ld.b.s0(next)) {
                this.f73399b1.add(next.getDeviceId());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(DialogInterface dialogInterface, int i10) {
        sk.c.k().u(a.b.f59274e, a.C0470a.f59255z);
        this.S.O2();
    }

    private void g3(int i10) {
        Bundle bundle = new Bundle();
        x2 x2Var = this.S;
        EnumDeviceInternetErrorType enumDeviceInternetErrorType = EnumDeviceInternetErrorType.INTERNET_WELL;
        bundle.putSerializable(DeviceStatusFragment.f73444u, x2Var.t0(enumDeviceInternetErrorType, i10));
        bundle.putString(DeviceStatusFragment.f73446w, enumDeviceInternetErrorType.getName());
        Fragment a10 = this.f73403v1.G0().a(getClassLoader(), DeviceStatusFragment.class.getName());
        androidx.fragment.app.f0 u10 = this.f73403v1.u();
        a10.setArguments(bundle);
        u10.C(R.id.fragment_device_status_content2, a10);
        u10.r();
    }

    private void h3(int i10, String str) {
        androidx.fragment.app.f0 u10 = this.f73403v1.u();
        Fragment a10 = this.f73403v1.G0().a(getClassLoader(), DeviceStatusFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putString(DeviceStatusFragment.f73446w, EnumDeviceInternetErrorType.LOOP.getName());
        bundle.putSerializable(DeviceStatusFragment.f73444u, this.S.Y0(str, i10));
        a10.setArguments(bundle);
        u10.C(R.id.fragment_device_status_content2, a10);
        u10.r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(DialogInterface dialogInterface, int i10) {
        Q1("tplink://modular.platform/feature/more/ecomode/general");
    }

    private void i3(int i10, String str) {
        androidx.fragment.app.f0 u10 = this.f73403v1.u();
        Fragment a10 = this.f73403v1.G0().a(getClassLoader(), DeviceStatusFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putString(DeviceStatusFragment.f73446w, EnumDeviceInternetErrorType.INTERNET_WEAK.getName());
        bundle.putSerializable(DeviceStatusFragment.f73444u, this.S.n1(str, i10));
        a10.setArguments(bundle);
        u10.C(R.id.fragment_device_status_content2, a10);
        u10.r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(DialogInterface dialogInterface, int i10) {
        Q1("tplink://modular.platform/feature/more/ecomode/general");
        dialogInterface.dismiss();
    }

    private void j3() {
        androidx.fragment.app.f0 u10 = this.f73403v1.u();
        u10.C(R.id.fragment_wifi_schedule_content, this.f73403v1.G0().a(getClassLoader(), WifiScheduleFragment.class.getName()));
        u10.r();
    }

    private void k3(Intent intent) {
        Intent intent2 = new Intent(this, MainActivity.class);
        intent2.putExtra(M3, intent.getBooleanExtra(M3, false));
        intent2.putExtra(E4, intent.getStringExtra(E4));
        intent2.addFlags(67108864);
        startActivity(intent2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(FixedWanPortBean fixedWanPortBean) {
        TextView textView;
        int i10 = 8;
        if (fixedWanPortBean == null || WanPortType.FIXED.equals(fixedWanPortBean.getWanPortType())) {
            textView = this.Q.f82275o;
        } else {
            textView = this.Q.f82275o;
            if (this.S.L1()) {
                i10 = 0;
            }
        }
        textView.setVisibility(i10);
    }

    private List<lj.c> l3(List<DeviceInfoItem> list, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (DeviceInfoItem next : list) {
            if (!str2.equals(next.getDeviceId()) && !Objects.equals(str, next.getDeviceId())) {
                if (str2.equals(next.getParentDeviceId()) || (str.equals(str2) && (next.isGroupOffline() || next.isMasterDevice()))) {
                    arrayList.add(new lj.c(next));
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            O4();
        } else {
            z4();
        }
    }

    private List<DeviceInfoItem> m3(List<GenericDevice> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        this.f73402i2 = true;
        Map<String, Integer> m02 = this.S.m0();
        HashMap hashMap = new HashMap();
        DeviceInfoItem deviceInfoItem = null;
        DeviceInfoItem deviceInfoItem2 = null;
        boolean z10 = false;
        for (GenericDevice next : list) {
            if (!O3(next) && ld.b.q0(next) && TextUtils.isEmpty(ld.b.F(next))) {
                this.f73402i2 = false;
            }
            DeviceInfoItem deviceInfoItem3 = new DeviceInfoItem(next);
            if (m02 == null || m02.isEmpty() || next.getDeviceId() == null || !m02.containsKey(next.getDeviceId()) || m02.get(next.getDeviceId()) == null) {
                deviceInfoItem3.setClientNum(0);
            } else {
                deviceInfoItem3.setClientNum(m02.get(next.getDeviceId()).intValue());
            }
            deviceInfoItem3.setMasterDeviceId(this.S.e0());
            if (deviceInfoItem3.isReBackup()) {
                deviceInfoItem = deviceInfoItem3;
            }
            if (next.isMasterDevice()) {
                z10 = ld.b.s0(next);
            }
            if (next.isAgentDevice() && !ld.b.d0(next)) {
                deviceInfoItem2 = deviceInfoItem3;
            }
            arrayList.add(deviceInfoItem3);
            hashMap.put(deviceInfoItem3.getDeviceId(), deviceInfoItem3);
        }
        this.S.p1(deviceInfoItem, hashMap);
        if (deviceInfoItem2 != null) {
            this.S.X2(deviceInfoItem2, z10);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(Map map) {
        this.Z.z(map);
    }

    private lj.c n3(List<DeviceInfoItem> list) {
        DeviceInfoItem q32 = q3(list);
        if (this.S.V0() != null) {
            q32.setMasterDeviceOperationMode(this.S.h1());
        }
        lj.c cVar = new lj.c(q32);
        LinkedList linkedList = new LinkedList();
        linkedList.offer(cVar);
        while (!linkedList.isEmpty()) {
            lj.c cVar2 = (lj.c) linkedList.poll();
            List<lj.c> l32 = l3(list, q32.getDeviceId(), cVar2.b().getDeviceId());
            cVar2.c(l32);
            if (!l32.isEmpty()) {
                for (lj.c offer : l32) {
                    linkedList.offer(offer);
                }
            }
        }
        return cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(Map map) {
        this.Z.C(map);
    }

    private g<Intent> o3() {
        return registerForActivityResult(new b.n(), new d2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(Boolean bool) {
        if (Boolean.FALSE.equals(bool)) {
            E4();
        } else {
            D4();
        }
    }

    private int p3() {
        return this.S.V1() ? R.string.internet_backup_title : this.S.O1() ? R.string.internet_backup_hybrid_backup_title : this.S.y1() ? this.S.S1() ? R.string.working_mode_backup_lte : R.string.working_mode_backup_5g : R.string.internet_backup_title;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(k kVar) {
        if (kVar != null && kVar.j()) {
            V4();
        }
    }

    private DeviceInfoItem q3(List<DeviceInfoItem> list) {
        for (DeviceInfoItem next : list) {
            if (next.isGatewayDevice()) {
                return next;
            }
        }
        return new DeviceInfoItem(this.S.V0() == null ? new GenericDevice() : this.S.V0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(Boolean bool) {
        if (bool != null) {
            W4(bool.booleanValue());
        }
    }

    private int r3(int i10) {
        int i11;
        int i12;
        if (!(i10 == 0 || i10 == 1)) {
            if (i10 == 2) {
                i11 = R.drawable.shape_rect_disabled_network_bg;
                i12 = R.color.tpds_gray_dark_alpha_64;
            } else if (i10 != 4) {
                i11 = R.drawable.shape_rect_no_internet_bg;
                i12 = R.color.tpds_color_error_highcontrast;
            }
            if (AccessibilityManager.f58274a.l() && !this.S.Z1()) {
                this.Q.f82264d.getBackground().setTint(D1(i12));
            }
            return i11;
        }
        i11 = R.drawable.shape_rect_network_bg;
        i12 = R.color.tpds_green_2c7a80;
        this.Q.f82264d.getBackground().setTint(D1(i12));
        return i11;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(View view) {
        H3();
    }

    private int s3(int i10) {
        return (!this.f73400b2 || 3 == i10) ? (i10 == 0 || i10 == 1 || i10 == 4) ? R.drawable.svg_network_online : i10 != 5 ? R.drawable.svg_network_error : R.drawable.svg_network_online_backup : R.drawable.svg_wifi_off_24;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 s4(Drawable drawable) {
        this.Q.f82267g.setStartIcon(drawable);
        return null;
    }

    private String t3(String str) {
        return getString(NetworkType.GSM.equals(str) ? R.string.internet_network_type_gsm : NetworkType.WCDMA.equals(str) ? R.string.internet_network_type_wcdma : "lte".equals(str) ? R.string.internet_network_type_lte : NetworkType.LTE_PLUS.equals(str) ? R.string.internet_network_type_lte_plus : "nr".equals(str) ? R.string.internet_network_type_nr : R.string.wireless_encryption_none);
    }

    private void t4() {
        androidx.fragment.app.f0 u10 = this.f73403v1.u();
        Fragment r02 = this.f73403v1.r0(R.id.fragment_device_status_content2);
        if (r02 != null && r02.isAdded()) {
            u10.B(r02);
        }
        u10.r();
    }

    private g<Intent> u3() {
        return registerForActivityResult(new b.n(), new a2(this));
    }

    private void u4(int i10, EnumDeviceInternetErrorType enumDeviceInternetErrorType, Bundle bundle, Fragment fragment) {
        if (i10 != 0 && enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_WELL) {
            enumDeviceInternetErrorType = EnumDeviceInternetErrorType.INTERNET_DISCONNECTED;
            if (this.f73400b2) {
                fragment = this.f73403v1.G0().a(getClassLoader(), WifiScheduleFragment.class.getName());
            }
        }
        if (fragment != null) {
            bundle.putString(DeviceStatusFragment.f73446w, enumDeviceInternetErrorType.getName());
            fragment.setArguments(bundle);
            androidx.fragment.app.f0 u10 = this.f73403v1.u();
            u10.C(R.id.fragment_device_status_content, fragment);
            u10.r();
        }
    }

    private int v3(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? R.drawable.svg_signal_white_strong : R.drawable.svg_signal_white_medium_strong : R.drawable.svg_signal_white_medium : R.drawable.svg_signal_white_weak_medium : R.drawable.svg_signal_white_weak;
    }

    /* access modifiers changed from: private */
    public void v4() {
        if (this.f73404v2 != AppBarStateChangeListener.State.COLLAPSED && !this.S.H1()) {
            int[] iArr = {0, 0};
            int[] iArr2 = {0, 0};
            this.Q.f82277q.getLocationOnScreen(iArr);
            this.Q.f82268h.getLocationOnScreen(iArr2);
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) this.Q.f82263c.getLayoutParams();
            int i10 = 0;
            boolean z10 = iArr[1] + this.Q.f82277q.getMeasuredHeight() >= com.tplink.libtputility.platform.a.i(this) && getString(R.string.common_show_map).equals(this.Q.f82284x.getText().toString());
            boolean z11 = getString(R.string.common_show_list).equals(this.Q.f82284x.getText().toString()) && iArr2[1] + this.Q.f82268h.getMeasuredHeight() >= com.tplink.libtputility.platform.a.i(this);
            if (z10 || z11) {
                this.Q.f82283w.setNestedScrollingEnabled(true);
                i10 = 19;
            } else {
                this.Q.f82283w.setNestedScrollingEnabled(false);
            }
            layoutParams.h(i10);
            this.Q.f82263c.setLayoutParams(layoutParams);
        }
    }

    private int w3(boolean z10, boolean z11) {
        return z11 ? z10 ? OnboardingDeviceModel.fromCloudModelOrDefault(this.S.Z0()).isNrLightColorPurple(this.S.n0()) ? R.drawable.svg_network_online_purple : R.drawable.svg_network_online_surface : R.drawable.svg_network_online : R.drawable.svg_network_error;
    }

    private void w4() {
        DeviceDetailTopologyView deviceDetailTopologyView = this.Q.f82268h;
        if (deviceDetailTopologyView != null && deviceDetailTopologyView.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = this.Q.f82268h.getLayoutParams();
            int f10 = com.tplink.libtputility.platform.a.f(this);
            int g10 = com.tplink.libtputility.platform.a.g(this);
            int i10 = layoutParams.height;
            if (i10 < g10) {
                int i11 = this.V2;
                if (i11 == -1) {
                    float f11 = (float) g10;
                    f10 = (int) (f11 * (f11 / ((float) f10)));
                } else {
                    f10 = (int) (((float) g10) * (((float) i11) / ((float) this.f73406w3)));
                }
            }
            if (i10 < f10) {
                layoutParams.height = f10;
            }
            this.V2 = com.tplink.libtputility.platform.a.f(this);
            this.f73406w3 = com.tplink.libtputility.platform.a.g(this);
            this.Q.f82268h.setLayoutParams(layoutParams);
            this.Q.f82268h.requestLayout();
        }
    }

    private int x3(int i10) {
        return i10 <= 1 ? com.tplink.libtputility.platform.a.b(this, 400.0f) : com.tplink.libtputility.platform.a.f(this);
    }

    private void x4(lj.a aVar, int i10) {
        lj.a aVar2 = this.f73407x1;
        if (aVar2 == null || !aVar2.equals(aVar)) {
            this.f73407x1 = aVar;
            GenericDevice a10 = aVar.a();
            int b10 = aVar.b();
            EnumDeviceInternetErrorType t10 = ld.b.t(a10);
            if (b10 == 4) {
                t10 = EnumDeviceInternetErrorType.LOOP;
                h3(i10, a10.getDeviceNickname());
            } else if (b10 == 1) {
                t10 = EnumDeviceInternetErrorType.INTERNET_WEAK;
                i3(i10, a10.getDeviceNickname());
            } else {
                t4();
            }
            Bundle bundle = new Bundle();
            bundle.putString("device_id", a10.getDeviceId());
            Class<DeviceStatusFragment> cls = DeviceStatusFragment.class;
            if (s1.f75099x1.equals(this.S.d0())) {
                bundle.putSerializable(DeviceStatusFragment.f73444u, this.S.e1());
                u4(i10, EnumDeviceInternetErrorType.INTERNET_WEAK, bundle, this.f73403v1.G0().a(getClassLoader(), cls.getName()));
            } else if (s1.f75101y1.equals(this.S.d0())) {
                bundle.putSerializable(DeviceStatusFragment.f73444u, this.S.f1());
                u4(i10, EnumDeviceInternetErrorType.INTERNET_WEAK, bundle, this.f73403v1.G0().a(getClassLoader(), cls.getName()));
            } else if (s1.V1.equals(this.S.d0()) || s1.f75094b2.equals(this.S.d0())) {
                bundle.putSerializable(DeviceStatusFragment.f73444u, this.S.d1());
                u4(i10, EnumDeviceInternetErrorType.INTERNET_WEAK, bundle, this.f73403v1.G0().a(getClassLoader(), cls.getName()));
            } else if (this.S.L1()) {
                bundle.putSerializable(DeviceStatusFragment.f73444u, this.S.t0(t10, i10));
                u4(i10, t10, bundle, this.f73403v1.G0().a(getClassLoader(), cls.getName()));
            } else if (ld.b.F0(a10)) {
                bundle.putSerializable(DeviceStatusFragment.f73444u, this.S.l1());
                u4(i10, t10, bundle, this.f73403v1.G0().a(getClassLoader(), cls.getName()));
            } else if ((ld.b.s0(a10) || ld.b.x0(a10)) && b10 != 2) {
                G3(aVar, i10, bundle);
            } else if (!EnumDeviceInternetErrorType.LOOP.equals(t10) && !EnumDeviceInternetErrorType.isNetworkStatusWeak(t10)) {
                bundle.putSerializable(DeviceStatusFragment.f73444u, this.S.t0(t10, i10));
                u4(i10, t10, bundle, this.f73403v1.G0().a(getClassLoader(), cls.getName()));
            }
        }
    }

    private int y3(lj.c cVar) {
        int i10 = 0;
        if (cVar == null || cVar.b() == null || cVar.a() == null || cVar.a().isEmpty()) {
            return 0;
        }
        for (lj.c y32 : cVar.a()) {
            i10 = Math.max(i10, y3(y32));
        }
        return i10 + 1;
    }

    private void y4() {
        FragmentManager fragmentManager = this.f73403v1;
        Class<DeviceOwnershipTransferFragment> cls = DeviceOwnershipTransferFragment.class;
        ((DeviceOwnershipTransferFragment) fragmentManager.G0().a(getClassLoader(), cls.getName())).show(fragmentManager, cls.getName());
    }

    /* access modifiers changed from: private */
    public void z3(DeviceInfoItem deviceInfoItem) {
        Intent intent = new Intent(this, DeviceDetailActivity.class);
        intent.putExtra("device_id", deviceInfoItem.getDeviceId());
        startActivity(intent);
    }

    private void z4() {
        new x2.b(this, 2132017987).m(this.W ? R.string.dashboard_delete_this_network_message : R.string.managers_remove_user_notice).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_delete, new i2(this)).O();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (x2) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(x2.class);
        N3();
        L3();
        this.S.N2();
        this.S.f0();
        S4();
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        w4();
    }

    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.mp_menu_more, menu);
        MenuItem findItem = menu.findItem(R.id.common_option_more);
        this.f73409y1 = findItem;
        findItem.setIcon(R.drawable.mp_svg_nav_more_surface);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_option_more) {
            return super.onOptionsItemSelected(menuItem);
        }
        F4();
        return true;
    }

    public void onPause() {
        this.S.U2();
        this.S.V2();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        this.S.T2(false);
        this.S.P2();
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
        if (com.tplink.tpm5.util.talkback.b.a(this) && view != null) {
            ExtensionsKt.c0(view);
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        this.Q = h2.c(getLayoutInflater());
        this.Y = o3();
        this.f73403v1 = B0();
        setContentView((View) this.Q.getRoot());
    }
}
