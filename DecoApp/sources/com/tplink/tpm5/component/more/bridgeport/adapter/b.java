package com.tplink.tpm5.component.more.bridgeport.adapter;

import com.tplink.tpm5.component.more.bridgeport.repository.bo.BridgePortBean;
import java.util.Comparator;

public final /* synthetic */ class b implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((BridgePortBean.PortBean) obj).compareTo((BridgePortBean.PortBean) obj2);
    }
}
