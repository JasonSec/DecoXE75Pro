package com.tplink.apps.feature.security.norton.analysis;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/feature/security/norton/analysis/NortonAnalysis;", "", "()V", "ACTION_CLICK_MAC_LOOK_UP", "", "ACTION_CLICK_ON_THE_GO_AD_CLOSE", "ACTION_CLICK_ON_THE_GO_AD_SUBSCRIBE", "ACTION_CLICK_OPEN_PORT_CHECKER", "ACTION_CLICK_PUBLIC_IP_LOOK_UP", "ACTION_CLICK_PURCHASE_WEB", "ACTION_CLICK_RE_SCAN", "ACTION_CLICK_SCAN", "ACTION_NORTON_MAC_LOOK_UP", "ACTION_NORTON_OPEN_PORT_CHECKER", "ACTION_NORTON_PUBLIC_IP_LOOK_UP", "ACTION_NORTON_SCAN", "ACTION_NORTON_SECURITY", "ACTION_PURCHASE_STATE", "ACTION_PURCHASE_WEB", "ACTION_SCAN_RISK", "ACTION_SHOW", "ACTION_SHOW_CLICK_TIPS", "ACTION_SHOW_ON_THE_GO_AD", "ACTION_SHOW_SECURITY_TIPS", "CATEGORY_NORTON", "norton_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NortonAnalysis {
    @NotNull
    public static final String ACTION_CLICK_MAC_LOOK_UP = "ClickMACLookup";
    @NotNull
    public static final String ACTION_CLICK_ON_THE_GO_AD_CLOSE = "ClickOnTheGoAdClose";
    @NotNull
    public static final String ACTION_CLICK_ON_THE_GO_AD_SUBSCRIBE = "ClickOnTheGoAdSubscribe";
    @NotNull
    public static final String ACTION_CLICK_OPEN_PORT_CHECKER = "ClickOpenPortChecker";
    @NotNull
    public static final String ACTION_CLICK_PUBLIC_IP_LOOK_UP = "ClickPublicIPLookup";
    @NotNull
    public static final String ACTION_CLICK_PURCHASE_WEB = "ClickPurchaseWeb";
    @NotNull
    public static final String ACTION_CLICK_RE_SCAN = "ClickReScan";
    @NotNull
    public static final String ACTION_CLICK_SCAN = "ClickScan";
    @NotNull
    public static final String ACTION_NORTON_MAC_LOOK_UP = "N360MACLookup";
    @NotNull
    public static final String ACTION_NORTON_OPEN_PORT_CHECKER = "N360OpenPortChecker";
    @NotNull
    public static final String ACTION_NORTON_PUBLIC_IP_LOOK_UP = "N360PublicIPLookup";
    @NotNull
    public static final String ACTION_NORTON_SCAN = "N360Scan";
    @NotNull
    public static final String ACTION_NORTON_SECURITY = "N360Security";
    @NotNull
    public static final String ACTION_PURCHASE_STATE = "PurchaseState";
    @NotNull
    public static final String ACTION_PURCHASE_WEB = "N360PurchaseWeb";
    @NotNull
    public static final String ACTION_SCAN_RISK = "ScanRisk";
    @NotNull
    public static final String ACTION_SHOW = "Show";
    @NotNull
    public static final String ACTION_SHOW_CLICK_TIPS = "ClickSecurityTips";
    @NotNull
    public static final String ACTION_SHOW_ON_THE_GO_AD = "ShowOnTheGoAd";
    @NotNull
    public static final String ACTION_SHOW_SECURITY_TIPS = "ShowSecurityTips";
    @NotNull
    public static final String CATEGORY_NORTON = "N360";
    @NotNull
    public static final NortonAnalysis INSTANCE = new NortonAnalysis();

    private NortonAnalysis() {
    }
}
