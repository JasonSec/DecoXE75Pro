package com.tplink.apps.data.smartaction.model.automation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AutomationListBean implements Serializable {
    @SerializedName("action_count_max")
    private int actionCountMax;
    @SerializedName("automation_count_max")
    private int automationCountMax;
    private boolean is_ipv6_client_support;
    @SerializedName("result_code")
    private int resultCode;
    @SerializedName("schedule_count_max")
    private int scheduleCountMax;
    @SerializedName("task_list")
    private List<AutomationTaskBean> taskList;
    @SerializedName("trigger_count_max")
    private int triggerCountMax;

    public AutomationListBean() {
        this.taskList = new ArrayList();
    }

    public AutomationListBean(int i10, int i11, int i12, int i13, int i14, List<AutomationTaskBean> list) {
        ArrayList arrayList = new ArrayList();
        this.taskList = arrayList;
        this.resultCode = i10;
        this.scheduleCountMax = i11;
        this.automationCountMax = i12;
        this.triggerCountMax = i13;
        this.actionCountMax = i14;
        arrayList.clear();
        for (AutomationTaskBean clone : list) {
            this.taskList.add(clone.clone());
        }
    }

    public int getActionCountMax() {
        return this.actionCountMax;
    }

    public int getAutomationCountMax() {
        return this.automationCountMax;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public int getScheduleCountMax() {
        return this.scheduleCountMax;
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
