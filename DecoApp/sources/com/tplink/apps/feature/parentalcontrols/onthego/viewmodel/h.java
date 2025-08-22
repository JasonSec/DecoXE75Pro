package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import com.tplink.nbu.bean.kidshield.ProfileAppMetaData;
import java.util.Comparator;

public final /* synthetic */ class h implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((ProfileAppMetaData) obj).getCategory().compareToIgnoreCase(((ProfileAppMetaData) obj2).getCategory());
    }
}
