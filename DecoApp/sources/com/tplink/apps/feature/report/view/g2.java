package com.tplink.apps.feature.report.view;

import com.tplink.apps.data.report.model.SmartInfoBean;
import java.util.Comparator;

public final /* synthetic */ class g2 implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return Integer.compare(((SmartInfoBean) obj2).getCount(), ((SmartInfoBean) obj).getCount());
    }
}
