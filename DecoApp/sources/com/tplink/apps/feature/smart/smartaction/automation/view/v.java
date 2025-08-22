package com.tplink.apps.feature.smart.smartaction.automation.view;

import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import java.util.Comparator;

public final /* synthetic */ class v implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((AutomationTaskBean) obj).getTask_name().compareToIgnoreCase(((AutomationTaskBean) obj2).getTask_name());
    }
}
