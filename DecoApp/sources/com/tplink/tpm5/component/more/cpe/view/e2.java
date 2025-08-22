package com.tplink.tpm5.component.more.cpe.view;

import com.tplink.tpm5.component.more.cpe.repository.bo.OperatorBean;
import java.util.Comparator;

public final /* synthetic */ class e2 implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((OperatorBean) obj2).getNumeric().compareTo(((OperatorBean) obj).getNumeric());
    }
}
