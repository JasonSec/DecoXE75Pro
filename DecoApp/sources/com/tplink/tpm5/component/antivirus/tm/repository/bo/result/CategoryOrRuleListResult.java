package com.tplink.tpm5.component.antivirus.tm.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.CategoryOrRuleBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CategoryOrRuleListResult {
    private transient Map<String, String> dataMap = new HashMap();
    @SerializedName(alternate = {"rule_list"}, value = "category_list")
    private List<CategoryOrRuleBean> list = new ArrayList();
    @SerializedName("need_up_to_date")
    private boolean needUpToDate;
    private int version;

    public void add(CategoryOrRuleBean categoryOrRuleBean) {
        this.list.add(categoryOrRuleBean);
        this.dataMap.put(categoryOrRuleBean.getId(), categoryOrRuleBean.getName());
    }

    public void add(String str, String str2) {
        if (!this.dataMap.containsKey(str)) {
            this.list.add(new CategoryOrRuleBean(str, str2));
        }
        this.dataMap.put(str, str2);
    }

    public String getCategoryOrRule(String str) {
        return this.dataMap.get(str);
    }

    public Map<String, String> getDataMap() {
        return this.dataMap;
    }

    public List<CategoryOrRuleBean> getList() {
        return this.list;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isNeedUpToDate() {
        return this.needUpToDate;
    }

    public void setDataMap(Map<String, String> map) {
        this.dataMap = map;
    }

    public void setList(List<CategoryOrRuleBean> list2) {
        this.list = list2;
    }

    public void setNeedUpToDate(boolean z10) {
        this.needUpToDate = z10;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
