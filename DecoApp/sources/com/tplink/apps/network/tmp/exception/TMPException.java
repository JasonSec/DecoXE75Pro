package com.tplink.apps.network.tmp.exception;

import com.tplink.cloud.define.CloudException;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u00132\u00060\u0001j\u0002`\u0002:\u0001\u0014B5\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0007R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/network/tmp/exception/TMPException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", "cmd", "I", "getCmd", "()I", "errCode", "getErrCode", "", "msg", "Ljava/lang/String;", "getMsg", "()Ljava/lang/String;", "detail", "getDetail", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "Companion", "a", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class TMPException extends RuntimeException {
    @NotNull
    public static final a Companion = new a((u) null);
    public static final int ERR_CMD_COMMAND_CANCEL = 1010;
    public static final int TMP_ERROR_COMMON_FAIL = 1;
    public static final int TMP_ERROR_COMMON_FAIL_COMPAT = -1;
    public static final int TMP_ERROR_SUCCESS = 0;
    private final int cmd;
    @Nullable
    private final String detail;
    private final int errCode;
    @Nullable
    private final String msg;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R\u0014\u0010\b\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/network/tmp/exception/TMPException$a;", "", "", "t", "", "a", "b", "", "ERR_CMD_COMMAND_CANCEL", "I", "TMP_ERROR_COMMON_FAIL", "TMP_ERROR_COMMON_FAIL_COMPAT", "TMP_ERROR_SUCCESS", "<init>", "()V", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        public final boolean a(@Nullable Throwable th2) {
            return (th2 instanceof TMPException) && 1010 == ((TMPException) th2).getErrCode();
        }

        @JvmStatic
        public final boolean b(@Nullable Throwable th2) {
            if (!((th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20651)) {
                return (th2 instanceof TPGeneralNetworkException) && ((TPGeneralNetworkException) th2).isConnectionException();
            }
            return true;
        }
    }

    @JvmOverloads
    public TMPException() {
        this(0, 0, (String) null, (String) null, 15, (u) null);
    }

    @JvmOverloads
    public TMPException(int i10) {
        this(i10, 0, (String) null, (String) null, 14, (u) null);
    }

    @JvmOverloads
    public TMPException(int i10, int i11) {
        this(i10, i11, (String) null, (String) null, 12, (u) null);
    }

    @JvmOverloads
    public TMPException(int i10, int i11, @Nullable String str) {
        this(i10, i11, str, (String) null, 8, (u) null);
    }

    @JvmOverloads
    public TMPException(int i10, int i11, @Nullable String str, @Nullable String str2) {
        super(str);
        this.cmd = i10;
        this.errCode = i11;
        this.msg = str;
        this.detail = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TMPException(int i10, int i11, String str, String str2, int i12, u uVar) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2);
    }

    @JvmStatic
    public static final boolean isCancelException(@Nullable Throwable th2) {
        return Companion.a(th2);
    }

    @JvmStatic
    public static final boolean isClientException(@Nullable Throwable th2) {
        return Companion.b(th2);
    }

    public final int getCmd() {
        return this.cmd;
    }

    @Nullable
    public final String getDetail() {
        return this.detail;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }
}
