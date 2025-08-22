package com.tplink.apps.feature.report.view;

import com.tplink.apps.data.report.model.SpentTimeBean;
import java.util.Comparator;

public final /* synthetic */ class q1 implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return Integer.compare(((SpentTimeBean) obj2).getSpendTime(), ((SpentTimeBean) obj).getSpendTime());
    }
}
