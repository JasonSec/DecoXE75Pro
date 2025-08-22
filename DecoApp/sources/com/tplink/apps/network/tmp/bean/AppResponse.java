package com.tplink.apps.network.tmp.bean;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.apps.network.tmp.w;
import com.tplink.apps.network.tmp.y;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tpresourceupdate.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pd.a;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B5\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0018\u0012\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\b\u0010\u0004\u001a\u00020\u0003H\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0011\u0010$\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0013\u0010+\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/tplink/apps/network/tmp/bean/AppResponse;", "T", "", "", "toString", "Lcom/tplink/apps/network/tmp/y;", "cmd", "Lcom/tplink/apps/network/tmp/y;", "getCmd", "()Lcom/tplink/apps/network/tmp/y;", "", "cmdID", "Ljava/lang/Long;", "getCmdID", "()Ljava/lang/Long;", "", "errCode", "I", "getErrCode", "()I", "errMsg", "Ljava/lang/String;", "getErrMsg", "()Ljava/lang/String;", "Lcom/tplink/apps/network/tmp/bean/TMPResult;", "tmpResult", "Lcom/tplink/apps/network/tmp/bean/TMPResult;", "getTmpResult", "()Lcom/tplink/apps/network/tmp/bean/TMPResult;", "responseTimeMils", "J", "getResponseTimeMils", "()J", "", "getOpCode", "()S", "opCode", "Lcom/google/gson/i;", "getJsonElement", "()Lcom/google/gson/i;", "jsonElement", "getResult", "()Ljava/lang/Object;", "result", "", "throwable", "<init>", "(Lcom/tplink/apps/network/tmp/y;Ljava/lang/Long;Lcom/tplink/apps/network/tmp/bean/TMPResult;Ljava/lang/Throwable;)V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class AppResponse<T> {
    @Nullable
    private final y cmd;
    @Nullable
    private final Long cmdID;
    private final int errCode;
    @Nullable
    private final String errMsg;
    private final long responseTimeMils = System.currentTimeMillis();
    @Nullable
    private final TMPResult<T> tmpResult;

    public AppResponse(@Nullable y yVar, @Nullable Long l10, @Nullable TMPResult<T> tMPResult, @Nullable Throwable th2) {
        String msg;
        this.cmd = yVar;
        this.cmdID = l10;
        if (tMPResult != null) {
            this.tmpResult = tMPResult;
            this.errCode = tMPResult.getErrorCode();
            msg = tMPResult.getMsg();
        } else {
            String str = null;
            if (th2 instanceof TPGeneralNetworkException) {
                this.tmpResult = null;
                TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
                this.errCode = tPGeneralNetworkException.getErrCode();
                msg = tPGeneralNetworkException.getErrMsg();
            } else {
                boolean z10 = th2 instanceof TMPException;
                this.tmpResult = null;
                if (z10) {
                    TMPException tMPException = (TMPException) th2;
                    this.errCode = tMPException.getErrCode();
                    msg = tMPException.getMsg();
                } else {
                    this.errCode = -1;
                    this.errMsg = th2 != null ? th2.getMessage() : str;
                    return;
                }
            }
        }
        this.errMsg = msg;
    }

    @Nullable
    public final y getCmd() {
        return this.cmd;
    }

    @Nullable
    public final Long getCmdID() {
        return this.cmdID;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    @Nullable
    public final String getErrMsg() {
        return this.errMsg;
    }

    @NotNull
    public final i getJsonElement() {
        k kVar = new k();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toHexString(getOpCode()));
        sb2.append('(');
        y yVar = this.cmd;
        sb2.append(yVar != null ? yVar.a() : null);
        sb2.append(')');
        kVar.W("opCode", sb2.toString());
        kVar.V(b.J, Integer.valueOf(this.errCode));
        kVar.W("errMsg", this.errMsg);
        kVar.Q("TMPResult", w.a().G(this.tmpResult));
        kVar.V("cmdID", this.cmdID);
        kVar.W("cmd response time", a.q(this.responseTimeMils));
        return kVar;
    }

    public final short getOpCode() {
        y yVar = this.cmd;
        if (yVar != null) {
            return yVar.l();
        }
        return 0;
    }

    public final long getResponseTimeMils() {
        return this.responseTimeMils;
    }

    @Nullable
    public final T getResult() {
        TMPResult<T> tMPResult = this.tmpResult;
        if (tMPResult != null) {
            return tMPResult.getResult();
        }
        return null;
    }

    @Nullable
    public final TMPResult<T> getTmpResult() {
        return this.tmpResult;
    }

    @NotNull
    public String toString() {
        String iVar = getJsonElement().toString();
        f0.o(iVar, "jsonElement.toString()");
        return iVar;
    }
}
