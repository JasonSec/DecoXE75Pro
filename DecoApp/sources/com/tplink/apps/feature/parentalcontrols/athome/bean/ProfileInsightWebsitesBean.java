package com.tplink.apps.feature.parentalcontrols.athome.bean;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ProfileInsightWebsitesBean implements Serializable {
    private static final long serialVersionUID = 2867375920565029836L;
    private int count;
    private long flow;
    private boolean isFolded;
    private boolean isRootUrl;
    private String rootUrl;
    private int spendTime;
    private String url;
    private List<ProfileInsightWebsite> websites;

    public ProfileInsightWebsitesBean(ProfileInsightWebsite profileInsightWebsite, String str) {
        this.websites = new ArrayList();
        this.url = profileInsightWebsite.getUrl();
        this.count = profileInsightWebsite.getCount();
        this.spendTime = profileInsightWebsite.getSpendTime();
        this.flow = profileInsightWebsite.getFlow();
        this.isRootUrl = false;
        this.rootUrl = str;
        this.isFolded = false;
    }

    public ProfileInsightWebsitesBean(String str, int i10, int i11, long j10, String str2, List<ProfileInsightWebsite> list) {
        new ArrayList();
        this.url = str;
        this.count = i10;
        this.spendTime = i11;
        this.flow = j10;
        this.websites = list;
        this.isRootUrl = true;
        this.rootUrl = str2;
        this.isFolded = true;
    }

    public int getCount() {
        return this.count;
    }

    public long getFlow() {
        return this.flow;
    }

    public String getRootUrl() {
        return this.rootUrl;
    }

    public int getSpendTime() {
        return this.spendTime;
    }

    public String getUrl() {
        return this.url;
    }

    public List<ProfileInsightWebsite> getWebsites() {
        return this.websites;
    }

    public boolean isFolded() {
        return this.isFolded;
    }

    public boolean isRootUrl() {
        return this.isRootUrl;
    }

    public void setCount(int i10) {
        this.count = i10;
    }

    public void setFlow(long j10) {
        this.flow = j10;
    }

    public void setFolded(boolean z10) {
        this.isFolded = z10;
    }

    public void setRootUrl(String str) {
        this.rootUrl = str;
    }

    public void setRootUrl(boolean z10) {
        this.isRootUrl = z10;
    }

    public void setSpendTime(int i10) {
        this.spendTime = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setWebsites(List<ProfileInsightWebsite> list) {
        this.websites = list;
    }
}
