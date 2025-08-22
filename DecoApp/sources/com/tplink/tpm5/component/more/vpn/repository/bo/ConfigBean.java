package com.tplink.tpm5.component.more.vpn.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J$\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ConfigBean;", "Ljava/io/Serializable;", "accountMaxCount", "", "clientMaxCount", "(Ljava/lang/Integer;I)V", "getAccountMaxCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getClientMaxCount", "()I", "component1", "component2", "copy", "(Ljava/lang/Integer;I)Lcom/tplink/tpm5/component/more/vpn/repository/bo/ConfigBean;", "equals", "", "other", "", "hashCode", "toString", "", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConfigBean implements Serializable {
    @SerializedName("account_max_count")
    @Nullable
    private final Integer accountMaxCount;
    @SerializedName("client_max_count")
    private final int clientMaxCount;

    public ConfigBean(@Nullable Integer num, int i10) {
        this.accountMaxCount = num;
        this.clientMaxCount = i10;
    }

    public static /* synthetic */ ConfigBean copy$default(ConfigBean configBean, Integer num, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = configBean.accountMaxCount;
        }
        if ((i11 & 2) != 0) {
            i10 = configBean.clientMaxCount;
        }
        return configBean.copy(num, i10);
    }

    @Nullable
    public final Integer component1() {
        return this.accountMaxCount;
    }

    public final int component2() {
        return this.clientMaxCount;
    }

    @NotNull
    public final ConfigBean copy(@Nullable Integer num, int i10) {
        return new ConfigBean(num, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigBean)) {
            return false;
        }
        ConfigBean configBean = (ConfigBean) obj;
        return f0.g(this.accountMaxCount, configBean.accountMaxCount) && this.clientMaxCount == configBean.clientMaxCount;
    }

    @Nullable
    public final Integer getAccountMaxCount() {
        return this.accountMaxCount;
    }

    public final int getClientMaxCount() {
        return this.clientMaxCount;
    }

    public int hashCode() {
        Integer num = this.accountMaxCount;
        return ((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.clientMaxCount);
    }

    @NotNull
    public String toString() {
        return "ConfigBean(accountMaxCount=" + this.accountMaxCount + ", clientMaxCount=" + this.clientMaxCount + ')';
    }
}
