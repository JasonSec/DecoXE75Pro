package com.tplink.tpm5.component.more.avs.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ProductActionResult {
    @SerializedName("devices")
    private List<ResultBean> resultList;

    public static class ResultBean {
        @SerializedName("device_id")
        private String deviceId;
        @SerializedName("error_code")
        private int errorCode;

        public String getDeviceId() {
            return this.deviceId;
        }

        public int getErrorCode() {
            return this.errorCode;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setErrorCode(int i10) {
            this.errorCode = i10;
        }
    }

    public List<ResultBean> getResultList() {
        return this.resultList;
    }

    public void setResultList(List<ResultBean> list) {
        this.resultList = list;
    }
}
