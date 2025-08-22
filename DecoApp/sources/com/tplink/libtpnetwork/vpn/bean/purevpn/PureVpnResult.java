package com.tplink.libtpnetwork.vpn.bean.purevpn;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\bJ(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;", "T", "", "header", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnHeaderBean;", "body", "(Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnHeaderBean;Ljava/lang/Object;)V", "getBody", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getHeader", "()Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnHeaderBean;", "component1", "component2", "copy", "(Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnHeaderBean;Ljava/lang/Object;)Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PureVpnResult<T> {
    private final T body;
    @NotNull
    private final PureVpnHeaderBean header;

    public PureVpnResult(@NotNull PureVpnHeaderBean pureVpnHeaderBean, T t10) {
        f0.p(pureVpnHeaderBean, "header");
        this.header = pureVpnHeaderBean;
        this.body = t10;
    }

    public static /* synthetic */ PureVpnResult copy$default(PureVpnResult pureVpnResult, PureVpnHeaderBean pureVpnHeaderBean, T t10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            pureVpnHeaderBean = pureVpnResult.header;
        }
        if ((i10 & 2) != 0) {
            t10 = pureVpnResult.body;
        }
        return pureVpnResult.copy(pureVpnHeaderBean, t10);
    }

    @NotNull
    public final PureVpnHeaderBean component1() {
        return this.header;
    }

    public final T component2() {
        return this.body;
    }

    @NotNull
    public final PureVpnResult<T> copy(@NotNull PureVpnHeaderBean pureVpnHeaderBean, T t10) {
        f0.p(pureVpnHeaderBean, "header");
        return new PureVpnResult<>(pureVpnHeaderBean, t10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PureVpnResult)) {
            return false;
        }
        PureVpnResult pureVpnResult = (PureVpnResult) obj;
        return f0.g(this.header, pureVpnResult.header) && f0.g(this.body, pureVpnResult.body);
    }

    public final T getBody() {
        return this.body;
    }

    @NotNull
    public final PureVpnHeaderBean getHeader() {
        return this.header;
    }

    public int hashCode() {
        int hashCode = this.header.hashCode() * 31;
        T t10 = this.body;
        return hashCode + (t10 == null ? 0 : t10.hashCode());
    }

    @NotNull
    public String toString() {
        return "PureVpnResult(header=" + this.header + ", body=" + this.body + ')';
    }
}
