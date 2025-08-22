package com.tplink.tpm5.component.more.voip.callforwarding.view;

import com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean;
import java.util.Comparator;

public final /* synthetic */ class i implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((NumberSelectBean) obj).getName().compareToIgnoreCase(((NumberSelectBean) obj2).getName());
    }
}
