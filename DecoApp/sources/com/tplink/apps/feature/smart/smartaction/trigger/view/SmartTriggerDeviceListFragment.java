package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum;
import com.tplink.apps.feature.smart.smartaction.base.bean.SelectTriggerActionClientBean;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartTriggerBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.viewmodel.SmartClientViewModel;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.SmartTriggerViewModel;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.apps.feature.smart.smartaction.utils.d;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;

@AndroidEntryPoint
public class SmartTriggerDeviceListFragment extends b {
    private String G5;
    private SmartTriggerViewModel G6;
    private EnumIotCategoryType M5;
    private SmartClientViewModel P7;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42845a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42845a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42845a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42845a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42845a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42845a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f42845a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f42845a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f42845a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerDeviceListFragment.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(List list) {
        V3();
        W3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(List list) {
        V3();
        W3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(Boolean bool) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(List list) {
        dismiss();
    }

    public static SmartTriggerDeviceListFragment f4(TempSmartBean tempSmartBean, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        bundle.putString(SmartBaseDeviceListFragment.V2, str);
        SmartTriggerDeviceListFragment smartTriggerDeviceListFragment = new SmartTriggerDeviceListFragment();
        smartTriggerDeviceListFragment.setArguments(bundle);
        return smartTriggerDeviceListFragment;
    }

    public List<SelectTriggerActionClientBean> A3() {
        ArrayList arrayList = new ArrayList();
        List<SimpleClientBean> i10 = this.P7.i();
        if (i10 != null && i10.size() > 0) {
            arrayList.addAll(i10);
        }
        List<SelectTriggerActionClientBean> e10 = d.e(getContext(), b.a(this.O2.getExistIds(), arrayList));
        for (SelectTriggerActionClientBean next : e10) {
            next.setClientModel(this.P7.n(next.getMac()));
        }
        return e10;
    }

    /* access modifiers changed from: protected */
    public void B3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                TempSmartBean tempSmartBean = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
                this.O2 = tempSmartBean;
                this.M5 = tempSmartBean.getTriggerBean().getCategory();
            }
            if (getArguments().containsKey(SmartBaseDeviceListFragment.V2)) {
                this.G5 = getArguments().getString(SmartBaseDeviceListFragment.V2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public EnumIotCategoryType C3() {
        return this.M5;
    }

    public List<SelectTriggerActionClientBean> D3() {
        List list;
        List<String> list2;
        ArrayList arrayList = new ArrayList();
        TempSmartBean tempSmartBean = this.O2;
        if (!(tempSmartBean == null || tempSmartBean.getTriggerBean().getCategory() == null)) {
            switch (a.f42845a[this.O2.getTriggerBean().getCategory().ordinal()]) {
                case 1:
                    list2 = this.O2.getExistIds();
                    list = this.P7.F();
                    break;
                case 2:
                    list2 = this.O2.getExistIds();
                    list = this.P7.E();
                    break;
                case 3:
                    list2 = this.O2.getExistIds();
                    list = this.P7.G();
                    break;
                case 4:
                    list2 = this.O2.getExistIds();
                    list = this.P7.J();
                    break;
                case 5:
                    list2 = this.O2.getExistIds();
                    list = this.P7.K();
                    break;
                case 6:
                    list2 = this.O2.getExistIds();
                    list = this.P7.H();
                    break;
                case 7:
                    list2 = this.O2.getExistIds();
                    list = this.P7.I();
                    break;
            }
            arrayList.addAll(b.b(list2, list));
        }
        List<SelectTriggerActionClientBean> c10 = d.c(arrayList, TriggerActionTypeEnum.TRIGGER);
        for (SelectTriggerActionClientBean next : c10) {
            next.setClientModel(this.P7.n(next.getMac()));
        }
        return c10;
    }

    /* access modifiers changed from: protected */
    public String E3() {
        return this.G5;
    }

    public List<String> F3() {
        ArrayList arrayList = new ArrayList();
        TempSmartBean tempSmartBean = this.O2;
        if (tempSmartBean != null) {
            for (TriggerActionClientBean iot_client_id : tempSmartBean.getTriggerBean().getIot_client_list()) {
                arrayList.add(iot_client_id.getIot_client_id());
            }
        }
        return arrayList;
    }

    public Integer G3() {
        return Integer.valueOf(c.f.mp_iot_parent_control_select_device_title);
    }

    public void H3(List<TriggerActionClientBean> list) {
        TPModalBottomSheet tPModalBottomSheet;
        Class cls;
        FragmentManager fragmentManager;
        if (K3()) {
            this.O2.getTriggerBean().setIot_client_list(list);
            this.O2.getTriggerBean().setTrigger_type(b.j(list));
            if (list.size() == 1) {
                this.O2.getTriggerBean().setLogic_type("and");
            }
            switch (a.f42845a[this.O2.getTriggerBean().getCategory().ordinal()]) {
                case 1:
                    tPModalBottomSheet = SmartTriggerLightStripSettingFragment.W3(SmartTriggerBaseSettingFragment.f42524w2, this.O2);
                    fragmentManager = getParentFragmentManager();
                    cls = SmartTriggerLightStripSettingFragment.class;
                    break;
                case 2:
                    tPModalBottomSheet = SmartTriggerLightSettingFragment.W3(SmartTriggerBaseSettingFragment.f42524w2, this.O2);
                    fragmentManager = getParentFragmentManager();
                    cls = SmartTriggerLightSettingFragment.class;
                    break;
                case 3:
                    tPModalBottomSheet = SmartTriggerLockSettingFragment.W3(SmartTriggerBaseSettingFragment.f42524w2, this.O2);
                    fragmentManager = getParentFragmentManager();
                    cls = SmartTriggerLockSettingFragment.class;
                    break;
                case 4:
                    tPModalBottomSheet = SmartTriggerSwitchSettingFragment.W3(SmartTriggerBaseSettingFragment.f42524w2, this.O2);
                    fragmentManager = getParentFragmentManager();
                    cls = SmartTriggerSwitchSettingFragment.class;
                    break;
                case 6:
                    tPModalBottomSheet = SmartTriggerOccupancySettingFragment.W3(SmartTriggerBaseSettingFragment.f42524w2, this.O2);
                    fragmentManager = getParentFragmentManager();
                    cls = SmartTriggerOccupancySettingFragment.class;
                    break;
                case 7:
                    tPModalBottomSheet = SmartTriggerSensorSettingFragment.A4(SmartTriggerBaseSettingFragment.f42524w2, this.O2);
                    fragmentManager = getParentFragmentManager();
                    cls = SmartTriggerSensorSettingFragment.class;
                    break;
                case 8:
                    tPModalBottomSheet = SmartTriggerNetworkDeviceSettingFragment.W3(SmartTriggerBaseSettingFragment.f42524w2, this.O2);
                    fragmentManager = getParentFragmentManager();
                    cls = SmartTriggerNetworkDeviceSettingFragment.class;
                    break;
                default:
                    return;
            }
            tPModalBottomSheet.show(fragmentManager, cls.getName());
            return;
        }
        this.G6.H(list);
    }

    public boolean L3(List<TriggerActionClientBean> list) {
        int i10 = a.f42845a[this.M5.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) && list != null && list.size() > 0 && b.j(list) == 0;
    }

    public void P3() {
        switch (a.f42845a[this.M5.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
                this.P7.t();
                return;
            case 8:
                this.P7.l();
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: protected */
    public void S3() {
        this.P7 = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        this.G6 = (SmartTriggerViewModel) new w0(getParentFragment()).a(SmartTriggerViewModel.class);
        this.P7.u().j(this, new o(this));
        this.P7.m().j(this, new p(this));
        this.G6.o().j(this, new q(this));
        this.G6.l().j(this, new r(this));
    }
}
