package com.tplink.nbu.bean.kidshield;

public class KidCheckPasswordParams {
    private String tplinkIdPassword;

    public KidCheckPasswordParams() {
    }

    public KidCheckPasswordParams(String str) {
        this.tplinkIdPassword = str;
    }

    public String getTplinkIdPassword() {
        return this.tplinkIdPassword;
    }

    public void setTplinkIdPassword(String str) {
        this.tplinkIdPassword = str;
    }
}
