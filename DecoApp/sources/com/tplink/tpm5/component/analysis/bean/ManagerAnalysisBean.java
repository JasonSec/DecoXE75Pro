package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerRoleBean;
import java.util.List;
import rd.b;

public class ManagerAnalysisBean {
    private int managers;
    @SerializedName("role_list")
    private ManagementModifyAnalysisBean roleList;
    private SaveResultType saveResult;

    public ManagerAnalysisBean() {
    }

    public ManagerAnalysisBean(int i10, List<ManagerRoleBean> list, SaveResultType saveResultType) {
        this.managers = i10;
        this.roleList = new ManagementModifyAnalysisBean(list);
        this.saveResult = saveResultType;
    }

    public int getManagers() {
        return this.managers;
    }

    public ManagementModifyAnalysisBean getRoleList() {
        return this.roleList;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public void setManagers(int i10) {
        this.managers = i10;
    }

    public void setRoleList(ManagementModifyAnalysisBean managementModifyAnalysisBean) {
        this.roleList = managementModifyAnalysisBean;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public String toString() {
        return b.a().z(this);
    }
}
