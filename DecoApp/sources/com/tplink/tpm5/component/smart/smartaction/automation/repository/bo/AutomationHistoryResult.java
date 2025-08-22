package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AutomationHistoryResult implements Serializable {
    private List<AutomationHistoryBean> history_list = new ArrayList();

    public List<AutomationHistoryBean> getHistory_list() {
        return this.history_list;
    }

    public void setHistory_list(List<AutomationHistoryBean> list) {
        this.history_list = list;
    }
}
