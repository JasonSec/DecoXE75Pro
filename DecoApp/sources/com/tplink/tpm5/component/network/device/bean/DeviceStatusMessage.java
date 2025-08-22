package com.tplink.tpm5.component.network.device.bean;

import androidx.annotation.StringRes;
import java.io.Serializable;

public class DeviceStatusMessage implements Serializable {
    public static final int CLICK_CONTACT_US = 1;
    public static final int CLICK_EVENT_NONE = 0;
    public static final int GOTO_CPE_WAN = 11;
    public static final int GOTO_DATA_SETTING = 12;
    public static final int GOTO_DOH_DOT_SETTING = 19;
    public static final int GOTO_DSL_WAN = 10;
    public static final int GOTO_MAIN_DECO_DETAIL = 6;
    public static final int GOTO_TEST_STRENGTH = 18;
    public static final int GOTO_WAN_PORT = 14;
    public static final int REBOOT_DECO = 17;
    public static final int SET_WAN_DYNAMIC_IP = 3;
    public static final int SET_WAN_IPOA = 8;
    public static final int SET_WAN_L2TP_PPTP = 7;
    public static final int SET_WAN_PPPOA = 9;
    public static final int SET_WAN_PPPOE_IP = 4;
    public static final int SET_WAN_STATIC_IP = 2;
    public static final int SHOW_CONTACT_US_TIPS = 13;
    public static final int SHOW_LOW_CONNECTION_TIPS = 15;
    public static final int SWAP_MAIN_DECO = 5;
    public static final int VIEW_ISP_PROFILE = 16;
    private int clickEvent;
    private String commentConcat;
    private boolean isClickable;
    private boolean isUnderline;
    private boolean mainMessageAsHtml;
    @StringRes
    private int mainMessageResId;
    private String mainMessageStr;
    @StringRes
    private int placeHolder;

    public DeviceStatusMessage(int i10) {
        this.isUnderline = true;
        this.clickEvent = 1;
        this.mainMessageResId = i10;
        this.isClickable = false;
    }

    public DeviceStatusMessage(int i10, int i11, int i12) {
        this.mainMessageResId = i10;
        this.commentConcat = null;
        this.placeHolder = i11;
        this.clickEvent = i12;
        this.isClickable = true;
        this.isUnderline = true;
    }

    public DeviceStatusMessage(int i10, int i11, boolean z10, boolean z11, int i12) {
        this.mainMessageResId = i10;
        this.placeHolder = i11;
        this.isClickable = z10;
        this.isUnderline = z11;
        this.clickEvent = i12;
    }

    public DeviceStatusMessage(int i10, String str, int i11) {
        this.mainMessageResId = i10;
        this.commentConcat = str;
        this.clickEvent = i11;
        this.isClickable = true;
        this.isUnderline = true;
    }

    public DeviceStatusMessage(int i10, boolean z10) {
        this.isUnderline = true;
        this.clickEvent = 1;
        this.mainMessageResId = i10;
        this.mainMessageAsHtml = z10;
        this.isClickable = false;
    }

    public DeviceStatusMessage(String str) {
        this.isUnderline = true;
        this.clickEvent = 1;
        this.mainMessageStr = str;
        this.mainMessageResId = -1;
        this.isClickable = false;
    }

    public int getClickEvent() {
        return this.clickEvent;
    }

    public String getCommentConcat() {
        return this.commentConcat;
    }

    public int getMainMessageResId() {
        return this.mainMessageResId;
    }

    public String getMainMessageStr() {
        return this.mainMessageStr;
    }

    public int getPlaceHolder() {
        return this.placeHolder;
    }

    public boolean isClickable() {
        return this.isClickable;
    }

    public boolean isMainMessageAsHtml() {
        return this.mainMessageAsHtml;
    }

    public boolean isUnderline() {
        return this.isUnderline;
    }

    public void setClickEvent(int i10) {
        this.clickEvent = i10;
    }

    public void setClickable(boolean z10) {
        this.isClickable = z10;
    }

    public void setCommentConcat(String str) {
        this.commentConcat = str;
    }

    public void setMainMessageAsHtml(boolean z10) {
        this.mainMessageAsHtml = z10;
    }

    public void setMainMessageResId(int i10) {
        this.mainMessageResId = i10;
    }

    public void setMainMessageStr(String str) {
        this.mainMessageStr = str;
    }

    public void setPlaceHolder(int i10) {
        this.placeHolder = i10;
    }

    public void setUnderline(boolean z10) {
        this.isUnderline = z10;
    }
}
