package com.tplink.apps.feature.smart.smartaction.action.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import b.b;
import com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.topbar.TPTopBar;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
import java.util.List;
import p9.j0;
import p9.v;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class SmartActionNetworkSettingFragment extends g {

    /* renamed from: dc  reason: collision with root package name */
    private static final String f42289dc = "SmartActionNetworkSettingFragment";

    /* renamed from: pc  reason: collision with root package name */
    private static final int f42290pc = 1910;
    private int P9 = -1;
    private j0 S7;

    /* renamed from: cc  reason: collision with root package name */
    private c f42291cc;

    /* renamed from: sa  reason: collision with root package name */
    private g<Intent> f42292sa = registerForActivityResult(new b.n(), new o0(this));

    private void S4() {
        TPTopBar W0 = W0();
        if (W0 != null) {
            W0.getEndOptionView().performClick();
        }
    }

    private String T4(int i10) {
        if (i10 <= 0) {
            this.P9 = -1;
            A4();
            return getString(c.f.mp_iot_client_duration_always);
        }
        ((v) this.Y).f51556j.setText(T3(i10, 0));
        this.P9 = i10 * 3600;
        return String.format("%1$s %2$s", new Object[]{Integer.valueOf(i10), getString(c.k.parent_control_time_limit_dail_time_hour)});
    }

    private String U4() {
        return this.S7.f51469d.getItemViewHelper().p() ? "high" : this.S7.f51470e.getItemViewHelper().p() ? "low" : "middle";
    }

    private int V4() {
        int i10 = this.P9;
        if (i10 == -1) {
            return 0;
        }
        int i11 = i10 / 3600;
        if (i11 != 2) {
            return i11 != 4 ? 1 : 3;
        }
        return 2;
    }

    private boolean W4() {
        if (!((this.E3.N() && (this.S7.f51469d.getActionRadio().isChecked() || this.S7.f51470e.getActionRadio().isChecked())) || (!this.E3.N() && this.S7.f51468c.getActionRadio().isChecked())) || this.E3.G()) {
            return true;
        }
        l5(true);
        this.E3.m();
        return false;
    }

    private boolean X4() {
        TPTopBar W0 = W0();
        return (W0 == null || W0.getEndOptionView().getVisibility() == 0) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y4(View view) {
        if (this.f42291cc == null) {
            this.f42291cc = new sb.c();
        }
        if (!this.f42291cc.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionNetworkSettingFragment", "lambda$bindView$1", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(((v) this.Y).getRoot());
                return;
            }
            this.S7.f51469d.setActionChecked(true);
            if (this.S7.f51471f.getItemViewHelper().p()) {
                this.S7.f51471f.setActionChecked(false);
            }
            if (this.S7.f51470e.getItemViewHelper().p()) {
                this.S7.f51470e.setActionChecked(false);
            }
            Y3(false);
            z4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z4(View view) {
        if (this.f42291cc == null) {
            this.f42291cc = new sb.c();
        }
        if (!this.f42291cc.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionNetworkSettingFragment", "lambda$bindView$2", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(((v) this.Y).getRoot());
                return;
            }
            this.S7.f51471f.setActionChecked(true);
            if (this.S7.f51469d.getItemViewHelper().p()) {
                this.S7.f51469d.setActionChecked(false);
            }
            if (this.S7.f51470e.getItemViewHelper().p()) {
                this.S7.f51470e.setActionChecked(false);
            }
            Y3(true);
            z4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a5(View view) {
        if (this.f42291cc == null) {
            this.f42291cc = new sb.c();
        }
        if (!this.f42291cc.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionNetworkSettingFragment", "lambda$bindView$3", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(((v) this.Y).getRoot());
                return;
            }
            this.S7.f51470e.setActionChecked(true);
            if (this.S7.f51469d.getItemViewHelper().p()) {
                this.S7.f51469d.setActionChecked(false);
            }
            if (this.S7.f51471f.getItemViewHelper().p()) {
                this.S7.f51471f.setActionChecked(false);
            }
            Y3(false);
            z4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b5(View view) {
        if (this.f42291cc == null) {
            this.f42291cc = new sb.c();
        }
        if (!this.f42291cc.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionNetworkSettingFragment", "lambda$bindView$4", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(((v) this.Y).getRoot());
                return;
            }
            this.S7.f51468c.setActionChecked(true);
            if (this.S7.f51467b.getItemViewHelper().p()) {
                this.S7.f51467b.setActionChecked(false);
                Y3(false);
            }
            z4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c5(View view) {
        if (this.f42291cc == null) {
            this.f42291cc = new sb.c();
        }
        if (!this.f42291cc.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionNetworkSettingFragment", "lambda$bindView$5", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(((v) this.Y).getRoot());
                return;
            }
            this.S7.f51467b.setActionChecked(true);
            if (this.S7.f51468c.getItemViewHelper().p()) {
                this.S7.f51468c.setActionChecked(false);
                Y3(true);
            }
            z4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d5(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            S4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e5(Boolean bool) {
        if (X4()) {
            l5(false);
            if (this.E3.G()) {
                S4();
            } else {
                p5();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f5(Boolean bool) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g5(List list) {
        this.f42511w3.getActionBean().setSubcategory(com.tplink.apps.feature.smart.smartaction.utils.b.f(list));
        this.f42511w3.getActionBean().setIot_client_list(list);
        y4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h5(WheelView wheelView, a aVar, int i10) {
        Integer num = (Integer) aVar.p(i10);
        if (num != null) {
            String T4 = T4(num.intValue());
            ((v) this.Y).f51557k.setContentText(T4);
            ((v) this.Y).f51557k.setContentDescription(T4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i5(Object obj) {
        int i10;
        if (obj != null && !obj.equals(-1)) {
            if (obj.equals(1)) {
                i10 = c.f.mp_iot_common_hour;
            } else if (obj.equals(2)) {
                i10 = c.f.mp_iot_common_two_hour;
            } else if (obj.equals(4)) {
                i10 = c.f.mp_iot_common_four_hour;
            }
            return getString(i10);
        }
        i10 = c.f.mp_iot_client_duration_always;
        return getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j5(DialogInterface dialogInterface, int i10) {
        n5();
    }

    public static SmartActionNetworkSettingFragment k5(String str, String str2, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartActionBaseSettingFragment.E4, str);
        bundle.putString(SmartActionBaseSettingFragment.M4, str2);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartActionNetworkSettingFragment smartActionNetworkSettingFragment = new SmartActionNetworkSettingFragment();
        smartActionNetworkSettingFragment.setArguments(bundle);
        return smartActionNetworkSettingFragment;
    }

    private void l5(boolean z10) {
        TPTopBar W0 = W0();
        if (W0 != null) {
            W0.setEndOptionLoadingIndicatorVisible(z10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0063, code lost:
        if (r5.S7.f51468c.getItemViewHelper().p() != false) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0041, code lost:
        if (r2 != false) goto L_0x0065;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail m5() {
        /*
            r5 = this;
            com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail r0 = new com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail
            r0.<init>()
            com.tplink.apps.data.iot.client.model.iotfunction.networkdevice.NetworkDeviceFunction r1 = new com.tplink.apps.data.iot.client.model.iotfunction.networkdevice.NetworkDeviceFunction
            r1.<init>()
            com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel r2 = r5.E3
            boolean r2 = r2.N()
            r3 = -1
            if (r2 == 0) goto L_0x0044
            p9.j0 r2 = r5.S7
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f51469d
            com.tplink.design.list.TPListItemViewHelper r2 = r2.getItemViewHelper()
            boolean r2 = r2.p()
            if (r2 != 0) goto L_0x0032
            p9.j0 r2 = r5.S7
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f51470e
            com.tplink.design.list.TPListItemViewHelper r2 = r2.getItemViewHelper()
            boolean r2 = r2.p()
            if (r2 == 0) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r2 = 0
            goto L_0x0033
        L_0x0032:
            r2 = 1
        L_0x0033:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
            r1.setEnable_priority(r4)
            java.lang.String r4 = r5.U4()
            r1.setPriorityLevel(r4)
            if (r2 == 0) goto L_0x0067
            goto L_0x0065
        L_0x0044:
            p9.j0 r2 = r5.S7
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f51468c
            com.tplink.design.list.TPListItemViewHelper r2 = r2.getItemViewHelper()
            boolean r2 = r2.p()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.setEnable_priority(r2)
            p9.j0 r2 = r5.S7
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f51468c
            com.tplink.design.list.TPListItemViewHelper r2 = r2.getItemViewHelper()
            boolean r2 = r2.p()
            if (r2 == 0) goto L_0x0067
        L_0x0065:
            int r3 = r5.P9
        L_0x0067:
            r1.setRemain_time(r3)
            r0.setNetworkDeviceFunction(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.action.view.SmartActionNetworkSettingFragment.m5():com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail");
    }

    private void n5() {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_GOTO_MODIFY_TOTAL_BANDWIDTH_PAGE", true);
            bundle.putBoolean("IS_FROM_DPI_QOS", true);
            this.f42292sa.b(H2("tplink://modular.platform/feature/client/qos", bundle, (Integer) null));
        } catch (Throwable th2) {
            td.a.g(f42289dc, th2.getMessage());
        }
    }

    private boolean o5() {
        return (this.E3.N() && this.S7.f51469d.getActionRadio().isChecked()) || (!this.E3.N() && this.S7.f51468c.getActionRadio().isChecked());
    }

    private void p5() {
        new x2.b(requireContext()).n(getString(o5() ? c.f.mp_iot_sub_page_bandwidth_set_tip : c.f.mp_iot_sub_page_bandwidth_set_tip_low_priority)).B(c.k.common_set, new n0(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void D4() {
        this.E3.n().j(this, new m0(this));
        this.E3.u().j(this, new p0(this));
        this.E3.r().j(this, new q0(this));
    }

    /* access modifiers changed from: protected */
    public void F4() {
        if (this.E3.H()) {
            l3(((v) this.Y).getRoot());
            return;
        }
        ((v) this.Y).f51557k.getItemViewHelper().R(true);
        ((v) this.Y).f51558l.setVisibility(8);
        ((v) this.Y).f51560n.setVisibility(0);
        ((v) this.Y).f51560n.setData(Arrays.asList(new Integer[]{-1, 1, 2, 4}));
        ((v) this.Y).f51560n.setTextFormatter((com.zyyoona7.wheel.formatter.c) new w0(this));
        ((v) this.Y).f51560n.setSelectedPosition(V4());
        ((v) this.Y).f51560n.setFocusable(true);
        ((v) this.Y).f51560n.setOnItemSelectedListener(new x0(this));
    }

    /* access modifiers changed from: protected */
    public void M3(View view) {
        TPSingleLineItemView tPSingleLineItemView;
        View.OnClickListener onClickListener;
        this.S7 = j0.a(view);
        if (this.E3.N()) {
            this.S7.f51468c.setVisibility(8);
            this.S7.f51467b.setVisibility(8);
            this.S7.f51469d.getActionRadio().setClickable(false);
            this.S7.f51469d.setOnClickListener(new r0(this));
            this.S7.f51471f.getActionRadio().setClickable(false);
            this.S7.f51471f.setOnClickListener(new s0(this));
            this.S7.f51470e.getActionRadio().setClickable(false);
            tPSingleLineItemView = this.S7.f51470e;
            onClickListener = new t0(this);
        } else {
            this.S7.f51469d.setVisibility(8);
            this.S7.f51471f.setVisibility(8);
            this.S7.f51470e.setVisibility(8);
            this.S7.f51468c.getActionRadio().setClickable(false);
            this.S7.f51468c.setOnClickListener(new u0(this));
            this.S7.f51467b.getActionRadio().setClickable(false);
            tPSingleLineItemView = this.S7.f51467b;
            onClickListener = new v0(this);
        }
        tPSingleLineItemView.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: protected */
    public int P3() {
        return c.d.mp_iot_viewstub_smart_action_network_setting;
    }

    /* access modifiers changed from: protected */
    public void Q3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartActionBaseSettingFragment.E4)) {
                this.O2 = getArguments().getString(SmartActionBaseSettingFragment.E4);
            }
            if (getArguments().containsKey(SmartActionBaseSettingFragment.M4)) {
                this.V2 = getArguments().getString(SmartActionBaseSettingFragment.M4);
            }
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                this.f42511w3 = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
            }
        }
    }

    /* access modifiers changed from: protected */
    public TempSmartBean S3() {
        this.f42511w3.getActionBean().setDetail(m5());
        return this.f42511w3;
    }

    /* access modifiers changed from: protected */
    public void Z3() {
        boolean p10;
        super.Z3();
        Object detail = this.f42511w3.getActionBean().getDetail();
        if (detail instanceof NetworkDeviceActionDetail) {
            NetworkDeviceActionDetail networkDeviceActionDetail = (NetworkDeviceActionDetail) detail;
            if (this.E3.N()) {
                this.S7.f51469d.getActionRadio().setChecked(networkDeviceActionDetail.isHighPriorityLevel());
                this.S7.f51471f.getActionRadio().setChecked(networkDeviceActionDetail.isMiddlePriorityLevel());
                this.S7.f51470e.getActionRadio().setChecked(networkDeviceActionDetail.isLowPriorityLevel());
                p10 = networkDeviceActionDetail.isMiddlePriorityLevel();
            } else {
                this.S7.f51468c.getActionRadio().setChecked(networkDeviceActionDetail.isEnable_priority());
                this.S7.f51467b.getActionRadio().setChecked(!networkDeviceActionDetail.isEnable_priority());
                p10 = this.S7.f51467b.getItemViewHelper().p();
            }
            Y3(p10);
            if (networkDeviceActionDetail.getRemain_time() != 0) {
                int remain_time = networkDeviceActionDetail.getRemain_time();
                this.P9 = remain_time;
                ((v) this.Y).f51557k.setContentText(T4(remain_time / 3600));
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean e4() {
        return this.E3.N() ? this.S7.f51469d.getItemViewHelper().p() || this.S7.f51470e.getItemViewHelper().p() : this.S7.f51468c.getItemViewHelper().p();
    }

    /* access modifiers changed from: protected */
    public boolean u4() {
        if (!this.E3.H()) {
            return W4();
        }
        l3(((v) this.Y).getRoot());
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean v4() {
        return this.S7.f51469d.getActionRadio().isChecked();
    }
}
