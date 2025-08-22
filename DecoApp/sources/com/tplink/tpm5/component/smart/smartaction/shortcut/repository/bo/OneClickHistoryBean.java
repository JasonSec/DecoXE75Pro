package com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OneClickHistoryBean implements Serializable, Cloneable {
    private List<AutomationShortCutErrorBean> error_list = new ArrayList();
    private String history_id;
    private boolean is_success;
    private String scene_id;
    @JsonAdapter(Base64TypeAdapter.class)
    private String scene_name;
    private int scene_time;
    private EnumSceneType scene_type;

    public OneClickHistoryBean clone() {
        OneClickHistoryBean oneClickHistoryBean;
        CloneNotSupportedException e10;
        try {
            oneClickHistoryBean = (OneClickHistoryBean) super.clone();
            try {
                List<AutomationShortCutErrorBean> list = this.error_list;
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (AutomationShortCutErrorBean clone : this.error_list) {
                        arrayList.add(clone.clone());
                    }
                    oneClickHistoryBean.setError_list(arrayList);
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return oneClickHistoryBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            oneClickHistoryBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return oneClickHistoryBean;
        }
        return oneClickHistoryBean;
    }

    public List<AutomationShortCutErrorBean> getError_list() {
        return this.error_list;
    }

    public String getHistory_id() {
        return this.history_id;
    }

    public String getScene_id() {
        return this.scene_id;
    }

    public String getScene_name() {
        return this.scene_name;
    }

    public int getScene_time() {
        return this.scene_time;
    }

    public EnumSceneType getScene_type() {
        return this.scene_type;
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

    public void setScene_id(String str) {
        this.scene_id = str;
    }

    public void setScene_name(String str) {
        this.scene_name = str;
    }

    public void setScene_time(int i10) {
        this.scene_time = i10;
    }

    public void setScene_type(EnumSceneType enumSceneType) {
        this.scene_type = enumSceneType;
    }
}
