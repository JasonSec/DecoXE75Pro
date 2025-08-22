package com.tplink.apps.network.cloud.basic.model.account;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/account/MFASummaryBean;", "", "rollback", "", "(Z)V", "getRollback", "()Z", "setRollback", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class MFASummaryBean {
    private boolean rollback;

    @JvmOverloads
    public MFASummaryBean() {
        this(false, 1, (u) null);
    }

    @JvmOverloads
    public MFASummaryBean(boolean z10) {
        this.rollback = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MFASummaryBean(boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? false : z10);
    }

    public static /* synthetic */ MFASummaryBean copy$default(MFASummaryBean mFASummaryBean, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = mFASummaryBean.rollback;
        }
        return mFASummaryBean.copy(z10);
    }

    public final boolean component1() {
        return this.rollback;
    }

    @NotNull
    public final MFASummaryBean copy(boolean z10) {
        return new MFASummaryBean(z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MFASummaryBean) && this.rollback == ((MFASummaryBean) obj).rollback;
    }

    public final boolean getRollback() {
        return this.rollback;
    }

    public int hashCode() {
        boolean z10 = this.rollback;
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    public final void setRollback(boolean z10) {
        this.rollback = z10;
    }

    @NotNull
    public String toString() {
        return "MFASummaryBean(rollback=" + this.rollback + ')';
    }
}
