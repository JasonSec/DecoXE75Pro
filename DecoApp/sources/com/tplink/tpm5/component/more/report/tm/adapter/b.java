package com.tplink.tpm5.component.more.report.tm.adapter;

import com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteSpendBeanV2;
import java.util.Comparator;

public final /* synthetic */ class b implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return Integer.compare(((WebsiteSpendBeanV2) obj2).getSpendOnlineTime(), ((WebsiteSpendBeanV2) obj).getSpendOnlineTime());
    }
}
