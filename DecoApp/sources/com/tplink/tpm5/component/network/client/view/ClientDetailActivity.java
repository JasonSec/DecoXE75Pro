package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.utils.k;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.feature.trafficusage.view.TrafficUsageClientActivity;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.view.CameraSecurityActivity;
import com.tplink.tpm5.component.more.clientisolation.view.ClientDetailIsolationActivity;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import com.tplink.tpm5.component.network.client.viewmodel.i1;
import com.tplink.tpm5.component.network.client.viewmodel.m4;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.view.QosBandwidthFragment;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ClientOwnerActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.a1;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.c1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class ClientDetailActivity extends BaseActivity {
    public static final String E3 = "start_from_parent_control";
    private static float E4 = 16.0f;
    public static final String M3 = "client_new_label";
    private static final int M4 = 1000;
    public static final int V2 = 1;

    /* renamed from: w3  reason: collision with root package name */
    public static final int f72571w3 = 2;
    private sb.c O2;
    private boolean Q = false;
    private boolean S;
    /* access modifiers changed from: private */
    public i1 V1;
    private int W;
    private int X;
    /* access modifiers changed from: private */
    public c1 Y;
    private ClientBean Z;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f72572b1;

    /* renamed from: b2  reason: collision with root package name */
    private String f72573b2;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f72574i1 = false;

    /* renamed from: i2  reason: collision with root package name */
    private a1 f72575i2;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f72576v1 = false;

    /* renamed from: v2  reason: collision with root package name */
    private com.tplink.tpm5.component.network.client.viewmodel.e f72577v2;

    /* renamed from: w2  reason: collision with root package name */
    private m4 f72578w2;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f72579x1 = false;

    /* renamed from: x2  reason: collision with root package name */
    private final g<Intent> f72580x2 = r3();
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public BandWidthBean f72581y1;

    /* renamed from: y2  reason: collision with root package name */
    private final g<Intent> f72582y2 = w3();

    class a implements QosBandwidthFragment.c {
        a() {
        }

        public void e() {
            ClientDetailActivity clientDetailActivity = ClientDetailActivity.this;
            BandWidthBean unused = clientDetailActivity.f72581y1 = clientDetailActivity.V1.X(ClientDetailActivity.this);
            ClientDetailActivity.this.v5(true);
        }

        public void f() {
            ClientDetailActivity.this.Y.J.getActionSwitch().setChecked(false);
        }
    }

    class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private boolean f72584a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LinkedDeviceBean f72585b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f72586c;

        /* renamed from: e  reason: collision with root package name */
        private sb.c f72588e;

        b(LinkedDeviceBean linkedDeviceBean, int i10) {
            this.f72585b = linkedDeviceBean;
            this.f72586c = i10;
        }

        public void onClick(View view) {
            if (this.f72588e == null) {
                this.f72588e = new sb.c();
            }
            if (!this.f72588e.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity$2", "onClick", new Object[]{view}))) {
                if (!this.f72584a || this.f72585b.getSignalStrength() != null) {
                    ClientDetailActivity.this.Y.f80898v1.setText(ClientDetailActivity.this.C3(this.f72586c));
                } else {
                    ClientDetailActivity.this.Y.f80898v1.setText(String.valueOf(this.f72586c));
                }
                this.f72584a = !this.f72584a;
            }
        }
    }

    class c extends l {
        c() {
        }

        public String h(float f10) {
            if (f10 == 0.0f) {
                ClientDetailActivity clientDetailActivity = ClientDetailActivity.this;
                return clientDetailActivity.getString(FlowUnitUtils.f((double) (clientDetailActivity.Y.f80900w.getAxisLeft().G / 2.0f)), new Object[]{"0"});
            }
            double d10 = (double) f10;
            return ClientDetailActivity.this.getString(FlowUnitUtils.f(d10), new Object[]{FlowUnitUtils.k(d10)});
        }
    }

    class d extends l {
        d() {
        }

        public String h(float f10) {
            return f10 != 24.0f ? jk.a.z((int) (f10 * 60.0f)).toUpperCase() : "";
        }
    }

    class e extends l {
        e() {
        }

        public String h(float f10) {
            return "";
        }
    }

    private void A3() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            ClientBean clientBean = (ClientBean) extras.getSerializable("client");
            this.Z = clientBean;
            if (clientBean == null) {
                this.Z = this.V1.I(extras.getString(com.tplink.tpm5.util.extensions.b.f79475b));
            }
            if (this.Z == null) {
                this.Z = new ClientBean();
            }
            this.f72572b1 = extras.getBoolean("is_blocked");
            this.f72574i1 = extras.getBoolean("is_camera_blocked");
            this.f72576v1 = extras.getBoolean("is_linked_to_agent_device");
            this.Z.setFirstConnected(extras.getBoolean("client_new_label", false));
            if (extras.containsKey(E3)) {
                this.Q = true;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initView$19", new Object[]{view}))) {
            b5();
        }
    }

    private g<Intent> B3() {
        return registerForActivityResult(new b.n(), new b2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initView$20", new Object[]{view}))) {
            if (this.V1.t0()) {
                onPageReadOnly(this.Y.getRoot());
            } else if (TextUtils.isEmpty(this.Z.getOwnerId())) {
                q3(this.Z);
            } else {
                d5();
            }
        }
    }

    /* access modifiers changed from: private */
    public int C3(int i10) {
        return i10 != 2 ? i10 != 3 ? R.string.network_client_signal_weak : R.string.homecare_scan_pwd_strength_result_high : R.string.security_scan_pwd_strength_result_medium;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initView$21", new Object[]{view}))) {
            if (this.V1.k0()) {
                K1(CameraSecurityActivity.class);
            } else {
                onPageReadOnly(this.Y.getRoot());
            }
        }
    }

    private SpannableString D3(int i10) {
        return com.tplink.tpm5.util.spannable.d.H().k(this, FlowUnitUtils.o(i10), FlowUnitUtils.n((double) i10), "sans-serif-medium", -1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D4(g gVar, View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$setConnectionStatus$36", new Object[]{view}))) {
            if (this.V1.t0()) {
                onPageReadOnly(this.Y.getRoot());
            } else {
                J3(gVar, ClientLinkPriorityActivity.class, a.c.K4);
            }
        }
    }

    private String E3(int i10) {
        Object[] objArr = new Object[1];
        if (i10 >= 1000) {
            objArr[0] = String.valueOf(i10 / 1000);
            return getString(R.string.common_unit_mbps, objArr);
        }
        objArr[0] = String.valueOf(i10);
        return getString(R.string.common_unit_kbps, objArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E4(boolean z10, DialogInterface dialogInterface, int i10) {
        if (this.V1.G0(1)) {
            nk.b.D(getString(R.string.blacklist_maximum_number_exceeded_warning), this.Y.getRoot());
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ClientBlockBean(this.Z.getMac(), this.Z.getName(), this.Z.getClientType()));
        this.V1.C(arrayList, this.Z);
        p.t().s0(z10 ? a.c.Q4 : a.c.S4);
    }

    @NonNull
    private String F3(int i10, int i11) {
        String string = getString(R.string.ada_speed_limit_download_no_limits);
        if (i10 >= 0) {
            Object[] objArr = new Object[1];
            if (i10 >= 1000) {
                objArr[0] = Integer.valueOf(i10 / 1000);
                string = getString(R.string.ada_speed_limit_download_mbps, objArr);
            } else {
                objArr[0] = Integer.valueOf(i10);
                string = getString(R.string.ada_speed_limit_download_kbps, objArr);
            }
        }
        String string2 = getString(R.string.ada_speed_limit_upload_no_limits);
        if (i11 >= 0) {
            Object[] objArr2 = new Object[1];
            if (i11 >= 1000) {
                objArr2[0] = Integer.valueOf(i11 / 1000);
                string2 = getString(R.string.ada_speed_limit_upload_mbps, objArr2);
            } else {
                objArr2[0] = Integer.valueOf(i11);
                string2 = getString(R.string.ada_speed_limit_upload_kbps, objArr2);
            }
        }
        return com.tplink.design.util.accessibility.g.s(getString(R.string.client_speed_limit), string, string2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F4(DialogInterface dialogInterface, int i10) {
        q3(this.Z);
    }

    private CharSequence G3(boolean z10) {
        if (!z10) {
            return getString(R.string.common_off);
        }
        SpeedLimitInfoBean speedLimit = this.Z.getSpeedLimit();
        if (speedLimit == null || speedLimit.getDownload() == null || speedLimit.getUpload() == null) {
            return getString(R.string.common_off);
        }
        return com.tplink.tpm5.util.spannable.d.H().y(this, speedLimit.getDownload().getSpeed() < 0 ? getString(R.string.client_speed_limit_unlimited) : E3(speedLimit.getDownload().getSpeed()), R.drawable.svg_network_download, true).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(com.tplink.tpm5.util.spannable.d.H().y(this, speedLimit.getUpload().getSpeed() < 0 ? getString(R.string.client_speed_limit_unlimited) : E3(speedLimit.getUpload().getSpeed()), R.drawable.svg_network_upload, true));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G4(DialogInterface dialogInterface, int i10) {
        p5(this.Y.J.getActionSwitch().isChecked());
        Z4();
    }

    private String H3(long j10) {
        int i10 = (j10 > 1024000 ? 1 : (j10 == 1024000 ? 0 : -1));
        double d10 = (double) j10;
        return i10 < 0 ? FlowUnitUtils.k(d10) : FlowUnitUtils.q(d10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H4(DialogInterface dialogInterface, int i10) {
        TPTwoLineItemView tPTwoLineItemView = this.Y.J;
        tPTwoLineItemView.setActionChecked(!tPTwoLineItemView.getActionSwitch().isChecked());
    }

    private void I3(g<Intent> gVar) {
        Intent intent = this.V1.x0() ? new Intent(this, ClientOwnerHomeCareActivity.class) : this.V1.e0() ? new Intent(this, ClientOwnerAviraActivity.class) : new Intent(this, ClientOwnerActivity.class);
        Bundle bundle = new Bundle();
        if (this.Z != null) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.Q0, a.c.f59478y3);
            bundle.putSerializable("client", this.Z);
        }
        intent.putExtras(bundle);
        gVar.b(intent);
        p.t().s0(a.c.L4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I4(DialogInterface dialogInterface, int i10) {
        this.Y.J.setActionChecked(true);
        p3(true);
        dialogInterface.dismiss();
        p.t().s0(a.c.N4);
    }

    private void J3(g<Intent> gVar, Class<?> cls, String str) {
        Intent intent = new Intent(this, cls);
        Bundle bundle = new Bundle();
        ClientBean clientBean = this.Z;
        if (clientBean != null) {
            bundle.putSerializable("client", clientBean);
        }
        intent.putExtras(bundle);
        gVar.b(intent);
        p.t().s0(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J4(DialogInterface dialogInterface, int i10) {
        this.Y.J.setEnabled(true);
        this.Y.G.setEnabled(true);
        this.Y.J.setActionChecked(false);
        this.Y.J.getActionSwitch().setStateLoading(false);
        this.Y.J.getActionSwitch().setClickable(false);
        dialogInterface.dismiss();
    }

    private void K3() {
        Intent intent = new Intent(this, ClientSpeedLimitActivity.class);
        intent.putExtra("NETWORK_DEVICE", new NetworkDeviceBean(this.Z));
        intent.putExtra("HIGH_PRIORITY_INFO", this.Z.isEnablePriority());
        this.f72580x2.b(intent);
        p.t().s0(a.c.M4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K4(boolean z10, DialogInterface dialogInterface, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.Z.getMac());
        this.V1.o1(arrayList, this.Z.getName(), this.Z.getClientType());
        p.t().s0(z10 ? a.c.R4 : a.c.T4);
    }

    private void L3(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("device_isolation_enable", false);
        ClientBean clientBean = this.Z;
        if (clientBean != null) {
            clientBean.setEnableIsolation(Boolean.valueOf(booleanExtra));
        }
        this.Y.B.setContentText(booleanExtra ? R.string.common_enabled : R.string.common_off);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L4(ClientSpeedBean clientSpeedBean) {
        if (clientSpeedBean != null) {
            this.Y.E.setText(D3(clientSpeedBean.getDownSpeed()));
            this.Y.V2.setText(D3(clientSpeedBean.getUpSpeed()));
            return;
        }
        this.Y.E.setText(R.string.common_speed_no_info);
        this.Y.V2.setText(R.string.common_speed_no_info);
    }

    private void M3(Intent intent) {
        if (intent != null) {
            ClientBean clientBean = (ClientBean) intent.getSerializableExtra("client");
            ClientBean clientBean2 = this.Z;
            if (clientBean2 != null && clientBean != null) {
                clientBean2.setLinkPriorityBean(clientBean.getLinkPriorityBean());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M4(List list) {
        this.Y.f80876c.setTitleText(this.f72572b1 ? R.string.unblock : R.string.common_block);
        r5();
    }

    private void N3(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("client", false);
        ClientBean clientBean = this.Z;
        if (clientBean != null) {
            clientBean.setClientMesh(Boolean.valueOf(booleanExtra));
        }
        this.Y.P.setContentText(booleanExtra ? R.string.common_on : R.string.common_off);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N4(Integer num) {
        T3();
        if (num != null && num.intValue() == 0) {
            if (this.V1.s0()) {
                this.Z.setEnablePriority(this.Y.J.I());
            }
            if (this.V1.D0() && this.Z.isEnablePriority() && this.Z.getSpeedLimit() != null) {
                this.Z.getSpeedLimit().setEnable(false);
            }
            this.V1.q1(this.Z);
            if (this.V1.d0() && this.Z.isEnablePriority() && this.V1.X(this) != null && !this.V1.X(this).isEnable()) {
                this.V1.F();
            }
        } else if (num != null && num.intValue() == -3601) {
            c5();
            this.V1.J();
        }
        s5(this.Z.isEnablePriority());
        if (this.V1.D0()) {
            u5(this.Z.isSpeedLimitEnabled());
        }
        this.Y.J.setEnabled(true);
        this.Y.G.setEnabled(true);
        this.Y.J.getActionSwitch().setStateLoading(false);
        this.Y.J.getActionSwitch().setClickable(false);
    }

    private void O3() {
        if (!this.V1.g0() || a4()) {
            v5(true);
        } else {
            this.V1.F();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O4(ld.c cVar) {
        if (cVar != null && cVar.b() == 0) {
            this.f72581y1 = (BandWidthBean) cVar.a();
            this.Y.J.setEnabled(true);
            this.Y.G.setEnabled(true);
            this.Y.J.getActionSwitch().setStateLoading(false);
            this.Y.J.getActionSwitch().setClickable(false);
        }
        if (a4()) {
            v5(this.Y.J.getActionSwitch().isChecked());
            return;
        }
        this.Y.G.setContentText(q7.A(this, -1));
        g5();
    }

    private void P3(Intent intent) {
        String stringExtra = intent.getStringExtra("device_type");
        String stringExtra2 = intent.getStringExtra("device_device_name");
        if (!Objects.equals(stringExtra, this.Z.getClientType())) {
            this.Z.setClientType(stringExtra);
            if (this.V1.m0() && !com.tplink.tpm5.util.extensions.b.O(stringExtra)) {
                this.Z.setCustomClientType(stringExtra);
            }
            this.Y.Q.setImageResource(this.Z.isOnline() ? com.tplink.tpm5.util.extensions.b.k(stringExtra) : com.tplink.tpm5.util.extensions.b.j(stringExtra));
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            ClientBean clientBean = this.Z;
            if (clientBean != null) {
                clientBean.setName(stringExtra2);
            }
            this.Y.f80893r.setText(stringExtra2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P4(Integer num) {
        if (num == null) {
            this.Y.f80876c.getActionLoading().setVisibility(0);
            return;
        }
        this.Y.f80876c.getActionLoading().setVisibility(8);
        if (num.intValue() == 0) {
            this.f72572b1 = !this.f72572b1;
            if (this.V1.D0()) {
                if (this.f72572b1) {
                    this.Y.f80907y1.setVisibility(8);
                } else {
                    this.Y.f80907y1.setVisibility(0);
                }
                q5();
            }
        } else {
            nk.b.D(getString(num.intValue() == -5201 ? R.string.blacklist_maximum_number_exceeded_warning : R.string.common_save_failed), this.Y.getRoot());
        }
        this.Y.f80876c.setTitleText(this.f72572b1 ? R.string.unblock : R.string.common_block);
        r5();
        if (!this.f72572b1 && this.Z.isOnline()) {
            x5();
        } else {
            w5();
        }
        o5(this.Z.getLinkedDeviceInfo());
    }

    private void Q3() {
        if (this.V1.j0(this.Z)) {
            this.Y.f80876c.setVisibility(0);
            this.Y.f80876c.setOnClickListener(new p3(this));
            this.Y.f80876c.setTitleText(this.f72572b1 ? R.string.unblock : R.string.common_block);
            r5();
            return;
        }
        this.Y.f80876c.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q4(Void voidR) {
        ClientBean clientBean = this.Z;
        if (clientBean != null) {
            this.Y.H.setContentText(this.V1.V(clientBean));
        }
    }

    private void R3() {
        com.tplink.design.util.accessibility.g.g(this.Y.f80893r).g().r(new y2(this)).h(new z2(this));
        com.tplink.design.util.accessibility.g.g(this.Y.f80896u).r(new a3(this, getString(R.string.client_list_connection_download_speed_label, new Object[]{this.Y.E.getText().toString()}), getString(R.string.client_list_connection_upload_speed_label, new Object[]{this.Y.V2.getText().toString()}), com.tplink.design.util.accessibility.g.s(this.Y.f80904x1.getText().toString(), this.Y.f80898v1.getText().toString())));
        com.tplink.design.util.accessibility.g.g(this.Y.f80890o).r(new b3(this));
        com.tplink.design.util.accessibility.g.g(this.Y.f80888m).r(new c3(this));
        com.tplink.design.util.accessibility.g.g(this.Y.f80897v).r(new d3(this)).g();
        com.tplink.design.util.accessibility.g.g(this.Y.f80907y1).r(new e3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R4(ClientTrafficUsageBean clientTrafficUsageBean) {
        if (clientTrafficUsageBean == null) {
            this.Y.f80901w2.setVisibility(8);
            this.Y.f80899v2.setVisibility(8);
            this.Y.f80884i2.setVisibility(0);
            return;
        }
        this.Y.f80901w2.setVisibility(0);
        this.Y.f80899v2.setVisibility(8);
        this.Y.f80884i2.setVisibility(8);
        m5(clientTrafficUsageBean);
    }

    private void S3() {
        g<Intent> v32 = v3();
        if (!this.V1.n0() || this.Z.getEnableIsolation() == null) {
            this.Y.B.setVisibility(8);
            return;
        }
        this.Y.B.setVisibility(0);
        this.Y.B.setContentText(this.Z.isEnableIsolation() ? R.string.common_enabled : R.string.common_off);
        if (this.Z.isOnline() || this.V1.t0()) {
            this.Y.B.setOnClickListener(new h2(this, v32));
            this.Y.B.setEnabled(true);
            return;
        }
        this.Y.B.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S4(View view) {
        h5();
    }

    private void T3() {
        int i10;
        boolean r02 = this.V1.r0();
        this.S = r02;
        if (r02) {
            this.W = this.V1.E();
            i10 = this.V1.S();
        } else {
            i10 = 0;
            this.W = 0;
        }
        this.X = i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$updateRandomMacAddressTip$42", new Object[]{view}))) {
            this.Y.Y.setVisibility(8);
            this.V1.m1(this.Z.getMac(), false);
        }
    }

    private void U3() {
        TPTwoLineItemView tPTwoLineItemView;
        this.Y.G.setOnClickListener(new k3(this));
        boolean z10 = false;
        this.Y.J.getActionSwitch().setClickable(false);
        this.Y.J.setActionCheckedChangeListener(new l3(this));
        if (this.f72572b1 || !this.V1.s0()) {
            this.Y.I.setVisibility(8);
        } else {
            this.Y.I.setVisibility(0);
        }
        r5();
        if (!this.Z.isEnablePriority() || !this.V1.s0()) {
            this.Y.G.setVisibility(8);
            this.Y.G.setContentText((String) null);
            this.Y.G.setTagText((String) null);
            tPTwoLineItemView = this.Y.J;
        } else {
            X4();
            this.Y.G.setVisibility(0);
            tPTwoLineItemView = this.Y.J;
            z10 = true;
        }
        tPTwoLineItemView.K(z10);
        this.Y.J.setActionChecked(this.Z.isEnablePriority());
    }

    private void V3() {
        g<Intent> s32 = s3();
        this.Y.H.setContentText(this.V1.V(this.Z));
        boolean z10 = true;
        int i10 = 0;
        boolean z11 = this.V1.C0() || this.V1.e0() || this.V1.x0();
        if (this.Z.isOnlyIPV6Client()) {
            if (!this.V1.B0() || !z11) {
                z10 = false;
            }
            z11 = z10;
        }
        if (z11) {
            TPTwoLineItemView tPTwoLineItemView = this.Y.H;
            if (this.Q) {
                i10 = 8;
            }
            tPTwoLineItemView.setVisibility(i10);
            this.Y.H.setOnClickListener(new n3(this, s32));
            return;
        }
        this.Y.H.setVisibility(8);
    }

    private void V4() {
        this.Z.setUserSetNameType(false);
        ClientBean clientBean = new ClientBean();
        clientBean.setUserSetNameType(false);
        clientBean.setEnablePriority(this.Y.J.I());
        clientBean.setRemainTime(this.Z.getRemainTime());
        if (this.V1.y0() || this.V1.f0()) {
            clientBean.setTimePeriod(this.Z.getTimePeriod());
        }
        clientBean.setMac(this.Z.getMac());
        clientBean.setSpaceId(this.Z.getSpaceId());
        if (this.V1.D0() && clientBean.isEnablePriority()) {
            clientBean.setSpeedLimit(new SpeedLimitInfoBean(false));
        }
        clientBean.setClientType(this.Z.getClientType());
        if (this.Z.isFirstConnected() != null) {
            clientBean.setFirstConnected(this.Z.isFirstConnected().booleanValue());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(clientBean);
        this.V1.l1(arrayList, this.Z.getInterfaceType(), false);
    }

    private void W3() {
        if (!this.V1.q0() || this.Z.getClientMesh() == null) {
            this.Y.P.setVisibility(8);
            return;
        }
        this.Y.P.setVisibility(0);
        this.Y.P.setContentText(this.Z.getClientMesh().booleanValue() ? R.string.common_on : R.string.common_off);
        this.Y.P.setOnClickListener(new l2(this));
    }

    private void W4(LinkedDeviceBean linkedDeviceBean) {
        TextView textView;
        String str;
        TextView textView2;
        String string;
        g<Intent> y32 = y3();
        j5(linkedDeviceBean);
        int i10 = 0;
        if (Boolean.TRUE.equals(this.Z.isFirstConnected())) {
            this.Y.f80894s.setVisibility(0);
            this.Z.setFirstConnected(false);
            V4();
        }
        if (linkedDeviceBean != null || (this.Z.isOnline() && this.V1.l0())) {
            this.Y.f80881h.setVisibility(0);
        } else {
            this.Y.f80881h.setVisibility(8);
        }
        if (!b4() || !this.V1.l0()) {
            this.Y.f80909z.setVisibility(8);
            this.Y.f80909z.setOnClickListener((View.OnClickListener) null);
        } else {
            this.Y.f80909z.setVisibility(0);
            this.Y.f80909z.setOnClickListener(new f3(this, y32));
        }
        if (!this.V1.l0()) {
            this.Y.f80881h.setText(getString(R.string.client_connected_to, new Object[]{u3()}));
            return;
        }
        String interfaceType = this.Z.getInterfaceType();
        String i11 = com.tplink.tpm5.util.extensions.b.i(this, linkedDeviceBean);
        if (linkedDeviceBean == null || TextUtils.isEmpty(linkedDeviceBean.getDeviceId())) {
            if (this.V1.l0()) {
                this.Y.f80881h.setText(getString(R.string.client_connected_to, new Object[]{getString(R.string.common_unknown)}));
                ImageView imageView = this.Y.K;
                if (!this.Z.isOnline()) {
                    i10 = 8;
                }
                imageView.setVisibility(i10);
            } else {
                this.Y.K.setVisibility(8);
                textView = this.Y.f80881h;
                if (i11 == null) {
                    textView.setVisibility(8);
                } else {
                    str = getString(R.string.client_connected_to, new Object[]{u3()});
                }
            }
            TextView textView3 = this.Y.f80881h;
            textView3.setContentDescription(q7.s(this, textView3.getText().toString()));
        }
        GenericDevice z32 = z3(this.V1.T(), linkedDeviceBean);
        if (z32 != null) {
            String deviceNickname = z32.getDeviceNickname();
            if (i11 == null) {
                textView2 = this.Y.f80881h;
                string = getString(R.string.client_connected_to, new Object[]{deviceNickname});
            } else {
                if (h0.f73003e.equals(interfaceType)) {
                    i11 = getString(R.string.client_sort_connection_type_mlo);
                }
                textView2 = this.Y.f80881h;
                string = getString(R.string.client_connected_to, new Object[]{String.format("%s%s", new Object[]{deviceNickname, getString(R.string.common_str_with_parenthesis, new Object[]{i11})})});
            }
            textView2.setText(string);
            TextView textView32 = this.Y.f80881h;
            textView32.setContentDescription(q7.s(this, textView32.getText().toString()));
        }
        textView = this.Y.f80881h;
        str = getString(R.string.client_connected_to, new Object[]{u3()});
        textView.setText(str);
        TextView textView322 = this.Y.f80881h;
        textView322.setContentDescription(q7.s(this, textView322.getText().toString()));
    }

    private void X3() {
        int i10 = 8;
        if (!this.V1.D0() || TextUtils.isEmpty(this.Z.getMac())) {
            this.Y.f80907y1.setVisibility(8);
        } else {
            TPTwoLineItemView tPTwoLineItemView = this.Y.f80907y1;
            if (!this.f72572b1) {
                i10 = 0;
            }
            tPTwoLineItemView.setVisibility(i10);
            this.Y.f80907y1.setOnClickListener(new e2(this));
            this.Y.f80907y1.setContentText(G3(this.Z.isSpeedLimitEnabled()));
        }
        q5();
    }

    private void X4() {
        int remainTime = this.Z.getRemainTime();
        int intValue = ((this.V1.y0() || this.V1.f0()) && this.Z.getTimePeriod() != null) ? this.Z.getTimePeriod().intValue() / 3600 : -1;
        if (!this.V1.y0() && !this.V1.f0()) {
            this.Y.G.getContent().setVisibility(8);
            this.Y.G.setTagText(remainTime < 0 ? getString(R.string.client_duration_always) : q7.A(this, remainTime));
        } else if (intValue > 0) {
            this.Y.G.setTagText(getString(R.string.homecare_qos_hour, new Object[]{String.valueOf(intValue)}));
            if (this.Z.getRemainTime() < 0 || remainTime > intValue * 60 * 60) {
                this.Y.G.getContent().setVisibility(8);
                return;
            }
            this.Y.G.getContent().setText(getString(R.string.client_duration_remain) + ' ' + q7.i(this, remainTime / 60));
            this.Y.G.getContent().setVisibility(0);
        } else {
            this.Y.G.getContent().setVisibility(8);
            this.Y.G.setTagText(getString(R.string.client_duration_always));
        }
    }

    private void Y3() {
        if (!this.V1.F0()) {
            this.Y.f80897v.setVisibility(8);
            return;
        }
        this.Y.f80897v.setVisibility(0);
        this.Y.f80897v.setOnClickListener(new v2(this));
        this.Y.f80900w.getLegend().g(false);
        this.Y.f80900w.setScaleEnabled(false);
        this.Y.f80900w.getDescription().g(false);
        this.Y.f80900w.setExtraLeftOffset(E4);
        YAxis axisLeft = this.Y.f80900w.getAxisLeft();
        axisLeft.h0(true);
        axisLeft.R0(YAxis.YAxisLabelPosition.OUTSIDE_CHART);
        axisLeft.e0(0.0f);
        axisLeft.c0(102400.0f);
        axisLeft.a0(1.0f);
        axisLeft.p0(1.0f);
        axisLeft.g0(false);
        axisLeft.r0(3, true);
        axisLeft.h(ContextCompat.getColor(this, R.color.tpds_color_text_color_secondary));
        axisLeft.Y(ContextCompat.getColor(this, R.color.mp_gc_traffic_usage_top_bar_divider));
        axisLeft.n0(ContextCompat.getColor(this, R.color.mp_gc_traffic_usage_top_bar_divider));
        axisLeft.u0(new c());
        YAxis axisRight = this.Y.f80900w.getAxisRight();
        axisRight.h0(false);
        axisRight.e0(0.0f);
        axisRight.g(false);
        XAxis xAxis = this.Y.f80900w.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.r((float) com.tplink.libtputility.platform.a.b(this, 4.0f), (float) com.tplink.libtputility.platform.a.b(this, 4.0f), 0.0f);
        xAxis.p0(1.0f);
        xAxis.l0(50.0f);
        xAxis.m0(true);
        xAxis.a0(1.0f);
        xAxis.f0(true);
        xAxis.r0(5, true);
        xAxis.h(ContextCompat.getColor(this, R.color.tpds_color_text_color_hint));
        xAxis.n0(ContextCompat.getColor(this, R.color.mp_gc_traffic_usage_top_bar_divider));
        xAxis.Y(ContextCompat.getColor(this, R.color.mp_gc_traffic_usage_top_bar_divider));
        xAxis.u0(new d());
        this.Y.f80900w.h(200);
        BarChart barChart = this.Y.f80900w;
        com.tplink.tpm5.widget.chart.d dVar = new com.tplink.tpm5.widget.chart.d(barChart, barChart.getAnimator(), this.Y.f80900w.getViewPortHandler());
        dVar.r(k.e(2.0f));
        this.Y.f80900w.setRenderer(dVar);
        this.Y.f80900w.m(500);
        this.Y.f80900w.setHighlightFullBarEnabled(true);
    }

    /* access modifiers changed from: private */
    public void Y4(DialogInterface dialogInterface, int i10) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                U4(i10 != 3 ? -1 : 4);
                dialogInterface.dismiss();
            }
        }
        U4(i11);
        dialogInterface.dismiss();
    }

    private void Z3() {
        g<Intent> B3 = B3();
        int i10 = 0;
        this.Y.L.getRoot().setVisibility(this.V1.t0() ? 0 : 8);
        ClientBean clientBean = this.Z;
        if (clientBean != null) {
            this.Y.Q.setImageResource(clientBean.isOnline() ? com.tplink.tpm5.util.extensions.b.k(this.Z.getClientType()) : com.tplink.tpm5.util.extensions.b.j(this.Z.getClientType()));
            this.Y.f80893r.setText(com.tplink.tpm5.util.extensions.b.n(this.Z, this));
            if (this.V1.t0()) {
                this.Y.f80893r.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                this.Y.f80893r.setOnClickListener((View.OnClickListener) null);
            } else {
                this.Y.f80893r.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_arrow_end_primary, 0);
                this.Y.f80886k.setOnClickListener(new q3(this, B3));
            }
            this.Y.f80890o.setText(getString(R.string.message_new_device_content_mac, new Object[]{this.Z.getMac()}));
            ImageView imageView = this.Y.f80891p;
            if (!this.V1.A0(this.Z.getMac())) {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            this.Y.f80891p.setOnClickListener(new r3(this));
            if (this.Z.isOnline()) {
                x5();
            } else {
                w5();
            }
            W4(this.Z.getLinkedDeviceInfo());
            this.Y.f80883i1.setOnClickListener(new s3(this));
            this.Y.K.setOnClickListener(new t3(this));
            ClientSpeedBean L = this.V1.L(this.Z.getMac());
            if (L == null) {
                this.Y.E.setText(R.string.common_speed_no_info);
                this.Y.V2.setText(R.string.common_speed_no_info);
            } else {
                this.Y.E.setText(D3(L.getDownSpeed()));
                this.Y.V2.setText(D3(L.getDownSpeed()));
            }
            this.Y.A.setOnClickListener(new u3(this));
            this.V1.D(this.Z.getMac());
            V3();
            X3();
            U3();
            Q3();
            S3();
            Y3();
            W3();
            q5();
            r5();
            m5(new ClientTrafficUsageBean());
        }
        this.Y.f80876c.getActionLoading().setVisibility(8);
        this.Y.f80880g.setOnClickListener(new a2(this));
        if (this.V1.v0()) {
            this.Y.f80886k.setBackgroundResource(R.drawable.mp_shape_card_background_both_corner);
        } else {
            this.Y.f80886k.setBackground((Drawable) null);
        }
        if (com.tplink.design.util.accessibility.g.E(this)) {
            o3();
        }
    }

    private void Z4() {
        QosBandwidthFragment.Q4(this, B0(), false).N4(new a());
    }

    private boolean a4() {
        BandWidthBean bandWidthBean = this.f72581y1;
        return bandWidthBean != null && bandWidthBean.isHasSetBandwidth();
    }

    private void a5(boolean z10, String str) {
        String str2;
        x2.b bVar = new x2.b(this, 2132017987);
        Object[] objArr = new Object[1];
        if (z10) {
            objArr[0] = str;
            str2 = getString(R.string.client_dia_remove_from_allow_list, objArr);
        } else {
            objArr[0] = str;
            str2 = getString(R.string.network_client_block_confirm, objArr);
        }
        bVar.n(str2).B(R.string.common_block, new m3(this, z10)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private boolean b4() {
        ClientBean clientBean = this.Z;
        return (clientBean == null || clientBean.getLinkPriorityBean() == null || !this.V1.o0()) ? false : true;
    }

    private void b5() {
        FragmentManager B0 = B0();
        ClientConnectUnknownFragment clientConnectUnknownFragment = new ClientConnectUnknownFragment();
        clientConnectUnknownFragment.setCancelable(false);
        clientConnectUnknownFragment.show(B0, ClientConnectUnknownFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(ActivityResult activityResult) {
        SpeedLimitInfoBean speedLimitInfoBean;
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == -1 && b10 != null && (speedLimitInfoBean = (SpeedLimitInfoBean) b10.getSerializableExtra("SPEED_LIMIT_INFO")) != null) {
            this.Z.setSpeedLimit(speedLimitInfoBean);
            if (speedLimitInfoBean.isEnable()) {
                this.Z.setEnablePriority(false);
                this.Y.G.setContentText((String) null);
                this.Y.G.setTagText((String) null);
                this.Y.G.setVisibility(8);
                this.Y.J.K(false);
                this.Y.J.setActionChecked(false);
            }
            u5(speedLimitInfoBean.isEnable());
        }
    }

    private void c5() {
        new x2.b(this).n(getString(R.string.qos_client_priority_count_max, new Object[]{Integer.valueOf(this.V1.S())})).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        int c10 = activityResult.c();
        this.f72573b2 = this.Z.getOwnerId() == null ? "" : this.Z.getOwnerId();
        if (c10 == 2 && b10 != null) {
            ClientBean clientBean = (ClientBean) b10.getSerializableExtra("client");
            if (clientBean != null) {
                if (this.V1.x0()) {
                    this.f72578w2.v(Collections.singletonList(clientBean));
                } else if (this.V1.e0()) {
                    this.f72577v2.v(Collections.singletonList(clientBean));
                } else {
                    this.f72575i2.Y(Collections.singletonList(clientBean));
                }
                this.Y.H.setContentText(this.V1.V(clientBean));
                this.Z.setOwnerId(clientBean.getOwnerId());
            }
        } else if (c10 == 1 && b10 != null) {
            ClientBean clientBean2 = (ClientBean) b10.getSerializableExtra("client");
            if (this.V1.x0()) {
                this.f72578w2.u(clientBean2.getOwnerId(), clientBean2.getMac());
            } else if (this.V1.e0()) {
                this.f72577v2.u(clientBean2.getOwnerId(), clientBean2.getMac());
            } else {
                this.f72575i2.X(clientBean2.getOwnerId(), clientBean2.getMac());
            }
            this.Y.H.setContentText("");
            this.Z.setOwnerId("");
        }
    }

    private void d5() {
        new x2.b(this).n(getString(R.string.common_wrap_placeholder_new_line, new Object[]{getString(R.string.client_delete_device), getString(R.string.client_delete_device_tips, new Object[]{this.V1.V(this.Z)})})).B(R.string.common_delete, new i3(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            L3(b10);
        }
    }

    /* access modifiers changed from: private */
    public void e5(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        if (bool.booleanValue()) {
            finish();
        } else {
            nk.b.D(getString(R.string.common_save_failed), this.Y.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            N3(b10);
        }
    }

    private void f5() {
        if (this.Y.J.getActionSwitch().isChecked()) {
            new x2.b(this).J(R.string.device_clients_high_priority_for).I(new String[]{getString(R.string.client_duration_always), getString(R.string.common_hour), getString(R.string.common_two_hour), getString(R.string.common_four_hour)}, t3(), new o3(this)).O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            M3(activityResult.b());
            this.V1.J();
        }
    }

    private void g5() {
        new x2.b(this).n(getString(R.string.sub_page_bandwidth_set_tip)).B(R.string.common_set, new f2(this)).r(R.string.common_cancel, new g2(this)).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            P3(b10);
        }
    }

    private void h5() {
        new ClientRandomMacGuideFragment().show(B0(), ClientRandomMacGuideFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initAccessControlView$29", new Object[]{view}))) {
            if (this.V1.t0()) {
                onPageReadOnly(this.Y.getRoot());
                return;
            }
            boolean H0 = this.V1.H0();
            String n10 = com.tplink.tpm5.util.extensions.b.n(this.Z, this);
            if (this.f72572b1) {
                l5(H0, n10);
            } else {
                a5(H0, n10);
            }
        }
    }

    private void i5(LinkedDeviceBean linkedDeviceBean) {
        int i10 = 1;
        boolean z10 = linkedDeviceBean.getConnectionType() != null && com.tplink.tpm5.util.extensions.b.L(linkedDeviceBean.getConnectionType());
        if (!this.f72579x1 || linkedDeviceBean.getSignalStrength() == null) {
            int prioritySignal = z10 ? linkedDeviceBean.getPrioritySignal() : -1;
            if (linkedDeviceBean.getSignalStrength() == null) {
                this.Y.f80883i1.setOnClickListener(new b(linkedDeviceBean, prioritySignal));
            }
            if (prioritySignal > 0) {
                this.f72579x1 = true;
                this.Y.f80883i1.setVisibility(0);
                this.Y.f80898v1.setText(C3(prioritySignal));
                this.Y.f80898v1.setTextSize(18.0f);
                return;
            }
        } else {
            if (z10) {
                i10 = linkedDeviceBean.getSignalValue();
            }
            if (i10 <= 0) {
                this.f72579x1 = false;
                this.Y.f80883i1.setVisibility(0);
                this.Y.f80898v1.setText(com.tplink.tpm5.util.spannable.d.H().k(this, R.string.common_unit_dbm, String.valueOf(i10), "sans-serif-medium", -1));
                return;
            }
        }
        this.Y.f80883i1.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j4() {
        ClientBean clientBean = this.Z;
        if (clientBean == null || TextUtils.isEmpty(clientBean.getMac())) {
            return getString(R.string.address_detail_mac_address);
        }
        return com.tplink.design.util.accessibility.g.t(new String[]{getString(R.string.address_detail_mac_address), this.Z.getMac().replaceAll("-", "")}, Boolean.TRUE);
    }

    private void j5(LinkedDeviceBean linkedDeviceBean) {
        if (linkedDeviceBean == null || !com.tplink.tpm5.util.extensions.b.L(linkedDeviceBean.getConnectionType())) {
            this.Y.f80883i1.setVisibility(8);
            return;
        }
        i5(linkedDeviceBean);
        p.t().s0(a.c.I4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k4() {
        ClientBean clientBean = this.Z;
        if (clientBean == null || TextUtils.isEmpty(clientBean.getIp())) {
            return getString(R.string.advanced_ip);
        }
        return com.tplink.design.util.accessibility.g.t(new String[]{getString(R.string.advanced_ip), this.Z.getIp()}, Boolean.TRUE);
    }

    private void k5() {
        new x2.b(this).d(false).m(R.string.client_speed_limit_turn_on_high_priority).B(R.string.client_speed_limit_turn_on_anyway, new i2(this)).r(R.string.common_cancel, new j2(this)).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l4() {
        if (this.Y.f80884i2.getVisibility() == 0) {
            return com.tplink.design.util.accessibility.g.s(this.Y.f80905x2.getText().toString(), getString(R.string.accessibility_data_loading_failed));
        } else if (this.Y.f80899v2.getVisibility() == 0) {
            return com.tplink.design.util.accessibility.g.s(this.Y.f80905x2.getText().toString(), getString(R.string.mp_gc_traffic_usage_announce_refreshing_data));
        } else {
            return com.tplink.design.util.accessibility.g.s(this.Y.f80905x2.getText().toString(), this.Y.f80901w2.getText().toString(), getString(R.string.mp_gc_traffic_download_traffic_text, new Object[]{this.Y.f80903x.getText()}), getString(R.string.mp_gc_traffic_upload_traffic_text, new Object[]{this.Y.f80906y.getText()}));
        }
    }

    private void l5(boolean z10, String str) {
        String str2;
        x2.b bVar = new x2.b(this);
        Object[] objArr = new Object[1];
        if (z10) {
            objArr[0] = str;
            str2 = getString(R.string.client_dia_add_to_allow_list, objArr);
        } else {
            objArr[0] = str;
            str2 = getString(R.string.network_client_unblock_tip, objArr);
        }
        bVar.n(str2).B(R.string.unblock, new j3(this, z10)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String m4() {
        SpeedLimitInfoBean speedLimit = this.Z.getSpeedLimit();
        if (speedLimit == null || !speedLimit.isEnable()) {
            return com.tplink.design.util.accessibility.g.s(getString(R.string.client_speed_limit), getString(R.string.common_off));
        } else if (speedLimit.getDownload() != null && speedLimit.getUpload() != null) {
            return F3(speedLimit.getDownload().getSpeed(), speedLimit.getUpload().getSpeed());
        } else {
            return com.tplink.design.util.accessibility.g.s(getString(R.string.client_speed_limit), getString(R.string.common_off));
        }
    }

    private void m5(ClientTrafficUsageBean clientTrafficUsageBean) {
        if (this.V1.F0()) {
            this.Y.f80903x.setText(com.tplink.tpm5.util.spannable.d.H().e(this, FlowUnitUtils.f((double) clientTrafficUsageBean.getTrafficUsageDownload()), H3(clientTrafficUsageBean.getTrafficUsageDownload()), -1));
            this.Y.f80903x.setVisibility(0);
            this.Y.f80906y.setText(com.tplink.tpm5.util.spannable.d.H().e(this, FlowUnitUtils.f((double) clientTrafficUsageBean.getTrafficUsageUpload()), H3(clientTrafficUsageBean.getTrafficUsageUpload()), -1));
            this.Y.f80906y.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            float f10 = 0.0f;
            float f11 = 0.0f;
            for (int i10 = 0; i10 < 24; i10++) {
                float[] fArr = {0.0f, 0.0f};
                if (clientTrafficUsageBean.getTrafficUsedListDownload().size() > i10) {
                    float longValue = (float) clientTrafficUsageBean.getTrafficUsedListDownload().get(i10).longValue();
                    fArr[0] = longValue;
                    f10 += longValue;
                }
                if (clientTrafficUsageBean.getTrafficUsedListUpload().size() > i10) {
                    float longValue2 = (float) clientTrafficUsageBean.getTrafficUsedListUpload().get(i10).longValue();
                    fArr[1] = longValue2;
                    f10 += longValue2;
                }
                f11 = Math.max(f11, fArr[0] + fArr[1]);
                arrayList.add(new BarEntry(((float) i10) + 0.5f, fArr));
            }
            this.Y.f80900w.E((com.github.mikephil.charting.highlight.d) null);
            this.Y.f80900w.setMarker((com.github.mikephil.charting.components.d) null);
            if (f10 == 0.0f) {
                this.Y.f80900w.getAxisLeft().c0(102400.0f);
            } else {
                this.Y.f80900w.getAxisLeft().c0(f11);
            }
            if (this.Y.f80900w.getData() == null || ((com.github.mikephil.charting.data.a) this.Y.f80900w.getData()).m() <= 0) {
                com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, "total");
                bVar.a2(0);
                bVar.b2(new String[]{"total", "client"});
                bVar.z1(ContextCompat.getColor(this, R.color.tpds_green), ContextCompat.getColor(this, R.color.tpds_orange));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                com.github.mikephil.charting.data.a aVar = new com.github.mikephil.charting.data.a((List<m2.a>) arrayList2);
                aVar.L(new e());
                aVar.T(0.8f);
                this.Y.f80900w.setData(aVar);
            } else {
                com.github.mikephil.charting.data.b bVar2 = (com.github.mikephil.charting.data.b) ((com.github.mikephil.charting.data.a) this.Y.f80900w.getData()).k(0);
                bVar2.O1(arrayList);
                bVar2.z1(ContextCompat.getColor(this, R.color.tpds_green), ContextCompat.getColor(this, R.color.tpds_orange));
                ((com.github.mikephil.charting.data.a) this.Y.f80900w.getData()).E();
                this.Y.f80900w.O();
            }
            this.Y.f80900w.invalidate();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String n4() {
        String[] strArr = new String[3];
        strArr[0] = this.Z.getName();
        strArr[1] = getString(this.Z.isOnline() ? R.string.common_online : R.string.common_offline);
        strArr[2] = this.Y.f80894s.getVisibility() == 0 ? getString(R.string.client_list_new_label) : "";
        return com.tplink.design.util.accessibility.g.s(strArr);
    }

    /* access modifiers changed from: private */
    public void n5(Boolean bool) {
        String str;
        if (bool == null) {
            str = getString(R.string.parent_control_reach_limit, new Object[]{Integer.valueOf(this.V1.x0() ? this.f72578w2.j() : this.V1.e0() ? this.f72577v2.j() : this.f72575i2.x())});
            this.Y.H.setContentText(this.V1.V(this.Z));
        } else if (!bool.booleanValue()) {
            this.Z.setOwnerId(this.f72573b2);
            this.Y.H.setContentText(this.V1.V(this.Z));
            str = getString(R.string.common_save_failed);
        } else {
            return;
        }
        nk.b.D(str, this.Y.getRoot());
    }

    private void o3() {
        if (this.Y.f80883i1.getVisibility() != 8) {
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.H(this.Y.f80896u);
            cVar.K(this.Y.f80883i1.getId(), 3, this.Y.C.getId(), 4);
            cVar.K(this.Y.f80883i1.getId(), 6, this.Y.C.getId(), 6);
            cVar.K(this.Y.f80883i1.getId(), 7, this.Y.f80908y2.getId(), 6);
            cVar.K(this.Y.C.getId(), 4, this.Y.f80883i1.getId(), 3);
            cVar.K(this.Y.f80908y2.getId(), 4, this.Y.f80883i1.getId(), 3);
            cVar.K(this.Y.f80908y2.getId(), 7, this.Y.f80896u.getId(), 7);
            cVar.r(this.Y.f80896u);
            this.Y.O2.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o4() {
        return getString(R.string.client_detail_device_name_hint);
    }

    private void o5(LinkedDeviceBean linkedDeviceBean) {
        if (linkedDeviceBean != null || (this.Z.isOnline() && this.V1.l0())) {
            this.Y.f80881h.setVisibility(0);
        } else {
            this.Y.f80881h.setVisibility(8);
        }
        if (b4()) {
            this.Y.f80909z.setVisibility(0);
        } else {
            this.Y.f80909z.setVisibility(8);
        }
        q5();
    }

    private void p3(boolean z10) {
        this.Y.J.setEnabled(false);
        this.Y.G.setEnabled(false);
        this.Y.J.getActionSwitch().setStateLoading(true);
        this.Y.J.getActionSwitch().setClickable(false);
        if (!z10) {
            v5(false);
        } else if (!this.S || this.W < this.X) {
            O3();
        } else {
            this.Y.J.setActionChecked(false);
            c5();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String p4(String str, String str2, String str3) {
        return q7.t(this, com.tplink.design.util.accessibility.g.s(str, str2, str3));
    }

    private void p5(boolean z10) {
        int i10 = -1;
        this.Z.setRemainTime(z10 ? -1 : 0);
        ClientBean clientBean = this.Z;
        if (!z10) {
            i10 = 0;
        }
        clientBean.setTimePeriod(Integer.valueOf(i10));
        s5(z10);
    }

    private void q3(ClientBean clientBean) {
        if (clientBean != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(clientBean);
            this.V1.j1(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(g gVar, View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initClientIsolationView$30", new Object[]{view}))) {
            if (this.V1.t0()) {
                onPageReadOnly(this.Y.getRoot());
            } else {
                J3(gVar, ClientDetailIsolationActivity.class, "deviceIsolation");
            }
        }
    }

    private void q5() {
        c1 c1Var = this.Y;
        boolean z10 = false;
        c1Var.H.K(c1Var.B.getVisibility() == 0 || this.Y.f80907y1.getVisibility() == 0);
        c1 c1Var2 = this.Y;
        TPSingleLineItemView tPSingleLineItemView = c1Var2.f80909z;
        if (c1Var2.P.getVisibility() == 0) {
            z10 = true;
        }
        tPSingleLineItemView.K(z10);
    }

    private g<Intent> r3() {
        return registerForActivityResult(new b.n(), new c2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initClientPriorityView$34", new Object[]{view}))) {
            if (this.V1.t0()) {
                onPageReadOnly(this.Y.getRoot());
            } else {
                f5();
            }
        }
    }

    private void r5() {
        int i10;
        if (this.f72572b1) {
            this.Y.f80875b2.setVisibility(0);
            this.Y.f80880g.setVisibility(8);
            i10 = R.drawable.svg_client_block;
        } else if (this.f72574i1) {
            this.Y.f80880g.setVisibility(this.Z.isOnline() ? 0 : 8);
            this.Y.f80875b2.setVisibility(8);
            i10 = R.drawable.svg_forbidden;
        } else if (this.Z.isEnablePriority() && this.V1.s0()) {
            this.Y.f80875b2.setVisibility(8);
            this.Y.f80880g.setVisibility(8);
            i10 = R.drawable.svg_star;
        } else if (!this.Z.isSpeedLimitEnabled() || !this.V1.D0()) {
            i10 = -1;
        } else {
            this.Y.f80875b2.setVisibility(8);
            this.Y.f80880g.setVisibility(8);
            i10 = R.drawable.svg_speed_limit;
        }
        this.Y.I.setVisibility((!this.V1.s0() || this.f72572b1) ? 8 : 0);
        if (i10 != -1) {
            this.Y.f80892q.setVisibility(0);
            this.Y.f80892q.setImageResource(i10);
            return;
        }
        this.Y.f80892q.setVisibility(8);
        this.Y.f80875b2.setVisibility(8);
        this.Y.f80880g.setVisibility(8);
    }

    private g<Intent> s3() {
        return registerForActivityResult(new b.n(), new g3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(CompoundButton compoundButton, boolean z10, boolean z11) {
        int i10 = 8;
        if (!z11) {
            TPTwoLineItemView tPTwoLineItemView = this.Y.G;
            if (z10) {
                i10 = 0;
            }
            tPTwoLineItemView.setVisibility(i10);
            this.Y.J.K(z10);
        } else if (this.V1.t0()) {
            onPageReadOnly(this.Y.getRoot());
            this.Y.J.getActionSwitch().toggle();
            this.Y.J.F(false);
            this.Y.J.getActionSwitch().setClickable(false);
            return;
        } else if (!z10 || !this.V1.D0() || !this.Z.isSpeedLimitEnabled()) {
            TPTwoLineItemView tPTwoLineItemView2 = this.Y.G;
            if (z10) {
                i10 = 0;
            }
            tPTwoLineItemView2.setVisibility(i10);
            this.Y.J.K(z10);
            p3(z10);
        } else {
            this.Y.J.setActionChecked(false);
            k5();
        }
        sk.c.k().v("CategoryButtonClicks", a.C0470a.I0, a.c.f59454u3);
    }

    private void s5(boolean z10) {
        if (!z10 || !this.V1.s0()) {
            this.Y.G.setVisibility(8);
            this.Y.G.setContentText((String) null);
            this.Y.G.setTagText((String) null);
            this.Y.J.K(false);
        } else {
            X4();
            this.Y.G.setVisibility(0);
            this.Y.J.K(true);
        }
        r5();
        this.Y.J.setActionChecked(z10);
    }

    private int t3() {
        if (this.Z.getTimePeriod() == null) {
            return 0;
        }
        if (!this.V1.y0() && !this.V1.f0()) {
            return -1;
        }
        int intValue = this.Z.getTimePeriod().intValue();
        if (intValue == 3600) {
            return 1;
        }
        if (intValue != 7200) {
            return intValue != 14400 ? 0 : 3;
        }
        return 2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(g gVar, View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initFamilyMemberView$22", new Object[]{view}))) {
            if (this.V1.t0()) {
                onPageReadOnly(this.Y.getRoot());
            } else {
                I3(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public void t5(boolean z10) {
        if (z10) {
            this.Y.Y.setVisibility(0);
            this.Y.Z.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.client_random_mac_address_tip_detail, getString(R.string.common_learn_more), true, C1(16842907), C1(R.attr.textColorLinkVariant), new z1(this)));
            this.Y.Z.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
            this.Y.W.setOnClickListener(new k2(this));
            return;
        }
        this.V1.m1(this.Z.getMac(), false);
        this.Y.Y.setVisibility(8);
    }

    private String u3() {
        StringBuilder sb2;
        String interfaceType = this.Z.getInterfaceType();
        LinkedDeviceBean linkedDeviceInfo = this.Z.getLinkedDeviceInfo();
        String string = getString(R.string.wireless_main_network);
        String string2 = getString(R.string.onboarding_mlo_network_title);
        String string3 = getString(R.string.wireless_guest_network);
        String string4 = getString(R.string.wireless_iot_network);
        String i10 = com.tplink.tpm5.util.extensions.b.i(this, linkedDeviceInfo);
        List<EnumConnectionType> connectionType = linkedDeviceInfo != null ? linkedDeviceInfo.getConnectionType() : null;
        if (i10 == null || connectionType == null) {
            return h0.f73000b.equals(interfaceType) ? string : h0.f73003e.equals(interfaceType) ? string2 : "guest".equals(interfaceType) ? string3 : "iot".equals(interfaceType) ? string4 : "";
        }
        if (com.tplink.tpm5.util.extensions.b.L(connectionType)) {
            if (h0.f73000b.equals(interfaceType)) {
                sb2 = new StringBuilder();
                sb2.append(string);
            } else if (h0.f73003e.equals(interfaceType)) {
                sb2 = new StringBuilder();
                sb2.append("(");
                sb2.append(getString(R.string.client_sort_connection_type_mlo));
                sb2.append(")");
                return sb2.toString();
            } else if ("guest".equals(interfaceType)) {
                sb2 = new StringBuilder();
                sb2.append(string3);
            } else if ("iot".equals(interfaceType)) {
                sb2 = new StringBuilder();
                sb2.append(string4);
            }
            sb2.append("(");
            sb2.append(i10);
            sb2.append(")");
            return sb2.toString();
        }
        return i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initMeshView$33", new Object[]{view}))) {
            if (this.V1.t0()) {
                onPageReadOnly(this.Y.getRoot());
            } else {
                J3(this.f72582y2, ClientMeshTechnologyActivity.class, a.c.O4);
            }
        }
    }

    private void u5(boolean z10) {
        this.Y.f80907y1.setContentText(G3(z10));
        r5();
    }

    private g<Intent> v3() {
        return registerForActivityResult(new b.n(), new d2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initSpeedLimitView$38", new Object[]{view}))) {
            if (this.V1.t0()) {
                onPageReadOnly(this.Y.getRoot());
            } else {
                K3();
            }
        }
    }

    /* access modifiers changed from: private */
    public void v5(boolean z10) {
        p5(z10);
        V4();
    }

    private g<Intent> w3() {
        return registerForActivityResult(new b.n(), new x2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initTrafficUsageChartView$43", new Object[]{view}))) {
            Bundle bundle = new Bundle();
            ClientTrafficUsageBean f10 = this.V1.N().f();
            if (f10 == null) {
                f10 = new ClientTrafficUsageBean(this.Z.getName(), this.Z.getClientType(), this.Z.getCustomClientType(), this.Z.getMac(), 0, 0, new ArrayList(), new ArrayList());
            }
            bundle.putSerializable(TrafficUsageClientActivity.f43249v1, ni.a.h(f10));
            R1("tplink://modular.platform/feature/traffic_usage/traffic_client_usage", bundle);
            p.t().n1(this.Z.isOnline());
            p.t().s0("trafficUsage");
        }
    }

    private void w5() {
        this.Y.f80896u.setVisibility(8);
        this.Y.f80881h.setVisibility(8);
        this.Y.f80888m.setVisibility(8);
        this.Y.f80889n.setVisibility(8);
        this.Y.P.setVisibility(8);
        if (this.Z.getLastOnlineTime() == null || this.Z.getLastOnlineTime().intValue() == 0) {
            this.Y.f80895t.setVisibility(8);
            return;
        }
        this.Y.f80895t.setVisibility(0);
        this.Y.f80895t.setText(getString(R.string.device_client_last_online_time, new Object[]{jk.a.g(this, ((long) this.Z.getLastOnlineTime().intValue()) * 1000)}));
    }

    private void x3() {
        if (this.V1.u0() && this.Z.isOnline() && this.V1.b0()) {
            this.V1.i1(this.Z.getMac());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(g gVar, View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initView$16", new Object[]{view}))) {
            J3(gVar, ClientInfoEditActivity.class, "clientDetail");
        }
    }

    private void x5() {
        String str;
        TextView textView;
        this.Y.Q.setImageResource(com.tplink.tpm5.util.extensions.b.k(this.Z.getClientType()));
        if (TextUtils.isEmpty(this.Z.getIpv6())) {
            this.Y.f80889n.setVisibility(8);
            textView = this.Y.f80888m;
            str = getString(R.string.device_detail_ip_format, new Object[]{this.Z.getIp()});
        } else {
            this.Y.f80889n.setVisibility(0);
            this.Y.f80888m.setText(getString(R.string.device_detail_ipv4_format, new Object[]{this.Z.getIp()}));
            textView = this.Y.f80889n;
            str = getString(R.string.device_detail_ipv6_format, new Object[]{this.Z.getIpv6()});
        }
        textView.setText(str);
        this.Y.f80896u.setVisibility((!this.V1.u0() || this.f72576v1) ? 8 : 0);
        this.Y.f80888m.setVisibility(0);
        this.Y.f80876c.K(false);
        this.Y.A.setVisibility(8);
        if (this.Z.getOnlineTime() == null || this.Z.getOnlineTime().intValue() == 0) {
            this.Y.f80895t.setVisibility(8);
            return;
        }
        this.Y.f80895t.setVisibility(0);
        this.Y.f80895t.setText(getString(R.string.device_client_online_time, new Object[]{jk.a.c0(this, this.Z.getOnlineTime().intValue())}));
    }

    private g<Intent> y3() {
        return registerForActivityResult(new b.n(), new h3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initView$17", new Object[]{view}))) {
            h5();
        }
    }

    private GenericDevice z3(List<GenericDevice> list, LinkedDeviceBean linkedDeviceBean) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (linkedDeviceBean.getDeviceId().equals(list.get(i10).getDeviceId())) {
                return list.get(i10);
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientDetailActivity", "lambda$initView$18", new Object[]{view}))) {
            j5(this.Z.getLinkedDeviceInfo());
        }
    }

    public void U4(int i10) {
        int i11 = i10 > 0 ? i10 * 3600 : -1;
        if (i11 != this.Z.getRemainTime()) {
            this.Z.setRemainTime(i11);
            if (this.V1.y0() || this.V1.f0()) {
                this.Z.setTimePeriod(Integer.valueOf(i11));
            }
            X4();
            V4();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.V1.K().j(this, new m2(this));
        this.V1.a0().j(this, new p2(this));
        this.V1.Z().j(this, new q2(this));
        this.V1.G().j(this, new r2(this));
        this.V1.H().j(this, new s2(this));
        this.V1.Q().j(this, new t2(this));
        this.V1.U().j(this, new u2(this));
        this.f72575i2.r().j(this, new w2(this));
        this.f72577v2.i().j(this, new w2(this));
        this.f72578w2.i().j(this, new w2(this));
        this.V1.Y().j(this, new n2(this));
        if (this.V1.F0()) {
            this.V1.N().j(this, new o2(this));
            long currentTimeMillis = System.currentTimeMillis();
            if (!this.Z.isOnline() && this.Z.getLastOnlineTime() != null) {
                currentTimeMillis = ((long) this.Z.getLastOnlineTime().intValue()) * 1000;
            }
            this.Y.f80901w2.setText(jk.a.i(this, currentTimeMillis));
            this.V1.M(currentTimeMillis, this.Z.getMac());
        }
        R3();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        this.V1.n1();
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        x3();
        sk.c.k().u("CategoryClientDetail", "ActionEnter");
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
        if (com.tplink.tpm5.util.talkback.b.a(this) && view != null) {
            ExtensionsKt.c0(view);
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        i iVar = new i((FragmentActivity) this);
        this.f72575i2 = (a1) new w0((androidx.lifecycle.a1) this, (w0.b) iVar).a(a1.class);
        this.f72577v2 = (com.tplink.tpm5.component.network.client.viewmodel.e) new w0((androidx.lifecycle.a1) this, (w0.b) iVar).a(com.tplink.tpm5.component.network.client.viewmodel.e.class);
        this.f72578w2 = (m4) new w0((androidx.lifecycle.a1) this, (w0.b) iVar).a(m4.class);
        c1 c10 = c1.c(getLayoutInflater());
        this.Y = c10;
        setContentView((View) c10.getRoot());
        i1 i1Var = (i1) new w0((androidx.lifecycle.a1) this, (w0.b) new i((FragmentActivity) this)).a(i1.class);
        this.V1 = i1Var;
        i1Var.P();
        A3();
        Z3();
    }
}
