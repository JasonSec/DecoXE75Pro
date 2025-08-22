package com.tplink.tmp.transport.tls.scp.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermissionType;

public class ScpControlRequest<T> {
    @SerializedName("data_offset")
    private Long dataOffset;

    /* renamed from: id  reason: collision with root package name */
    private int f58093id;
    private String method;
    private T params;

    public ScpControlRequest() {
    }

    public ScpControlRequest(int i10, String str, T t10, Long l10) {
        this.f58093id = i10;
        this.method = str;
        this.params = t10;
        this.dataOffset = l10;
    }

    public static <T> ScpControlRequest<T> buildControlRead(int i10, T t10) {
        return new ScpControlRequest<>(i10, "read", t10, (Long) null);
    }

    public static <T> ScpControlRequest<T> buildControlWrite(int i10, T t10) {
        return new ScpControlRequest<>(i10, ManagerPermissionType.EDIT, t10, (Long) null);
    }

    public Long getDataOffset() {
        return this.dataOffset;
    }

    public int getId() {
        return this.f58093id;
    }

    public String getMethod() {
        return this.method;
    }

    public T getParams() {
        return this.params;
    }

    public void setDataOffset(Long l10) {
        this.dataOffset = l10;
    }

    public void setId(int i10) {
        this.f58093id = i10;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(T t10) {
        this.params = t10;
    }
}
