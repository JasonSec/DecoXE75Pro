package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class ForbiddenAppWebsiteBean implements Serializable, Comparable<ForbiddenAppWebsiteBean> {
    @SerializedName("block_count")
    private int blockCount;
    private String url;

    public int compareTo(ForbiddenAppWebsiteBean forbiddenAppWebsiteBean) {
        if (this.blockCount == forbiddenAppWebsiteBean.getBlockCount()) {
            return 0;
        }
        if (this.blockCount < 0) {
            return 1;
        }
        return (forbiddenAppWebsiteBean.getBlockCount() >= 0 && this.blockCount <= forbiddenAppWebsiteBean.getBlockCount()) ? 1 : -1;
    }

    public int getBlockCount() {
        return this.blockCount;
    }

    public String getUrl() {
        return this.url;
    }

    public void setBlockCount(int i10) {
        this.blockCount = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
