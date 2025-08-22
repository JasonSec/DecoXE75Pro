package com.tplink.apps.feature.smart.smartaction.action.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.slider.Slider;
import com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p9.l0;
import p9.v;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class SmartActionSwitchSettingFragment extends i {
    private boolean P9;
    /* access modifiers changed from: private */
    public l0 S7;

    /* renamed from: cc  reason: collision with root package name */
    private c f42295cc;

    /* renamed from: sa  reason: collision with root package name */
    private boolean f42296sa;

    class a implements Slider.b {
        a() {
        }

        /* renamed from: a0 */
        public void c(@NotNull @NonNull Slider slider) {
            TPTwoLineItemView tPTwoLineItemView = SmartActionSwitchSettingFragment.this.S7.f51486e;
            SmartActionSwitchSettingFragment smartActionSwitchSettingFragment = SmartActionSwitchSettingFragment.this;
            tPTwoLineItemView.setContentText(smartActionSwitchSettingFragment.getString(c.k.common_percent_format, Integer.valueOf((int) smartActionSwitchSettingFragment.S7.f51487f.getValue())));
        }

        /* renamed from: w */
        public void b(@NotNull @NonNull Slider slider) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M4(View view) {
        if (this.f42295cc == null) {
            this.f42295cc = new sb.c();
        }
        int i10 = 0;
        if (!this.f42295cc.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionSwitchSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(((v) this.Y).getRoot());
                return;
            }
            this.S7.f51489h.setActionChecked(true);
            if (this.S7.f51488g.getItemViewHelper().p()) {
                this.S7.f51488g.setActionChecked(false);
            }
            z4();
            U4(this.f42296sa);
            TPConstraintCardView tPConstraintCardView = this.S7.f51485d;
            if (!this.f42296sa) {
                i10 = 8;
            }
            tPConstraintCardView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N4(View view) {
        if (this.f42295cc == null) {
            this.f42295cc = new sb.c();
        }
        if (!this.f42295cc.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionSwitchSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(((v) this.Y).getRoot());
                return;
            }
            this.S7.f51488g.setActionChecked(true);
            if (this.S7.f51489h.getItemViewHelper().p()) {
                this.S7.f51489h.setActionChecked(false);
            }
            z4();
            this.S7.f51485d.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O4(List list) {
        if (list != null && !list.isEmpty()) {
            this.f42511w3.getActionBean().setIot_client_list(list);
            this.f42511w3.getActionBean().setSubcategory(b.f(list));
            y4();
            b4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P4(Boolean bool) {
        dismiss();
    }

    public static SmartActionSwitchSettingFragment R4(String str, String str2, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartActionBaseSettingFragment.E4, str);
        bundle.putString(SmartActionBaseSettingFragment.M4, str2);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartActionSwitchSettingFragment smartActionSwitchSettingFragment = new SmartActionSwitchSettingFragment();
        smartActionSwitchSettingFragment.setArguments(bundle);
        return smartActionSwitchSettingFragment;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0045, code lost:
        if (r1 < 1) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail S4() {
        /*
            r3 = this;
            com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail r0 = new com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail
            r0.<init>()
            boolean r1 = r3.P9
            if (r1 == 0) goto L_0x0024
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r1 = new com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction
            r1.<init>()
            p9.l0 r2 = r3.S7
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f51489h
            com.tplink.design.list.TPListItemViewHelper r2 = r2.getItemViewHelper()
            boolean r2 = r2.p()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.setIs_on(r2)
            r0.setOnOffFunctionDetail(r1)
        L_0x0024:
            boolean r1 = r3.f42296sa
            if (r1 == 0) goto L_0x0053
            p9.l0 r1 = r3.S7
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f51489h
            boolean r1 = r1.I()
            if (r1 == 0) goto L_0x0053
            p9.l0 r1 = r3.S7
            com.google.android.material.slider.Slider r1 = r1.f51487f
            float r1 = r1.getValue()
            int r1 = java.lang.Math.round(r1)
            r2 = 100
            if (r1 <= r2) goto L_0x0044
        L_0x0042:
            r1 = r2
            goto L_0x0048
        L_0x0044:
            r2 = 1
            if (r1 >= r2) goto L_0x0048
            goto L_0x0042
        L_0x0048:
            com.tplink.apps.data.iot.client.model.iotfunction.switchs.PowerLevelFunction r2 = new com.tplink.apps.data.iot.client.model.iotfunction.switchs.PowerLevelFunction
            r2.<init>()
            r2.setPower_level(r1)
            r0.setPowerLevelFunctionDetail(r2)
        L_0x0053:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.action.view.SmartActionSwitchSettingFragment.S4():com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail");
    }

    private void T4() {
        this.S7.f51487f.setLabelFormatter(new h1());
        int i10 = 8;
        this.S7.f51485d.setVisibility(this.f42296sa ? 0 : 8);
        if (!this.f42296sa) {
            this.S7.f51486e.getTitle().setEnabled(false);
            U4(false);
            return;
        }
        Object detail = this.f42511w3.getActionBean().getDetail();
        int i11 = 50;
        if (detail instanceof SwitchDetail) {
            SwitchDetail switchDetail = (SwitchDetail) detail;
            TPConstraintCardView tPConstraintCardView = this.S7.f51485d;
            if (switchDetail.is_on()) {
                i10 = 0;
            }
            tPConstraintCardView.setVisibility(i10);
            if (switchDetail.getPower_level() != 0) {
                i11 = switchDetail.getPower_level();
            }
            this.S7.f51486e.setContentText(getString(c.k.common_percent_format, Integer.valueOf(i11)));
            this.S7.f51487f.setValue((float) i11);
            U4(switchDetail.is_on());
        } else {
            U4(true);
            this.S7.f51486e.setContentText(getString(c.k.common_percent_format, 50));
            this.S7.f51487f.setValue(50.0f);
        }
        this.S7.f51487f.h(new a());
    }

    private void U4(boolean z10) {
        int i10 = 0;
        this.S7.f51484c.setVisibility(z10 ? 0 : 8);
        this.S7.f51483b.setVisibility(z10 ? 0 : 8);
        Slider slider = this.S7.f51487f;
        if (!z10) {
            i10 = 8;
        }
        slider.setVisibility(i10);
        this.S7.f51486e.getItemViewHelper().R(z10);
    }

    private void b4() {
        int subcategory = this.f42511w3.getActionBean().getSubcategory();
        boolean z10 = (subcategory & 1) > 0;
        this.P9 = z10;
        this.f42296sa = (subcategory & 2) > 0;
        l0 l0Var = this.S7;
        if (z10) {
            l0Var.f51489h.getActionRadio().setClickable(false);
            this.S7.f51489h.setOnClickListener(new f1(this));
            this.S7.f51488g.getActionRadio().setClickable(false);
            this.S7.f51488g.setOnClickListener(new g1(this));
            T4();
        } else {
            l0Var.getRoot().setVisibility(8);
        }
        if (this.f42511w3.getActionBean().getDetail() instanceof SwitchDetail) {
            SwitchDetail switchDetail = (SwitchDetail) this.f42511w3.getActionBean().getDetail();
            if (switchDetail.is_on()) {
                int power_level = switchDetail.getPower_level();
                if (power_level != 0) {
                    int i10 = 100;
                    if (power_level <= 100) {
                        i10 = Math.max(power_level, 1);
                    }
                    this.S7.f51487f.setValue((float) i10);
                }
                T4();
            }
            this.S7.f51489h.setActionChecked(switchDetail.is_on());
            this.S7.f51488g.setActionChecked(!switchDetail.is_on());
        }
    }

    /* access modifiers changed from: protected */
    public void D4() {
        this.E3.r().j(this, new i1(this));
        this.E3.u().j(this, new j1(this));
    }

    /* access modifiers changed from: protected */
    public void M3(View view) {
        this.S7 = l0.a(view);
        b4();
    }

    /* access modifiers changed from: protected */
    public int P3() {
        return c.d.mp_iot_viewstub_smart_action_switch_setting;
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
        this.f42511w3.getActionBean().setDetail(S4());
        return this.f42511w3;
    }

    /* access modifiers changed from: protected */
    public boolean e4() {
        return this.S7.f51489h.getItemViewHelper().p();
    }
}
