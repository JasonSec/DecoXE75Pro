package com.tplink.tpm5.component.network.message.view;

import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import java.util.Comparator;

public final /* synthetic */ class f0 implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((AutomationTaskBean) obj).getTask_name().compareTo(((AutomationTaskBean) obj2).getTask_name());
    }
}
