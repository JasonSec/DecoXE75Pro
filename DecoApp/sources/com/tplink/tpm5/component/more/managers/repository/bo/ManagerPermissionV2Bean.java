package com.tplink.tpm5.component.more.managers.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class ManagerPermissionV2Bean implements Cloneable {
    @SerializedName("default_config")
    private ManagerConfigBean defaultConfig;
    @SerializedName("manager_config_list")
    private List<ManagerConfigBean> managerConfigList;
    @SerializedName("max_count")
    private Integer maxCount;

    public ManagerPermissionV2Bean clone() {
        ManagerPermissionV2Bean managerPermissionV2Bean;
        CloneNotSupportedException e10;
        try {
            managerPermissionV2Bean = (ManagerPermissionV2Bean) super.clone();
            try {
                List<ManagerConfigBean> list = this.managerConfigList;
                if (list != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (ManagerConfigBean clone : this.managerConfigList) {
                        arrayList.add(clone.clone());
                    }
                    managerPermissionV2Bean.setManagerConfigList(arrayList);
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return managerPermissionV2Bean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            managerPermissionV2Bean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return managerPermissionV2Bean;
        }
        return managerPermissionV2Bean;
    }

    public ManagerConfigBean getDefaultConfig() {
        return this.defaultConfig;
    }

    public List<ManagerConfigBean> getManagerConfigList() {
        return this.managerConfigList;
    }

    public Integer getMaxCount() {
        return this.maxCount;
    }

    public void setDefaultConfig(ManagerConfigBean managerConfigBean) {
        this.defaultConfig = managerConfigBean;
    }

    public void setManagerConfigList(List<ManagerConfigBean> list) {
        this.managerConfigList = list;
    }

    public void setMaxCount(Integer num) {
        this.maxCount = num;
    }
}
