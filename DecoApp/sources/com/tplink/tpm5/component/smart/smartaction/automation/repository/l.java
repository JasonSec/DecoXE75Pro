package com.tplink.tpm5.component.smart.smartaction.automation.repository;

import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTransformUtils;
import ol.o;

public final /* synthetic */ class l implements o {
    public final Object apply(Object obj) {
        return AutomationTransformUtils.transformAutomationTask((AutomationTaskBean) obj);
    }
}
