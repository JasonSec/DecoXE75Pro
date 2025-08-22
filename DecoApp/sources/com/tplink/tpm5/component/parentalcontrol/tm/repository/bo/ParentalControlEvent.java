package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo;

public class ParentalControlEvent {
    public static final int ADD_CLIENT = 11;
    public static final int FINISH_ALL = 10;
    private int event_code;
    private Object obj;

    public ParentalControlEvent() {
    }

    public ParentalControlEvent(int i10) {
        this.event_code = i10;
    }

    public ParentalControlEvent(int i10, Object obj2) {
        this.event_code = i10;
        this.obj = obj2;
    }

    public int getEvent_code() {
        return this.event_code;
    }

    public Object getObj() {
        return this.obj;
    }

    public void setEvent_code(int i10) {
        this.event_code = i10;
    }

    public void setObj(Object obj2) {
        this.obj = obj2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("event_code=" + this.event_code + "\n");
        if (this.obj != null) {
            sb2.append("obj = " + this.obj + "\n");
        }
        return sb2.toString();
    }
}
