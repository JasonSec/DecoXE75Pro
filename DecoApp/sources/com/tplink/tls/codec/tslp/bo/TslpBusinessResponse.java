package com.tplink.tls.codec.tslp.bo;

import ve.a;

public class TslpBusinessResponse implements TslpResponse {
    private byte[] businessData;
    private String channel;
    private byte[] rawResponse;
    private int sequence;

    public TslpBusinessResponse() {
    }

    public TslpBusinessResponse(String str, int i10, byte[] bArr) {
        this.channel = str;
        this.businessData = bArr;
        this.sequence = i10;
    }

    public TslpBusinessResponse(String str, byte[] bArr) {
        this.channel = str;
        this.rawResponse = bArr;
        this.sequence = a.b();
    }

    public a buildPacket() {
        return a.q(this.channel, this.sequence, this.businessData, true);
    }

    public byte[] getBusinessData() {
        return this.businessData;
    }

    public String getChannel() {
        return this.channel;
    }

    public byte[] getRawResponse() {
        return this.rawResponse;
    }

    public int getSequence() {
        return this.sequence;
    }

    public void setBusinessData(byte[] bArr) {
        this.businessData = bArr;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setRawResponse(byte[] bArr) {
        this.rawResponse = bArr;
    }

    public void setSequence(int i10) {
        this.sequence = i10;
    }
}
