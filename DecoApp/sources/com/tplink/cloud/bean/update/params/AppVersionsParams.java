package com.tplink.cloud.bean.update.params;

public class AppVersionsParams extends AppVersionParams {
    private int versionCode;

    public AppVersionsParams() {
    }

    public AppVersionsParams(String str, String str2, String str3, int i10) {
        super(str, str2, str3);
        this.versionCode = i10;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public void setVersionCode(int i10) {
        this.versionCode = i10;
    }
}
