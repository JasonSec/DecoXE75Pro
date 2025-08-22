package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

import com.tplink.apps.feature.smart.onboarding.bean.IotBrandProfileBean;
import java.util.Comparator;
import java.util.Map;

public final /* synthetic */ class h implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map f42057a;

    public /* synthetic */ h(Map map) {
        this.f42057a = map;
    }

    public final int compare(Object obj, Object obj2) {
        return IoTProductBrandSelectViewModel.R(this.f42057a, (IotBrandProfileBean) obj, (IotBrandProfileBean) obj2);
    }
}
