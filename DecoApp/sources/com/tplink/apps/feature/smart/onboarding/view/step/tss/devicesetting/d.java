package com.tplink.apps.feature.smart.onboarding.view.step.tss.devicesetting;

import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import java.util.Comparator;

public final /* synthetic */ class d implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((SpaceBean) obj).getSpaceId().compareToIgnoreCase(((SpaceBean) obj2).getSpaceId());
    }
}
