package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AutomationListResult implements Serializable {
    @SerializedName("action_count_max")
    private int actionCountMax;
    private boolean is_ipv6_client_support;
    @SerializedName("result_code")
    private int resultCode;
    @SerializedName("task_count_max")
    private int taskCountMax;
    @SerializedName("task_list")
    private List<AutomationTaskBean> taskList;
    @SerializedName("trigger_count_max")
    private int triggerCountMax;

    public AutomationListResult() {
        this.taskList = new ArrayList();
    }

    public AutomationListResult(int i10, int i11, int i12, int i13, List<AutomationTaskBean> list) {
        ArrayList arrayList = new ArrayList();
        this.taskList = arrayList;
        this.resultCode = i10;
        this.taskCountMax = i11;
        this.triggerCountMax = i12;
        this.actionCountMax = i13;
        arrayList.clear();
        for (AutomationTaskBean clone : list) {
            this.taskList.add(clone.clone());
        }
    }

    public int getActionCountMax() {
        return this.actionCountMax;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public int getTaskCountMax() {
        return this.taskCountMax;
    }

    public List<AutomationTaskBean> getTaskList() {
        return this.taskList;
    }

    public int getTriggerCountMax() {
        return this.triggerCountMax;
    }

    public boolean isIs_ipv6_client_support() {
        return this.is_ipv6_client_support;
    }
}
