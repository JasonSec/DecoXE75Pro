package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl;

import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import java.util.Comparator;

public final /* synthetic */ class e implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((DslIspProfileBean) obj).getIspName().compareToIgnoreCase(((DslIspProfileBean) obj2).getIspName());
    }
}
