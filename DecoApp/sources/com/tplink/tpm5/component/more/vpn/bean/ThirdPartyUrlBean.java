package com.tplink.tpm5.component.more.vpn.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyUrlBean;", "", "url", "", "vpnVendor", "(Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getVpnVendor", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ThirdPartyUrlBean {
    @NotNull
    private final String url;
    @NotNull
    private final String vpnVendor;

    public ThirdPartyUrlBean(@NotNull String str, @NotNull String str2) {
        f0.p(str, "url");
        f0.p(str2, "vpnVendor");
        this.url = str;
        this.vpnVendor = str2;
    }

    public static /* synthetic */ ThirdPartyUrlBean copy$default(ThirdPartyUrlBean thirdPartyUrlBean, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = thirdPartyUrlBean.url;
        }
        if ((i10 & 2) != 0) {
            str2 = thirdPartyUrlBean.vpnVendor;
        }
        return thirdPartyUrlBean.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final String component2() {
        return this.vpnVendor;
    }

    @NotNull
    public final ThirdPartyUrlBean copy(@NotNull String str, @NotNull String str2) {
        f0.p(str, "url");
        f0.p(str2, "vpnVendor");
        return new ThirdPartyUrlBean(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThirdPartyUrlBean)) {
            return false;
        }
        ThirdPartyUrlBean thirdPartyUrlBean = (ThirdPartyUrlBean) obj;
        return f0.g(this.url, thirdPartyUrlBean.url) && f0.g(this.vpnVendor, thirdPartyUrlBean.vpnVendor);
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getVpnVendor() {
        return this.vpnVendor;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.vpnVendor.hashCode();
    }

    @NotNull
    public String toString() {
        return "ThirdPartyUrlBean(url=" + this.url + ", vpnVendor=" + this.vpnVendor + ')';
    }
}
