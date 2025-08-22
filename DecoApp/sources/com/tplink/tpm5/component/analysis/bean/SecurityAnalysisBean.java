package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.HistoryInfoBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingModulesStatusBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.WhitelistItemBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class SecurityAnalysisBean {
    @SerializedName("block_enable")
    private boolean blockEnable;
    @SerializedName("infected_block_enable")
    private boolean infectedBlockEnable;
    @SerializedName("prevent_enable")
    private boolean preventEnable;
    @SerializedName("security_list")
    private List<SecurityHistoryBean> securityList;
    private List<String> whitelist;

    public static class SecurityHistoryBean {
        @SerializedName("blocked_host")
        private String blockedHost;
        private String category;
        @SerializedName("client_type")
        private String clientType;
        private int hits;
        private long timestamp;
        private EnumTMPSecurityHistoryItemType type;

        public SecurityHistoryBean() {
        }

        public SecurityHistoryBean(String str, long j10, EnumTMPSecurityHistoryItemType enumTMPSecurityHistoryItemType, String str2, String str3, int i10) {
            this.clientType = str;
            this.timestamp = j10;
            this.type = enumTMPSecurityHistoryItemType;
            this.blockedHost = str2;
            this.category = str3;
            this.hits = i10;
        }

        public String getBlockedHost() {
            return this.blockedHost;
        }

        public String getCategory() {
            return this.category;
        }

        public String getClientType() {
            return this.clientType;
        }

        public int getHits() {
            return this.hits;
        }

        public long getTimestamp() {
            return this.timestamp;
        }

        public EnumTMPSecurityHistoryItemType getType() {
            return this.type;
        }

        public void setBlockedHost(String str) {
            this.blockedHost = str;
        }

        public void setCategory(String str) {
            this.category = str;
        }

        public void setClientType(String str) {
            this.clientType = str;
        }

        public void setHits(int i10) {
            this.hits = i10;
        }

        public void setTimestamp(long j10) {
            this.timestamp = j10;
        }

        public void setType(EnumTMPSecurityHistoryItemType enumTMPSecurityHistoryItemType) {
            this.type = enumTMPSecurityHistoryItemType;
        }
    }

    public SecurityAnalysisBean() {
    }

    public SecurityAnalysisBean(SettingModulesStatusBean settingModulesStatusBean) {
        EnumTMPSecurityModuleStatus maliciousSitesBlocking = settingModulesStatusBean.getMaliciousSitesBlocking();
        EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus = EnumTMPSecurityModuleStatus.ENABLE;
        boolean z10 = true;
        this.blockEnable = maliciousSitesBlocking == enumTMPSecurityModuleStatus;
        this.preventEnable = settingModulesStatusBean.getIntrusionPreventionSystem() == enumTMPSecurityModuleStatus;
        this.infectedBlockEnable = settingModulesStatusBean.getInfectedDevicePreventionBlocking() != enumTMPSecurityModuleStatus ? false : z10;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [java.util.Map<java.lang.String, java.lang.String>, java.util.Map] */
    /* JADX WARNING: type inference failed for: r4v0, types: [java.util.Map<java.lang.String, java.lang.String>, java.util.Map] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getCategoryOrRule(java.lang.String r1, java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3, java.util.Map<java.lang.String, java.lang.String> r4) {
        /*
            boolean r0 = vd.b.j(r1)
            if (r0 != 0) goto L_0x0012
            boolean r1 = vd.b.l(r1)
            if (r1 == 0) goto L_0x000d
            goto L_0x0012
        L_0x000d:
            java.lang.Object r1 = r3.get(r2)
            goto L_0x0016
        L_0x0012:
            java.lang.Object r1 = r4.get(r2)
        L_0x0016:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x001c
            java.lang.String r1 = ""
        L_0x001c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.analysis.bean.SecurityAnalysisBean.getCategoryOrRule(java.lang.String, java.lang.String, java.util.Map, java.util.Map):java.lang.String");
    }

    public static String getClientType(String str, List<ClientBean> list) {
        String str2;
        Iterator<ClientBean> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                str2 = null;
                break;
            }
            ClientBean next = it2.next();
            if (next.getMac().equals(str)) {
                str2 = next.getClientType();
                break;
            }
        }
        return str2 == null ? "" : str2;
    }

    public static List<SecurityHistoryBean> getSecurityHistoryList(List<HistoryInfoBean> list, List<ClientBean> list2, Map<String, String> map, Map<String, String> map2) {
        ArrayList arrayList = new ArrayList();
        for (HistoryInfoBean next : list) {
            arrayList.add(new SecurityHistoryBean(getClientType(next.getClient(), list2), next.getTimestamp(), next.getType(), next.getBlockedHost(), getCategoryOrRule(next.getBlockedHost(), next.getCategoryOrRuleId(), map, map2), next.getHits()));
        }
        return arrayList;
    }

    public static List<String> getWebsiteWhiteList(List<WhitelistItemBean> list) {
        ArrayList arrayList = new ArrayList();
        for (WhitelistItemBean website : list) {
            arrayList.add(website.getWebsite());
        }
        return arrayList;
    }

    public List<SecurityHistoryBean> getSecurityList() {
        return this.securityList;
    }

    public List<String> getWhitelist() {
        return this.whitelist;
    }

    public boolean isBlockEnable() {
        return this.blockEnable;
    }

    public boolean isInfectedBlockEnable() {
        return this.infectedBlockEnable;
    }

    public boolean isPreventEnable() {
        return this.preventEnable;
    }

    public boolean isUpdateDone(boolean z10) {
        return this.securityList != null && (!z10 || this.whitelist != null);
    }

    public void setBlockEnable(boolean z10) {
        this.blockEnable = z10;
    }

    public void setInfectedBlockEnable(boolean z10) {
        this.infectedBlockEnable = z10;
    }

    public void setPreventEnable(boolean z10) {
        this.preventEnable = z10;
    }

    public void setSecurityList(List<SecurityHistoryBean> list) {
        this.securityList = list;
    }

    public void setWhitelist(List<String> list) {
        this.whitelist = list;
    }

    public void updateSecurityList(List<HistoryInfoBean> list, List<ClientBean> list2, Map<String, String> map, Map<String, String> map2) {
        this.securityList = getSecurityHistoryList(list, list2, map, map2);
    }

    public void updateWhiteList(List<WhitelistItemBean> list) {
        this.whitelist = getWebsiteWhiteList(list);
    }
}
