package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import java.util.Comparator;

public final /* synthetic */ class a implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return SmartClientListCardViewModel.H((IotClientBean) obj, (IotClientBean) obj2);
    }
}
