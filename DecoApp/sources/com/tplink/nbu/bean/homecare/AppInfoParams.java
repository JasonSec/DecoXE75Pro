package com.tplink.nbu.bean.homecare;

public class AppInfoParams {
    private AppInfoPageParams paginator;
    private int version;

    public AppInfoParams(int i10, AppInfoPageParams appInfoPageParams) {
        this.version = i10;
        this.paginator = appInfoPageParams;
    }

    public AppInfoPageParams getPaginator() {
        return this.paginator;
    }

    public int getVersion() {
        return this.version;
    }

    public void setPaginator(AppInfoPageParams appInfoPageParams) {
        this.paginator = appInfoPageParams;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
