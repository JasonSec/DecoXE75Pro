package com.tplink.apps.network.cloud.basic.repo.device.bo;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;", "Ljava/io/Serializable;", "provider", "", "(Ljava/lang/String;)V", "getProvider", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class ProviderExtraBean implements Serializable {
    @Nullable
    private final String provider;

    @JvmOverloads
    public ProviderExtraBean() {
        this((String) null, 1, (u) null);
    }

    @JvmOverloads
    public ProviderExtraBean(@Nullable String str) {
        this.provider = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProviderExtraBean(String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ ProviderExtraBean copy$default(ProviderExtraBean providerExtraBean, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = providerExtraBean.provider;
        }
        return providerExtraBean.copy(str);
    }

    @Nullable
    public final String component1() {
        return this.provider;
    }

    @NotNull
    public final ProviderExtraBean copy(@Nullable String str) {
        return new ProviderExtraBean(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProviderExtraBean) && f0.g(this.provider, ((ProviderExtraBean) obj).provider);
    }

    @Nullable
    public final String getProvider() {
        return this.provider;
    }

    public int hashCode() {
        String str = this.provider;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProviderExtraBean(provider=" + this.provider + ')';
    }
}
