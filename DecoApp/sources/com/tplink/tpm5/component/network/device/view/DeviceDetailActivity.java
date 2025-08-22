package com.tplink.tpm5.component.network.device.view;

import android.animation.ObjectAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.d0;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.feature.smart.management.client.view.SmartClientDetailActivity;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.configbackup.view.DeleteNetworkBackupFragment;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.easymesh.view.EasyMeshActivity;
import com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshActivity;
import com.tplink.tpm5.component.more.internetbackup.view.InternetBackupActivity;
import com.tplink.tpm5.component.more.internetbackup.view.InternetBackupModeActivity;
import com.tplink.tpm5.component.more.wireless.view.BandwidthSwitchDownCaFragment;
import com.tplink.tpm5.component.more.workingmode.view.BackupActivity;
import com.tplink.tpm5.component.network.client.adapter.u1;
import com.tplink.tpm5.component.network.client.view.ClientDetailActivity;
import com.tplink.tpm5.component.network.device.adapter.b;
import com.tplink.tpm5.component.network.device.adapter.g;
import com.tplink.tpm5.component.network.device.adapter.h;
import com.tplink.tpm5.component.network.device.adapter.k;
import com.tplink.tpm5.component.network.device.adapter.n;
import com.tplink.tpm5.component.network.device.adapter.s;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusBean;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage;
import com.tplink.tpm5.component.network.device.viewmodel.f1;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.network.scaffold.viewmodel.s1;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.e2;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import nj.e;
import sb.c;
import sb.d;
import z3.f;

public class DeviceDetailActivity extends BaseActivity {
    private static final String P9 = "is_set_gateway";
    public static final String S7 = "device_id";

    /* renamed from: ad  reason: collision with root package name */
    private static final long f73295ad = 5;

    /* renamed from: cc  reason: collision with root package name */
    private static final String f73296cc = "is_working_mode_reboot";

    /* renamed from: dc  reason: collision with root package name */
    private static final String f73297dc = "working_mode_reboot_time";

    /* renamed from: pc  reason: collision with root package name */
    private static final String f73298pc = "reboot_time";

    /* renamed from: sa  reason: collision with root package name */
    private static final String f73299sa = "new_gateway_id";
    private n E3;
    private s E4;
    private b G5;
    private h G6;
    private k M3;
    private s M4;
    private g M5;
    private Button O2 = null;
    private c P7;
    /* access modifiers changed from: private */
    public f1 Q;
    /* access modifiers changed from: private */
    public e2 S;
    private g S4;
    private boolean V1 = false;
    private long V2 = 5;
    private String W;
    private int X = 0;
    private boolean Y;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f73300b1 = false;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public boolean f73301b2 = false;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public GenericDevice f73302i1 = null;

    /* renamed from: i2  reason: collision with root package name */
    private int f73303i2 = 0;

    /* renamed from: v1  reason: collision with root package name */
    private GenericDevice f73304v1 = null;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public MenuItem f73305v2;

    /* renamed from: w2  reason: collision with root package name */
    private FragmentManager f73306w2;

    /* renamed from: w3  reason: collision with root package name */
    private Integer f73307w3 = null;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f73308x1 = false;

    /* renamed from: x2  reason: collision with root package name */
    private androidx.activity.result.g<Intent> f73309x2;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f73310y1 = false;

    /* renamed from: y2  reason: collision with root package name */
    private Runnable f73311y2;

    class a implements DeleteNetworkBackupFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f73313a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f73314b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f73315c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f73316d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f73317e;

        a(int i10, boolean z10, boolean z11, boolean z12, boolean z13) {
            this.f73313a = i10;
            this.f73314b = z10;
            this.f73315c = z11;
            this.f73316d = z12;
            this.f73317e = z13;
        }

        public void a(boolean z10) {
            boolean unused = DeviceDetailActivity.this.f73301b2 = !z10;
            DeviceDetailActivity.this.V4(this.f73313a, this.f73314b, this.f73315c, this.f73316d, this.f73317e);
        }

        public void onDismiss() {
            DeviceDetailActivity.this.Q.q4();
            DeviceDetailActivity.this.Q.f4(true);
        }
    }

    private void A3() {
        Intent intent = new Intent(this, DeviceSignalSourceActivity.class);
        intent.putExtra("device_id", this.Q.R0());
        String f10 = this.Q.N1().f();
        if (!xd.b.i(f10)) {
            intent.putExtra("current_signal_source", f10);
        }
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A4(View view) {
        I3();
    }

    private void B3() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(32768);
        startActivity(intent);
        p.t().o0(a.d.f59600t);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B4(View view) {
        if (this.P7 == null) {
            this.P7 = new c();
        }
        if (!this.P7.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceDetailActivity", "lambda$updateSignalSourceView$26", new Object[]{view}))) {
            new BandwidthSwitchDownCaFragment().show(B0(), BandwidthSwitchDownCaFragment.class.getName());
        }
    }

    private void C3(Integer num) {
        GenericDevice genericDevice = this.f73302i1;
        if (genericDevice != null && this.f73304v1 != null) {
            if (genericDevice.getDeviceId().equals(this.f73304v1.getDeviceId())) {
                this.f73300b1 = false;
                Intent intent = new Intent(this, MainActivity.class);
                intent.putExtra(f73296cc, true);
                intent.putExtra(f73297dc, num);
                intent.addFlags(67108864);
                startActivity(intent);
                finish();
                return;
            }
            Intent intent2 = new Intent(this, DeviceRebootActivity.class);
            intent2.putExtra(f73298pc, num);
            startActivity(intent2);
        }
    }

    private void C4() {
        f0 u10 = this.f73306w2.u();
        Fragment r02 = this.f73306w2.r0(R.id.fragment_device_status_content);
        if (r02 != null && r02.isAdded()) {
            u10.B(r02);
            this.S.f81516v.setVisibility(8);
        }
        u10.r();
    }

    private void D3(NetworkDeviceBean networkDeviceBean) {
        Intent intent = new Intent(this, SmartClientDetailActivity.class);
        Bundle bundle = new Bundle();
        if (networkDeviceBean != null && networkDeviceBean.getIotClient() != null) {
            bundle.putSerializable("iot_device", networkDeviceBean.getIotClient());
            bundle.putBoolean("is_blocked", networkDeviceBean.isBlocked());
            bundle.putBoolean("is_camera_blocked", networkDeviceBean.isCameraSecurityBlocked());
            if (networkDeviceBean.getIotClient().isFirstConnected() != null) {
                bundle.putBoolean("client_new_label", networkDeviceBean.getIotClient().isFirstConnected().booleanValue());
            }
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    private void D4(Fragment fragment, Bundle bundle) {
        int i10;
        View view;
        n5();
        if (s1.f75099x1.equals(this.Q.G0()) || s1.f75101y1.equals(this.Q.G0())) {
            view = this.S.f81502h;
            i10 = 2;
        } else if (s1.V1.equals(this.Q.G0()) || s1.f75094b2.equals(this.Q.G0())) {
            view = this.S.f81502h;
            i10 = 3;
        } else {
            view = this.S.f81502h;
            i10 = this.f73303i2;
        }
        view.setBackgroundResource(w3(i10));
        if (fragment != null) {
            fragment.setArguments(bundle);
            this.S.f81516v.setVisibility(0);
            f0 u10 = this.f73306w2.u();
            u10.C(R.id.fragment_device_status_content, fragment);
            u10.r();
        }
        F4(this.E3.m());
        E4(this.E3.m());
    }

    private void E3() {
        if (!this.Q.Q2()) {
            onPageReadOnly(this.S.getRoot());
        } else if (this.Q.X2()) {
            i5(R.string.wifi_schedule_cannot_change_network_owner);
        } else {
            H4();
        }
    }

    private void E4(boolean z10) {
        Resources resources;
        int i10;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.S.f81501g.getLayoutParams();
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(16843499, typedValue, true);
        int complexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        if (z10) {
            resources = getResources();
            i10 = R.dimen.tpds_all_dp_44;
        } else {
            resources = getResources();
            i10 = R.dimen.tpds_all_dp_22;
        }
        marginLayoutParams.setMargins(0, complexToDimensionPixelSize, 0, resources.getDimensionPixelOffset(i10));
    }

    private void F3() {
        K1(FeedBackWebActivity.class);
    }

    private void F4(boolean z10) {
        AppBarLayout.ScrollingViewBehavior scrollingViewBehavior = (AppBarLayout.ScrollingViewBehavior) ((CoordinatorLayout.e) this.S.C.getLayoutParams()).f();
        if (scrollingViewBehavior != null) {
            scrollingViewBehavior.Z(z10 ? getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_22) : 0);
        }
    }

    /* access modifiers changed from: private */
    public void G3(Integer num) {
        if (num != null) {
            this.f73307w3 = num;
            if (num.intValue() == 1) {
                this.Q.l4();
                this.S.C.w();
                k5(this.Q.E1().f());
            } else if (num.intValue() == -1) {
                s sVar = this.E4;
                if (sVar != null) {
                    sVar.i(getString(R.string.device_detail_connected_clients), true);
                }
                s sVar2 = this.M4;
                if (sVar2 != null) {
                    sVar2.i(getString(R.string.network_client_link_unknown), true);
                }
                this.M.postDelayed(new q0(this), 8000);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x0164  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void G4(lj.a r10) {
        /*
            r9 = this;
            com.tplink.apps.network.manager.model.GenericDevice r0 = r9.f73302i1
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.tplink.apps.network.manager.model.GenericDevice r1 = r9.f73302i1
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = ld.b.t(r1)
            java.lang.String r2 = r1.getName()
            java.lang.String r3 = "internet_error_type"
            r0.putString(r3, r2)
            boolean r2 = r9.Y
            if (r2 == 0) goto L_0x0021
            r9.r5()
            goto L_0x002a
        L_0x0021:
            gk.e2 r2 = r9.S
            com.tplink.design.card.TPConstraintCardView r2 = r2.f81518x
            r4 = 8
            r2.setVisibility(r4)
        L_0x002a:
            com.tplink.tpm5.component.network.device.viewmodel.f1 r2 = r9.Q
            java.lang.String r2 = r2.G0()
            java.lang.String r4 = "networkErrorInternetUnavailable"
            boolean r2 = r4.equals(r2)
            r4 = 0
            java.lang.Class<com.tplink.tpm5.component.network.device.view.DeviceStatusFragment> r5 = com.tplink.tpm5.component.network.device.view.DeviceStatusFragment.class
            java.lang.String r6 = "device_status_data"
            if (r2 == 0) goto L_0x006a
            com.tplink.tpm5.component.network.device.viewmodel.f1 r10 = r9.Q
            com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r10 = r10.H1()
        L_0x0043:
            r0.putSerializable(r6, r10)
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WEAK
            java.lang.String r10 = r10.getName()
            r0.putString(r3, r10)
        L_0x004f:
            androidx.fragment.app.FragmentManager r10 = r9.f73306w2
            androidx.fragment.app.j r10 = r10.G0()
            java.lang.ClassLoader r1 = r9.getClassLoader()
            java.lang.String r2 = r5.getName()
            androidx.fragment.app.Fragment r10 = r10.a(r1, r2)
            com.tplink.tpm5.component.network.device.adapter.n r1 = r9.E3
            r1.s(r4)
        L_0x0066:
            r9.D4(r10, r0)
            return
        L_0x006a:
            com.tplink.tpm5.component.network.device.viewmodel.f1 r2 = r9.Q
            java.lang.String r2 = r2.G0()
            java.lang.String r7 = "networkErrorUnreachable"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x007f
            com.tplink.tpm5.component.network.device.viewmodel.f1 r10 = r9.Q
            com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r10 = r10.I1()
            goto L_0x0043
        L_0x007f:
            com.tplink.tpm5.component.network.device.viewmodel.f1 r2 = r9.Q
            java.lang.String r2 = r2.G0()
            java.lang.String r7 = "networkErrorGatewayDisconnect"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x016d
            com.tplink.tpm5.component.network.device.viewmodel.f1 r2 = r9.Q
            java.lang.String r2 = r2.G0()
            java.lang.String r7 = "networkErrorGatewayNoneAvailable"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x009d
            goto L_0x016d
        L_0x009d:
            boolean r2 = r9.Y
            r7 = 3
            if (r2 == 0) goto L_0x00d3
            com.tplink.tpm5.component.network.device.viewmodel.f1 r2 = r9.Q
            boolean r2 = r2.A2()
            if (r2 == 0) goto L_0x00d3
            r9.f73303i2 = r7
            com.tplink.tpm5.component.network.device.viewmodel.f1 r10 = r9.Q
            com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r10 = r10.X0(r1, r4)
            r0.putSerializable(r6, r10)
            androidx.fragment.app.FragmentManager r10 = r9.f73306w2
            androidx.fragment.app.j r10 = r10.G0()
            java.lang.ClassLoader r1 = r9.getClassLoader()
            java.lang.String r2 = r5.getName()
            androidx.fragment.app.Fragment r10 = r10.a(r1, r2)
            com.tplink.tpm5.component.network.device.adapter.n r1 = r9.E3
            com.tplink.apps.network.manager.model.GenericDevice r2 = r9.f73302i1
            boolean r2 = ld.b.s0(r2)
            r1.s(r2)
            goto L_0x0066
        L_0x00d3:
            com.tplink.apps.network.manager.model.GenericDevice r2 = r9.f73302i1
            boolean r2 = ld.b.F0(r2)
            java.lang.String r8 = "device_id"
            if (r2 == 0) goto L_0x00ef
            r9.f73303i2 = r7
            com.tplink.tpm5.component.network.device.viewmodel.f1 r10 = r9.Q
            com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r10 = r10.R1()
            r0.putSerializable(r6, r10)
            java.lang.String r10 = r9.W
            r0.putSerializable(r8, r10)
            goto L_0x004f
        L_0x00ef:
            com.tplink.apps.network.manager.model.GenericDevice r2 = r9.f73302i1
            boolean r2 = ld.b.s0(r2)
            if (r2 == 0) goto L_0x0105
            com.tplink.apps.network.manager.model.GenericDevice r2 = r9.f73304v1
            if (r2 == 0) goto L_0x0105
            boolean r2 = ld.b.s0(r2)
            if (r2 == 0) goto L_0x0105
            r9.H3(r10)
            return
        L_0x0105:
            com.tplink.apps.network.manager.model.GenericDevice r10 = r9.f73302i1
            boolean r10 = r10.isAgentDevice()
            if (r10 == 0) goto L_0x0137
            com.tplink.tpm5.component.network.device.viewmodel.f1 r10 = r9.Q
            boolean r10 = r10.v2()
            if (r10 == 0) goto L_0x0137
            com.tplink.apps.network.manager.model.GenericDevice r10 = r9.f73302i1
            boolean r10 = ld.b.s0(r10)
            if (r10 == 0) goto L_0x0137
            com.tplink.apps.network.manager.model.GenericDevice r10 = r9.f73304v1
            if (r10 == 0) goto L_0x0137
            boolean r10 = ld.b.s0(r10)
            if (r10 != 0) goto L_0x0137
            com.tplink.apps.network.manager.model.GenericDevice r10 = r9.f73304v1
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = ld.b.t(r10)
            java.lang.String r10 = r1.getName()
            r0.putString(r3, r10)
        L_0x0134:
            r9.f73303i2 = r7
            goto L_0x014a
        L_0x0137:
            com.tplink.apps.network.manager.model.GenericDevice r10 = r9.f73304v1
            if (r10 == 0) goto L_0x0134
            boolean r10 = ld.b.s0(r10)
            if (r10 == 0) goto L_0x0134
            r10 = 2
            r9.f73303i2 = r10
            java.lang.String r10 = "is_re_offline"
            r2 = 1
            r0.putBoolean(r10, r2)
        L_0x014a:
            com.tplink.tpm5.component.network.device.viewmodel.f1 r10 = r9.Q
            boolean r2 = r9.Y
            com.tplink.apps.network.manager.model.GenericDevice r3 = r9.f73302i1
            boolean r3 = r3.isAgentDevice()
            com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r10 = r10.Y0(r1, r2, r3)
            r0.putSerializable(r6, r10)
            java.lang.String r10 = r9.W
            r0.putSerializable(r8, r10)
            boolean r10 = r9.Y
            if (r10 != 0) goto L_0x004f
            java.lang.String r10 = "wifi_schedule_status"
            boolean r1 = r9.f73310y1
            r0.putBoolean(r10, r1)
            goto L_0x004f
        L_0x016d:
            com.tplink.tpm5.component.network.device.viewmodel.f1 r10 = r9.Q
            com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r10 = r10.G1()
            goto L_0x0043
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceDetailActivity.G4(lj.a):void");
    }

    private void H3(lj.a aVar) {
        Fragment fragment;
        DeviceStatusBean Y0;
        boolean c10 = aVar.c();
        Bundle bundle = new Bundle();
        EnumDeviceInternetErrorType t10 = ld.b.t(this.f73302i1);
        boolean z10 = true;
        Class<DeviceStatusFragment> cls = DeviceStatusFragment.class;
        if (EnumDeviceInternetErrorType.isNetworkStatusWeak(t10)) {
            this.f73303i2 = 1;
            this.E3.s(c10);
            Y0 = this.Q.X0(t10, false);
        } else {
            EnumDeviceInternetErrorType enumDeviceInternetErrorType = EnumDeviceInternetErrorType.LOOP;
            if (enumDeviceInternetErrorType.equals(t10)) {
                this.f73303i2 = 4;
                this.E3.s(c10);
                Y0 = this.Q.X0(enumDeviceInternetErrorType, false);
            } else if (!this.V1 || !aVar.a().isMasterDevice()) {
                this.f73303i2 = 0;
                n nVar = this.E3;
                if (c10) {
                    if (this.f73302i1.isAgentDevice() && ld.b.L(this.f73302i1) == null) {
                        z10 = false;
                    }
                    nVar.s(z10);
                    C4();
                    fragment = null;
                    D4(fragment, bundle);
                }
                nVar.s(false);
                Y0 = this.Q.Y0(EnumDeviceInternetErrorType.INTERNET_WELL, this.Y, this.f73302i1.isAgentDevice());
            } else {
                this.f73303i2 = 1;
                bundle.putString(DeviceStatusFragment.f73446w, EnumDeviceInternetErrorType.INTERNET_WEAK.getName());
                Y0 = new DeviceStatusBean();
                ArrayList arrayList = new ArrayList();
                Y0.setStatusTitle(R.string.internet_unstable_connection);
                Y0.setStatusComment(-1);
                arrayList.add(new DeviceStatusMessage(R.string.trouble_shooting_deco_unstable_connection, R.string.network_help_guide, true, false, 18));
                Y0.setStatusMessages(arrayList);
            }
        }
        bundle.putSerializable(DeviceStatusFragment.f73444u, Y0);
        bundle.putSerializable("device_id", this.W);
        fragment = this.f73306w2.G0().a(getClassLoader(), cls.getName());
        D4(fragment, bundle);
    }

    private void H4() {
        FragmentManager fragmentManager = this.f73306w2;
        Class<DeviceOwnershipTransferFragment> cls = DeviceOwnershipTransferFragment.class;
        ((DeviceOwnershipTransferFragment) fragmentManager.G0().a(getClassLoader(), cls.getName())).show(fragmentManager, cls.getName());
    }

    private void I3() {
        Class cls;
        if (this.Q.M2()) {
            cls = InternetBackupModeActivity.class;
        } else if (this.Q.I2()) {
            cls = InternetBackupActivity.class;
        } else if (this.Q.D2()) {
            cls = HybridMeshActivity.class;
        } else {
            if (this.Q.i2()) {
                cls = BackupActivity.class;
            }
            sk.c.k().v(a.b.f59270c1, a.C0470a.A5, new InternetBackupAnalysisBean(InternetBackupAnalysisBean.ENTRANCE_TROUBLE_SHOOTING).toString());
        }
        K1(cls);
        sk.c.k().v(a.b.f59270c1, a.C0470a.A5, new InternetBackupAnalysisBean(InternetBackupAnalysisBean.ENTRANCE_TROUBLE_SHOOTING).toString());
    }

    private void I4() {
        new x2.b(this).m(R.string.device_detail_deco_removed_notice).r(R.string.common_ok, new r0(this)).O();
    }

    private void J3(int i10) {
        if (this.S.C.g0()) {
            this.S.C.w();
        }
        if (this.Q.o2() && i10 < 3) {
            onPageReadOnly(this.S.getRoot());
        } else if (i10 == 0) {
            E3();
        } else if (i10 == 1) {
            K3();
        } else if (i10 == 2) {
            O3();
        } else if (i10 != 3) {
            F3();
        } else {
            M3();
        }
    }

    private void J4() {
        this.S.f81499e.setText(R.string.device_isp_status_binding);
        TextViewCompat.E(this.S.f81499e, 2132018662);
        if (!(this.S.f81499e.getCompoundDrawablesRelative()[0] instanceof RotateDrawable)) {
            Drawable b10 = e.a.b(this, R.drawable.rotate_device_isp_status_binding);
            this.S.f81499e.setCompoundDrawablesRelativeWithIntrinsicBounds(b10, (Drawable) null, (Drawable) null, (Drawable) null);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(b10, "level", new int[]{0, 10000});
            ofInt.setDuration(1000);
            ofInt.setRepeatCount(-1);
            ofInt.setInterpolator(new LinearInterpolator());
            ofInt.start();
        }
    }

    private void K3() {
        if (this.Q.r2()) {
            T4();
        } else {
            onPageReadOnly(this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void K4(lj.a aVar) {
        if (!this.f73300b1 && !this.f73308x1) {
            GenericDevice a10 = aVar.a();
            GenericDevice genericDevice = this.f73302i1;
            if (genericDevice == null && a10 == null) {
                r3();
            } else if (a10 != null) {
                if (genericDevice == null) {
                    this.f73302i1 = a10;
                }
                G4(aVar);
            } else if (!this.f73308x1) {
                I4();
            }
        }
    }

    private void L3() {
        this.f73308x1 = true;
        this.Q.j4(this.W);
    }

    /* access modifiers changed from: private */
    public void L4(Integer num) {
        if (num == null) {
            this.f73300b1 = true;
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        com.tplink.design.dialog.b.d();
        if (num.intValue() != 1) {
            C3(num);
        } else {
            nk.b.D(getString(R.string.device_aria_reboot_fail), this.S.getRoot());
        }
    }

    private void M3() {
        this.Q.F4();
    }

    /* access modifiers changed from: private */
    public void M4(Integer num) {
        if (num == null) {
            this.Q.s4();
            this.Q.r4();
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        if (num.intValue() != 0) {
            this.Q.q4();
            nk.b.D(getString(R.string.device_unbind_device_failed), this.S.getRoot());
            this.f73308x1 = false;
        } else if (this.Y) {
            S4();
        } else {
            r3();
        }
    }

    private void N3() {
        this.f73308x1 = true;
        this.Q.k4();
    }

    /* access modifiers changed from: private */
    public void N4(boolean z10) {
        new x2.b(this).J(R.string.device_isp_status_bind_failed_title).m(R.string.device_isp_status_bind_failed_message).r(R.string.common_ok, new m(this, z10)).O();
    }

    /* access modifiers changed from: private */
    public void O4(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, getString(R.string.common_waiting));
            return;
        }
        int intValue = num.intValue();
        com.tplink.design.dialog.b.d();
        if (intValue <= -1) {
            nk.b.D(getString(R.string.common_save_failed), this.S.getRoot());
            return;
        }
        Intent intent = new Intent(this, DeviceSetGatewayActivity.class);
        intent.putExtra(f73298pc, num);
        this.f73309x2.b(intent);
    }

    private void P3() {
        if (com.tplink.design.util.accessibility.g.q(this)) {
            this.S.getRoot().announceForAccessibility(getString(R.string.network_scaffold_refreshing_announce));
        }
        this.S.f81512r.setOnClickListener(new t(this));
        com.tplink.design.util.accessibility.g.g(this.S.f81512r).g().r(new u(this)).h(new v(this));
        com.tplink.design.util.accessibility.g.g(this.S.f81509o).r(new w(this));
        com.tplink.design.util.accessibility.g.g(this.S.f81507m).r(new x(this));
        com.tplink.design.util.accessibility.g.g(this.S.A).g().r(new y(this));
    }

    private void P4() {
        if (this.Q.r2()) {
            new x2.b(this).m(R.string.device_detail_reset_manually_notice).B(R.string.device_detail_reset_it_tip, new n(this)).r(R.string.common_cancel, new o()).O();
        } else {
            onPageReadOnly(this.S.getRoot());
        }
    }

    private void Q3() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.Q.R2() && this.X == 1) {
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.change_network_owner_title, 0));
            arrayList2.add(0);
        }
        GenericDevice genericDevice = this.f73302i1;
        if (genericDevice != null && this.Q.p2(genericDevice)) {
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_reboot, 0));
            arrayList2.add(1);
        }
        GenericDevice genericDevice2 = this.f73302i1;
        if (genericDevice2 != null && this.Q.n2(genericDevice2)) {
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.device_set_as_main_deco, 0));
            arrayList2.add(2);
        }
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_remove, 0));
        arrayList2.add(3);
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_support, 0));
        arrayList2.add(4);
        new TPListPopupWindow(this, this.S.D.findViewById(R.id.common_option_more)).k(new TPSimplePopupAdapter(this, arrayList)).l(d0.f9815c).o(new s(this, arrayList2)).m(-getResources().getDimensionPixelSize(R.dimen.tpds_card_view_margin_horizontal)).f().a();
    }

    private void Q4() {
        this.S.f81518x.setVisibility(0);
        this.S.f81519y.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.internet_backup_internet_access_via_hotspot_tip, getString(this.Q.M2() ? R.string.internet_backup_hotspot_backup_title : R.string.internet_backup_title), true, nk.b.h(this), nk.b.h(this), new r(this)));
        this.Q.G4();
    }

    private void R3() {
        this.f73311y2 = new n0(this);
    }

    private void R4() {
        if (this.Q.o2()) {
            onPageReadOnly(this.S.getRoot());
            return;
        }
        DeviceLocationFragment f32 = DeviceLocationFragment.f3(this.W);
        f32.setCancelable(false);
        f32.show(this.f73306w2, DeviceLocationFragment.class.getName());
    }

    private void S3() {
        this.f73309x2 = u3();
        this.W = (getIntent() == null || getIntent().getStringExtra("device_id") == null) ? this.Q.C1() : getIntent().getStringExtra("device_id");
        this.X = this.Q.O0();
        this.S.C.P(new d0(this));
        this.S.f81515u.setOnClickListener(new e0(this));
        this.S.f81513s.setOnClickListener(new f0(this));
        this.S.f81504j.setOnClickListener(new g0(this));
        this.S.A.setOnClickListener(new h0(this));
        this.S.f81496b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                TPMaterialToolBar tPMaterialToolBar;
                String str;
                if (DeviceDetailActivity.this.S.f81497c.isNestedScrollingEnabled()) {
                    if (appBarLayout.getTotalScrollRange() > Math.abs(i10) || DeviceDetailActivity.this.f73302i1 == null) {
                        tPMaterialToolBar = DeviceDetailActivity.this.S.D;
                        str = null;
                    } else {
                        tPMaterialToolBar = DeviceDetailActivity.this.S.D;
                        str = DeviceDetailActivity.this.f73302i1.getDeviceNickname();
                    }
                    tPMaterialToolBar.setTitle(str);
                    float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                    if (abs == 0.0f) {
                        DeviceDetailActivity.this.S.D.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
                        if (DeviceDetailActivity.this.f73305v2 != null) {
                            DeviceDetailActivity.this.f73305v2.setIcon(R.drawable.mp_svg_nav_more);
                        }
                    } else {
                        if (DeviceDetailActivity.this.f73305v2 != null) {
                            DeviceDetailActivity.this.f73305v2.setIcon(R.drawable.mp_svg_nav_more_surface);
                        }
                        DeviceDetailActivity.this.S.D.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start_surface);
                    }
                    DeviceDetailActivity.this.S.f81501g.setAlpha(abs);
                    DeviceDetailActivity.this.S.f81502h.setAlpha(abs);
                }
            }
        });
        n nVar = new n(this);
        this.E3 = nVar;
        nVar.setHasStableIds(true);
        this.M3 = new k();
        this.E4 = new s(this, false, false);
        this.M4 = new s(this, true, true);
        this.S4 = new g(this, this.Q.U2());
        this.G5 = new b();
        this.M5 = new g(this, this.Q.U2());
        this.G6 = new h();
        this.S4.D(new i0(this));
        this.M5.D(new i0(this));
        this.M3.h(new j0(this));
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(this.E3);
        concatAdapter.f(this.M3);
        concatAdapter.f(this.E4);
        concatAdapter.f(this.S4);
        concatAdapter.f(this.G5);
        concatAdapter.f(this.M4);
        concatAdapter.f(this.M5);
        concatAdapter.f(this.G6);
        this.S.f81497c.setAdapter(concatAdapter);
        c0 c0Var = (c0) this.S.f81497c.getItemAnimator();
        if (c0Var != null) {
            c0Var.Y(false);
        }
        s5();
        P3();
    }

    private void S4() {
        androidx.appcompat.app.c a10 = new x2.b(this).m(R.string.dashboard_network_deleted_notice).B(R.string.common_ok, new q(this)).d(false).a();
        a10.setCanceledOnTouchOutside(false);
        a10.show();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            s3(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3() {
        G3(1);
    }

    private void U4(@StringRes int i10, boolean z10, boolean z11, boolean z12, boolean z13) {
        if ((z11 || this.Y) && !this.f73301b2 && this.Q.f2()) {
            this.Q.s4();
            this.Q.r4();
            DeleteNetworkBackupFragment deleteNetworkBackupFragment = new DeleteNetworkBackupFragment();
            deleteNetworkBackupFragment.H3(new a(i10, z10, z11, z12, z13));
            deleteNetworkBackupFragment.show(B0(), DeleteNetworkBackupFragment.class.getName());
            return;
        }
        V4(i10, z10, z11, z12, z13);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.P7 == null) {
            this.P7 = new c();
        }
        if (!this.P7.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceDetailActivity", "lambda$initAccessibilityFeature$12", new Object[]{view}))) {
            R4();
        }
    }

    /* access modifiers changed from: private */
    public void V4(@StringRes int i10, boolean z10, boolean z11, boolean z12, boolean z13) {
        x2.b bVar;
        String str;
        this.V2 = 5;
        if (!z10) {
            bVar = new x2.b(this, 2132017987);
        }
        x2.b m02 = bVar.m(i10).r(R.string.common_cancel, new b0(this, z10));
        if (z10) {
            str = getString(R.string.remove_delay, new Object[]{Long.valueOf(this.V2)});
        } else {
            str = getString(R.string.common_remove);
        }
        m02.C(str, new c0(this, z11, z12));
        View view = null;
        if (z13) {
            view = LayoutInflater.from(this).inflate(R.layout.iotdevice_to_be_removed_list, (ViewGroup) null);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.iotdevice_to_be_removed_list_rv);
            ((ConstraintLayout.b) recyclerView.getLayoutParams()).height = getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_64) * 3;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(new u1(this.Q.U1(), this.Q.Q1()));
        }
        androidx.appcompat.app.c a10 = bVar.a();
        if (z13) {
            bVar.M(view);
        }
        a10.show();
        if (z10) {
            Button l10 = a10.l(-1);
            this.O2 = l10;
            l10.setEnabled(false);
            this.M.postDelayed(this.f73311y2, 1000);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W3() {
        if (this.S.f81508n.getVisibility() != 0) {
            return this.S.f81513s.getText().toString();
        }
        return com.tplink.design.util.accessibility.g.s(this.S.f81513s.getText().toString(), getString(R.string.device_topology_main_device));
    }

    private void W4() {
        if (this.Q.r2()) {
            U4(R.string.device_detail_remove_easy_mesh_device_notice, false, false, false, false);
        } else {
            onPageReadOnly(this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X3() {
        return getString(R.string.ada_device_detail_name_hint);
    }

    private void X4() {
        if (this.Q.r2()) {
            U4(R.string.trouble_shooting_remove_from_deco_network, false, false, false, false);
        } else {
            onPageReadOnly(this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Y3() {
        GenericDevice genericDevice = this.f73302i1;
        if (genericDevice == null || TextUtils.isEmpty(genericDevice.getDeviceMac())) {
            return getString(R.string.address_detail_mac_address);
        }
        return com.tplink.design.util.accessibility.g.t(new String[]{getString(R.string.address_detail_mac_address), this.f73302i1.getDeviceMac().replaceAll("-", "")}, Boolean.TRUE);
    }

    private void Y4() {
        U4(this.Q.Q2() ? R.string.m6_device_detail_remove_last_device_notice : R.string.manager_unbind_network_tip, true, false, true, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z3() {
        GenericDevice genericDevice = this.f73302i1;
        if (genericDevice == null || TextUtils.isEmpty(genericDevice.getDeviceIp())) {
            return getString(R.string.advanced_ip);
        }
        return com.tplink.design.util.accessibility.g.t(new String[]{getString(R.string.advanced_ip), this.f73302i1.getDeviceIp()}, Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public void Z4(Integer num) {
        int i10;
        if (num != null) {
            switch (num.intValue()) {
                case 0:
                    Y4();
                    break;
                case 1:
                    i10 = R.string.m6_device_detail_remove_zigbeemaster_and_master_device_notice;
                    break;
                case 2:
                    b5();
                    break;
                case 3:
                    i10 = R.string.m6_device_detail_remove_zigbeemaster_and_nonmaster_device_notice;
                    break;
                case 4:
                    c5();
                    break;
                case 5:
                    a5();
                    break;
                case 6:
                    W4();
                    break;
                case 8:
                    P4();
                    break;
            }
            e5(i10);
            sk.c.k().u(a.b.f59274e, a.C0470a.E);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a4() {
        return this.S.B.getText().toString();
    }

    private void a5() {
        U4(this.Q.Q2() ? R.string.device_detail_remove_network_notice : R.string.manager_unbind_network_tip, true, true, true, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(List list, AdapterView adapterView, View view, int i10, long j10) {
        J3(((Integer) (i10 < list.size() ? list.get(i10) : list.get(list.size() - 1))).intValue());
    }

    private void b5() {
        if (this.Q.r2()) {
            U4(R.string.m6_device_detail_remove_nonzigbeemaster_and_master_device_notice, true, false, false, false);
        } else {
            onPageReadOnly(this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4() {
        long j10 = this.V2 - 1;
        this.V2 = j10;
        Button button = this.O2;
        if (button == null) {
            return;
        }
        if (j10 <= 0) {
            button.setEnabled(true);
            this.O2.setTextColor(ContextCompat.getColor(this, R.color.tpds_color_error));
            this.O2.setText(R.string.common_remove);
            this.V2 = 5;
            this.M.removeCallbacks(this.f73311y2);
            return;
        }
        button.setEnabled(false);
        this.O2.setText(getString(R.string.remove_delay, new Object[]{Long.valueOf(this.V2)}));
        this.M.postDelayed(this.f73311y2, 1000);
    }

    private void c5() {
        if (this.Q.r2()) {
            U4(R.string.m6_device_detail_remove_nonzigbeemaster_and_nonmaster_device_notice, false, false, false, false);
        } else {
            onPageReadOnly(this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        if (this.P7 == null) {
            this.P7 = new c();
        }
        if (!this.P7.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceDetailActivity", "lambda$initView$10", new Object[]{view}))) {
            z3();
        }
    }

    private void d5() {
        U4(R.string.m6_device_detail_remove_nonzigbeemaster_and_nonmaster_device_notice, false, false, false, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(View view) {
        if (this.P7 == null) {
            this.P7 = new c();
        }
        if (!this.P7.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceDetailActivity", "lambda$initView$11", new Object[]{view}))) {
            A3();
        }
    }

    private void e5(int i10) {
        if (this.Q.r2()) {
            U4(i10, true, false, false, true);
        } else {
            onPageReadOnly(this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(f fVar) {
        this.Q.f4(false);
    }

    private void f5() {
        new x2.b(this).n(getString(R.string.set_gateway_switching_main_deco_content, new Object[]{this.f73302i1.getDeviceNickname()})).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.iot_lights_device_not_compatible_continue_text, new v0(this)).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        if (this.P7 == null) {
            this.P7 = new c();
        }
        if (!this.P7.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceDetailActivity", "lambda$initView$7", new Object[]{view}))) {
            R4();
        }
    }

    private void g5() {
        x2.b bVar = new x2.b(this);
        bVar.m(R.string.easy_mesh_controller_not_support_set_main).B(R.string.easy_mesh_controller_go_disable, new l(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).d(false);
        bVar.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(View view) {
        if (this.P7 == null) {
            this.P7 = new c();
        }
        if (!this.P7.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceDetailActivity", "lambda$initView$8", new Object[]{view}))) {
            R4();
        }
    }

    private void h5() {
        TextViewCompat.E(this.S.f81499e, 2132018662);
        this.S.f81499e.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.ic_isp_unbound, 0, 0, 0);
        this.S.f81499e.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.device_isp_status_unbound, getString(R.string.device_isp_status_bind), true, R.color.trouble_shooting_click_text, R.color.trouble_shooting_click_text, new p0(this)));
        this.S.f81499e.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        if (this.P7 == null) {
            this.P7 = new c();
        }
        if (!this.P7.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceDetailActivity", "lambda$initView$9", new Object[]{view}))) {
            z3();
        }
    }

    private void i5(int i10) {
        new x2.b(this).m(i10).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.wifi_schedule_go_to_set, new k0(this)).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(DialogInterface dialogInterface, int i10) {
        finish();
    }

    private void j5() {
        this.Q.L0().j(this, new e(this));
        this.Q.P0().j(this, new z0(this));
        this.Q.T0().j(this, new a1(this));
        this.Q.V0().j(this, new b1(this));
        this.Q.U0().j(this, new f(this));
        this.Q.Q0().j(this, new g(this));
        this.Q.W0().j(this, new h(this));
        this.Q.N1().j(this, new i(this));
        this.Q.F1().j(this, new j(this));
        this.Q.E1().j(this, new k(this));
        this.Q.z1().j(this, new p(this));
        this.Q.N0().j(this, new a0(this));
        this.Q.y1().j(this, new l0(this));
        this.Q.I0().j(this, new w0(this));
        this.Q.A1().j(this, new w0(this));
        this.Q.T1().j(this, new x0(this));
        this.Q.E0().j(this, new y0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(boolean z10, DialogInterface dialogInterface, int i10) {
        if (z10) {
            B3();
        }
    }

    /* access modifiers changed from: private */
    public void k5(lj.h hVar) {
        if (!this.Q.e2()) {
            this.E4.k(true);
            this.G5.h(false);
            this.G5.g("");
            this.S4.y(new ArrayList());
            return;
        }
        List arrayList = (hVar == null || hVar.a() == null) ? new ArrayList() : hVar.a();
        List arrayList2 = (hVar == null || hVar.b() == null) ? new ArrayList() : hVar.b();
        if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
            this.E4.j(arrayList.isEmpty());
            this.G5.h(true);
            this.M4.j(arrayList2.isEmpty());
            Integer num = this.f73307w3;
            if (!(num == null || num.intValue() == -1)) {
                s sVar = this.E4;
                sVar.i(getString(R.string.device_detail_connected_clients) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_num_with_parenthesis, new Object[]{Integer.valueOf(arrayList.size())}), false);
                s sVar2 = this.M4;
                sVar2.i(getString(R.string.network_client_link_unknown) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_num_with_parenthesis, new Object[]{Integer.valueOf(arrayList2.size())}), false);
            }
        } else {
            this.E4.j(false);
            Integer num2 = this.f73307w3;
            if (!(num2 == null || num2.intValue() == -1)) {
                s sVar3 = this.E4;
                sVar3.i(getString(R.string.device_detail_connected_clients) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_num_with_parenthesis, new Object[]{0}), false);
            }
            this.G5.h(false);
            this.G5.g(getString(R.string.network_client_empty));
            this.M4.j(true);
        }
        this.S4.y(arrayList);
        this.M5.y(arrayList2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(DialogInterface dialogInterface, int i10) {
        X4();
    }

    /* access modifiers changed from: private */
    public void l5(e eVar) {
        this.Q.D4(eVar, this.W);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005b, code lost:
        r2.setText(r3);
        androidx.core.widget.TextViewCompat.E(r4.S.f81499e, 2132018662);
        r4.S.f81499e.setCompoundDrawablesRelativeWithIntrinsicBounds(com.tplink.tpm5.R.mipmap.ic_isp_bound, 0, 0, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m5(java.util.Map<java.lang.String, java.lang.String> r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.String r0 = r4.W
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            gk.e2 r0 = r4.S
            android.widget.TextView r0 = r0.f81499e
            r1 = 0
            r0.setVisibility(r1)
            if (r5 == 0) goto L_0x006d
            int r0 = r5.hashCode()
            r2 = -1
            switch(r0) {
                case 2038845: goto L_0x0034;
                case 609761893: goto L_0x0029;
                case 1575375518: goto L_0x001e;
                default: goto L_0x001d;
            }
        L_0x001d:
            goto L_0x003e
        L_0x001e:
            java.lang.String r0 = "OCCUPIED"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0027
            goto L_0x003e
        L_0x0027:
            r2 = 2
            goto L_0x003e
        L_0x0029:
            java.lang.String r0 = "BINDING"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0032
            goto L_0x003e
        L_0x0032:
            r2 = 1
            goto L_0x003e
        L_0x0034:
            java.lang.String r0 = "BIND"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            r2 = r1
        L_0x003e:
            r5 = 2131689717(0x7f0f00f5, float:1.9008457E38)
            r0 = 2132018662(0x7f1405e6, float:1.9675637E38)
            switch(r2) {
                case 0: goto L_0x0054;
                case 1: goto L_0x0050;
                case 2: goto L_0x0048;
                default: goto L_0x0047;
            }
        L_0x0047:
            goto L_0x006d
        L_0x0048:
            gk.e2 r2 = r4.S
            android.widget.TextView r2 = r2.f81499e
            r3 = 2131953647(0x7f1307ef, float:1.954377E38)
            goto L_0x005b
        L_0x0050:
            r4.J4()
            goto L_0x0070
        L_0x0054:
            gk.e2 r2 = r4.S
            android.widget.TextView r2 = r2.f81499e
            r3 = 2131953034(0x7f13058a, float:1.9542528E38)
        L_0x005b:
            r2.setText(r3)
            gk.e2 r2 = r4.S
            android.widget.TextView r2 = r2.f81499e
            androidx.core.widget.TextViewCompat.E(r2, r0)
            gk.e2 r0 = r4.S
            android.widget.TextView r0 = r0.f81499e
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r5, r1, r1, r1)
            goto L_0x0070
        L_0x006d:
            r4.h5()
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceDetailActivity.m5(java.util.Map):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(View view) {
        K1(InternetBackupActivity.class);
        sk.c.k().v(a.b.f59270c1, a.C0470a.A5, new InternetBackupAnalysisBean(InternetBackupAnalysisBean.ENTRANCE_TROUBLE_SHOOTING).toString());
    }

    private void n5() {
        ImageView imageView;
        int i10;
        if (!ld.b.c0(this.f73302i1)) {
            GenericDevice genericDevice = this.f73302i1;
            if (genericDevice == null || (genericDevice.isMasterDevice() && !ld.b.s0(this.f73302i1) && !ld.b.x0(this.f73302i1)) || (!this.f73302i1.isMasterDevice() && !ld.b.q0(this.f73302i1))) {
                this.S.f81514t.setVisibility(0);
                imageView = this.S.f81514t;
                i10 = R.drawable.svg_warning_fail_small;
            } else if (this.f73310y1) {
                this.S.f81514t.setVisibility(0);
                imageView = this.S.f81514t;
                i10 = R.drawable.svg_wifi_off_24;
            } else {
                int i11 = this.f73303i2;
                if (i11 == 1 || i11 == 4) {
                    this.S.f81514t.setVisibility(0);
                    imageView = this.S.f81514t;
                    i10 = R.drawable.svg_warning_small;
                } else {
                    this.S.f81514t.setVisibility(8);
                    return;
                }
            }
            imageView.setImageResource(i10);
        } else if (ld.b.l0(this.f73302i1)) {
            this.S.f81514t.setVisibility(0);
            this.S.f81514t.setImageResource(R.drawable.svg_network_disconnect);
        } else {
            this.S.f81514t.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(DialogInterface dialogInterface, int i10) {
        r3();
    }

    private void o5() {
        GenericDevice genericDevice = this.f73302i1;
        if (genericDevice != null) {
            this.Y = genericDevice.isMasterDevice();
            if (this.f73302i1.isAgentDevice()) {
                TPResUpdateUtils.d(this.S.f81504j.getContext(), com.tplink.tpm5.util.extensions.b.d(this.f73302i1), new m0(this));
            } else {
                this.S.f81504j.setImageResource(OnboardingDeviceModel.fromCloudModelOrDefault(this.f73302i1.getDeviceModel()).getDeviceLargeImageResource(ld.b.d(this.f73302i1)));
            }
            this.S.f81513s.setText(this.f73302i1.getDeviceNickname());
            this.S.f81509o.setText(getString(R.string.message_new_device_content_mac, new Object[]{this.f73302i1.getDeviceMac()}));
            String deviceIp = this.f73302i1.getDeviceIp();
            int i10 = 8;
            if (TextUtils.isEmpty(deviceIp)) {
                this.S.f81507m.setVisibility(8);
            } else {
                this.S.f81507m.setVisibility(0);
                this.S.f81507m.setText(getString(R.string.device_detail_ip_format, new Object[]{deviceIp}));
            }
            this.S.f81515u.setVisibility(this.Z ? 0 : 8);
            TextView textView = this.S.f81508n;
            if (ld.b.l0(this.f73302i1)) {
                i10 = 0;
            }
            textView.setVisibility(i10);
            this.S.f81513s.setClickable(this.Z);
            this.E3.v(this.f73302i1);
            if (this.Q.W2()) {
                this.M3.g(true);
                this.Q.M1(this.W);
            } else {
                this.M3.g(false);
            }
            q5(this.f73302i1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(DialogInterface dialogInterface, int i10) {
        sk.c.k().u(a.b.f59274e, a.C0470a.D);
        this.Q.e4(this.W);
    }

    /* access modifiers changed from: private */
    public void p5(DeviceSpeedBean deviceSpeedBean) {
        this.E3.w(deviceSpeedBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(boolean z10, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        if (z10) {
            this.V2 = 5;
            this.M.removeCallbacks(this.f73311y2);
        }
    }

    private void q5(GenericDevice genericDevice) {
        if (genericDevice != null && !TextUtils.isEmpty(genericDevice.getFirmwareVersion())) {
            this.G6.g(String.format(getString(R.string.device_firmware_ver), new Object[]{genericDevice.getFirmwareVersion()}));
        }
        if (genericDevice != null && !TextUtils.isEmpty(ld.b.r(genericDevice))) {
            this.G6.h(getString(R.string.device_imei, new Object[]{ld.b.r(genericDevice)}));
        }
    }

    private void r3() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("is_master_device", this.Y);
        intent.addFlags(67108864);
        startActivity(intent);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(boolean z10, boolean z11, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        if (z10 || z11) {
            N3();
        } else {
            L3();
        }
    }

    private void r5() {
        if (this.Q.A2()) {
            Q4();
        } else {
            t5(Boolean.TRUE.equals(this.Q.E0().f()));
        }
    }

    private void s3(Intent intent) {
        Intent intent2 = new Intent(this, MainActivity.class);
        intent2.putExtra(P9, intent.getBooleanExtra(P9, false));
        intent2.putExtra(f73299sa, intent.getStringExtra(f73299sa));
        intent2.addFlags(67108864);
        startActivity(intent2);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(DialogInterface dialogInterface, int i10) {
        GenericDevice genericDevice = this.f73302i1;
        if (genericDevice != null) {
            this.Q.setGateway(genericDevice.getDeviceId());
        }
    }

    private void s5() {
        this.S.f81519y.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        this.S.f81519y.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.internet_backup_use_hotspot_access_internet_tip, getString(v3()), true, nk.b.h(this), nk.b.h(this), new t0(this)));
    }

    /* access modifiers changed from: private */
    public void t3(CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        if (!this.f73300b1 && this.Q.d2() && cpeInternetBriefInfoBean != null) {
            this.V1 = cpeInternetBriefInfoBean.isCpeSignalWeak();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(DialogInterface dialogInterface, int i10) {
        K1(EasyMeshActivity.class);
    }

    private void t5(boolean z10) {
        if (this.Y) {
            if (this.Q.Y1() && !this.Q.O2() && z10) {
                this.S.f81518x.setVisibility(0);
                this.S.f81519y.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.internet_backup_use_hotspot_access_internet_tip, getString(v3()), true, nk.b.h(this), nk.b.h(this), new o0(this)));
                this.Q.G4();
                return;
            } else if (this.Q.A2()) {
                Q4();
                return;
            }
        }
        this.S.f81518x.setVisibility(8);
    }

    private androidx.activity.result.g<Intent> u3() {
        return registerForActivityResult(new b.n(), new s0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(View view) {
        GenericDevice genericDevice = this.f73302i1;
        if (genericDevice != null) {
            this.Q.h0(genericDevice.getDeviceId(), this.f73302i1.getDeviceMac());
        }
    }

    /* access modifiers changed from: private */
    public void u5(GenericNetwork genericNetwork) {
        int i10 = 0;
        this.Z = genericNetwork != null && this.Q.r2();
        if (genericNetwork != null) {
            this.f73304v1 = genericNetwork.n();
            this.Q.B4(genericNetwork, this.W);
            GenericDevice g10 = genericNetwork.g(this.W);
            this.f73302i1 = g10;
            if (g10 == null || !ld.b.s0(g10) || !this.Q.G2()) {
                this.S.f81517w.setVisibility(8);
            } else {
                if (!this.f73302i1.isMasterDevice() && ld.b.B0(this.f73302i1) && this.S.f81517w.getVisibility() != 0) {
                    this.Q.t4();
                }
                f0 u10 = this.f73306w2.u();
                DiagnoseFragment r12 = DiagnoseFragment.r1(this.f73302i1.isMasterDevice());
                FrameLayout frameLayout = this.S.f81517w;
                if (!ld.b.B0(this.f73302i1) || ((!this.f73302i1.isMasterDevice() || ld.b.t0(this.f73302i1)) && this.f73302i1.isMasterDevice())) {
                    i10 = 8;
                }
                frameLayout.setVisibility(i10);
                u10.C(R.id.fragment_speed_diagnose, r12);
                u10.r();
            }
            this.f73310y1 = ld.b.G0(genericNetwork);
            n5();
            o5();
        }
    }

    private int v3() {
        return this.Q.M2() ? R.string.internet_backup_title : this.Q.D2() ? R.string.internet_backup_hybrid_backup_title : this.Q.i2() ? this.Q.K2() ? R.string.working_mode_backup_lte : R.string.working_mode_backup_5g : R.string.internet_backup_title;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(DialogInterface dialogInterface, int i10) {
        Q1("tplink://modular.platform/feature/more/ecomode/general");
    }

    /* access modifiers changed from: private */
    public void v5(String str) {
        TextView textView;
        u0 u0Var;
        if (xd.b.i(str)) {
            this.S.f81500f.setVisibility(8);
            return;
        }
        this.S.f81500f.setVisibility(0);
        if (this.Q.p4()) {
            this.S.f81500f.setText(this.Q.n0(this, getString(R.string.client_connected_to, new Object[]{str})));
            textView = this.S.f81500f;
            u0Var = new u0(this);
        } else {
            this.S.f81500f.setText(getString(R.string.client_connected_to, new Object[]{str}));
            textView = this.S.f81500f;
            u0Var = null;
        }
        textView.setOnClickListener(u0Var);
    }

    private int w3(int i10) {
        int i11;
        int i12;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    i11 = R.drawable.shape_rect_disabled_network_bg;
                    i12 = R.color.tpds_gray_dark_alpha_64;
                } else if (i10 != 4) {
                    i11 = R.drawable.shape_rect_no_internet_bg;
                    i12 = R.color.tpds_color_error_highcontrast;
                }
            }
            i11 = R.drawable.shape_rect_weak_bg;
            i12 = R.color.tpds_color_secondary_highcontrast;
        } else {
            i11 = R.drawable.shape_rect_network_bg;
            i12 = R.color.tpds_green_2c7a80;
        }
        if (AccessibilityManager.f58274a.l() && !this.Q.T2()) {
            this.S.f81502h.getBackground().setTint(D1(i12));
        }
        return i11;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(com.tplink.apps.extensions.resource.k kVar) {
        s5();
    }

    /* access modifiers changed from: private */
    public void x3(View view) {
        NetworkDeviceBean networkDeviceBean;
        if (this.P7 == null) {
            this.P7 = new c();
        }
        if (this.P7.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceDetailActivity", "gotoClientDetailActivity", new Object[]{view})) || (networkDeviceBean = (NetworkDeviceBean) view.getTag()) == null) {
            return;
        }
        if (networkDeviceBean.isIotDevice()) {
            D3(networkDeviceBean);
        } else {
            y3(networkDeviceBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(Boolean bool) {
        if (bool != null) {
            t5(bool.booleanValue());
        }
    }

    private void y3(NetworkDeviceBean networkDeviceBean) {
        Intent intent = new Intent(this, ClientDetailActivity.class);
        Bundle bundle = new Bundle();
        if (networkDeviceBean != null && networkDeviceBean.getClientBean() != null) {
            bundle.putSerializable("client", networkDeviceBean.getClientBean());
            bundle.putSerializable(com.tplink.tpm5.util.extensions.b.f79475b, networkDeviceBean.getClientBean());
            bundle.putBoolean("is_blocked", networkDeviceBean.isBlocked());
            bundle.putBoolean("is_camera_blocked", networkDeviceBean.isCameraSecurityBlocked());
            bundle.putBoolean("is_linked_to_agent_device", networkDeviceBean.isLinkedAgentDevice());
            if (networkDeviceBean.getClientBean().isFirstConnected() != null) {
                bundle.putBoolean("client_new_label", networkDeviceBean.getClientBean().isFirstConnected().booleanValue());
            }
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 y4(Drawable drawable) {
        this.S.f81504j.setImageDrawable(drawable);
        return null;
    }

    private void z3() {
        Intent intent = new Intent(this, DeviceResourceInfoActivity.class);
        intent.putExtra("device_id", this.W);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(View view) {
        I3();
    }

    public void O3() {
        if (this.Q.X2()) {
            i5(R.string.wifi_schedule_cannot_switch_main_deco);
        } else if (this.Q.i0(this.f73302i1)) {
            g5();
        } else {
            f5();
        }
    }

    public void T4() {
        x2.b bVar = new x2.b(this);
        GenericDevice genericDevice = this.f73302i1;
        bVar.m((genericDevice == null || !genericDevice.isAgentDevice()) ? R.string.dashboard_reboot_tip : R.string.device_detail_reboot_easy_mesh_device_notice).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_reboot, new z(this)).O();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (f1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f1.class);
        R3();
        S3();
        this.Q.H0();
        j5();
    }

    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        GenericDevice genericDevice;
        super.onCreateOptionsMenu(menu);
        menu.clear();
        getMenuInflater().inflate(R.menu.mp_menu_more, menu);
        MenuItem findItem = menu.findItem(R.id.common_option_more);
        this.f73305v2 = findItem;
        findItem.setIcon(R.drawable.mp_svg_nav_more_surface);
        boolean z10 = false;
        if (this.f73300b1) {
            menu.setGroupEnabled(0, false);
        }
        MenuItem menuItem = this.f73305v2;
        if (!this.Q.v2() || (genericDevice = this.f73302i1) == null || !genericDevice.isAgentDevice()) {
            z10 = true;
        }
        menuItem.setVisible(z10);
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        this.M.removeCallbacksAndMessages((Object) null);
        super.onDestroy();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        } else if (menuItem.getItemId() != R.id.common_option_more) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            if (this.f73300b1) {
                return true;
            }
            Q3();
            return true;
        }
    }

    public void onPause() {
        this.Q.s4();
        this.Q.r4();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        this.Q.q4();
        this.Q.f4(true);
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
        if (com.tplink.tpm5.util.talkback.b.a(this) && view != null) {
            ExtensionsKt.c0(view);
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        e2 c10 = e2.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        this.f73306w2 = B0();
    }
}
