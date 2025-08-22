package com.tplink.tpm5.component.more.systemtime.view;

import com.tplink.tpm5.component.more.systemtime.bean.SystemTimezoneBean;
import java.util.Comparator;

public final /* synthetic */ class f implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return TimezoneSelectFragment.P3((SystemTimezoneBean.TimezoneInfo) obj, (SystemTimezoneBean.TimezoneInfo) obj2);
    }
}
