package com.tplink.tpm5.component.more.wireless.bean;

import android.graphics.Bitmap;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class CaptivePortalPreviewBean implements Serializable {
    private Bitmap allPageDetailBitmap;
    private Bitmap backgroundBitmap;
    private Integer backgroundColor;
    private String backgroundMd5;
    private String backgroundUrl;
    private Boolean isBackgroundCustom;
    private String previewType;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PreviewType {
        public static final String ALL_PAGE = "all_page";
        public static final String BACKGROUND = "background";
    }

    public Bitmap getAllPageDetailBitmap() {
        return this.allPageDetailBitmap;
    }

    public Bitmap getBackgroundBitmap() {
        return this.backgroundBitmap;
    }

    public Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public Boolean getBackgroundCustom() {
        return this.isBackgroundCustom;
    }

    public String getBackgroundMd5() {
        return this.backgroundMd5;
    }

    public String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public String getPreviewType() {
        return this.previewType;
    }

    public boolean isBackgroundCustomSupported() {
        return Boolean.TRUE.equals(this.isBackgroundCustom);
    }

    public void setAllPageDetailBitmap(Bitmap bitmap) {
        this.allPageDetailBitmap = bitmap;
    }

    public void setBackgroundBitmap(Bitmap bitmap) {
        this.backgroundBitmap = bitmap;
    }

    public void setBackgroundColor(Integer num) {
        this.backgroundColor = num;
    }

    public void setBackgroundCustom(Boolean bool) {
        this.isBackgroundCustom = bool;
    }

    public void setBackgroundMd5(String str) {
        this.backgroundMd5 = str;
    }

    public void setBackgroundUrl(String str) {
        this.backgroundUrl = str;
    }

    public void setPreviewType(String str) {
        this.previewType = str;
    }
}
