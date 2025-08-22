package com.tplink.tpm5.component.smart.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterParingCodeResult;", "", "codeList", "", "Lcom/tplink/tpm5/component/smart/client/repository/bo/result/PairingCodeItem;", "(Ljava/util/List;)V", "getCodeList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MatterParingCodeResult {
    @SerializedName("code_list")
    @Nullable
    private final List<PairingCodeItem> codeList;

    public MatterParingCodeResult(@Nullable List<PairingCodeItem> list) {
        this.codeList = list;
    }

    public static /* synthetic */ MatterParingCodeResult copy$default(MatterParingCodeResult matterParingCodeResult, List<PairingCodeItem> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = matterParingCodeResult.codeList;
        }
        return matterParingCodeResult.copy(list);
    }

    @Nullable
    public final List<PairingCodeItem> component1() {
        return this.codeList;
    }

    @NotNull
    public final MatterParingCodeResult copy(@Nullable List<PairingCodeItem> list) {
        return new MatterParingCodeResult(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MatterParingCodeResult) && f0.g(this.codeList, ((MatterParingCodeResult) obj).codeList);
    }

    @Nullable
    public final List<PairingCodeItem> getCodeList() {
        return this.codeList;
    }

    public int hashCode() {
        List<PairingCodeItem> list = this.codeList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatterParingCodeResult(codeList=" + this.codeList + ')';
    }
}
