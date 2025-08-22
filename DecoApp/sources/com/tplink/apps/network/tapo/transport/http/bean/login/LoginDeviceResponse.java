package com.tplink.apps.network.tapo.transport.http.bean.login;

import com.google.gson.annotations.SerializedName;

public class LoginDeviceResponse {
    @SerializedName("error_code")
    private int errorCode;
    private ResultBean result;

    public static class ResultBean {
        private String token;

        public String getToken() {
            return this.token;
        }

        public void setToken(String str) {
            this.token = str;
        }
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public ResultBean getResult() {
        return this.result;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setResult(ResultBean resultBean) {
        this.result = resultBean;
    }
}
