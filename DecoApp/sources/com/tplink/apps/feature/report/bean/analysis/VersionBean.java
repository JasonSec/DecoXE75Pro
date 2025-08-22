package com.tplink.apps.feature.report.bean.analysis;

import androidx.annotation.NonNull;
import rd.b;

public class VersionBean {
    private String version;

    public VersionBean() {
    }

    public VersionBean(String str) {
        this.version = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
