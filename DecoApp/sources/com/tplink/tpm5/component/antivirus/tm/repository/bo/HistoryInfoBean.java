package com.tplink.tpm5.component.antivirus.tm.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class HistoryInfoBean implements Serializable {
    @SerializedName(alternate = {"blocked_website", "blocked_ip"}, value = "attacker")
    private String blockedHost;
    @SerializedName(alternate = {"rule"}, value = "category")
    private String categoryOrRule;
    @SerializedName(alternate = {"rule_id"}, value = "category_id")
    private String categoryOrRuleId;
    @JsonAdapter(Base64TypeAdapter.class)
    private String client;
    @SerializedName("event_id")
    private int eventId;
    private int hits;
    @JsonAdapter(Base64TypeAdapter.class)
    private String owner;
    private long timestamp;
    private EnumTMPSecurityHistoryItemType type = EnumTMPSecurityHistoryItemType.PREVENT;

    public String getBlockedHost() {
        return this.blockedHost;
    }

    public String getCategoryOrRule() {
        return this.categoryOrRule;
    }

    public String getCategoryOrRuleId() {
        return this.categoryOrRuleId;
    }

    public String getClient() {
        return this.client;
    }

    public int getEventId() {
        return this.eventId;
    }

    public int getHits() {
        return this.hits;
    }

    public String getOwner() {
        return this.owner;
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

    public void setCategoryOrRule(String str) {
        this.categoryOrRule = str;
    }

    public void setCategoryOrRuleId(String str) {
        this.categoryOrRuleId = str;
    }

    public void setClient(String str) {
        this.client = str;
    }

    public void setEventId(int i10) {
        this.eventId = i10;
    }

    public void setHits(int i10) {
        this.hits = i10;
    }

    public void setOwner(String str) {
        this.owner = str;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setType(EnumTMPSecurityHistoryItemType enumTMPSecurityHistoryItemType) {
        this.type = enumTMPSecurityHistoryItemType;
    }
}
