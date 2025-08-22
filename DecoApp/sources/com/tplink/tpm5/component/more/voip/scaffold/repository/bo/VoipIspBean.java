package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;
import java.util.List;

public class VoipIspBean {
    private CompoundRuleBean address;
    private boolean advanced;
    @SerializedName("area_code")
    private RuleBean areaCode;
    @SerializedName("auth_id")
    private CompoundRuleBean authId;
    @SerializedName("codec")
    private PhoneNumberBean.CodecBean codecBean;
    private RuleBean extension;
    @SerializedName("isp_name")
    private String name;
    private RuleBean number;
    @SerializedName("outproxy")
    private List<String> outProxyList;
    @SerializedName("outproxy_port")
    private int outProxyPort;
    private RuleBean password;
    private CompoundRuleBean proxy;
    @SerializedName("proxy_port")
    private int proxyPort;
    @SerializedName("reg")
    private List<String> regList;
    @SerializedName("reg_port")
    private int regPort;
    @SerializedName("register_via_outbound_proxy")
    private boolean regViaOutProxy;
    @SerializedName("second_address")
    private CompoundRuleBean secondAddress;
    @SerializedName("second_reg")
    private List<String> secondRegList;
    private String type = "isp";

    public static class CompoundRuleBean {
        @SerializedName("append_rule")
        private RuleBean appendRule;
        @SerializedName("candidate_values")
        private List<String> candidateList;
        @SerializedName("current_rule")
        private RuleBean currentRule;

        public RuleBean getAppendRule() {
            return this.appendRule;
        }

        public List<String> getCandidateList() {
            return this.candidateList;
        }

        public RuleBean getCurrentRule() {
            return this.currentRule;
        }

        public List<String> getDefaultList() {
            RuleBean ruleBean = this.currentRule;
            if (ruleBean == null) {
                return null;
            }
            return ruleBean.getDefaultList();
        }

        public void setAppendRule(RuleBean ruleBean) {
            this.appendRule = ruleBean;
        }

        public void setCandidateList(List<String> list) {
            this.candidateList = list;
        }

        public void setCurrentRule(RuleBean ruleBean) {
            this.currentRule = ruleBean;
        }
    }

    public static class RuleBean {
        @SerializedName("area_filter")
        private Boolean areaFilter;
        @SerializedName("default")
        private List<String> defaultList;
        @SerializedName("hide_entry")
        private Boolean hideEntry;
        private String postfix;
        private String prefix;
        private String required;
        @SerializedName("rule_list")
        private List<String> ruleList;
        private SizeBean sizes;
        private String value;

        public RuleBean() {
        }

        public RuleBean(String str) {
            this.required = str;
        }

        public Boolean getAreaFilter() {
            return this.areaFilter;
        }

        public List<String> getDefaultList() {
            return this.defaultList;
        }

        public Boolean getHideEntry() {
            return this.hideEntry;
        }

        public String getPostfix() {
            return this.postfix;
        }

        public String getPrefix() {
            return this.prefix;
        }

        public String getRequired() {
            return this.required;
        }

        public List<String> getRuleList() {
            return this.ruleList;
        }

        public SizeBean getSizes() {
            return this.sizes;
        }

        public String getValue() {
            return this.value;
        }

        public void setAreaFilter(Boolean bool) {
            this.areaFilter = bool;
        }

        public void setDefaultList(List<String> list) {
            this.defaultList = list;
        }

        public void setHideEntry(Boolean bool) {
            this.hideEntry = bool;
        }

        public void setPostfix(String str) {
            this.postfix = str;
        }

        public void setPrefix(String str) {
            this.prefix = str;
        }

        public void setRequired(String str) {
            this.required = str;
        }

        public void setRuleList(List<String> list) {
            this.ruleList = list;
        }

        public void setSizes(SizeBean sizeBean) {
            this.sizes = sizeBean;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    public @interface RuleParamType {
        public static final String AREA_CODE = "area_code";
        public static final String AUTH_ID = "auth_id";
        public static final String NUMBER = "number";
    }

    public static class SizeBean {
        private Integer max;
        private Integer min;

        public Integer getMax() {
            return this.max;
        }

        public Integer getMin() {
            return this.min;
        }

        public void setMax(Integer num) {
            this.max = num;
        }

        public void setMin(Integer num) {
            this.min = num;
        }
    }

    public CompoundRuleBean getAddress() {
        return this.address;
    }

    public RuleBean getAddressAppendRule() {
        CompoundRuleBean compoundRuleBean = this.address;
        if (compoundRuleBean == null) {
            return null;
        }
        return compoundRuleBean.getAppendRule();
    }

    public RuleBean getAddressCurrentRule() {
        CompoundRuleBean compoundRuleBean = this.address;
        if (compoundRuleBean == null) {
            return null;
        }
        return compoundRuleBean.getCurrentRule();
    }

    public List<String> getAddressDefaultList() {
        CompoundRuleBean compoundRuleBean = this.address;
        if (compoundRuleBean == null) {
            return null;
        }
        return compoundRuleBean.getDefaultList();
    }

    public RuleBean getAreaCode() {
        return this.areaCode;
    }

    public CompoundRuleBean getAuthId() {
        return this.authId;
    }

    public RuleBean getAuthIdAppendRule() {
        CompoundRuleBean compoundRuleBean = this.authId;
        if (compoundRuleBean == null) {
            return null;
        }
        return compoundRuleBean.getAppendRule();
    }

    public PhoneNumberBean.CodecBean getCodecBean() {
        return this.codecBean;
    }

    public RuleBean getExtension() {
        return this.extension;
    }

    public String getName() {
        return this.name;
    }

    public RuleBean getNumber() {
        return this.number;
    }

    public List<String> getOutProxyList() {
        return this.outProxyList;
    }

    public int getOutProxyPort() {
        return this.outProxyPort;
    }

    public RuleBean getPassword() {
        return this.password;
    }

    public CompoundRuleBean getProxy() {
        return this.proxy;
    }

    public List<String> getProxyCandidateList() {
        CompoundRuleBean compoundRuleBean = this.proxy;
        if (compoundRuleBean == null) {
            return null;
        }
        return compoundRuleBean.getCandidateList();
    }

    public int getProxyPort() {
        return this.proxyPort;
    }

    public List<String> getRegList() {
        return this.regList;
    }

    public int getRegPort() {
        return this.regPort;
    }

    public CompoundRuleBean getSecondAddress() {
        return this.secondAddress;
    }

    public List<String> getSecondAddressDefaultList() {
        CompoundRuleBean compoundRuleBean = this.secondAddress;
        if (compoundRuleBean == null) {
            return null;
        }
        return compoundRuleBean.getDefaultList();
    }

    public List<String> getSecondRegList() {
        return this.secondRegList;
    }

    public String getType() {
        return this.type;
    }

    public boolean isAdvanced() {
        return this.advanced;
    }

    public boolean isRegViaOutProxy() {
        return this.regViaOutProxy;
    }

    public void setAddress(CompoundRuleBean compoundRuleBean) {
        this.address = compoundRuleBean;
    }

    public void setAdvanced(boolean z10) {
        this.advanced = z10;
    }

    public void setAreaCode(RuleBean ruleBean) {
        this.areaCode = ruleBean;
    }

    public void setAuthId(CompoundRuleBean compoundRuleBean) {
        this.authId = compoundRuleBean;
    }

    public void setCodecBean(PhoneNumberBean.CodecBean codecBean2) {
        this.codecBean = codecBean2;
    }

    public void setExtension(RuleBean ruleBean) {
        this.extension = ruleBean;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNumber(RuleBean ruleBean) {
        this.number = ruleBean;
    }

    public void setOutProxyList(List<String> list) {
        this.outProxyList = list;
    }

    public void setOutProxyPort(int i10) {
        this.outProxyPort = i10;
    }

    public void setPassword(RuleBean ruleBean) {
        this.password = ruleBean;
    }

    public void setProxy(CompoundRuleBean compoundRuleBean) {
        this.proxy = compoundRuleBean;
    }

    public void setProxyPort(int i10) {
        this.proxyPort = i10;
    }

    public void setRegList(List<String> list) {
        this.regList = list;
    }

    public void setRegPort(int i10) {
        this.regPort = i10;
    }

    public void setRegViaOutProxy(boolean z10) {
        this.regViaOutProxy = z10;
    }

    public void setSecondAddress(CompoundRuleBean compoundRuleBean) {
        this.secondAddress = compoundRuleBean;
    }

    public void setSecondRegList(List<String> list) {
        this.secondRegList = list;
    }

    public void setType(String str) {
        this.type = str;
    }
}
