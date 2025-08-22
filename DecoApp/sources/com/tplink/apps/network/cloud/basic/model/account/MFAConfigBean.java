package com.tplink.apps.network.cloud.basic.model.account;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/account/MFAConfigBean;", "", "summary", "Lcom/tplink/apps/network/cloud/basic/model/account/MFASummaryBean;", "detail", "Lcom/tplink/apps/network/cloud/basic/model/account/MFADetailBean;", "rollback", "Lcom/tplink/apps/network/cloud/basic/model/account/MFARollbackBean;", "(Lcom/tplink/apps/network/cloud/basic/model/account/MFASummaryBean;Lcom/tplink/apps/network/cloud/basic/model/account/MFADetailBean;Lcom/tplink/apps/network/cloud/basic/model/account/MFARollbackBean;)V", "getDetail", "()Lcom/tplink/apps/network/cloud/basic/model/account/MFADetailBean;", "getRollback", "()Lcom/tplink/apps/network/cloud/basic/model/account/MFARollbackBean;", "getSummary", "()Lcom/tplink/apps/network/cloud/basic/model/account/MFASummaryBean;", "setSummary", "(Lcom/tplink/apps/network/cloud/basic/model/account/MFASummaryBean;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class MFAConfigBean {
    @Nullable
    private final MFADetailBean detail;
    @Nullable
    private final MFARollbackBean rollback;
    @Nullable
    private MFASummaryBean summary;

    @JvmOverloads
    public MFAConfigBean() {
        this((MFASummaryBean) null, (MFADetailBean) null, (MFARollbackBean) null, 7, (u) null);
    }

    @JvmOverloads
    public MFAConfigBean(@Nullable MFASummaryBean mFASummaryBean) {
        this(mFASummaryBean, (MFADetailBean) null, (MFARollbackBean) null, 6, (u) null);
    }

    @JvmOverloads
    public MFAConfigBean(@Nullable MFASummaryBean mFASummaryBean, @Nullable MFADetailBean mFADetailBean) {
        this(mFASummaryBean, mFADetailBean, (MFARollbackBean) null, 4, (u) null);
    }

    @JvmOverloads
    public MFAConfigBean(@Nullable MFASummaryBean mFASummaryBean, @Nullable MFADetailBean mFADetailBean, @Nullable MFARollbackBean mFARollbackBean) {
        this.summary = mFASummaryBean;
        this.detail = mFADetailBean;
        this.rollback = mFARollbackBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MFAConfigBean(MFASummaryBean mFASummaryBean, MFADetailBean mFADetailBean, MFARollbackBean mFARollbackBean, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : mFASummaryBean, (i10 & 2) != 0 ? null : mFADetailBean, (i10 & 4) != 0 ? null : mFARollbackBean);
    }

    public static /* synthetic */ MFAConfigBean copy$default(MFAConfigBean mFAConfigBean, MFASummaryBean mFASummaryBean, MFADetailBean mFADetailBean, MFARollbackBean mFARollbackBean, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mFASummaryBean = mFAConfigBean.summary;
        }
        if ((i10 & 2) != 0) {
            mFADetailBean = mFAConfigBean.detail;
        }
        if ((i10 & 4) != 0) {
            mFARollbackBean = mFAConfigBean.rollback;
        }
        return mFAConfigBean.copy(mFASummaryBean, mFADetailBean, mFARollbackBean);
    }

    @Nullable
    public final MFASummaryBean component1() {
        return this.summary;
    }

    @Nullable
    public final MFADetailBean component2() {
        return this.detail;
    }

    @Nullable
    public final MFARollbackBean component3() {
        return this.rollback;
    }

    @NotNull
    public final MFAConfigBean copy(@Nullable MFASummaryBean mFASummaryBean, @Nullable MFADetailBean mFADetailBean, @Nullable MFARollbackBean mFARollbackBean) {
        return new MFAConfigBean(mFASummaryBean, mFADetailBean, mFARollbackBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MFAConfigBean)) {
            return false;
        }
        MFAConfigBean mFAConfigBean = (MFAConfigBean) obj;
        return f0.g(this.summary, mFAConfigBean.summary) && f0.g(this.detail, mFAConfigBean.detail) && f0.g(this.rollback, mFAConfigBean.rollback);
    }

    @Nullable
    public final MFADetailBean getDetail() {
        return this.detail;
    }

    @Nullable
    public final MFARollbackBean getRollback() {
        return this.rollback;
    }

    @Nullable
    public final MFASummaryBean getSummary() {
        return this.summary;
    }

    public int hashCode() {
        MFASummaryBean mFASummaryBean = this.summary;
        int i10 = 0;
        int hashCode = (mFASummaryBean == null ? 0 : mFASummaryBean.hashCode()) * 31;
        MFADetailBean mFADetailBean = this.detail;
        int hashCode2 = (hashCode + (mFADetailBean == null ? 0 : mFADetailBean.hashCode())) * 31;
        MFARollbackBean mFARollbackBean = this.rollback;
        if (mFARollbackBean != null) {
            i10 = mFARollbackBean.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setSummary(@Nullable MFASummaryBean mFASummaryBean) {
        this.summary = mFASummaryBean;
    }

    @NotNull
    public String toString() {
        return "MFAConfigBean(summary=" + this.summary + ", detail=" + this.detail + ", rollback=" + this.rollback + ')';
    }
}
