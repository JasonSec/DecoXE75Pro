package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import java.util.Comparator;

public final /* synthetic */ class r implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((ProfileSummaryBean) obj).getProfileName().compareTo(((ProfileSummaryBean) obj2).getProfileName());
    }
}
