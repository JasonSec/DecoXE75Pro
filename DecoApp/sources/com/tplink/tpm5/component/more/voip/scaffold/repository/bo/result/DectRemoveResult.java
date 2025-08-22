package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DectRemoveResult {
    @SerializedName("dect_list")
    private List<DectRemoveBean> dectList;

    public static class DectRemoveBean {
        @SerializedName("dect_id")
        private String dectId;
        @SerializedName("error_code")
        private int errorCode;

        public String getDectId() {
            return this.dectId;
        }

        public int getErrorCode() {
            return this.errorCode;
        }

        public void setDectId(String str) {
            this.dectId = str;
        }

        public void setErrorCode(int i10) {
            this.errorCode = i10;
        }
    }

    public List<DectRemoveBean> getDectList() {
        return this.dectList;
    }

    public void setDectList(List<DectRemoveBean> list) {
        this.dectList = list;
    }
}
