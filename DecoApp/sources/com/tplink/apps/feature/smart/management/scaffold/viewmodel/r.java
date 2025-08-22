package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import java.util.Comparator;

public final /* synthetic */ class r implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return SmartClientListViewModel.B((IotClientBean) obj, (IotClientBean) obj2);
    }
}
