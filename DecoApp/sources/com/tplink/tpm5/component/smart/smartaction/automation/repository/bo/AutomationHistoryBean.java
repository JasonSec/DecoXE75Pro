package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AutomationHistoryBean implements Serializable, Cloneable {
    private List<AutomationShortCutErrorBean> error_list = new ArrayList();
    private String history_id;
    private boolean is_success;
    private String task_id;
    @JsonAdapter(Base64TypeAdapter.class)
    private String task_name;
    private int task_time;

    public AutomationHistoryBean clone() {
        AutomationHistoryBean automationHistoryBean;
        CloneNotSupportedException e10;
        try {
            automationHistoryBean = (AutomationHistoryBean) super.clone();
            try {
                List<AutomationShortCutErrorBean> list = this.error_list;
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (AutomationShortCutErrorBean clone : this.error_list) {
                        arrayList.add(clone.clone());
                    }
                    automationHistoryBean.setError_list(arrayList);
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

    public List<AutomationShortCutErrorBean> getError_list() {
        return this.error_list;
    }

    public String getHistory_id() {
        return this.history_id;
    }

    public String getTask_id() {
        return this.task_id;
    }

    public String getTask_name() {
        return this.task_name;
    }

    public int getTask_time() {
        return this.task_time;
    }

    public boolean is_success() {
        return this.is_success;
    }

    public void setError_list(List<AutomationShortCutErrorBean> list) {
        this.error_list = list;
    }

    public void setHistory_id(String str) {
        this.history_id = str;
    }

    public void setIs_success(boolean z10) {
        this.is_success = z10;
    }

    public void setTask_id(String str) {
        this.task_id = str;
    }

    public void setTask_name(String str) {
        this.task_name = str;
    }

    public void setTask_time(int i10) {
        this.task_time = i10;
    }
}
