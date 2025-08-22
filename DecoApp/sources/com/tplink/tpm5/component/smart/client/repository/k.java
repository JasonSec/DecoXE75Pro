package com.tplink.tpm5.component.smart.client.repository;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import java.util.Comparator;

public final /* synthetic */ class k implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((IotClientBean) obj).getName().compareToIgnoreCase(((IotClientBean) obj2).getName());
    }
}
