package com.tplink.apps.feature.report.view;

import com.tplink.apps.data.report.model.FlowBean;
import java.util.Comparator;

public final /* synthetic */ class r1 implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return Integer.compare(((FlowBean) obj2).getFlow(), ((FlowBean) obj).getFlow());
    }
}
