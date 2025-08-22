package com.tplink.apps.feature.smart.management.space.viewmodel;

import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import java.util.Comparator;

public final /* synthetic */ class e implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((SpaceBean) obj).getSpaceId().compareToIgnoreCase(((SpaceBean) obj2).getSpaceId());
    }
}
