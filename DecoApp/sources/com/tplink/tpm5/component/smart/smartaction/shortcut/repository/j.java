package com.tplink.tpm5.component.smart.smartaction.shortcut.repository;

import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTransformUtils;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean;
import ol.o;

public final /* synthetic */ class j implements o {
    public final Object apply(Object obj) {
        return AutomationTransformUtils.transformOneClickScene((OneClickSceneBean) obj);
    }
}
