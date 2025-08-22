package com.tplink.apps.network.cloud.basic.model.account;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/account/MFAStatusBean;", "", "configVersion", "", "configName", "", "isRollback", "", "(ILjava/lang/String;Z)V", "getConfigName", "()Ljava/lang/String;", "setConfigName", "(Ljava/lang/String;)V", "getConfigVersion", "()I", "setConfigVersion", "(I)V", "()Z", "setRollback", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class MFAStatusBean {
    @NotNull
    private String configName;
    private int configVersion;
    private boolean isRollback;

    @JvmOverloads
    public MFAStatusBean() {
        this(0, (String) null, false, 7, (u) null);
    }

    @JvmOverloads
    public MFAStatusBean(int i10) {
        this(i10, (String) null, false, 6, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MFAStatusBean(int i10, @NotNull String str) {
        this(i10, str, false, 4, (u) null);
        f0.p(str, "configName");
    }

    @JvmOverloads
    public MFAStatusBean(int i10, @NotNull String str, boolean z10) {
        f0.p(str, "configName");
        this.configVersion = i10;
        this.configName = str;
        this.isRollback = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MFAStatusBean(int i10, String str, boolean z10, int i11, u uVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? true : z10);
    }

    public static /* synthetic */ MFAStatusBean copy$default(MFAStatusBean mFAStatusBean, int i10, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = mFAStatusBean.configVersion;
        }
        if ((i11 & 2) != 0) {
            str = mFAStatusBean.configName;
        }
        if ((i11 & 4) != 0) {
            z10 = mFAStatusBean.isRollback;
        }
        return mFAStatusBean.copy(i10, str, z10);
    }

    public final int component1() {
        return this.configVersion;
    }

    @NotNull
    public final String component2() {
        return this.configName;
    }

    public final boolean component3() {
        return this.isRollback;
    }

    @NotNull
    public final MFAStatusBean copy(int i10, @NotNull String str, boolean z10) {
        f0.p(str, "configName");
        return new MFAStatusBean(i10, str, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MFAStatusBean)) {
            return false;
        }
        MFAStatusBean mFAStatusBean = (MFAStatusBean) obj;
        return this.configVersion == mFAStatusBean.configVersion && f0.g(this.configName, mFAStatusBean.configName) && this.isRollback == mFAStatusBean.isRollback;
    }

    @NotNull
    public final String getConfigName() {
        return this.configName;
    }

    public final int getConfigVersion() {
        return this.configVersion;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.configVersion) * 31) + this.configName.hashCode()) * 31;
        boolean z10 = this.isRollback;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final boolean isRollback() {
        return this.isRollback;
    }

    public final void setConfigName(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.configName = str;
    }

    public final void setConfigVersion(int i10) {
        this.configVersion = i10;
    }

    public final void setRollback(boolean z10) {
        this.isRollback = z10;
    }

    @NotNull
    public String toString() {
        return "MFAStatusBean(configVersion=" + this.configVersion + ", configName=" + this.configName + ", isRollback=" + this.isRollback + ')';
    }
}
