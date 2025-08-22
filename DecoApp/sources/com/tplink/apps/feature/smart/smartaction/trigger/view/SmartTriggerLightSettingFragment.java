package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerOnOffFunction;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartTriggerBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import p9.c0;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class SmartTriggerLightSettingFragment extends c<c0> {
    private c M4;

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        r1 = ((com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightDetailBean) r1).getTriggerOnOffFunction();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void O3() {
        /*
            r6 = this;
            com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean r0 = r6.f42527b2
            com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean r0 = r0.getTriggerBean()
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            java.lang.Object r1 = r0.getDetail()
            boolean r2 = r1 instanceof com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightDetailBean
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0024
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightDetailBean r1 = (com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightDetailBean) r1
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerOnOffFunction r1 = r1.getTriggerOnOffFunction()
            if (r1 == 0) goto L_0x0022
            boolean r1 = r1.is_on()
            if (r1 == 0) goto L_0x0022
            goto L_0x0024
        L_0x0022:
            r1 = r3
            goto L_0x0025
        L_0x0024:
            r1 = r4
        L_0x0025:
            T r2 = r6.Y
            p9.c0 r2 = (p9.c0) r2
            android.widget.TextView r2 = r2.f51373h
            com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.SmartTriggerViewModel r5 = r6.f42528i2
            boolean r5 = r5.y()
            if (r5 == 0) goto L_0x0034
            goto L_0x0036
        L_0x0034:
            r3 = 8
        L_0x0036:
            r2.setVisibility(r3)
            T r2 = r6.Y
            p9.c0 r2 = (p9.c0) r2
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f51370e
            r2.setActionChecked(r1)
            T r2 = r6.Y
            p9.c0 r2 = (p9.c0) r2
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f51369d
            r1 = r1 ^ r4
            r2.setActionChecked(r1)
            T r1 = r6.Y
            p9.c0 r1 = (p9.c0) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f51376k
            java.lang.String r2 = "or"
            java.lang.String r3 = r0.getLogic_type()
            boolean r2 = r2.equals(r3)
            r1.setActionChecked(r2)
            T r1 = r6.Y
            p9.c0 r1 = (p9.c0) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f51374i
            java.lang.String r2 = "and"
            java.lang.String r0 = r0.getLogic_type()
            boolean r0 = r2.equals(r0)
            r1.setActionChecked(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerLightSettingFragment.O3():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.M4 == null) {
            this.M4 = new c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerLightSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f42528i2.y()) {
                l3(((c0) this.Y).getRoot());
            } else {
                SmartTriggerDeviceListFragment.f4(this.f42527b2, SmartBaseDeviceListFragment.E3).show(getParentFragmentManager(), SmartTriggerDeviceListFragment.class.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.M4 == null) {
            this.M4 = new c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerLightSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f42528i2.y()) {
                l3(((c0) this.Y).getRoot());
                return;
            }
            ((c0) this.Y).f51370e.setActionChecked(true);
            if (((c0) this.Y).f51369d.getItemViewHelper().p()) {
                ((c0) this.Y).f51369d.setActionChecked(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(View view) {
        if (this.M4 == null) {
            this.M4 = new c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerLightSettingFragment", "lambda$initView$2", new Object[]{view}))) {
            if (this.f42528i2.y()) {
                l3(((c0) this.Y).getRoot());
                return;
            }
            ((c0) this.Y).f51369d.setActionChecked(true);
            if (((c0) this.Y).f51370e.getItemViewHelper().p()) {
                ((c0) this.Y).f51370e.setActionChecked(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(Boolean bool) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(List list) {
        this.f42527b2.getTriggerBean().setIot_client_list(list);
        boolean z10 = true;
        if (list.size() <= 1) {
            z10 = false;
        }
        a4(z10);
        Y3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(View view) {
        if (this.M4 == null) {
            this.M4 = new c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerLightSettingFragment", "lambda$showAnyDeviceView$3", new Object[]{view}))) {
            if (this.f42528i2.y()) {
                l3(((c0) this.Y).getRoot());
                return;
            }
            ((c0) this.Y).f51376k.setActionChecked(true);
            if (((c0) this.Y).f51374i.getItemViewHelper().p()) {
                ((c0) this.Y).f51374i.setActionChecked(false);
                X3(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.M4 == null) {
            this.M4 = new c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerLightSettingFragment", "lambda$showAnyDeviceView$4", new Object[]{view}))) {
            if (this.f42528i2.y()) {
                l3(((c0) this.Y).getRoot());
                return;
            }
            ((c0) this.Y).f51374i.setActionChecked(true);
            if (((c0) this.Y).f51376k.getItemViewHelper().p()) {
                ((c0) this.Y).f51376k.setActionChecked(false);
                X3(false);
            }
        }
    }

    public static SmartTriggerLightSettingFragment W3(String str, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartTriggerBaseSettingFragment.f42523v2, str);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartTriggerLightSettingFragment smartTriggerLightSettingFragment = new SmartTriggerLightSettingFragment();
        smartTriggerLightSettingFragment.setArguments(bundle);
        return smartTriggerLightSettingFragment;
    }

    private void X3(boolean z10) {
        TextView textView;
        int i10;
        if (z10) {
            textView = ((c0) this.Y).f51372g.getTitle();
            i10 = c.f.mp_iot_smart_trigger_setting_device_multi_tip_any;
        } else {
            textView = ((c0) this.Y).f51372g.getTitle();
            i10 = c.f.mp_iot_smart_trigger_setting_device_multi_tip_all;
        }
        textView.setText(i10);
    }

    private void Z3() {
        TriggerLightDetailBean triggerLightDetailBean = new TriggerLightDetailBean();
        TriggerOnOffFunction triggerOnOffFunction = new TriggerOnOffFunction();
        triggerOnOffFunction.setIs_on(((c0) this.Y).f51370e.getItemViewHelper().p());
        triggerLightDetailBean.setTriggerOnOffFunction(triggerOnOffFunction);
        AutomationTriggerBean triggerBean = this.f42527b2.getTriggerBean();
        triggerBean.setDetail(triggerLightDetailBean);
        triggerBean.setLogic_type(((c0) this.Y).f51376k.getItemViewHelper().p() ? "or" : "and");
        this.f42527b2.setTriggerBean(triggerBean);
    }

    private void a4(boolean z10) {
        if (z10) {
            ((c0) this.Y).f51377l.setVisibility(0);
            ((c0) this.Y).f51375j.setVisibility(0);
            ((c0) this.Y).f51376k.getActionRadio().setClickable(false);
            ((c0) this.Y).f51376k.setOnClickListener(new w(this));
            ((c0) this.Y).f51374i.getActionRadio().setClickable(false);
            ((c0) this.Y).f51374i.setOnClickListener(new x(this));
            ((c0) this.Y).f51368c.setContentText(String.valueOf(this.f42527b2.getTriggerBean().getIot_client_list().size()));
            X3(((c0) this.Y).f51376k.getItemViewHelper().p());
            return;
        }
        ((c0) this.Y).f51377l.setVisibility(8);
        ((c0) this.Y).f51375j.setVisibility(8);
        List<TriggerActionClientBean> iot_client_list = this.f42527b2.getTriggerBean().getIot_client_list();
        String name = (iot_client_list == null || iot_client_list.isEmpty()) ? "" : iot_client_list.get(0).getName();
        if (name == null || name.isEmpty()) {
            name = this.f42527b2.getTriggerBean().getTrigger_name();
        }
        ((c0) this.Y).f51368c.setContentText(name);
        ((c0) this.Y).f51372g.getTitle().setText(c.f.mp_iot_smart_trigger_setting_device_single_tip);
    }

    /* access modifiers changed from: protected */
    public void B3() {
        this.f42528i2.o().j(this, new y(this));
        this.f42528i2.l().j(this, new z(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: N3 */
    public c0 G2(@NonNull View view, @Nullable Bundle bundle) {
        return c0.a(view);
    }

    /* access modifiers changed from: protected */
    public void Y3() {
        if (this.f42527b2.getTriggerBean().getIot_client_list().size() == 1) {
            String name = this.f42527b2.getTriggerBean().getIot_client_list().get(0).getName();
            if (name == null || name.isEmpty()) {
                name = this.f42527b2.getTriggerBean().getTrigger_name();
            }
            ((c0) this.Y).f51368c.setContentText(name);
        } else if (this.f42527b2.getTriggerBean().getIot_client_list().size() > 1) {
            ((c0) this.Y).f51368c.setContentText(String.valueOf(this.f42527b2.getTriggerBean().getIot_client_list().size()));
        }
    }

    /* access modifiers changed from: protected */
    public int t3() {
        return c.d.mp_iot_sheet_smart_trigger_device_setting;
    }

    /* access modifiers changed from: protected */
    public void u3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                this.f42527b2 = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
            }
            if (getArguments().containsKey(SmartTriggerBaseSettingFragment.f42523v2)) {
                this.V1 = getArguments().getString(SmartTriggerBaseSettingFragment.f42523v2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public TempSmartBean v3() {
        Z3();
        return this.f42527b2;
    }

    /* access modifiers changed from: protected */
    public void y3(View view) {
        Y3();
        ((c0) this.Y).f51368c.setOnClickListener(new t(this));
        boolean z10 = false;
        ((c0) this.Y).f51370e.getActionRadio().setClickable(false);
        ((c0) this.Y).f51370e.setOnClickListener(new u(this));
        ((c0) this.Y).f51369d.getActionRadio().setClickable(false);
        ((c0) this.Y).f51369d.setOnClickListener(new v(this));
        if (!z3()) {
            O3();
        }
        if (this.f42527b2.getTriggerBean().getIot_client_list().size() > 1) {
            z10 = true;
        }
        a4(z10);
    }
}
