package com.tplink.apps.network.kasa.base.client.tcp;

public class TCPResponse {
    private byte[] data;
    private Exception exception;

    public TCPResponse(Exception exc, byte[] bArr) {
        this.exception = exc;
        this.data = bArr;
    }

    public byte[] getData() {
        return this.data;
    }

    public Exception getException() {
        return this.exception;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setException(Exception exc) {
        this.exception = exc;
    }
}
