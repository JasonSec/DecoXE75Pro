package com.tplink.apps.network.tmp.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B)\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\bJ\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0012J6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0007\u001a\u0004\u0018\u00018\u0000X\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/tplink/apps/network/tmp/bean/TMPResult;", "T", "", "errorCode", "", "msg", "", "result", "(ILjava/lang/String;Ljava/lang/Object;)V", "getErrorCode", "()I", "setErrorCode", "(I)V", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "getResult", "()Ljava/lang/Object;", "setResult", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Object;)Lcom/tplink/apps/network/tmp/bean/TMPResult;", "equals", "", "other", "hashCode", "toString", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TMPResult<T> {
    @SerializedName("error_code")
    private int errorCode;
    @Nullable
    private String msg;
    @Nullable
    private T result;

    @JvmOverloads
    public TMPResult() {
        this(0, (String) null, (Object) null, 7, (u) null);
    }

    @JvmOverloads
    public TMPResult(int i10) {
        this(i10, (String) null, (Object) null, 6, (u) null);
    }

    @JvmOverloads
    public TMPResult(int i10, @Nullable String str) {
        this(i10, str, (Object) null, 4, (u) null);
    }

    @JvmOverloads
    public TMPResult(int i10, @Nullable String str, @Nullable T t10) {
        this.errorCode = i10;
        this.msg = str;
        this.result = t10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TMPResult(int i10, String str, Object obj, int i11, u uVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : obj);
    }

    public static /* synthetic */ TMPResult copy$default(TMPResult tMPResult, int i10, String str, T t10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = tMPResult.errorCode;
        }
        if ((i11 & 2) != 0) {
            str = tMPResult.msg;
        }
        if ((i11 & 4) != 0) {
            t10 = tMPResult.result;
        }
        return tMPResult.copy(i10, str, t10);
    }

    public final int component1() {
        return this.errorCode;
    }

    @Nullable
    public final String component2() {
        return this.msg;
    }

    @Nullable
    public final T component3() {
        return this.result;
    }

    @NotNull
    public final TMPResult<T> copy(int i10, @Nullable String str, @Nullable T t10) {
        return new TMPResult<>(i10, str, t10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TMPResult)) {
            return false;
        }
        TMPResult tMPResult = (TMPResult) obj;
        return this.errorCode == tMPResult.errorCode && f0.g(this.msg, tMPResult.msg) && f0.g(this.result, tMPResult.result);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }

    @Nullable
    public final T getResult() {
        return this.result;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.msg;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t10 = this.result;
        if (t10 != null) {
            i10 = t10.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public final void setMsg(@Nullable String str) {
        this.msg = str;
    }

    public final void setResult(@Nullable T t10) {
        this.result = t10;
    }

    @NotNull
    public String toString() {
        return "TMPResult(errorCode=" + this.errorCode + ", msg=" + this.msg + ", result=" + this.result + ')';
    }
}
