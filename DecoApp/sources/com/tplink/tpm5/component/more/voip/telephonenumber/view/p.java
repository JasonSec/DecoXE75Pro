package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean;
import java.util.Comparator;

public final /* synthetic */ class p implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((VoipIspBean) obj).getName().compareToIgnoreCase(((VoipIspBean) obj2).getName());
    }
}
