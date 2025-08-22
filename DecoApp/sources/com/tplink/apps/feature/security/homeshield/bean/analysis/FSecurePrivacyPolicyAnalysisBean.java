package com.tplink.apps.feature.security.homeshield.bean.analysis;

import androidx.annotation.NonNull;
import rd.b;

public class FSecurePrivacyPolicyAnalysisBean {
    private boolean agree;

    public FSecurePrivacyPolicyAnalysisBean(boolean z10) {
        this.agree = z10;
    }

    public boolean isAgree() {
        return this.agree;
    }

    public void setAgree(boolean z10) {
        this.agree = z10;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
