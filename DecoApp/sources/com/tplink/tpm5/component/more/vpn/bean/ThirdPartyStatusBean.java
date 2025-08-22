package com.tplink.tpm5.component.more.vpn.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyStatusBean;", "", "status", "", "(I)V", "getStatus", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ThirdPartyStatusBean {
    private final int status;

    public ThirdPartyStatusBean(int i10) {
        this.status = i10;
    }

    public static /* synthetic */ ThirdPartyStatusBean copy$default(ThirdPartyStatusBean thirdPartyStatusBean, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = thirdPartyStatusBean.status;
        }
        return thirdPartyStatusBean.copy(i10);
    }

    public final int component1() {
        return this.status;
    }

    @NotNull
    public final ThirdPartyStatusBean copy(int i10) {
        return new ThirdPartyStatusBean(i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ThirdPartyStatusBean) && this.status == ((ThirdPartyStatusBean) obj).status;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Integer.hashCode(this.status);
    }

    @NotNull
    public String toString() {
        return "ThirdPartyStatusBean(status=" + this.status + ')';
    }
}
