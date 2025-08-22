package com.tplink.tpm5.component.more.vpn.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNServerAddResult;", "", "accountList", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "privateKey", "", "publicKey", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAccountList", "()Ljava/util/List;", "setAccountList", "(Ljava/util/List;)V", "getPrivateKey", "()Ljava/lang/String;", "setPrivateKey", "(Ljava/lang/String;)V", "getPublicKey", "setPublicKey", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VPNServerAddResult {
    @SerializedName("account_list")
    @Nullable
    private List<AccountBean> accountList;
    @SerializedName("private_key")
    @Nullable
    private String privateKey;
    @SerializedName("public_key")
    @Nullable
    private String publicKey;

    public VPNServerAddResult() {
        this((List) null, (String) null, (String) null, 7, (u) null);
    }

    public VPNServerAddResult(@Nullable List<AccountBean> list, @Nullable String str, @Nullable String str2) {
        this.accountList = list;
        this.privateKey = str;
        this.publicKey = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VPNServerAddResult(List list, String str, String str2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ VPNServerAddResult copy$default(VPNServerAddResult vPNServerAddResult, List<AccountBean> list, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = vPNServerAddResult.accountList;
        }
        if ((i10 & 2) != 0) {
            str = vPNServerAddResult.privateKey;
        }
        if ((i10 & 4) != 0) {
            str2 = vPNServerAddResult.publicKey;
        }
        return vPNServerAddResult.copy(list, str, str2);
    }

    @Nullable
    public final List<AccountBean> component1() {
        return this.accountList;
    }

    @Nullable
    public final String component2() {
        return this.privateKey;
    }

    @Nullable
    public final String component3() {
        return this.publicKey;
    }

    @NotNull
    public final VPNServerAddResult copy(@Nullable List<AccountBean> list, @Nullable String str, @Nullable String str2) {
        return new VPNServerAddResult(list, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VPNServerAddResult)) {
            return false;
        }
        VPNServerAddResult vPNServerAddResult = (VPNServerAddResult) obj;
        return f0.g(this.accountList, vPNServerAddResult.accountList) && f0.g(this.privateKey, vPNServerAddResult.privateKey) && f0.g(this.publicKey, vPNServerAddResult.publicKey);
    }

    @Nullable
    public final List<AccountBean> getAccountList() {
        return this.accountList;
    }

    @Nullable
    public final String getPrivateKey() {
        return this.privateKey;
    }

    @Nullable
    public final String getPublicKey() {
        return this.publicKey;
    }

    public int hashCode() {
        List<AccountBean> list = this.accountList;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.privateKey;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.publicKey;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setAccountList(@Nullable List<AccountBean> list) {
        this.accountList = list;
    }

    public final void setPrivateKey(@Nullable String str) {
        this.privateKey = str;
    }

    public final void setPublicKey(@Nullable String str) {
        this.publicKey = str;
    }

    @NotNull
    public String toString() {
        return "VPNServerAddResult(accountList=" + this.accountList + ", privateKey=" + this.privateKey + ", publicKey=" + this.publicKey + ')';
    }
}
