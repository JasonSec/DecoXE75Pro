package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import rd.b;

public class OnboardingSearchAnalysisBean {
    @SerializedName("none_result_input_text")
    private List<String> noneResultInputText;
    @SerializedName("none_search_result_input")
    private List<String> noneSearchResultInput;
    private List<String> result;
    @SerializedName("search_result_input")
    private String searchResultInput;

    public OnboardingSearchAnalysisBean(String str, List<String> list, List<String> list2) {
        this.searchResultInput = str;
        this.result = list;
        this.noneResultInputText = list2;
    }

    public OnboardingSearchAnalysisBean(List<String> list) {
        this.noneSearchResultInput = list;
    }

    public List<String> getNoneResultInputText() {
        return this.noneResultInputText;
    }

    public List<String> getNoneSearchResultInput() {
        return this.noneSearchResultInput;
    }

    public List<String> getResult() {
        return this.result;
    }

    public String getSearchResultInput() {
        return this.searchResultInput;
    }

    public void setNoneResultInputText(List<String> list) {
        this.noneResultInputText = list;
    }

    public void setNoneSearchResultInput(List<String> list) {
        this.noneSearchResultInput = list;
    }

    public void setResult(List<String> list) {
        this.result = list;
    }

    public void setSearchResultInput(String str) {
        this.searchResultInput = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
