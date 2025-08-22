package com.tplink.tpm5.component.more.managers.bean;

import java.io.Serializable;
import java.util.Objects;

public class ManagerListItem implements Comparable<ManagerListItem>, Serializable {
    private static final long serialVersionUID = -7942028560820320897L;
    private String avatarUrl;
    private String detail;
    private boolean isOwner;
    private String name;

    public int compareTo(ManagerListItem managerListItem) {
        String name2;
        String name3;
        if (Objects.equals(getName(), managerListItem.getName())) {
            name2 = getDetail();
            name3 = managerListItem.getDetail();
        } else {
            name2 = getName();
            name3 = managerListItem.getName();
        }
        return name2.compareTo(name3);
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getDetail() {
        return this.detail;
    }

    public String getName() {
        return this.name;
    }

    public boolean isOwner() {
        return this.isOwner;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setDetail(String str) {
        this.detail = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOwner(boolean z10) {
        this.isOwner = z10;
    }
}
