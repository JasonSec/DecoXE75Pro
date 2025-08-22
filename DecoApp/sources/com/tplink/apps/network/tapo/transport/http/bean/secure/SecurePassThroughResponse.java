package com.tplink.apps.network.tapo.transport.http.bean.secure;

import com.google.gson.annotations.SerializedName;

public class SecurePassThroughResponse {
    private String errMsg;
    @SerializedName("error_code")
    private int errorCode;
    private ResultBean result;

    public static class ResultBean {
        private String response;

        public String getResponse() {
            return this.response;
        }

        public void setResponse(String str) {
            this.response = str;
        }
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public ResultBean getResult() {
        return this.result;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setResult(ResultBean resultBean) {
        this.result = resultBean;
    }
}
