package com.tplink.tpm5.component.more.vpn.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/params/VPNAccountRemoveParams;", "", "type", "", "accountList", "", "(Ljava/lang/String;Ljava/util/List;)V", "getAccountList", "()Ljava/util/List;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VPNAccountRemoveParams {
    @SerializedName("account_list")
    @NotNull
    private final List<String> accountList;
    @NotNull
    private final String type;

    public VPNAccountRemoveParams(@NotNull String str, @NotNull List<String> list) {
        f0.p(str, "type");
        f0.p(list, "accountList");
        this.type = str;
        this.accountList = list;
    }

    public static /* synthetic */ VPNAccountRemoveParams copy$default(VPNAccountRemoveParams vPNAccountRemoveParams, String str, List<String> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = vPNAccountRemoveParams.type;
        }
        if ((i10 & 2) != 0) {
            list = vPNAccountRemoveParams.accountList;
        }
        return vPNAccountRemoveParams.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final List<String> component2() {
        return this.accountList;
    }

    @NotNull
    public final VPNAccountRemoveParams copy(@NotNull String str, @NotNull List<String> list) {
        f0.p(str, "type");
        f0.p(list, "accountList");
        return new VPNAccountRemoveParams(str, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VPNAccountRemoveParams)) {
            return false;
        }
        VPNAccountRemoveParams vPNAccountRemoveParams = (VPNAccountRemoveParams) obj;
        return f0.g(this.type, vPNAccountRemoveParams.type) && f0.g(this.accountList, vPNAccountRemoveParams.accountList);
    }

    @NotNull
    public final List<String> getAccountList() {
        return this.accountList;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.accountList.hashCode();
    }

    @NotNull
    public String toString() {
        return "VPNAccountRemoveParams(type=" + this.type + ", accountList=" + this.accountList + ')';
    }
}
