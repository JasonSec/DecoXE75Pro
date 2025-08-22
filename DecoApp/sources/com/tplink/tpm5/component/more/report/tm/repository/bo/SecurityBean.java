package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SecurityBean implements Serializable {
    private static final String[] SECURITY_ISSUES = {"Not WPA2", "Simple PW", "Static PW", "Old FW"};
    @SerializedName("security_issue_list")
    private List<String> securityIssueList = new ArrayList();
    @SerializedName("security_protect_count")
    private Integer securityProtectCount;

    public List<String> getSecurityIssueList() {
        return this.securityIssueList;
    }

    public Integer getSecurityProtectCount() {
        return this.securityProtectCount;
    }

    public boolean isNotWpa2Contain() {
        for (String equals : this.securityIssueList) {
            if (equals.equals(SECURITY_ISSUES[0])) {
                return true;
            }
        }
        return false;
    }

    public boolean isOldPwContain() {
        for (String equals : this.securityIssueList) {
            if (equals.equals(SECURITY_ISSUES[3])) {
                return true;
            }
        }
        return false;
    }

    public boolean isSimplePwContain() {
        for (String equals : this.securityIssueList) {
            if (equals.equals(SECURITY_ISSUES[1])) {
                return true;
            }
        }
        return false;
    }

    public boolean isStaticPwContain() {
        for (String equals : this.securityIssueList) {
            if (equals.equals(SECURITY_ISSUES[2])) {
                return true;
            }
        }
        return false;
    }

    public void setSecurityIssueList(List<String> list) {
        this.securityIssueList = list;
    }

    public void setSecurityProtectCount(Integer num) {
        this.securityProtectCount = num;
    }
}
