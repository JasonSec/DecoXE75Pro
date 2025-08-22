package com.tplink.tpm5.component.antivirus.tm.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.WhitelistItemBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class WhitelistResult {
    @SerializedName("whitelist_max_count")
    private int maxCount;
    private List<WhitelistItemBean> whitelist = new ArrayList();

    public WhitelistResult() {
    }

    public WhitelistResult(int i10) {
        this.maxCount = i10;
    }

    public void addWhitelist(List<String> list) {
        for (String whitelistItemBean : list) {
            this.whitelist.add(new WhitelistItemBean(whitelistItemBean));
        }
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public List<WhitelistItemBean> getWhitelist() {
        return this.whitelist;
    }

    public void removeWhitelist(List<String> list) {
        for (String next : list) {
            Iterator<WhitelistItemBean> it2 = this.whitelist.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                WhitelistItemBean next2 = it2.next();
                if (next.equals(next2.getWebsite())) {
                    this.whitelist.remove(next2);
                    break;
                }
            }
        }
    }

    public void setMaxCount(int i10) {
        this.maxCount = i10;
    }

    public void setWhitelist(List<WhitelistItemBean> list) {
        this.whitelist = list;
    }
}
