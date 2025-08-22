package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import com.tplink.apps.feature.smart.smartaction.shortcut.bean.AnimatorSceneBean;
import java.util.Comparator;

public final /* synthetic */ class k implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((AnimatorSceneBean) obj).getSceneBean().getScene_name().compareToIgnoreCase(((AnimatorSceneBean) obj2).getSceneBean().getScene_name());
    }
}
