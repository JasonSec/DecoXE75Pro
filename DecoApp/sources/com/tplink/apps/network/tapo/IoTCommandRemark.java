package com.tplink.apps.network.tapo;

import androidx.annotation.NonNull;
import io.reactivex.b0;

public class IoTCommandRemark {
    private String commandUniqueKey;
    private b0 emitter;
    private String method;
    private String uniqueKey;

    public IoTCommandRemark(String str, String str2, @NonNull b0 b0Var, @NonNull String str3) {
        this.method = str;
        this.uniqueKey = str2;
        this.emitter = b0Var;
        this.commandUniqueKey = str3;
    }

    public String getCommandUniqueKey() {
        return this.commandUniqueKey;
    }

    public b0 getEmitter() {
        return this.emitter;
    }

    public String getMethod() {
        return this.method;
    }

    public String getUniqueKey() {
        return this.uniqueKey;
    }

    public void setCommandUniqueKey(String str) {
        this.commandUniqueKey = str;
    }

    public void setEmitter(b0 b0Var) {
        this.emitter = b0Var;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setUniqueKey(String str) {
        this.uniqueKey = str;
    }
}
