package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.GridLayout;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.qos.adpater.b0;
import com.tplink.tpm5.component.network.qos.adpater.g;
import com.tplink.tpm5.component.network.qos.bean.QoSModeBean;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumBandwidthMode;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import com.tplink.tpm5.component.network.qos.repository.bo.QosBean;
import com.tplink.tpm5.component.network.qos.view.QosBandwidthFragment;
import com.tplink.tpm5.component.network.qos.viewmodel.w0;
import gk.o4;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import sb.d;

public class QoSSettingActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public o4 Q;
    /* access modifiers changed from: private */
    public w0 S;
    private g W;
    private b0 X;
    private int Y;
    private int Z;

    /* renamed from: b1  reason: collision with root package name */
    private QosBandwidthFragment f74385b1 = null;

    /* renamed from: i1  reason: collision with root package name */
    private sb.c f74386i1;

    class a implements b0.a {
        a() {
        }

        public void a(View view) {
            if (QoSSettingActivity.this.S.M()) {
                QoSSettingActivity qoSSettingActivity = QoSSettingActivity.this;
                qoSSettingActivity.onPageReadOnly(qoSSettingActivity.Q.getRoot());
            } else if (com.tplink.design.util.accessibility.g.q(QoSSettingActivity.this)) {
                QoSSettingActivity.this.w3((ClientBean) view.getTag());
            } else {
                QoSSettingActivity.this.B3(view);
            }
        }

        public void b(View view) {
            if (QoSSettingActivity.this.S.M()) {
                QoSSettingActivity qoSSettingActivity = QoSSettingActivity.this;
                qoSSettingActivity.onPageReadOnly(qoSSettingActivity.Q.getRoot());
                return;
            }
            QoSSettingActivity.this.y3((ClientBean) view.getTag());
        }
    }

    class b implements QosBandwidthFragment.c {
        b() {
        }

        public void e() {
        }

        public void f() {
            QoSSettingActivity.this.finish();
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74389a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode[] r0 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74389a = r0
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STANDARD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74389a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.GAMING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74389a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.SURFING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74389a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.CHATING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74389a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STEAMING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74389a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STREAMING_MEDIA     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74389a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.ONLINE_CONFERENCE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74389a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.SOCIAL     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74389a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.CUSTOM     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.view.QoSSettingActivity.c.<clinit>():void");
        }
    }

    private void A3() {
        new x2.b(this).m(R.string.qos_bandwidth_set_total_before_qos).B(R.string.common_set, new w0(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void B3(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_remove, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new y0(this, (ClientBean) view.getTag())).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public void C3(k<BandWidthBean> kVar) {
        if (kVar != null && kVar.c() != null) {
            BandWidthBean c10 = kVar.c();
            z3(c10.isHasSetBandwidth() && (c10.isEnable() || !this.S.P()));
            if (c10.isHasSetBandwidth()) {
                if (this.S.P()) {
                    this.Q.f84075p.setVisibility(0);
                    this.Q.f84082w.setVisibility(0);
                } else {
                    this.Q.f84082w.setVisibility(8);
                    this.Q.f84075p.setVisibility(8);
                }
                this.Q.f84083x.setActionChecked(c10.isEnable());
                if (c10.isEnable() || !this.S.P()) {
                    E3(this.S.x());
                    F3();
                }
                this.Q.f84074o.setVisibility(8);
                return;
            }
            this.Q.f84074o.setVisibility(0);
            this.Q.f84082w.setVisibility(8);
            this.Q.f84075p.setVisibility(8);
        }
    }

    private void D3() {
        int i10;
        GridLayout gridLayout;
        if (com.tplink.design.util.accessibility.g.E(this)) {
            gridLayout = this.Q.f84065f;
            i10 = 1;
        } else {
            gridLayout = this.Q.f84065f;
            i10 = 2;
        }
        gridLayout.setColumnCount(i10);
    }

    /* access modifiers changed from: private */
    public void G3(QosBean qosBean) {
        if (qosBean != null) {
            this.W.s(qosBean.getQosMode());
            this.Q.f84070k.setText(Q2(qosBean.getQosMode()));
        }
    }

    private int P2(ClientBean clientBean) {
        if (clientBean.getTimePeriod() == null) {
            return 0;
        }
        if (!this.S.N()) {
            return -1;
        }
        int intValue = clientBean.getTimePeriod().intValue();
        if (intValue == 3600) {
            return 1;
        }
        if (intValue != 7200) {
            return intValue != 14400 ? 0 : 3;
        }
        return 2;
    }

    private int Q2(EnumQosMode enumQosMode) {
        switch (c.f74389a[enumQosMode.ordinal()]) {
            case 1:
                return R.string.network_qos_standard_mode_tip;
            case 2:
                return R.string.network_qos_game_mode_tip;
            case 3:
                return R.string.network_qos_read_mode_tip;
            case 4:
                return R.string.network_qos_chat_mode_tip;
            case 5:
            case 6:
                return R.string.network_qos_video_mode_tip;
            case 7:
                return R.string.network_qos_conference_mode_tip;
            case 8:
                return R.string.network_qos_social_mode_tip;
            default:
                return R.string.network_qos_custom_mode_tip;
        }
    }

    private List<QoSModeBean> R2(boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (EnumQosMode qoSModeBean : z10 ? EnumQosMode.getHomeCareEnumQosModeList() : EnumQosMode.getTMEnumQosModeList()) {
            arrayList.add(new QoSModeBean(qoSModeBean, false));
        }
        return arrayList;
    }

    private void S2(boolean z10) {
        this.Q.f84083x.setActionChecked(z10);
        if (!z10 || !this.S.L()) {
            if (z10) {
                this.Q.f84061b.setVisibility(0);
                E3(this.S.x());
            } else {
                this.Q.f84061b.setVisibility(8);
            }
            z3(z10);
            if (this.S.A() != null && this.S.A().isHasSetBandwidth()) {
                com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
                BandWidthBean A = this.S.A();
                A.setEnable(z10);
                A.setBandwidthMode(EnumBandwidthMode.CUSTOM);
                this.S.h0(A);
                return;
            }
            return;
        }
        t3(false);
        this.M.postDelayed(new x0(this), 1000);
    }

    private void T2() {
        int i10;
        if (this.S.w() > 0) {
            this.Y = this.S.s();
            i10 = this.S.w();
        } else {
            i10 = 0;
            this.Y = 0;
        }
        this.Z = i10;
    }

    private void U2() {
        g gVar = new g(this, R2(this.S.N()), false, this.S.N());
        this.W = gVar;
        gVar.setHasStableIds(true);
        this.W.r(new v0(this));
        this.Q.f84069j.setLayoutManager(new GridLayoutManager(this, 3));
        this.Q.f84069j.setAdapter(this.W);
        this.Q.f84069j.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    private void V2() {
        l2(R.string.qos_main_title);
        this.Q.f84062c.setActionIcon((int) R.drawable.mp_svg_add);
        this.Q.f84062c.setActionIconTint(C1(R.attr.colorPrimary));
        this.Q.f84062c.setActionListener(new m0(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f84062c.getAction()).r(new n0(this));
        if (this.S.M()) {
            this.Q.f84066g.getRoot().setVisibility(0);
            this.Q.f84066g.f81672b.setText(R.string.manager_permission_note_tip);
            this.Q.f84067h.getRoot().setVisibility(0);
        }
        this.Q.f84083x.setActionCheckedChangeListener(new o0(this));
        this.Q.f84073n.setOnClickListener(new p0(this));
        U2();
        this.Q.f84085z.setOnClickListener(new q0(this));
        this.Q.A.getAction().setOnClickListener(new r0(this));
        b0 b0Var = new b0(this, this.S.x());
        this.X = b0Var;
        b0Var.q(new a());
        this.Q.f84081v.setLayoutManager(new LinearLayoutManager(this));
        this.Q.f84081v.setAdapter(this.X);
        T2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2() {
        this.Q.f84083x.setActionChecked(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.S.M()) {
            onPageReadOnly(this.Q.getRoot());
            return;
        }
        QoSModeBean qoSModeBean = (QoSModeBean) view.getTag();
        r3(qoSModeBean);
        this.W.s(qoSModeBean.getQosMode());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f74386i1 == null) {
            this.f74386i1 = new sb.c();
        }
        if (!this.f74386i1.b(d.b("com/tplink/tpm5/component/network/qos/view/QoSSettingActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.S.M()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                s3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z2() {
        return getString(R.string.common_add);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.M()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f84083x.setActionChecked(!z10);
            return;
        }
        S2(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.f74386i1 == null) {
            this.f74386i1 = new sb.c();
        }
        if (!this.f74386i1.b(d.b("com/tplink/tpm5/component/network/qos/view/QoSSettingActivity", "lambda$initView$7", new Object[]{view}))) {
            if (this.S.M()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                u3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.f74386i1 == null) {
            this.f74386i1 = new sb.c();
        }
        if (!this.f74386i1.b(d.b("com/tplink/tpm5/component/network/qos/view/QoSSettingActivity", "lambda$initView$8", new Object[]{view}))) {
            if (this.S.M()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                t3(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        if (this.f74386i1 == null) {
            this.f74386i1 = new sb.c();
        }
        if (!this.f74386i1.b(d.b("com/tplink/tpm5/component/network/qos/view/QoSSettingActivity", "lambda$initView$9", new Object[]{view}))) {
            if (this.S.M()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                t3(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(ClientBean clientBean, DialogInterface dialogInterface, int i10) {
        this.S.e0(clientBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(QosBean qosBean) {
        if (qosBean != null) {
            this.S.j0(qosBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(DialogInterface dialogInterface, int i10) {
        t3(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(ClientBean clientBean, AdapterView adapterView, View view, int i10, long j10) {
        if (clientBean != null) {
            w3(clientBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(List list) {
        T2();
        E3(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(Integer num) {
        if (num != null && num.intValue() != 0) {
            TPSnackBar.p(this.Q.f84068i, getString(R.string.common_failed), (l<? super TPSnackBar.a, d1>) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(Boolean bool) {
        if (bool != null) {
            T2();
            if (!bool.booleanValue()) {
                TPSnackBar.p(this.Q.f84068i, getString(R.string.common_failed), (l<? super TPSnackBar.a, d1>) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool != null && !bool.booleanValue()) {
            TPSnackBar.p(this.Q.getRoot(), getString(R.string.common_failed), (l<? super TPSnackBar.a, d1>) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o3() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.qos_bandwidth_total_bandwidth_title), getString(R.string.mp_qos_dpi_download_bandwidth_ada_tip, new Object[]{getString(R.string.common_complete_unit_mbps, new Object[]{this.S.y()})}), getString(R.string.mp_qos_dpi_upload_bandwidth_ada_tip, new Object[]{getString(R.string.common_complete_unit_mbps, new Object[]{this.S.z()})}));
    }

    /* access modifiers changed from: private */
    /* renamed from: q3 */
    public void h3(DialogInterface dialogInterface, int i10, ClientBean clientBean) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                p3(i10 != 3 ? -1 : 4, clientBean);
                dialogInterface.dismiss();
            }
        }
        p3(i11, clientBean);
        dialogInterface.dismiss();
    }

    private void r3(QoSModeBean qoSModeBean) {
        if (!this.S.J()) {
            A3();
        }
        if (qoSModeBean != null) {
            QosBean qosBean = new QosBean(qoSModeBean.getQosMode());
            this.Q.f84070k.setText(Q2(qoSModeBean.getQosMode()));
            if (EnumQosMode.CUSTOM == qosBean.getQosMode()) {
                if (this.S.u() != null) {
                    qosBean.setCustomDetail(this.S.u().getCustomDetail());
                }
                x3(qosBean);
                return;
            }
            this.S.j0(qosBean);
        }
    }

    private void s3() {
        if (this.S.w() <= 0 || this.Y < this.Z) {
            new QosClientSelectFragment().show(B0(), QosClientSelectFragment.class.getName());
        } else {
            v3();
        }
    }

    private void t3(boolean z10) {
        QosBandwidthFragment qosBandwidthFragment = this.f74385b1;
        if (qosBandwidthFragment == null || !qosBandwidthFragment.isAdded()) {
            QosBandwidthFragment Q4 = QosBandwidthFragment.Q4(this, B0(), z10);
            this.f74385b1 = Q4;
            Q4.N4((QosBandwidthFragment.c) null);
        }
    }

    private void u3() {
        QosBandwidthFragment qosBandwidthFragment = this.f74385b1;
        if (qosBandwidthFragment == null || !qosBandwidthFragment.isAdded()) {
            QosBandwidthFragment Q4 = QosBandwidthFragment.Q4(this, B0(), true);
            this.f74385b1 = Q4;
            Q4.N4(new b());
        }
    }

    private void v3() {
        new x2.b(this).n(getString(R.string.qos_client_priority_count_max, new Object[]{Integer.valueOf(this.S.w())})).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void w3(ClientBean clientBean) {
        new x2.b(this).n(getString(R.string.network_qos_client_remove_tip, new Object[]{com.tplink.tpm5.util.extensions.b.n(clientBean, this)})).r(R.string.common_cancel, new s0()).B(R.string.common_delete, new u0(this, clientBean)).O();
    }

    private void x3(QosBean qosBean) {
        QoSModeFragment t42 = QoSModeFragment.t4(qosBean);
        t42.show(B0(), QoSModeFragment.class.getName());
        t42.x4(new h0(this));
    }

    /* access modifiers changed from: private */
    public void y3(ClientBean clientBean) {
        if (clientBean != null) {
            String[] strArr = {getString(R.string.client_duration_always), getString(R.string.common_hour), getString(R.string.common_two_hour), getString(R.string.common_four_hour)};
            x2.b bVar = new x2.b(this);
            bVar.J(R.string.device_clients_high_priority_for);
            bVar.I(strArr, P2(clientBean), new z0(this, clientBean));
            bVar.O();
        }
    }

    private void z3(boolean z10) {
        if (z10) {
            if (this.S.O()) {
                this.Q.f84079t.setVisibility(0);
            } else {
                this.Q.f84079t.setVisibility(8);
            }
            if (this.S.K()) {
                this.Q.f84063d.setVisibility(0);
            } else {
                this.Q.f84063d.setVisibility(8);
            }
            this.Q.f84061b.setVisibility(0);
            return;
        }
        this.Q.f84061b.setVisibility(8);
        this.Q.f84079t.setVisibility(8);
        this.Q.f84063d.setVisibility(8);
    }

    public void E3(List<ClientBean> list) {
        if (list.isEmpty()) {
            this.Q.f84064e.setVisibility(0);
            this.Q.f84081v.setVisibility(8);
            return;
        }
        this.Q.f84064e.setVisibility(8);
        this.Q.f84081v.setVisibility(0);
        this.X.notifyDataSetChanged();
    }

    public void F3() {
        int g10 = (int) (AccessibilityManager.f58274a.g() * 22.0f);
        SpannableString l10 = com.tplink.tpm5.util.spannable.d.H().l(this, R.string.common_unit_mbps, this.S.z(), "sans-serif-medium", g10, nk.b.p(this));
        SpannableString l11 = com.tplink.tpm5.util.spannable.d.H().l(this, R.string.common_unit_mbps, this.S.y(), "sans-serif-medium", g10, nk.b.p(this));
        this.Q.f84084y.setText(l10);
        this.Q.f84072m.setText(l11);
        com.tplink.design.util.accessibility.g.g(this.Q.f84085z).g().r(new t0(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (w0) new androidx.lifecycle.w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(com.tplink.tpm5.component.network.qos.viewmodel.w0.class);
        V2();
        D3();
        this.S.B();
        this.S.D().j(this, new a1(this));
        this.S.C().j(this, new b1(this));
        this.S.t().j(this, new i0(this));
        this.S.I().j(this, new j0(this));
        this.S.G().j(this, new k0(this));
        this.S.H().j(this, new l0(this));
    }

    public void p3(int i10, ClientBean clientBean) {
        int i11 = i10 > 0 ? i10 * 3600 : -1;
        if (i11 != clientBean.getRemainTime()) {
            clientBean.setRemainTime(i11);
            this.S.i0(clientBean);
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        o4 c10 = o4.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
