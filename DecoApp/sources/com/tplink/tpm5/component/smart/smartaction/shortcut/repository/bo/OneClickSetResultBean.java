package com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo;

import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OneClickSetResultBean implements Serializable, Cloneable {
    private List<AutomationShortCutErrorBean> error_list = new ArrayList();
    private boolean is_success;
    private String scene_id;

    public OneClickSetResultBean() {
    }

    public OneClickSetResultBean(String str) {
        this.scene_id = str;
    }

    public OneClickSetResultBean clone() {
        OneClickSetResultBean oneClickSetResultBean;
        CloneNotSupportedException e10;
        try {
            oneClickSetResultBean = (OneClickSetResultBean) super.clone();
            try {
                List<AutomationShortCutErrorBean> list = this.error_list;
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (AutomationShortCutErrorBean clone : this.error_list) {
                        arrayList.add(clone.clone());
                    }
                    oneClickSetResultBean.setError_list(arrayList);
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return oneClickSetResultBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            oneClickSetResultBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return oneClickSetResultBean;
        }
        return oneClickSetResultBean;
    }

    public List<AutomationShortCutErrorBean> getError_list() {
        return this.error_list;
    }

    public String getScene_id() {
        return this.scene_id;
    }

    public boolean is_success() {
        return this.is_success;
    }

    public void setError_list(List<AutomationShortCutErrorBean> list) {
        this.error_list = list;
    }

    public void setIs_success(boolean z10) {
        this.is_success = z10;
    }

    public void setScene_id(String str) {
        this.scene_id = str;
    }
}
