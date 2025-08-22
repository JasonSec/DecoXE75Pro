package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import com.tplink.tpm5.component.quicksetup.bean.DslCountryBean;
import java.util.Comparator;

public final /* synthetic */ class a implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((DslCountryBean.CountryBean) obj).getName().compareToIgnoreCase(((DslCountryBean.CountryBean) obj2).getName());
    }
}
