package com.tplink.tpm5.component.more.location.viewmodel;

import com.tplink.tpm5.component.more.cpe.repository.bo.InternetInfoBean;
import java.util.Comparator;

public final /* synthetic */ class b implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((InternetInfoBean) obj2).getTestTime().compareTo(((InternetInfoBean) obj).getTestTime());
    }
}
