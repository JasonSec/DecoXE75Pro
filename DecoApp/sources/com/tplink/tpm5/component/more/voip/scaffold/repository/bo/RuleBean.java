package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class RuleBean implements Serializable {
    private String condition;
    private boolean enable;
    @SerializedName("forward_to_number")
    private String forwardToNumber;
    @SerializedName("forward_via")
    private String forwardVia;
    @SerializedName("from_persons_numbers")
    private FromPersonsNumbersBean fromPersonsNumber;
    @SerializedName("rule_id")
    private String ruleID;
    @SerializedName("to_devices")
    private List<String> toDevices;
    @SerializedName("to_numbers")
    private List<String> toNumbers;
    private String type;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ForwardingCondition {
        public static final String NO_ANSWER = "no_answer";
        public static final String UNCONDITIONAL = "unconditional";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ForwardingType {
        public static final String ALL_INCOMING = "all_incoming";
        public static final String FROM_THE_PERSON_NUMBER = "from_the_person_number";
        public static final String TO_THE_DEVICE = "to_the_device";
        public static final String TO_THE_NUMBER = "to_the_number";
    }

    public RuleBean() {
    }

    public RuleBean(RuleBean ruleBean) {
        this.type = ruleBean.getType();
        this.forwardVia = ruleBean.getForwardVia();
        this.condition = ruleBean.getCondition();
        this.forwardToNumber = ruleBean.getForwardToNumber();
        this.enable = ruleBean.isEnable();
        this.ruleID = ruleBean.getRuleID();
        ArrayList arrayList = new ArrayList();
        if (ruleBean.getToNumbers() != null) {
            arrayList.addAll(ruleBean.getToNumbers());
        }
        ArrayList arrayList2 = new ArrayList();
        if (ruleBean.getToDevices() != null) {
            arrayList2.addAll(ruleBean.getToDevices());
        }
        this.toNumbers = arrayList;
        this.toDevices = arrayList2;
        this.fromPersonsNumber = new FromPersonsNumbersBean();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (ruleBean.getFromPersonsNumber() != null) {
            if (ruleBean.getFromPersonsNumber().getNumbers() != null) {
                arrayList3.addAll(ruleBean.getFromPersonsNumber().getNumbers());
            }
            if (ruleBean.getFromPersonsNumber().getPersons() != null) {
                arrayList4.addAll(ruleBean.getFromPersonsNumber().getPersons());
            }
        }
        this.fromPersonsNumber.setNumbers(arrayList3);
        this.fromPersonsNumber.setPersons(arrayList4);
    }

    public boolean equals(@Nullable Object obj) {
        String str;
        String str2;
        String str3;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RuleBean ruleBean = (RuleBean) obj;
        String str4 = this.forwardToNumber;
        if ((str4 != null && !str4.equals(ruleBean.getForwardToNumber())) || (((str = this.forwardVia) != null && !str.equals(ruleBean.getForwardVia())) || (((str2 = this.condition) != null && !str2.equals(ruleBean.getCondition())) || ((str3 = this.type) != null && !str3.equals(ruleBean.getType()))))) {
            return false;
        }
        if (ForwardingType.TO_THE_NUMBER.equals(this.type)) {
            return this.toNumbers.equals(ruleBean.getToNumbers());
        }
        if (ForwardingType.TO_THE_DEVICE.equals(this.type)) {
            return this.toDevices.equals(ruleBean.getToDevices());
        }
        if (ForwardingType.FROM_THE_PERSON_NUMBER.equals(this.type)) {
            return this.fromPersonsNumber.equals(ruleBean.getFromPersonsNumber());
        }
        return true;
    }

    public String getCondition() {
        return this.condition;
    }

    public String getForwardToNumber() {
        return this.forwardToNumber;
    }

    public String getForwardVia() {
        return this.forwardVia;
    }

    public FromPersonsNumbersBean getFromPersonsNumber() {
        return this.fromPersonsNumber;
    }

    public String getRuleID() {
        return this.ruleID;
    }

    public List<String> getToDevices() {
        return this.toDevices;
    }

    public List<String> getToNumbers() {
        return this.toNumbers;
    }

    public String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.ruleID;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isEmpty() {
        return this.ruleID == null || this.type == null || this.forwardToNumber == null || this.forwardVia == null || this.condition == null;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setCondition(String str) {
        this.condition = str;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setForwardToNumber(String str) {
        this.forwardToNumber = str;
    }

    public void setForwardVia(String str) {
        this.forwardVia = str;
    }

    public void setFromPersonsNumber(FromPersonsNumbersBean fromPersonsNumbersBean) {
        this.fromPersonsNumber = fromPersonsNumbersBean;
    }

    public void setRuleID(String str) {
        this.ruleID = str;
    }

    public void setToDevices(List<String> list) {
        this.toDevices = list;
    }

    public void setToNumbers(List<String> list) {
        this.toNumbers = list;
    }

    public void setType(String str) {
        this.type = str;
    }
}
