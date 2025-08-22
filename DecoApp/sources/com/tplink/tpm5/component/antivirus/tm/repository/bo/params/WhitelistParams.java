package com.tplink.tpm5.component.antivirus.tm.repository.bo.params;

import com.tplink.tpm5.component.antivirus.tm.repository.bo.WhitelistItemBean;
import java.util.ArrayList;
import java.util.List;

public class WhitelistParams {
    private List<WhitelistItemBean> whitelist = new ArrayList();

    public WhitelistParams() {
    }

    public WhitelistParams(List<String> list) {
        for (String whitelistItemBean : list) {
            this.whitelist.add(new WhitelistItemBean(whitelistItemBean));
        }
    }

    public List<WhitelistItemBean> getWhitelist() {
        return this.whitelist;
    }

    public void setWhitelist(List<WhitelistItemBean> list) {
        this.whitelist = list;
    }
}
