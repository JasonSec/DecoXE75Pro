package com.tplink.lib.networktoolsbox.common.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001d\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00002\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0016J\u0019\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0002\u0010\u0016J\u0006\u0010\u0018\u001a\u00020\u0019R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\f@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00018\u00002\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000@BX\u000e¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "T", "", "()V", "<set-?>", "", "error_code", "getError_code", "()I", "isSuccess", "", "()Z", "", "msg", "getMsg", "()Ljava/lang/String;", "result", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getDefaultNullableResponse", "t", "(Ljava/lang/Object;)Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "getDefaultSuccessResponse", "getErrorCode", "Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode;", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GeneralResponse<T> {
    private int error_code;
    @Nullable
    private String msg;
    @Nullable
    private T result;

    @NotNull
    public final GeneralResponse<T> getDefaultNullableResponse(@Nullable T t10) {
        GeneralResponse<T> generalResponse = new GeneralResponse<>();
        generalResponse.error_code = 0;
        generalResponse.msg = "";
        generalResponse.result = t10;
        return generalResponse;
    }

    @NotNull
    public final GeneralResponse<T> getDefaultSuccessResponse(T t10) {
        GeneralResponse<T> generalResponse = new GeneralResponse<>();
        generalResponse.error_code = 0;
        generalResponse.msg = "";
        generalResponse.result = t10;
        return generalResponse;
    }

    @NotNull
    public final TpToolsErrorCode getErrorCode() {
        return TpToolsErrorCode.Companion.fromCode(this.error_code);
    }

    public final int getError_code() {
        return this.error_code;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }

    @Nullable
    public final T getResult() {
        return this.result;
    }

    public final boolean isSuccess() {
        return this.error_code == 0;
    }
}
