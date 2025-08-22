package com.tplink.apps.feature.smart.smartaction.action.view;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel;
import com.tplink.apps.feature.smart.smartaction.base.bean.EnableCategoryBean;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseCategoryFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutSettingFragment;
import com.tplink.apps.feature.smart.smartaction.utils.d;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;

@AndroidEntryPoint
public class SmartActionCategoryFragment extends a {
    private TempSmartBean G5;
    private String M4;
    private SmartActionViewModel M5;
    private boolean S4 = false;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42248a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42248a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42248a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42248a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42248a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42248a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f42248a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.action.view.SmartActionCategoryFragment.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(Boolean bool) {
        dismiss();
    }

    public static SmartActionCategoryFragment M3(String str, TempSmartBean tempSmartBean, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("mode", str);
        bundle.putSerializable(SmartBaseCategoryFragment.O2, tempSmartBean);
        bundle.putBoolean("notification", z10);
        SmartActionCategoryFragment smartActionCategoryFragment = new SmartActionCategoryFragment();
        smartActionCategoryFragment.setArguments(bundle);
        return smartActionCategoryFragment;
    }

    public int A3() {
        String str = this.M4;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1854711298:
                if (str.equals("automation_mode_edit")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1540017555:
                if (str.equals(SmartShortcutSettingFragment.M5)) {
                    c10 = 1;
                    break;
                }
                break;
            case -10592272:
                if (str.equals("automation_mode_create")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1762384031:
                if (str.equals(SmartShortcutSettingFragment.G5)) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 2:
                return c.f.mp_iot_smart_action_category_automation_description;
            case 1:
            case 3:
                return c.f.mp_iot_smart_action_device_list_description;
            default:
                return 0;
        }
    }

    /* access modifiers changed from: protected */
    public String B3() {
        return (this.M4.equals("automation_mode_create") || this.M4.equals("automation_mode_edit")) ? getString(c.f.mp_iot_smart_action_category_device) : "";
    }

    public int C3() {
        return c.f.mp_iot_m6_shortcut_action_add_title;
    }

    /* access modifiers changed from: protected */
    public void G3() {
    }

    public void I3(EnumIotCategoryType enumIotCategoryType) {
        TPModalBottomSheet tPModalBottomSheet;
        Class cls;
        FragmentManager fragmentManager;
        this.G5.getActionBean().setCategory(enumIotCategoryType);
        this.G5.getActionBean().setIot_client_list(new ArrayList());
        switch (a.f42248a[enumIotCategoryType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                tPModalBottomSheet = SmartActionDeviceListFragment.d4(this.G5, SmartBaseDeviceListFragment.f42519w3, this.M4);
                fragmentManager = getParentFragmentManager();
                cls = SmartActionDeviceListFragment.class;
                break;
            case 6:
                ArrayList arrayList = new ArrayList();
                arrayList.add(d.a());
                this.G5.getActionBean().setIot_client_list(arrayList);
                tPModalBottomSheet = SmartActionNotificationSettingFragment.W4(this.M4, SmartActionBaseSettingFragment.S4, this.G5);
                fragmentManager = getParentFragmentManager();
                cls = SmartActionNotificationSettingFragment.class;
                break;
            default:
                return;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    /* access modifiers changed from: protected */
    public void J3() {
        SmartActionViewModel smartActionViewModel = (SmartActionViewModel) new w0(getParentFragment()).a(SmartActionViewModel.class);
        this.M5 = smartActionViewModel;
        smartActionViewModel.u().j(this, new j(this));
    }

    public List<EnableCategoryBean> y3() {
        EnableCategoryBean enableCategoryBean;
        List<EnumIotCategoryType> arrayList = new ArrayList<>();
        String str = this.M4;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1854711298:
                if (str.equals("automation_mode_edit")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1540017555:
                if (str.equals(SmartShortcutSettingFragment.M5)) {
                    c10 = 1;
                    break;
                }
                break;
            case -10592272:
                if (str.equals("automation_mode_create")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1762384031:
                if (str.equals(SmartShortcutSettingFragment.G5)) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 2:
                arrayList = this.M5.l();
                break;
            case 1:
            case 3:
                arrayList = this.M5.A();
                break;
        }
        ArrayList arrayList2 = new ArrayList();
        for (EnumIotCategoryType enumIotCategoryType : arrayList) {
            if (enumIotCategoryType != EnumIotCategoryType.NOTIFICATION) {
                enableCategoryBean = new EnableCategoryBean(enumIotCategoryType);
            } else if (!this.S4) {
                enableCategoryBean = new EnableCategoryBean(enumIotCategoryType);
            }
            arrayList2.add(enableCategoryBean);
        }
        return arrayList2;
    }

    /* access modifiers changed from: protected */
    public void z3() {
        if (getArguments() != null) {
            if (getArguments().containsKey("mode")) {
                this.M4 = getArguments().getString("mode");
            }
            if (getArguments().containsKey(SmartBaseCategoryFragment.O2)) {
                this.G5 = (TempSmartBean) getArguments().getSerializable(SmartBaseCategoryFragment.O2);
            }
            if (getArguments().containsKey("notification")) {
                this.S4 = getArguments().getBoolean("notification");
            }
        }
    }
}
