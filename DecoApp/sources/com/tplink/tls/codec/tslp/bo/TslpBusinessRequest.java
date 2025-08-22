package com.tplink.tls.codec.tslp.bo;

import ve.a;

public class TslpBusinessRequest implements TslpRequest {
    private byte[] businessData;
    private String channel;
    private byte[] rawRequest;
    private boolean reply;
    private int sequence;

    public TslpBusinessRequest() {
    }

    public TslpBusinessRequest(String str, int i10, byte[] bArr) {
        this.channel = str;
        this.businessData = bArr;
        this.sequence = i10;
        this.reply = true;
    }

    public TslpBusinessRequest(String str, byte[] bArr) {
        this.channel = str;
        this.rawRequest = bArr;
        this.sequence = a.b();
        this.reply = false;
    }

    public TslpBusinessRequest(String str, byte[] bArr, int i10) {
        this.channel = str;
        this.rawRequest = bArr;
        this.sequence = i10;
        this.reply = true;
    }

    public a buildPacket() {
        return a.q(this.channel, this.sequence, this.businessData, this.reply);
    }

    public byte[] getBusinessData() {
        return this.businessData;
    }

    public String getChannel() {
        return this.channel;
    }

    public byte[] getRawRequest() {
        return this.rawRequest;
    }

    public int getSequence() {
        return this.sequence;
    }

    public boolean isReply() {
        return this.reply;
    }

    public void setBusinessData(byte[] bArr) {
        this.businessData = bArr;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setRawRequest(byte[] bArr) {
        this.rawRequest = bArr;
    }

    public void setReply(boolean z10) {
        this.reply = z10;
    }

    public void setSequence(int i10) {
        this.sequence = i10;
    }
}
