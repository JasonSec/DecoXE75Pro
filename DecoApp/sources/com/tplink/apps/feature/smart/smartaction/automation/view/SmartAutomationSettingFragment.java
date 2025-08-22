package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.action.adapter.e;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionCategoryFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLockSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionNetworkSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionNotificationSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionSwitchSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel;
import com.tplink.apps.feature.smart.smartaction.automation.viewmodel.SmartAutomationViewModel;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartTriggerBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.trigger.adapter.f;
import com.tplink.apps.feature.smart.smartaction.trigger.bean.SmartTriggerTimeBean;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerCategoryFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerLightSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerLightStripSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerLockSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerNetworkDeviceSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerOccupancySettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerSecuritySettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerSensorSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerSwitchSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerTimeSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.SmartTriggerViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p9.w;
import pb.b;

@AndroidEntryPoint
public class SmartAutomationSettingFragment extends f<w> {
    public static final String P7 = "automation_mode";
    public static final String P9 = "automation_mode_edit";
    public static final String S7 = "automation_mode_create";
    private int E3 = 0;
    private SmartTriggerViewModel E4;
    private com.tplink.apps.feature.smart.smartaction.action.adapter.e G5;
    private sb.c G6;
    /* access modifiers changed from: private */
    public SmartAutomationViewModel M3;
    private SmartActionViewModel M4;
    private RecyclerView.p M5 = new a();
    /* access modifiers changed from: private */
    public List<TempSmartBean> O2 = new ArrayList();
    private f S4;
    /* access modifiers changed from: private */
    public List<TempSmartBean> V2 = new ArrayList();

    /* renamed from: w3  reason: collision with root package name */
    private int f42380w3 = 0;

    /* renamed from: x2  reason: collision with root package name */
    private String f42381x2 = "automation_mode_create";
    /* access modifiers changed from: private */

    /* renamed from: y2  reason: collision with root package name */
    public AutomationTaskBean f42382y2 = new AutomationTaskBean();

    class a extends RecyclerView.v {
        a() {
        }

        public boolean b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            return true;
        }
    }

    class b implements f.a {
        b() {
        }

        public void a(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (intValue == SmartAutomationSettingFragment.this.O2.size()) {
                SmartAutomationSettingFragment.this.X3();
            } else {
                SmartAutomationSettingFragment.this.a4(intValue);
            }
        }

        public void b(View view) {
            SmartAutomationSettingFragment.this.B4((TempSmartBean) view.getTag());
        }
    }

    class c implements e.a {
        c() {
        }

        public void a(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (intValue == SmartAutomationSettingFragment.this.V2.size()) {
                SmartAutomationSettingFragment.this.W3();
            } else {
                SmartAutomationSettingFragment.this.Z3(intValue);
            }
        }

        public void b(View view) {
            SmartAutomationSettingFragment.this.A4((TempSmartBean) view.getTag());
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        public void onClick(DialogInterface dialogInterface, int i10) {
            SmartAutomationSettingFragment.this.M3.e0(Collections.singletonList(SmartAutomationSettingFragment.this.f42382y2));
            com.tplink.design.dialog.b.n(SmartAutomationSettingFragment.this.requireContext(), Integer.valueOf(c.f.mp_iot_common_loading), (CharSequence) null);
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42387a;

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
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42387a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42387a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42387a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42387a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42387a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f42387a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f42387a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f42387a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f42387a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SECURITY     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationSettingFragment.e.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public void A4(TempSmartBean tempSmartBean) {
        if (this.M3.O()) {
            l3(((w) this.Y).getRoot());
            return;
        }
        if (tempSmartBean.getActionBean().getAction_id() != null) {
            this.M4.W(tempSmartBean.getActionBean());
        }
        Iterator<TempSmartBean> it2 = this.V2.iterator();
        while (it2.hasNext()) {
            if (tempSmartBean.equals(it2.next())) {
                it2.remove();
                this.M4.S(tempSmartBean.getKey());
            }
        }
        this.M4.Y(this.V2);
        if (!this.O2.isEmpty() || !this.V2.isEmpty()) {
            this.G5.q(this.M4.B());
            C4();
        } else {
            this.G5.q(this.V2);
            h2(Boolean.FALSE);
        }
        L4();
    }

    /* access modifiers changed from: private */
    public void B4(TempSmartBean tempSmartBean) {
        if (this.M3.O()) {
            l3(((w) this.Y).getRoot());
            return;
        }
        if (tempSmartBean.getTimeBean() != null) {
            this.M3.t();
            this.E4.h();
        } else if (tempSmartBean.getTriggerBean().getTrigger_id() != null) {
            this.E4.J(tempSmartBean.getTriggerBean());
        }
        Iterator<TempSmartBean> it2 = this.O2.iterator();
        while (it2.hasNext()) {
            if (tempSmartBean.equals(it2.next())) {
                it2.remove();
                this.E4.G(tempSmartBean.getKey());
            }
        }
        this.E4.L(this.O2);
        if (!this.O2.isEmpty() || !this.V2.isEmpty()) {
            this.S4.s(this.E4.r());
            C4();
        } else {
            this.S4.s(this.O2);
            h2(Boolean.FALSE);
        }
        N4();
    }

    private void C4() {
        List<TempSmartBean> B = this.M4.B();
        this.V2 = B;
        this.G5.q(B);
        List<TempSmartBean> r10 = this.E4.r();
        this.O2 = r10;
        this.S4.s(r10);
        this.M3.j0(this.M4.z());
        this.M3.m0(this.E4.q());
        this.M3.h0(this.M4.C());
        this.M3.i0(this.E4.s());
        if (this.E4.t() != null) {
            this.M3.n0(this.E4.t());
        }
        M4();
        L4();
        N4();
    }

    private void D4(boolean z10) {
        h2(Boolean.valueOf(z10));
        ((w) this.Y).f51570j.setEnabled(z10);
        ((w) this.Y).f51569i.getActionSwitch().setEnabled(z10);
        ((w) this.Y).f51566f.setEnabled(z10);
        ((w) this.Y).f51573m.setEnabled(z10);
        ((w) this.Y).f51563c.setEnabled(z10);
        if (z10) {
            ((w) this.Y).f51574n.removeOnItemTouchListener(this.M5);
            ((w) this.Y).f51564d.removeOnItemTouchListener(this.M5);
            return;
        }
        ((w) this.Y).f51574n.addOnItemTouchListener(this.M5);
        ((w) this.Y).f51564d.addOnItemTouchListener(this.M5);
    }

    private void E4() {
        String sb2;
        if (!"all_day".equals(this.f42382y2.getTask_mode())) {
            TempSmartBean tempSmartBean = new TempSmartBean();
            tempSmartBean.setKey("time_trigger");
            SmartTriggerTimeBean smartTriggerTimeBean = new SmartTriggerTimeBean(this.f42382y2.getTask_mode(), this.f42382y2.getFrom_time(), this.f42382y2.getTo_time(), this.f42382y2.getRepeat_time());
            String task_mode = this.f42382y2.getTask_mode();
            task_mode.hashCode();
            if (!task_mode.equals("period")) {
                if (task_mode.equals("certain_time")) {
                    sb2 = getString(c.f.mp_iot_m6_automation_add_new_task_time_at, com.tplink.apps.feature.smart.smartaction.utils.b.p(this.f42382y2.getFrom_time()));
                }
                smartTriggerTimeBean.setRepeatWeek(com.tplink.apps.feature.smart.smartaction.utils.b.q(requireContext(), this.f42382y2.getRepeat_time()));
                tempSmartBean.setTimeBean(smartTriggerTimeBean);
                this.O2.add(tempSmartBean);
            }
            String string = getString(c.f.mp_iot_m6_automation_add_new_task_time_from, com.tplink.apps.feature.smart.smartaction.utils.b.p(this.f42382y2.getFrom_time()), com.tplink.apps.feature.smart.smartaction.utils.b.p(this.f42382y2.getTo_time()));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            String string2 = getString(c.f.mp_iot_m6_automation_add_new_task_time_next_day);
            if (this.f42382y2.getFrom_time() > this.f42382y2.getTo_time()) {
                sb3.append(string2);
            }
            sb2 = sb3.toString();
            smartTriggerTimeBean.setTriggerName(sb2);
            smartTriggerTimeBean.setRepeatWeek(com.tplink.apps.feature.smart.smartaction.utils.b.q(requireContext(), this.f42382y2.getRepeat_time()));
            tempSmartBean.setTimeBean(smartTriggerTimeBean);
            this.O2.add(tempSmartBean);
        }
    }

    private void F4(TempSmartBean tempSmartBean) {
        new x2.b(requireContext()).m(c.f.mp_iot_m6_automation_add_new_task_trigger_action_delete).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.f.mp_iot_m6_automation_add_new_task_action_delete_btn, new v0(this, tempSmartBean)).O();
    }

    private void G4() {
        if (this.M3.O()) {
            l3(((w) this.Y).getRoot());
        } else {
            new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.f.mp_iot_delete_automation_tips).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_delete, new d()).O();
        }
    }

    private void H4() {
        if ("automation_mode_edit".equals(this.f42381x2)) {
            o2(Integer.valueOf(c.k.common_save));
            ((w) this.Y).f51576p.setVisibility(this.M3.O() ? 0 : 8);
            ((w) this.Y).f51568h.setVisibility(0);
            ((w) this.Y).f51567g.setVisibility(8);
            ((w) this.Y).f51566f.setVisibility(0);
            ((w) this.Y).f51571k.setText(this.f42382y2.getTask_name());
            ((w) this.Y).f51570j.setVisibility(0);
            ((w) this.Y).f51570j.setOnClickListener(new x0(this));
            ((w) this.Y).f51569i.getActionSwitch().setChecked(this.f42382y2.is_enable());
            ((w) this.Y).f51569i.getActionSwitch().setOnUserCheckedChangeListener(new j0(this));
            ((w) this.Y).f51573m.setVisibility(0);
            ((w) this.Y).f51573m.setOnClickListener(new k0(this));
            ((w) this.Y).f51563c.setVisibility(0);
            ((w) this.Y).f51563c.setOnClickListener(new l0(this));
            ((w) this.Y).f51566f.setVisibility(0);
            ((w) this.Y).f51566f.setOnClickListener(new m0(this));
            this.M4.Y(this.V2);
            this.E4.L(this.O2);
        }
    }

    private void I4(String str) {
        new x2.b(requireContext()).n(str).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void J4(TempSmartBean tempSmartBean) {
        new x2.b(requireContext()).m(c.f.mp_iot_m6_automation_add_new_task_trigger_action_delete).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.f.mp_iot_m6_automation_add_new_task_trigger_delete_btn, new n0(this, tempSmartBean)).O();
    }

    private void K4() {
        if ("automation_mode_edit".equals(this.f42381x2)) {
            this.M3.g0(this.f42382y2);
        } else {
            this.M3.s();
        }
        this.M3.F().j(this, new q0(this));
        this.M3.B().j(this, new r0(this));
        this.M3.A().j(this, new s0(this));
        this.M4.u().j(this, new t0(this));
        this.E4.o().j(this, new u0(this));
    }

    private void L4() {
        com.tplink.apps.feature.smart.smartaction.action.adapter.e eVar;
        ((w) this.Y).f51562b.setVisibility(this.V2.isEmpty() ? 0 : 8);
        int i10 = 3;
        if ("automation_mode_create".equals(this.f42381x2)) {
            eVar = this.G5;
        } else {
            eVar = this.G5;
            if (!this.V2.isEmpty()) {
                i10 = 1;
            }
        }
        eVar.o(i10);
    }

    private void M4() {
        h2((this.V2.isEmpty() || this.O2.isEmpty()) ? Boolean.FALSE : "automation_mode_edit".equals(this.f42381x2) ? Boolean.valueOf(this.M3.N()) : Boolean.TRUE);
    }

    private void N4() {
        ((w) this.Y).f51572l.setVisibility(this.O2.isEmpty() ? 0 : 8);
        if ("automation_mode_edit".equals(this.f42381x2)) {
            this.S4.r(this.O2.isEmpty() ? 1 : 0);
        }
    }

    /* access modifiers changed from: private */
    public void W3() {
        if (this.M3.O()) {
            l3(((w) this.Y).getRoot());
            return;
        }
        boolean z10 = false;
        if (this.V2.size() >= this.M4.j()) {
            I4(String.format(getString(c.f.mp_iot_m6_automation_add_new_task_action_max), new Object[]{Integer.valueOf(this.M4.j())}));
            return;
        }
        Iterator<TempSmartBean> it2 = this.V2.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (it2.next().getActionBean().getCategory().equals(EnumIotCategoryType.NOTIFICATION)) {
                    z10 = true;
                    break;
                }
            } else {
                break;
            }
        }
        TempSmartBean tempSmartBean = new TempSmartBean("action_key_" + this.E3, new ShortcutActionBean());
        tempSmartBean.setExistIds(this.M4.t(new ArrayList(this.V2)));
        SmartActionCategoryFragment.M3(this.f42381x2, tempSmartBean, z10).show(getChildFragmentManager(), SmartActionCategoryFragment.class.getName());
        this.E3 = this.E3 + 1;
    }

    /* access modifiers changed from: private */
    public void X3() {
        if (this.M3.O()) {
            l3(((w) this.Y).getRoot());
        } else if (this.O2.size() >= this.E4.p()) {
            I4(String.format(getString(c.f.mp_iot_m6_automation_add_new_task_trigger_max), new Object[]{Integer.valueOf(this.E4.p())}));
        } else {
            TempSmartBean tempSmartBean = new TempSmartBean("trigger_key_" + this.f42380w3, new AutomationTriggerBean());
            tempSmartBean.setExistIds(this.E4.n(new ArrayList(this.O2)));
            tempSmartBean.setCategoryTypeList(this.E4.j(this.O2));
            SmartTriggerCategoryFragment.O3(tempSmartBean).show(getChildFragmentManager(), SmartTriggerCategoryFragment.class.getName());
            this.f42380w3++;
        }
    }

    /* access modifiers changed from: private */
    public void Z3(int i10) {
        TempSmartBean tempSmartBean = this.V2.get(i10);
        if (this.M4.E(tempSmartBean.getActionBean().getCategory())) {
            c4(i10);
        } else {
            F4(tempSmartBean);
        }
    }

    /* access modifiers changed from: private */
    public void a4(int i10) {
        TempSmartBean tempSmartBean = this.O2.get(i10);
        if (tempSmartBean.getTimeBean() != null || this.E4.w(tempSmartBean.getTriggerBean().getCategory())) {
            e4(i10);
        } else {
            J4(tempSmartBean);
        }
    }

    private void b4() {
        AutomationTaskBean automationTaskBean;
        if (getArguments() != null && getArguments().containsKey("AutomationTaskBean") && (automationTaskBean = (AutomationTaskBean) getArguments().getSerializable("AutomationTaskBean")) != null) {
            this.f42382y2.merge(automationTaskBean);
            f4();
        }
    }

    private void c4(int i10) {
        TPModalBottomSheet tPModalBottomSheet;
        Class cls;
        FragmentManager fragmentManager;
        TempSmartBean tempSmartBean = this.V2.get(i10);
        ArrayList arrayList = new ArrayList(this.V2);
        arrayList.remove(i10);
        tempSmartBean.setExistIds(this.M4.t(arrayList));
        switch (e.f42387a[tempSmartBean.getActionBean().getCategory().ordinal()]) {
            case 1:
                tPModalBottomSheet = SmartActionNetworkSettingFragment.k5(this.f42381x2, SmartActionBaseSettingFragment.G5, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartActionNetworkSettingFragment.class;
                break;
            case 2:
            case 3:
                tPModalBottomSheet = SmartActionLightSettingFragment.V4(this.f42381x2, SmartActionBaseSettingFragment.G5, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartActionLightSettingFragment.class;
                break;
            case 4:
                tPModalBottomSheet = SmartActionLockSettingFragment.K4(this.f42381x2, SmartActionBaseSettingFragment.G5, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartActionLockSettingFragment.class;
                break;
            case 5:
                tPModalBottomSheet = SmartActionSwitchSettingFragment.R4(this.f42381x2, SmartActionBaseSettingFragment.G5, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartActionSwitchSettingFragment.class;
                break;
            case 6:
                tPModalBottomSheet = SmartActionNotificationSettingFragment.W4(this.f42381x2, SmartActionBaseSettingFragment.G5, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartActionNotificationSettingFragment.class;
                break;
            default:
                return;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    private void d4() {
        SmartAutomationNameFragment.I3(this.f42382y2, this.f42381x2).show(getChildFragmentManager(), SmartAutomationNameFragment.class.getName());
    }

    private void e4(int i10) {
        TPModalBottomSheet tPModalBottomSheet;
        Class cls;
        FragmentManager fragmentManager;
        TempSmartBean tempSmartBean = this.O2.get(i10);
        ArrayList arrayList = new ArrayList(this.O2);
        arrayList.remove(i10);
        tempSmartBean.setExistIds(this.E4.n(arrayList));
        if (tempSmartBean.getTimeBean() != null) {
            SmartTriggerTimeSettingFragment.d4(SmartTriggerBaseSettingFragment.f42525x2, this.O2.get(i10)).show(getChildFragmentManager(), SmartTriggerTimeSettingFragment.class.getName());
            return;
        }
        switch (e.f42387a[tempSmartBean.getTriggerBean().getCategory().ordinal()]) {
            case 1:
                tPModalBottomSheet = SmartTriggerNetworkDeviceSettingFragment.W3(SmartTriggerBaseSettingFragment.f42525x2, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartTriggerNetworkDeviceSettingFragment.class;
                break;
            case 2:
                tPModalBottomSheet = SmartTriggerLightStripSettingFragment.W3(SmartTriggerBaseSettingFragment.f42525x2, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartTriggerLightStripSettingFragment.class;
                break;
            case 3:
                tPModalBottomSheet = SmartTriggerLightSettingFragment.W3(SmartTriggerBaseSettingFragment.f42525x2, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartTriggerLightSettingFragment.class;
                break;
            case 4:
                tPModalBottomSheet = SmartTriggerLockSettingFragment.W3(SmartTriggerBaseSettingFragment.f42525x2, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartTriggerLockSettingFragment.class;
                break;
            case 5:
                tPModalBottomSheet = SmartTriggerSwitchSettingFragment.W3(SmartTriggerBaseSettingFragment.f42525x2, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartTriggerSwitchSettingFragment.class;
                break;
            case 7:
                tPModalBottomSheet = SmartTriggerSensorSettingFragment.A4(SmartTriggerBaseSettingFragment.f42525x2, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartTriggerSensorSettingFragment.class;
                break;
            case 8:
                tPModalBottomSheet = SmartTriggerOccupancySettingFragment.W3(SmartTriggerBaseSettingFragment.f42525x2, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartTriggerOccupancySettingFragment.class;
                break;
            case 9:
                tPModalBottomSheet = SmartTriggerSecuritySettingFragment.J3(SmartTriggerBaseSettingFragment.f42525x2, tempSmartBean);
                fragmentManager = getChildFragmentManager();
                cls = SmartTriggerSecuritySettingFragment.class;
                break;
            default:
                return;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    private void f4() {
        for (ShortcutActionBean next : this.f42382y2.getAction_list()) {
            this.V2.add(new TempSmartBean(next.getAction_id(), next, this.M4.E(next.getCategory())));
        }
        for (AutomationTriggerBean next2 : this.f42382y2.getTrigger_list()) {
            this.O2.add(new TempSmartBean(next2.getTrigger_id(), next2, this.E4.w(next2.getCategory())));
        }
        E4();
    }

    private void g4() {
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1("automation_mode_edit".equals(this.f42381x2) ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(bool);
        u2(Integer.valueOf("automation_mode_create".equals(this.f42381x2) ? c.f.mp_svg_nav_cross : c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf("automation_mode_create".equals(this.f42381x2) ? c.f.mp_iot_talkback_close : c.k.talkback_back));
        o2(Integer.valueOf(c.k.common_next));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_automation_setting));
        V1(new i0(this));
        b2(new p0(this));
    }

    private void h4() {
        H4();
        ((w) this.Y).f51574n.setLayoutManager(new LinearLayoutManager(requireContext()));
        ((w) this.Y).f51574n.setItemAnimator(new i());
        if ("automation_mode_create".equals(this.f42381x2)) {
            ((w) this.Y).f51562b.setVisibility(0);
            ((w) this.Y).f51572l.setVisibility(0);
        }
        f fVar = new f(this.O2, "automation_mode_create".equals(this.f42381x2) ? 1 : 0);
        this.S4 = fVar;
        fVar.setHasStableIds(true);
        ((w) this.Y).f51574n.setAdapter(this.S4);
        this.S4.q(new b());
        ((w) this.Y).f51564d.setLayoutManager(new LinearLayoutManager(requireContext()));
        ((w) this.Y).f51564d.setItemAnimator(new i());
        com.tplink.apps.feature.smart.smartaction.action.adapter.e eVar = new com.tplink.apps.feature.smart.smartaction.action.adapter.e(this.V2, "automation_mode_create".equals(this.f42381x2) ? 3 : 0);
        this.G5 = eVar;
        ((w) this.Y).f51564d.setAdapter(eVar);
        this.G5.p(new c());
        R1(false);
        setCancelable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(TPModalBottomSheet tPModalBottomSheet) {
        if (this.M3.O()) {
            l3(((w) this.Y).getRoot());
            return;
        }
        C4();
        if ("automation_mode_create".equals(this.f42381x2)) {
            d4();
            return;
        }
        D4(false);
        if (W0() != null) {
            W0().setEndOptionLoadingIndicatorVisible(true);
        }
        this.M3.o0("automation_mode_edit");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(TPModalBottomSheet tPModalBottomSheet) {
        m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean k4(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        m();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(TempSmartBean tempSmartBean, DialogInterface dialogInterface, int i10) {
        A4(tempSmartBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/automation/view/SmartAutomationSettingFragment", "lambda$showEditView$4", new Object[]{view}))) {
            if (this.M3.O()) {
                l3(((w) this.Y).getRoot());
            } else {
                d4();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.M3.O()) {
            ((w) this.Y).f51569i.getActionSwitch().toggle();
            l3(((w) this.Y).getRoot());
            return;
        }
        this.M3.l0(compoundButton.isChecked());
        M4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/automation/view/SmartAutomationSettingFragment", "lambda$showEditView$6", new Object[]{view}))) {
            X3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/automation/view/SmartAutomationSettingFragment", "lambda$showEditView$7", new Object[]{view}))) {
            W3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/automation/view/SmartAutomationSettingFragment", "lambda$showEditView$8", new Object[]{view}))) {
            G4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(TempSmartBean tempSmartBean, DialogInterface dialogInterface, int i10) {
        B4(tempSmartBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(Boolean bool) {
        if ("automation_mode_edit".equals(this.f42381x2)) {
            ((w) this.Y).f51571k.setText(this.M3.G().getTask_name());
        }
        M4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(Boolean bool) {
        if (W0() != null) {
            W0().setEndOptionLoadingIndicatorVisible(false);
        }
        D4(true);
        if (bool == null || !bool.booleanValue()) {
            TPSnackBar.t(getDialog(), getString(c.k.common_failed), W0());
            return;
        }
        this.M4.i();
        this.E4.g();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(Boolean bool) {
        C4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(Boolean bool) {
        C4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null || !bool.booleanValue()) {
            TPSnackBar.t(getDialog(), getString(c.k.common_failed), W0());
            return;
        }
        this.M3.y();
        dismiss();
    }

    public static SmartAutomationSettingFragment y4(String str, AutomationTaskBean automationTaskBean) {
        Bundle bundle = new Bundle();
        bundle.putString("automation_mode", str);
        bundle.putSerializable("AutomationTaskBean", automationTaskBean);
        SmartAutomationSettingFragment smartAutomationSettingFragment = new SmartAutomationSettingFragment();
        smartAutomationSettingFragment.setArguments(bundle);
        return smartAutomationSettingFragment;
    }

    private void z4() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).B(c.f.mp_iot_parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(c.f.mp_iot_parent_control_discard, new w0(this)).m(c.f.mp_iot_parent_control_discard_change_message).O();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        if (getArguments() != null && getArguments().containsKey("automation_mode")) {
            this.f42381x2 = getArguments().getString("automation_mode");
        }
        g4();
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: Y3 */
    public w G2(@NonNull View view, @Nullable Bundle bundle) {
        return w.a(view);
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if ("automation_mode_edit".equals(this.f42381x2) && Boolean.TRUE.equals(a1()) && this.M3.N()) {
            z4();
            return true;
        } else if (!"automation_mode_create".equals(this.f42381x2) || !Boolean.TRUE.equals(a1())) {
            return super.m();
        } else {
            z4();
            return true;
        }
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog aVar = "automation_mode_edit".equals(this.f42381x2) ? new com.google.android.material.bottomsheet.a(requireContext(), getTheme()) : super.onCreateDialog(bundle);
        if (!(bundle == null || aVar.getWindow() == null)) {
            aVar.getWindow().setWindowAnimations(0);
        }
        aVar.setOnKeyListener(new o0(this));
        return aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.M3 = (SmartAutomationViewModel) new w0(requireActivity()).a(SmartAutomationViewModel.class);
        this.M4 = (SmartActionViewModel) new w0(this).a(SmartActionViewModel.class);
        this.E4 = (SmartTriggerViewModel) new w0(this).a(SmartTriggerViewModel.class);
        b4();
        h4();
        K4();
    }
}
