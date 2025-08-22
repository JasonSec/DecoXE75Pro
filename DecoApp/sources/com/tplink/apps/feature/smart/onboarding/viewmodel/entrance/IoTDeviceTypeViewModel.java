package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

import android.text.TextUtils;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class IoTDeviceTypeViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private a f42028c;

    /* renamed from: d  reason: collision with root package name */
    private b f42029d;

    /* renamed from: e  reason: collision with root package name */
    private c0 f42030e;

    @Inject
    public IoTDeviceTypeViewModel(m0 m0Var, a aVar, b bVar, c0 c0Var) {
        super(m0Var);
        this.f42028c = aVar;
        this.f42029d = bVar;
        this.f42030e = c0Var;
    }

    private void i(String str, List<IoTOnboardingDeviceModel> list, IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase(ioTOnboardingDeviceModel.getModule().toString())) {
            list.add(ioTOnboardingDeviceModel);
        }
    }

    private List<IoTOnboardingDeviceModel> j(String str, String str2) {
        return k(str, str2, "");
    }

    private List<IoTOnboardingDeviceModel> k(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        for (IoTOnboardingDeviceModel ioTOnboardingDeviceModel : IoTOnboardingDeviceModel.values()) {
            if (Objects.equals(ioTOnboardingDeviceModel.getDeviceBrand(), str) && Objects.equals(str2, ioTOnboardingDeviceModel.getCategoryType())) {
                i(str3, arrayList, ioTOnboardingDeviceModel);
            }
        }
        boolean L = this.f42029d.L();
        boolean l10 = this.f42029d.l();
        boolean F = this.f42029d.F();
        boolean j02 = this.f42029d.j0();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IoTOnboardingDeviceModel ioTOnboardingDeviceModel2 = (IoTOnboardingDeviceModel) it2.next();
            if (Objects.equals(str, IoTOnboardingDeviceModel.IoTBrand.TP_LINK) && ((!L && !l10) || ((!L && ioTOnboardingDeviceModel2.getModule() == EnumIotModuleType.TPRA) || (!l10 && ioTOnboardingDeviceModel2.getModule() == EnumIotModuleType.TAPO)))) {
                it2.remove();
            }
            if (Objects.equals(str, "Other") && ((!j02 && !F) || ((!j02 && ioTOnboardingDeviceModel2.getModule() == EnumIotModuleType.BLE) || (!F && ioTOnboardingDeviceModel2.getModule() == EnumIotModuleType.ZIGBEE)))) {
                it2.remove();
            }
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    private void m(List<IoTOnboardingDeviceModel> list) {
        if (!this.f42029d.r()) {
            list.remove(IoTOnboardingDeviceModel.P300);
            list.remove(IoTOnboardingDeviceModel.P400M);
            list.remove(IoTOnboardingDeviceModel.EP25_BLE);
        }
    }

    private void n(List<IoTOnboardingDeviceModel> list) {
        if (!this.f42029d.Y()) {
            list.remove(IoTOnboardingDeviceModel.L900);
            list.remove(IoTOnboardingDeviceModel.L920);
            list.remove(IoTOnboardingDeviceModel.L930);
            list.remove(IoTOnboardingDeviceModel.KL400);
            list.remove(IoTOnboardingDeviceModel.KL420);
        }
    }

    private void o(List<IoTOnboardingDeviceModel> list) {
        Iterator<IoTOnboardingDeviceModel> it2 = list.iterator();
        while (it2.hasNext()) {
            IoTOnboardingDeviceModel next = it2.next();
            if (next.getAddDeviceType() == AddDeviceType.ADD_TP_LINK_DEVICE_LOCAL || next.getAddDeviceType() == AddDeviceType.ADD_TP_LINK_DEVICE_OLD_FIRMWARE) {
                it2.remove();
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int t(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, IoTOnboardingDeviceModel ioTOnboardingDeviceModel2) {
        return ioTOnboardingDeviceModel.getSort() - ioTOnboardingDeviceModel2.getSort();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int u(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, IoTOnboardingDeviceModel ioTOnboardingDeviceModel2) {
        return ioTOnboardingDeviceModel.getSort() - ioTOnboardingDeviceModel2.getSort();
    }

    public List<IoTOnboardingDeviceModel> l(List<IoTOnboardingDeviceModel> list) {
        ArrayList arrayList = new ArrayList();
        for (IoTOnboardingDeviceModel next : list) {
            if (next.getDeviceSeriesName() != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<IoTOnboardingDeviceModel> p(String str, String str2) {
        return j(str, str2);
    }

    public List<IoTOnboardingDeviceModel> q(String str, String str2, String str3) {
        List<IoTOnboardingDeviceModel> k10 = k(str, str2, str3);
        n(k10);
        o(k10);
        m(k10);
        Collections.sort(k10, new b());
        return k10;
    }

    public boolean r() {
        return this.f42030e.b();
    }

    public boolean s() {
        return this.f42029d.h0();
    }
}
