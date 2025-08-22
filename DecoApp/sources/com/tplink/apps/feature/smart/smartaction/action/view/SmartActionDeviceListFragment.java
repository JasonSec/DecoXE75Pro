package com.tplink.apps.feature.smart.smartaction.action.view;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum;
import com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel;
import com.tplink.apps.feature.smart.smartaction.base.bean.SelectTriggerActionClientBean;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.viewmodel.SmartClientViewModel;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.apps.feature.smart.smartaction.utils.d;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;

@AndroidEntryPoint
public class SmartActionDeviceListFragment extends b {
    private String G5;
    private EnumIotCategoryType G6;
    private String M5;
    private SmartClientViewModel P7;
    private SmartActionViewModel S7;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42249a;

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
                f42249a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42249a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42249a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42249a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42249a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f42249a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.action.view.SmartActionDeviceListFragment.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(List list) {
        V3();
        W3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(List list) {
        V3();
        W3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(Boolean bool) {
        dismiss();
    }

    public static SmartActionDeviceListFragment d4(TempSmartBean tempSmartBean, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        bundle.putString(SmartBaseDeviceListFragment.V2, str);
        bundle.putString(SmartActionBaseSettingFragment.M4, str2);
        SmartActionDeviceListFragment smartActionDeviceListFragment = new SmartActionDeviceListFragment();
        smartActionDeviceListFragment.setArguments(bundle);
        return smartActionDeviceListFragment;
    }

    public List<SelectTriggerActionClientBean> A3() {
        ArrayList arrayList = new ArrayList();
        List<SimpleClientBean> i10 = this.P7.i();
        if (i10 != null && !i10.isEmpty()) {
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
                this.G6 = tempSmartBean.getActionBean().getCategory();
            }
            if (getArguments().containsKey(SmartBaseDeviceListFragment.V2)) {
                this.G5 = getArguments().getString(SmartBaseDeviceListFragment.V2);
            }
            if (getArguments().containsKey(SmartActionBaseSettingFragment.M4)) {
                this.M5 = getArguments().getString(SmartActionBaseSettingFragment.M4);
            }
        }
    }

    /* access modifiers changed from: protected */
    public EnumIotCategoryType C3() {
        return this.G6;
    }

    public List<SelectTriggerActionClientBean> D3() {
        List list;
        List<String> list2;
        ArrayList arrayList = new ArrayList();
        TempSmartBean tempSmartBean = this.O2;
        if (!(tempSmartBean == null || tempSmartBean.getActionBean().getCategory() == null)) {
            int i10 = a.f42249a[this.O2.getActionBean().getCategory().ordinal()];
            if (i10 == 1) {
                list2 = this.O2.getExistIds();
                list = this.P7.F();
            } else if (i10 == 2) {
                list2 = this.O2.getExistIds();
                list = this.P7.E();
            } else if (i10 == 3) {
                list2 = this.O2.getExistIds();
                list = this.P7.G();
            } else if (i10 == 4) {
                list2 = this.O2.getExistIds();
                list = this.P7.J();
            } else if (i10 == 5) {
                list2 = this.O2.getExistIds();
                list = this.P7.K();
            }
            arrayList.addAll(b.b(list2, list));
        }
        List<SelectTriggerActionClientBean> c10 = d.c(arrayList, TriggerActionTypeEnum.ACTION);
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
            for (TriggerActionClientBean iot_client_id : tempSmartBean.getActionBean().getIot_client_list()) {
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
            this.O2.getActionBean().setIot_client_list(list);
            this.O2.getActionBean().setSubcategory(b.f(list));
            int i10 = a.f42249a[this.O2.getActionBean().getCategory().ordinal()];
            if (i10 == 1 || i10 == 2) {
                tPModalBottomSheet = SmartActionLightSettingFragment.V4(this.M5, SmartActionBaseSettingFragment.S4, this.O2);
                fragmentManager = getParentFragmentManager();
                cls = SmartActionLightSettingFragment.class;
            } else if (i10 == 3) {
                tPModalBottomSheet = SmartActionLockSettingFragment.K4(this.M5, SmartActionBaseSettingFragment.S4, this.O2);
                fragmentManager = getParentFragmentManager();
                cls = SmartActionLockSettingFragment.class;
            } else if (i10 == 4) {
                tPModalBottomSheet = SmartActionSwitchSettingFragment.R4(this.M5, SmartActionBaseSettingFragment.S4, this.O2);
                fragmentManager = getParentFragmentManager();
                cls = SmartActionSwitchSettingFragment.class;
            } else if (i10 == 6) {
                tPModalBottomSheet = SmartActionNetworkSettingFragment.k5(this.M5, SmartActionBaseSettingFragment.S4, this.O2);
                fragmentManager = getParentFragmentManager();
                cls = SmartActionNetworkSettingFragment.class;
            } else {
                return;
            }
            tPModalBottomSheet.show(fragmentManager, cls.getName());
            return;
        }
        this.S7.V(list);
        dismiss();
    }

    public boolean L3(List<TriggerActionClientBean> list) {
        int i10 = a.f42249a[this.G6.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) && list != null && !list.isEmpty() && b.j(list) == 0;
    }

    public void P3() {
        int i10 = a.f42249a[this.G6.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            this.P7.t();
        } else if (i10 == 6) {
            this.P7.l();
        }
    }

    /* access modifiers changed from: protected */
    public void S3() {
        this.P7 = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        this.S7 = (SmartActionViewModel) new w0(getParentFragment()).a(SmartActionViewModel.class);
        this.P7.u().j(this, new l(this));
        this.P7.m().j(this, new m(this));
        this.S7.u().j(this, new n(this));
    }
}
