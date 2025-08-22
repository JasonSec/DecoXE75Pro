package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import com.tplink.apps.data.parentalcontrols.athome.model.n;
import java.util.Comparator;

public final /* synthetic */ class o4 implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return Math.toIntExact(((n) obj2).e().longValue() - ((n) obj).e().longValue());
    }
}
