package com.tplink.apps.feature.advanced.more.operationmode.bean.analysis;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/operationmode/bean/analysis/OperationModelUploadResult;", "", "mode", "", "result", "error", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getMode", "getResult", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "more_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OperationModelUploadResult {
    @SerializedName("error_info")
    @Nullable
    private final String error;
    @Nullable
    private final String mode;
    @Nullable
    private final String result;

    public OperationModelUploadResult(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.mode = str;
        this.result = str2;
        this.error = str3;
    }

    public static /* synthetic */ OperationModelUploadResult copy$default(OperationModelUploadResult operationModelUploadResult, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = operationModelUploadResult.mode;
        }
        if ((i10 & 2) != 0) {
            str2 = operationModelUploadResult.result;
        }
        if ((i10 & 4) != 0) {
            str3 = operationModelUploadResult.error;
        }
        return operationModelUploadResult.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return this.mode;
    }

    @Nullable
    public final String component2() {
        return this.result;
    }

    @Nullable
    public final String component3() {
        return this.error;
    }

    @NotNull
    public final OperationModelUploadResult copy(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        return new OperationModelUploadResult(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperationModelUploadResult)) {
            return false;
        }
        OperationModelUploadResult operationModelUploadResult = (OperationModelUploadResult) obj;
        return f0.g(this.mode, operationModelUploadResult.mode) && f0.g(this.result, operationModelUploadResult.result) && f0.g(this.error, operationModelUploadResult.error);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final String getMode() {
        return this.mode;
    }

    @Nullable
    public final String getResult() {
        return this.result;
    }

    public int hashCode() {
        String str = this.mode;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.result;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.error;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "OperationModelUploadResult(mode=" + this.mode + ", result=" + this.result + ", error=" + this.error + ')';
    }
}
