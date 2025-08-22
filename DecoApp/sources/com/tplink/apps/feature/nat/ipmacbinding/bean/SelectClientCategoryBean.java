package com.tplink.apps.feature.nat.ipmacbinding.bean;

import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/bean/SelectClientCategoryBean;", "Ljava/io/Serializable;", "isSelected", "", "ipMacBindingClient", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingClient;", "(ZLcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingClient;)V", "getIpMacBindingClient", "()Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingClient;", "setIpMacBindingClient", "(Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingClient;)V", "()Z", "setSelected", "(Z)V", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SelectClientCategoryBean implements Serializable {
    @Nullable
    private IpMacBindingClient ipMacBindingClient;
    private boolean isSelected;

    public SelectClientCategoryBean() {
        this(false, (IpMacBindingClient) null, 3, (u) null);
    }

    public SelectClientCategoryBean(boolean z10, @Nullable IpMacBindingClient ipMacBindingClient2) {
        this.isSelected = z10;
        this.ipMacBindingClient = ipMacBindingClient2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SelectClientCategoryBean(boolean z10, IpMacBindingClient ipMacBindingClient2, int i10, u uVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : ipMacBindingClient2);
    }

    public static /* synthetic */ SelectClientCategoryBean copy$default(SelectClientCategoryBean selectClientCategoryBean, boolean z10, IpMacBindingClient ipMacBindingClient2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = selectClientCategoryBean.isSelected;
        }
        if ((i10 & 2) != 0) {
            ipMacBindingClient2 = selectClientCategoryBean.ipMacBindingClient;
        }
        return selectClientCategoryBean.copy(z10, ipMacBindingClient2);
    }

    public final boolean component1() {
        return this.isSelected;
    }

    @Nullable
    public final IpMacBindingClient component2() {
        return this.ipMacBindingClient;
    }

    @NotNull
    public final SelectClientCategoryBean copy(boolean z10, @Nullable IpMacBindingClient ipMacBindingClient2) {
        return new SelectClientCategoryBean(z10, ipMacBindingClient2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectClientCategoryBean)) {
            return false;
        }
        SelectClientCategoryBean selectClientCategoryBean = (SelectClientCategoryBean) obj;
        return this.isSelected == selectClientCategoryBean.isSelected && f0.g(this.ipMacBindingClient, selectClientCategoryBean.ipMacBindingClient);
    }

    @Nullable
    public final IpMacBindingClient getIpMacBindingClient() {
        return this.ipMacBindingClient;
    }

    public int hashCode() {
        boolean z10 = this.isSelected;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        IpMacBindingClient ipMacBindingClient2 = this.ipMacBindingClient;
        return i10 + (ipMacBindingClient2 == null ? 0 : ipMacBindingClient2.hashCode());
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setIpMacBindingClient(@Nullable IpMacBindingClient ipMacBindingClient2) {
        this.ipMacBindingClient = ipMacBindingClient2;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    @NotNull
    public String toString() {
        return "SelectClientCategoryBean(isSelected=" + this.isSelected + ", ipMacBindingClient=" + this.ipMacBindingClient + ')';
    }
}
