package com.tplink.tmp.transport.tls.scp.bo;

import com.google.gson.annotations.SerializedName;

public class ScpFileOptionBean {
    @SerializedName("send_date")
    private Integer dateSend;
    @SerializedName("max_retry")
    private Integer maxRetry;
    @SerializedName("max_size")
    private Long maxSize;

    public ScpFileOptionBean() {
    }

    public ScpFileOptionBean(Integer num, Long l10, Integer num2) {
        this.dateSend = num;
        this.maxSize = l10;
        this.maxRetry = num2;
    }

    public Integer getDateSend() {
        return this.dateSend;
    }

    public Integer getMaxRetry() {
        return this.maxRetry;
    }

    public Long getMaxSize() {
        return this.maxSize;
    }

    public void setDateSend(Integer num) {
        this.dateSend = num;
    }

    public void setMaxRetry(Integer num) {
        this.maxRetry = num;
    }

    public void setMaxSize(Long l10) {
        this.maxSize = l10;
    }
}
