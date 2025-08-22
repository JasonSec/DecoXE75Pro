package com.tplink.tpm5.component.more.vpn.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNAccountRemoveResult;", "", "accountList", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNAccountRemoveItemBean;", "(Ljava/util/List;)V", "getAccountList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VPNAccountRemoveResult {
    @SerializedName("account_list")
    @NotNull
    private final List<VPNAccountRemoveItemBean> accountList;

    public VPNAccountRemoveResult(@NotNull List<VPNAccountRemoveItemBean> list) {
        f0.p(list, "accountList");
        this.accountList = list;
    }

    public static /* synthetic */ VPNAccountRemoveResult copy$default(VPNAccountRemoveResult vPNAccountRemoveResult, List<VPNAccountRemoveItemBean> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = vPNAccountRemoveResult.accountList;
        }
        return vPNAccountRemoveResult.copy(list);
    }

    @NotNull
    public final List<VPNAccountRemoveItemBean> component1() {
        return this.accountList;
    }

    @NotNull
    public final VPNAccountRemoveResult copy(@NotNull List<VPNAccountRemoveItemBean> list) {
        f0.p(list, "accountList");
        return new VPNAccountRemoveResult(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VPNAccountRemoveResult) && f0.g(this.accountList, ((VPNAccountRemoveResult) obj).accountList);
    }

    @NotNull
    public final List<VPNAccountRemoveItemBean> getAccountList() {
        return this.accountList;
    }

    public int hashCode() {
        return this.accountList.hashCode();
    }

    @NotNull
    public String toString() {
        return "VPNAccountRemoveResult(accountList=" + this.accountList + ')';
    }
}
