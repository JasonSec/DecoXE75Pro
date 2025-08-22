package com.tplink.tpm5.component.more.afc.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AfcSyncStatus {
    public static final String AFC_SYNC_GW = "gw";
    public static final String AFC_SYNC_RE = "re";
}
