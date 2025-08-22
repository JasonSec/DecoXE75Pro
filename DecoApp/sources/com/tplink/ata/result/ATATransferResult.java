package com.tplink.ata.result;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.ata.common.ByteArrayBase64TypeAdapter;

public class ATATransferResult extends ATABaseResult {
    @SerializedName("raw_data")
    @JsonAdapter(ByteArrayBase64TypeAdapter.class)
    private byte[] rawData;

    /* renamed from: sn  reason: collision with root package name */
    private long f45005sn;

    public byte[] getRawData() {
        return this.rawData;
    }

    public long getSn() {
        return this.f45005sn;
    }

    public void setRawData(byte[] bArr) {
        this.rawData = bArr;
    }

    public void setSn(long j10) {
        this.f45005sn = j10;
    }
}
