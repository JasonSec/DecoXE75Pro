package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryListBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationHistoryResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationHistoryResult;", "it", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationHistoryListBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationHistoryResult;)Lcom/tplink/apps/data/smartaction/model/automation/AutomationHistoryListBean;"}, k = 3, mv = {1, 7, 1})
final class TopoIoTAutomationRepository$getAutomationHistory$1 extends Lambda implements l<AutomationHistoryResult, AutomationHistoryListBean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoIoTAutomationRepository$getAutomationHistory$1 f79167a = new TopoIoTAutomationRepository$getAutomationHistory$1();

    TopoIoTAutomationRepository$getAutomationHistory$1() {
        super(1);
    }

    /* renamed from: a */
    public final AutomationHistoryListBean invoke(@NotNull AutomationHistoryResult automationHistoryResult) {
        f0.p(automationHistoryResult, "it");
        return f.o(automationHistoryResult);
    }
}
