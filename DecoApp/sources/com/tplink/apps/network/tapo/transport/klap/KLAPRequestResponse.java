package com.tplink.apps.network.tapo.transport.klap;

import com.google.gson.annotations.SerializedName;
import com.google.gson.i;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/tapo/transport/klap/KLAPRequestResponse;", "", "", "component1", "", "component2", "Lcom/google/gson/i;", "component3", "errorCode", "errMsg", "result", "copy", "toString", "hashCode", "other", "", "equals", "I", "getErrorCode", "()I", "Ljava/lang/String;", "getErrMsg", "()Ljava/lang/String;", "Lcom/google/gson/i;", "getResult", "()Lcom/google/gson/i;", "<init>", "(ILjava/lang/String;Lcom/google/gson/i;)V", "tapo_release"}, k = 1, mv = {1, 7, 1})
public final class KLAPRequestResponse {
    @Nullable
    private final String errMsg;
    @SerializedName("error_code")
    private final int errorCode;
    @Nullable
    private final i result;

    public KLAPRequestResponse(int i10, @Nullable String str, @Nullable i iVar) {
        this.errorCode = i10;
        this.errMsg = str;
        this.result = iVar;
    }

    public static /* synthetic */ KLAPRequestResponse copy$default(KLAPRequestResponse kLAPRequestResponse, int i10, String str, i iVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = kLAPRequestResponse.errorCode;
        }
        if ((i11 & 2) != 0) {
            str = kLAPRequestResponse.errMsg;
        }
        if ((i11 & 4) != 0) {
            iVar = kLAPRequestResponse.result;
        }
        return kLAPRequestResponse.copy(i10, str, iVar);
    }

    public final int component1() {
        return this.errorCode;
    }

    @Nullable
    public final String component2() {
        return this.errMsg;
    }

    @Nullable
    public final i component3() {
        return this.result;
    }

    @NotNull
    public final KLAPRequestResponse copy(int i10, @Nullable String str, @Nullable i iVar) {
        return new KLAPRequestResponse(i10, str, iVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KLAPRequestResponse)) {
            return false;
        }
        KLAPRequestResponse kLAPRequestResponse = (KLAPRequestResponse) obj;
        return this.errorCode == kLAPRequestResponse.errorCode && f0.g(this.errMsg, kLAPRequestResponse.errMsg) && f0.g(this.result, kLAPRequestResponse.result);
    }

    @Nullable
    public final String getErrMsg() {
        return this.errMsg;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final i getResult() {
        return this.result;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.errMsg;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        i iVar = this.result;
        if (iVar != null) {
            i10 = iVar.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "KLAPRequestResponse(errorCode=" + this.errorCode + ", errMsg=" + this.errMsg + ", result=" + this.result + ')';
    }
}
