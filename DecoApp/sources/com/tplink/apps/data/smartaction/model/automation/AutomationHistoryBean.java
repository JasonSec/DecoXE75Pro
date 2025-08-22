package com.tplink.apps.data.smartaction.model.automation;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AutomationHistoryBean implements Serializable, Cloneable {
    @SerializedName("error_list")
    private List<AutomationShortCutErrorBean> errorList = new ArrayList();
    @SerializedName("history_id")
    private String historyId;
    @SerializedName("is_success")
    private boolean isSuccess;
    @SerializedName("task_id")
    private String taskId;
    @SerializedName("task_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String taskName;
    @SerializedName("task_time")
    private int taskTime;

    public AutomationHistoryBean clone() {
        AutomationHistoryBean automationHistoryBean;
        CloneNotSupportedException e10;
        try {
            automationHistoryBean = (AutomationHistoryBean) super.clone();
            try {
                List<AutomationShortCutErrorBean> list = this.errorList;
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (AutomationShortCutErrorBean clone : this.errorList) {
                        arrayList.add(clone.clone());
                    }
                    automationHistoryBean.setErrorList(arrayList);
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return automationHistoryBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            automationHistoryBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return automationHistoryBean;
        }
        return automationHistoryBean;
    }

    public List<AutomationShortCutErrorBean> getErrorList() {
        return this.errorList;
    }

    public String getHistoryId() {
        return this.historyId;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public int getTaskTime() {
        return this.taskTime;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public void setErrorList(List<AutomationShortCutErrorBean> list) {
        this.errorList = list;
    }

    public void setHistoryId(String str) {
        this.historyId = str;
    }

    public void setIsSuccess(boolean z10) {
        this.isSuccess = z10;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setTaskName(String str) {
        this.taskName = str;
    }

    public void setTaskTime(int i10) {
        this.taskTime = i10;
    }
}
