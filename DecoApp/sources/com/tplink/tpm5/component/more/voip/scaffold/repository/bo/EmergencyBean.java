package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class EmergencyBean {
    private Boolean enable;
    @SerializedName("max_count")
    private Integer maxCount;
    @SerializedName("no_operation_time")
    private Integer noOperationTime;
    @SerializedName("number_list")
    private List<EmergencyNumberBean> numberList;

    public static class EmergencyNumberBean {
        private String number;
        @SerializedName("number_id")
        private String numberId;

        public EmergencyNumberBean() {
        }

        public EmergencyNumberBean(String str, String str2) {
            this.numberId = str;
            this.number = str2;
        }

        public String getNumber() {
            return this.number;
        }

        public String getNumberId() {
            return this.numberId;
        }

        public void setNumber(String str) {
            this.number = str;
        }

        public void setNumberId(String str) {
            this.numberId = str;
        }
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Integer getMaxCount() {
        return this.maxCount;
    }

    public Integer getNoOperationTime() {
        return this.noOperationTime;
    }

    public List<EmergencyNumberBean> getNumberList() {
        return this.numberList;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setMaxCount(Integer num) {
        this.maxCount = num;
    }

    public void setNoOperationTime(Integer num) {
        this.noOperationTime = num;
    }

    public void setNumberList(List<EmergencyNumberBean> list) {
        this.numberList = list;
    }
}
