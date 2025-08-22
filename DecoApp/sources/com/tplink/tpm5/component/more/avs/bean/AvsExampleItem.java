package com.tplink.tpm5.component.more.avs.bean;

import androidx.annotation.DrawableRes;
import java.io.Serializable;
import java.util.List;

public class AvsExampleItem implements Serializable {
    private List<String> contentList;
    @DrawableRes
    private int iconResId;
    private boolean showAlexaSkill;

    public AvsExampleItem() {
    }

    public AvsExampleItem(@DrawableRes int i10, List<String> list, boolean z10) {
        this.iconResId = i10;
        this.contentList = list;
        this.showAlexaSkill = z10;
    }

    public List<String> getContentList() {
        return this.contentList;
    }

    @DrawableRes
    public int getIconResId() {
        return this.iconResId;
    }

    public boolean isShowAlexaSkill() {
        return this.showAlexaSkill;
    }

    public void setContentList(List<String> list) {
        this.contentList = list;
    }

    public void setIconResId(@DrawableRes int i10) {
        this.iconResId = i10;
    }

    public void setShowAlexaSkill(boolean z10) {
        this.showAlexaSkill = z10;
    }
}
