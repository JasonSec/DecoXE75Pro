package com.tplink.apps.network.cloud.basic.model.account;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\f\"\u0004\b\u000f\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/account/MFAInfoBean;", "", "isFirstUpdateMfa", "", "isFirstAccountRisk", "closeRiskCardCount", "", "(ZZI)V", "getCloseRiskCardCount", "()I", "setCloseRiskCardCount", "(I)V", "()Z", "setFirstAccountRisk", "(Z)V", "setFirstUpdateMfa", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class MFAInfoBean {
    private int closeRiskCardCount;
    private boolean isFirstAccountRisk;
    private boolean isFirstUpdateMfa;

    @JvmOverloads
    public MFAInfoBean() {
        this(false, false, 0, 7, (u) null);
    }

    @JvmOverloads
    public MFAInfoBean(boolean z10) {
        this(z10, false, 0, 6, (u) null);
    }

    @JvmOverloads
    public MFAInfoBean(boolean z10, boolean z11) {
        this(z10, z11, 0, 4, (u) null);
    }

    @JvmOverloads
    public MFAInfoBean(boolean z10, boolean z11, int i10) {
        this.isFirstUpdateMfa = z10;
        this.isFirstAccountRisk = z11;
        this.closeRiskCardCount = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MFAInfoBean(boolean z10, boolean z11, int i10, int i11, u uVar) {
        this((i11 & 1) != 0 ? true : z10, (i11 & 2) != 0 ? true : z11, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ MFAInfoBean copy$default(MFAInfoBean mFAInfoBean, boolean z10, boolean z11, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = mFAInfoBean.isFirstUpdateMfa;
        }
        if ((i11 & 2) != 0) {
            z11 = mFAInfoBean.isFirstAccountRisk;
        }
        if ((i11 & 4) != 0) {
            i10 = mFAInfoBean.closeRiskCardCount;
        }
        return mFAInfoBean.copy(z10, z11, i10);
    }

    public final boolean component1() {
        return this.isFirstUpdateMfa;
    }

    public final boolean component2() {
        return this.isFirstAccountRisk;
    }

    public final int component3() {
        return this.closeRiskCardCount;
    }

    @NotNull
    public final MFAInfoBean copy(boolean z10, boolean z11, int i10) {
        return new MFAInfoBean(z10, z11, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MFAInfoBean)) {
            return false;
        }
        MFAInfoBean mFAInfoBean = (MFAInfoBean) obj;
        return this.isFirstUpdateMfa == mFAInfoBean.isFirstUpdateMfa && this.isFirstAccountRisk == mFAInfoBean.isFirstAccountRisk && this.closeRiskCardCount == mFAInfoBean.closeRiskCardCount;
    }

    public final int getCloseRiskCardCount() {
        return this.closeRiskCardCount;
    }

    public int hashCode() {
        boolean z10 = this.isFirstUpdateMfa;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.isFirstAccountRisk;
        if (!z12) {
            z11 = z12;
        }
        return ((i10 + (z11 ? 1 : 0)) * 31) + Integer.hashCode(this.closeRiskCardCount);
    }

    public final boolean isFirstAccountRisk() {
        return this.isFirstAccountRisk;
    }

    public final boolean isFirstUpdateMfa() {
        return this.isFirstUpdateMfa;
    }

    public final void setCloseRiskCardCount(int i10) {
        this.closeRiskCardCount = i10;
    }

    public final void setFirstAccountRisk(boolean z10) {
        this.isFirstAccountRisk = z10;
    }

    public final void setFirstUpdateMfa(boolean z10) {
        this.isFirstUpdateMfa = z10;
    }

    @NotNull
    public String toString() {
        return "MFAInfoBean(isFirstUpdateMfa=" + this.isFirstUpdateMfa + ", isFirstAccountRisk=" + this.isFirstAccountRisk + ", closeRiskCardCount=" + this.closeRiskCardCount + ')';
    }
}
