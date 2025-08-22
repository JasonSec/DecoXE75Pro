package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ContactRemoveResult {
    @SerializedName("contact_list")
    private List<ContactRemoveBean> contactList;

    public static class ContactRemoveBean {
        @SerializedName("contact_id")
        public String contactId;
        @SerializedName("error_code")
        public Integer errorCode;

        public String getContactId() {
            return this.contactId;
        }

        public Integer getErrorCode() {
            return this.errorCode;
        }

        public void setContactId(String str) {
            this.contactId = str;
        }

        public void setErrorCode(Integer num) {
            this.errorCode = num;
        }
    }

    public List<ContactRemoveBean> getContactList() {
        return this.contactList;
    }

    public void setContactList(List<ContactRemoveBean> list) {
        this.contactList = list;
    }
}
