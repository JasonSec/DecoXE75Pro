package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.bean.EnableCategoryBean;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartTriggerBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.SmartTriggerViewModel;
import com.tplink.apps.feature.smart.smartaction.utils.d;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;

@AndroidEntryPoint
public class SmartTriggerCategoryFragment extends a {
    private SmartTriggerViewModel G5;
    private List<EnumIotCategoryType> M4 = new ArrayList();
    private TempSmartBean S4;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42844a;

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
                f42844a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42844a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42844a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42844a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42844a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f42844a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f42844a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f42844a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.TIME     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f42844a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SECURITY     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerCategoryFragment.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(c.f.mp_svg_nav_help_highlight).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.f.mp_iot_talkback_close).f(c.d.mp_iot_sheet_smart_trigger_help).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(Boolean bool) {
        dismiss();
    }

    public static SmartTriggerCategoryFragment O3(TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("automation_intent_bean", tempSmartBean);
        SmartTriggerCategoryFragment smartTriggerCategoryFragment = new SmartTriggerCategoryFragment();
        smartTriggerCategoryFragment.setArguments(bundle);
        return smartTriggerCategoryFragment;
    }

    public int A3() {
        return c.f.mp_iot_smart_trigger_category_description;
    }

    /* access modifiers changed from: protected */
    public String B3() {
        return getString(c.f.mp_iot_smart_trigger_category_device);
    }

    public int C3() {
        return c.f.mp_iot_m6_automation_add_new_task_add_trigger;
    }

    /* access modifiers changed from: protected */
    public void G3() {
        k2(Integer.valueOf(c.f.mp_svg_nav_help));
        g2(Integer.valueOf(c.k.common_help));
        m2(new l(this));
    }

    public void I3(EnumIotCategoryType enumIotCategoryType) {
        TPModalBottomSheet tPModalBottomSheet;
        Class cls;
        FragmentManager fragmentManager;
        AutomationTriggerBean automationTriggerBean = new AutomationTriggerBean();
        automationTriggerBean.setCategory(enumIotCategoryType);
        this.S4.setTriggerBean(automationTriggerBean);
        this.S4.getTriggerBean().setIot_client_list(new ArrayList());
        switch (a.f42844a[enumIotCategoryType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                tPModalBottomSheet = SmartTriggerDeviceListFragment.f4(this.S4, SmartBaseDeviceListFragment.f42519w3);
                fragmentManager = getParentFragmentManager();
                cls = SmartActionDeviceListFragment.class;
                break;
            case 8:
                tPModalBottomSheet = SmartTriggerTimeSettingFragment.d4(SmartTriggerBaseSettingFragment.f42524w2, this.S4);
                fragmentManager = getParentFragmentManager();
                cls = SmartTriggerTimeSettingFragment.class;
                break;
            case 9:
                ArrayList arrayList = new ArrayList();
                arrayList.add(d.b());
                this.S4.getTriggerBean().setIot_client_list(arrayList);
                this.S4.getTriggerBean().setLogic_type("and");
                tPModalBottomSheet = SmartTriggerSecuritySettingFragment.J3(SmartTriggerBaseSettingFragment.f42524w2, this.S4);
                fragmentManager = getParentFragmentManager();
                cls = SmartTriggerSecuritySettingFragment.class;
                break;
            default:
                return;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    /* access modifiers changed from: protected */
    public void J3() {
        SmartTriggerViewModel smartTriggerViewModel = (SmartTriggerViewModel) new w0(getParentFragment()).a(SmartTriggerViewModel.class);
        this.G5 = smartTriggerViewModel;
        smartTriggerViewModel.o().j(this, new m(this));
    }

    public List<EnableCategoryBean> y3() {
        EnableCategoryBean enableCategoryBean;
        List<EnumIotCategoryType> i10 = this.G5.i();
        ArrayList arrayList = new ArrayList();
        for (EnumIotCategoryType next : i10) {
            EnumIotCategoryType enumIotCategoryType = EnumIotCategoryType.SECURITY;
            if (next != enumIotCategoryType) {
                EnumIotCategoryType enumIotCategoryType2 = EnumIotCategoryType.TIME;
                if (next != enumIotCategoryType2) {
                    arrayList.add(new EnableCategoryBean(next));
                } else if (!this.M4.contains(enumIotCategoryType2)) {
                    enableCategoryBean = new EnableCategoryBean(enumIotCategoryType2);
                }
            } else if (!this.M4.contains(enumIotCategoryType)) {
                enableCategoryBean = new EnableCategoryBean(enumIotCategoryType);
            }
            arrayList.add(enableCategoryBean);
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public void z3() {
        if (getArguments() != null) {
            TempSmartBean tempSmartBean = (TempSmartBean) getArguments().getSerializable("automation_intent_bean");
            this.S4 = tempSmartBean;
            if (tempSmartBean != null && tempSmartBean.getCategoryTypeList() != null) {
                this.M4 = this.S4.getCategoryTypeList();
            }
        }
    }
}
