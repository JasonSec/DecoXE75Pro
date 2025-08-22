package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2NumBean;
import java.util.Comparator;

public final /* synthetic */ class x implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return Long.compare(((SmsV2NumBean) obj2).getMsgInfo().getTime(), ((SmsV2NumBean) obj).getMsgInfo().getTime());
    }
}
