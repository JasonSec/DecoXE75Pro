package com.tplink.libtpnetwork.vpn.bean.purevpn;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnHeaderBean;", "", "responseCode", "", "message", "", "(ILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getResponseCode", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PureVpnHeaderBean {
    @Nullable
    private final String message;
    @SerializedName("response_code")
    private final int responseCode;

    public PureVpnHeaderBean(int i10, @Nullable String str) {
        this.responseCode = i10;
        this.message = str;
    }

    public static /* synthetic */ PureVpnHeaderBean copy$default(PureVpnHeaderBean pureVpnHeaderBean, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = pureVpnHeaderBean.responseCode;
        }
        if ((i11 & 2) != 0) {
            str = pureVpnHeaderBean.message;
        }
        return pureVpnHeaderBean.copy(i10, str);
    }

    public final int component1() {
        return this.responseCode;
    }

    @Nullable
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final PureVpnHeaderBean copy(int i10, @Nullable String str) {
        return new PureVpnHeaderBean(i10, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PureVpnHeaderBean)) {
            return false;
        }
        PureVpnHeaderBean pureVpnHeaderBean = (PureVpnHeaderBean) obj;
        return this.responseCode == pureVpnHeaderBean.responseCode && f0.g(this.message, pureVpnHeaderBean.message);
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public final int getResponseCode() {
        return this.responseCode;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.responseCode) * 31;
        String str = this.message;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PureVpnHeaderBean(responseCode=" + this.responseCode + ", message=" + this.message + ')';
    }
}
