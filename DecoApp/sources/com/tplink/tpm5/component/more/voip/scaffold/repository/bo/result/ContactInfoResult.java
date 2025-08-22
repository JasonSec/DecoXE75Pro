package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import yi.a;

public class ContactInfoResult {
    @SerializedName("contact_list")
    private List<ContactBean> contactList;
    @SerializedName("max_count")
    private int maxCount;

    public List<ContactBean> getContactList() {
        return this.contactList;
    }

    public Map<String, String> getContactMap() {
        List<ContactBean> list = this.contactList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Collections.sort(this.contactList, new a());
        HashMap hashMap = new HashMap(this.contactList.size() * 3);
        for (ContactBean next : this.contactList) {
            if (!hashMap.containsKey(next.getPrivateNumber())) {
                hashMap.put(next.getPrivateNumber(), next.getContactName());
            }
            if (!hashMap.containsKey(next.getPublicNumber())) {
                hashMap.put(next.getPublicNumber(), next.getContactName());
            }
            if (!hashMap.containsKey(next.getMobileNumber())) {
                hashMap.put(next.getMobileNumber(), next.getContactName());
            }
        }
        return hashMap;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public void setContactList(List<ContactBean> list) {
        this.contactList = list;
    }

    public void setMaxCount(int i10) {
        this.maxCount = i10;
    }
}
