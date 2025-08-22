package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ContactRemoveParams {
    @SerializedName("contact_list")
    private List<String> contactList;

    public ContactRemoveParams() {
    }

    public ContactRemoveParams(List<String> list) {
        this.contactList = list;
    }

    public List<String> getContactList() {
        return this.contactList;
    }

    public void setContactList(List<String> list) {
        this.contactList = list;
    }
}
