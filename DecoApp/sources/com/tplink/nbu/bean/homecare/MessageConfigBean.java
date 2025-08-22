package com.tplink.nbu.bean.homecare;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class MessageConfigBean {
    private int messageConfigType;
    private boolean messageSwitch;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MessageConfigType {
        public static final int NEW_DEVICE_JOINED = 1;
        public static final int OPERATION_MESSAGE = 2;
        public static final int SECURITY_EVENTS = 3;
    }

    public MessageConfigBean() {
    }

    public MessageConfigBean(int i10, boolean z10) {
        this.messageConfigType = i10;
        this.messageSwitch = z10;
    }

    public int getMessageConfigType() {
        return this.messageConfigType;
    }

    public boolean isMessageSwitch() {
        return this.messageSwitch;
    }

    public void setMessageConfigType(int i10) {
        this.messageConfigType = i10;
    }

    public void setMessageSwitch(boolean z10) {
        this.messageSwitch = z10;
    }
}
