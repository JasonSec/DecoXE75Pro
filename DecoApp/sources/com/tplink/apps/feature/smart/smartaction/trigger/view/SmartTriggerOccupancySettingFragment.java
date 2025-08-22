package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b7.a;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerOccupancyTagDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.occupancytag.TriggerOccupancyArrivalFunction;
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
public class SmartTriggerOccupancySettingFragment extends g<c0> {
    private c M4;

    private void O3() {
        Object detail;
        boolean z10 = false;
        ((c0) this.Y).f51373h.setVisibility(this.f42528i2.y() ? 0 : 8);
        if (this.f42527b2.getTriggerBean() != null && (detail = this.f42527b2.getTriggerBean().getDetail()) != null && (detail instanceof TriggerOccupancyTagDetailBean)) {
            TriggerOccupancyArrivalFunction triggerOccupancyArrivalFunction = ((TriggerOccupancyTagDetailBean) detail).getTriggerOccupancyArrivalFunction();
            if (triggerOccupancyArrivalFunction != null && triggerOccupancyArrivalFunction.is_arrival()) {
                z10 = true;
            }
            ((c0) this.Y).f51370e.setActionChecked(z10);
            ((c0) this.Y).f51369d.setActionChecked(true ^ z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.M4 == null) {
            this.M4 = new c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerOccupancySettingFragment", "lambda$initView$0", new Object[]{view}))) {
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
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerOccupancySettingFragment", "lambda$initView$1", new Object[]{view}))) {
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
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerOccupancySettingFragment", "lambda$initView$2", new Object[]{view}))) {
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
        boolean z10 = false;
        ((c0) this.Y).f51368c.setContentText(a.b(requireContext(), ((TriggerActionClientBean) list.get(0)).getName(), ((TriggerActionClientBean) list.get(0)).getDevice_type()));
        if (list.size() > 1) {
            z10 = true;
        }
        Z3(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(View view) {
        if (this.M4 == null) {
            this.M4 = new c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerOccupancySettingFragment", "lambda$showAnyDeviceView$5", new Object[]{view}))) {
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
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerOccupancySettingFragment", "lambda$showAnyDeviceView$6", new Object[]{view}))) {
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

    public static SmartTriggerOccupancySettingFragment W3(String str, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartTriggerBaseSettingFragment.f42523v2, str);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartTriggerOccupancySettingFragment smartTriggerOccupancySettingFragment = new SmartTriggerOccupancySettingFragment();
        smartTriggerOccupancySettingFragment.setArguments(bundle);
        return smartTriggerOccupancySettingFragment;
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

    private void Y3() {
        TriggerOccupancyTagDetailBean triggerOccupancyTagDetailBean = new TriggerOccupancyTagDetailBean();
        TriggerOccupancyArrivalFunction triggerOccupancyArrivalFunction = new TriggerOccupancyArrivalFunction();
        triggerOccupancyArrivalFunction.setIs_arrival(((c0) this.Y).f51370e.getItemViewHelper().p());
        triggerOccupancyTagDetailBean.setTriggerOccupancyArrivalFunction(triggerOccupancyArrivalFunction);
        AutomationTriggerBean triggerBean = this.f42527b2.getTriggerBean();
        triggerBean.setDetail(triggerOccupancyTagDetailBean);
        triggerBean.setLogic_type(((c0) this.Y).f51376k.getItemViewHelper().p() ? "or" : "and");
        this.f42527b2.setTriggerBean(triggerBean);
    }

    private void Z3(boolean z10) {
        if (z10) {
            ((c0) this.Y).f51377l.setVisibility(0);
            ((c0) this.Y).f51375j.setVisibility(0);
            ((c0) this.Y).f51376k.getActionRadio().setClickable(false);
            ((c0) this.Y).f51376k.setOnClickListener(new e1(this));
            ((c0) this.Y).f51374i.getActionRadio().setClickable(false);
            ((c0) this.Y).f51374i.setOnClickListener(new f1(this));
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
        this.f42528i2.o().j(this, new z0(this));
        this.f42528i2.l().j(this, new a1(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: N3 */
    public c0 G2(@NonNull View view, @Nullable Bundle bundle) {
        return c0.a(view);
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
        Y3();
        return this.f42527b2;
    }

    /* access modifiers changed from: protected */
    public void y3(View view) {
        ((c0) this.Y).f51368c.setOnClickListener(new b1(this));
        ((c0) this.Y).f51370e.getTitle().setText(c.f.mp_iot_iot_location_home);
        ((c0) this.Y).f51369d.getTitle().setText(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_occupancy_away);
        boolean z10 = false;
        ((c0) this.Y).f51370e.getActionRadio().setClickable(false);
        ((c0) this.Y).f51370e.setOnClickListener(new c1(this));
        ((c0) this.Y).f51369d.getActionRadio().setClickable(false);
        ((c0) this.Y).f51369d.setOnClickListener(new d1(this));
        if (!z3()) {
            O3();
        }
        if (this.f42527b2.getTriggerBean().getIot_client_list().size() > 1) {
            z10 = true;
        }
        Z3(z10);
    }
}
