package com.tplink.apps.feature.smart.management.scaffold.adapter;

import com.tplink.apps.feature.smart.management.client.bean.AnimatorSceneBean;
import java.util.Comparator;

public final /* synthetic */ class e implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((AnimatorSceneBean) obj).getSceneBean().getScene_name().compareToIgnoreCase(((AnimatorSceneBean) obj2).getSceneBean().getScene_name());
    }
}
