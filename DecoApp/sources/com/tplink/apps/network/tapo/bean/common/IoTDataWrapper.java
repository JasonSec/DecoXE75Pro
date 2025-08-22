package com.tplink.apps.network.tapo.bean.common;

public class IoTDataWrapper<T> {
    private T data;
    private Throwable throwable;

    public IoTDataWrapper() {
    }

    public IoTDataWrapper(T t10) {
        this.data = t10;
    }

    public IoTDataWrapper(T t10, Throwable th2) {
        this.data = t10;
        this.throwable = th2;
    }

    public IoTDataWrapper(Throwable th2) {
        this.throwable = th2;
    }

    public T getData() {
        return this.data;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public void setData(T t10) {
        this.data = t10;
    }

    public void setThrowable(Throwable th2) {
        this.throwable = th2;
    }
}
