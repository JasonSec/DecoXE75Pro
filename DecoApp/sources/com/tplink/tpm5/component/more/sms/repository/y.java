package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;
import java.util.Comparator;

public final /* synthetic */ class y implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return Long.compare(((SmsV2Bean) obj2).getTime(), ((SmsV2Bean) obj).getTime());
    }
}
