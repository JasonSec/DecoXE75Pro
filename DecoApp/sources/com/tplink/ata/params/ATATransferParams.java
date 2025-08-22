package com.tplink.ata.params;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.ata.common.ATAMethodType;
import com.tplink.ata.common.ByteArrayBase64TypeAdapter;

public class ATATransferParams extends ATABaseParams {
    @SerializedName("raw_data")
    @JsonAdapter(ByteArrayBase64TypeAdapter.class)
    private byte[] rawData;

    /* renamed from: sn  reason: collision with root package name */
    private long f45004sn;

    public ATATransferParams() {
    }

    public ATATransferParams(String str, long j10, byte[] bArr) {
        super(str, ATAMethodType.TRANSFER);
        this.f45004sn = j10;
        this.rawData = bArr;
    }

    public byte[] getRawData() {
        return this.rawData;
    }

    public long getSn() {
        return this.f45004sn;
    }

    public void setRawData(byte[] bArr) {
        this.rawData = bArr;
    }

    public void setSn(long j10) {
        this.f45004sn = j10;
    }
}
