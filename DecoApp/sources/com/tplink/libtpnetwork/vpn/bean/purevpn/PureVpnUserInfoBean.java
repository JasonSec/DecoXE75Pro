package com.tplink.libtpnetwork.vpn.bean.purevpn;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnUserInfoBean;", "", "accountCode", "", "b2c", "", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnUserAccountInfoBean;", "(Ljava/lang/String;Ljava/util/List;)V", "getAccountCode", "()Ljava/lang/String;", "getB2c", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PureVpnUserInfoBean {
    @NotNull
    private final String accountCode;
    @NotNull
    private final List<PureVpnUserAccountInfoBean> b2c;

    public PureVpnUserInfoBean(@NotNull String str, @NotNull List<PureVpnUserAccountInfoBean> list) {
        f0.p(str, "accountCode");
        f0.p(list, "b2c");
        this.accountCode = str;
        this.b2c = list;
    }

    public static /* synthetic */ PureVpnUserInfoBean copy$default(PureVpnUserInfoBean pureVpnUserInfoBean, String str, List<PureVpnUserAccountInfoBean> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pureVpnUserInfoBean.accountCode;
        }
        if ((i10 & 2) != 0) {
            list = pureVpnUserInfoBean.b2c;
        }
        return pureVpnUserInfoBean.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.accountCode;
    }

    @NotNull
    public final List<PureVpnUserAccountInfoBean> component2() {
        return this.b2c;
    }

    @NotNull
    public final PureVpnUserInfoBean copy(@NotNull String str, @NotNull List<PureVpnUserAccountInfoBean> list) {
        f0.p(str, "accountCode");
        f0.p(list, "b2c");
        return new PureVpnUserInfoBean(str, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PureVpnUserInfoBean)) {
            return false;
        }
        PureVpnUserInfoBean pureVpnUserInfoBean = (PureVpnUserInfoBean) obj;
        return f0.g(this.accountCode, pureVpnUserInfoBean.accountCode) && f0.g(this.b2c, pureVpnUserInfoBean.b2c);
    }

    @NotNull
    public final String getAccountCode() {
        return this.accountCode;
    }

    @NotNull
    public final List<PureVpnUserAccountInfoBean> getB2c() {
        return this.b2c;
    }

    public int hashCode() {
        return (this.accountCode.hashCode() * 31) + this.b2c.hashCode();
    }

    @NotNull
    public String toString() {
        return "PureVpnUserInfoBean(accountCode=" + this.accountCode + ", b2c=" + this.b2c + ')';
    }
}
