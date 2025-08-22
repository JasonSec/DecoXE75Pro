package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class NumberParams implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private String f68781id;
    @SerializedName("incoming_type")
    private String incomingType;
    private String number;
    @SerializedName("number_list")
    private List<String> numberList;
    @SerializedName("outgoing_type")
    private String outgoingType;
    private String type;

    public NumberParams() {
    }

    public NumberParams(String str, String str2, String str3) {
        this.f68781id = str;
        this.type = str2;
        this.number = str3;
    }

    public String getId() {
        return this.f68781id;
    }

    public String getIncomingType() {
        return this.incomingType;
    }

    public String getNumber() {
        return this.number;
    }

    public List<String> getNumberList() {
        return this.numberList;
    }

    public String getOutgoingType() {
        return this.outgoingType;
    }

    public String getType() {
        return this.type;
    }

    public void setId(String str) {
        this.f68781id = str;
    }

    public void setIncomingType(String str) {
        this.incomingType = str;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public void setNumberList(List<String> list) {
        this.numberList = list;
    }

    public void setOutgoingType(String str) {
        this.outgoingType = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
