package com.tplink.apps.feature.subscription.view;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface BillingPage {
    public static final String COUPON = "coupon";
    public static final String FAMILY_CARE = "pkgmgr/familyCare";
    public static final String HOME_CARE_UPGRADE = "homecareUpgrade";
    public static final String HOME_PAGE = "homepage";
    public static final String HOME_PAGE_NORTON = "n360Homepage";
    public static final String NETWORK_PROTECTION = "pkgmgr/networkProtection";
    public static final String NORTON = "n360Subscription";
    public static final String NO_TRANSFER_FAMILY_CARE = "noTransferFamilyCare";
    public static final String NO_TRANSFER_NETWORK_PROTECTION = "noTransferNetworkProtection";
    public static final String NO_TRANSFER_PKG_MGR = "noTransferPkgmgr";
    public static final String PKG_MGR = "pkgmgr";
    public static final String SELECT_DEVICE = "selectDevice";
    public static final String TRIAL = "trial";
}
