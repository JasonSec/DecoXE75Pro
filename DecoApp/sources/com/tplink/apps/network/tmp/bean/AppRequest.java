package com.tplink.apps.network.tmp.bean;

import com.google.gson.Gson;
import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.network.tmp.w;
import com.tplink.apps.network.tmp.y;
import com.tplink.tmp.client.g;
import com.tplink.tmp.client.h;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.a;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00028\u0000\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b/\u00100J\u0006\u0010\u0004\u001a\u00020\u0003J(\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007J-\u0010\r\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR$\u0010\"\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001a8\u0006@BX\u000e¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0011\u0010&\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010.\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/apps/network/tmp/bean/AppRequest;", "T", "", "Lcom/tplink/tmp/client/g;", "buildTMPRequest", "Lcom/tplink/tmp/client/h;", "response", "Ljava/lang/Class;", "clazz", "Lcom/tplink/apps/network/tmp/bean/TMPResult;", "buildTMPResult", "", "payload", "buildPayloadResult", "([BLjava/lang/Class;)Ljava/lang/Object;", "", "toString", "Lcom/tplink/apps/network/tmp/y;", "cmd", "Lcom/tplink/apps/network/tmp/y;", "getCmd", "()Lcom/tplink/apps/network/tmp/y;", "params", "Ljava/lang/Object;", "getParams", "()Ljava/lang/Object;", "", "cmdID", "J", "getCmdID", "()J", "cmdTimeMils", "getCmdTimeMils", "<set-?>", "requestTimeMills", "getRequestTimeMills", "getCmdParamsMd5", "()Ljava/lang/String;", "cmdParamsMd5", "", "getOpCode", "()S", "opCode", "Lcom/google/gson/i;", "getJsonElement", "()Lcom/google/gson/i;", "jsonElement", "<init>", "(Lcom/tplink/apps/network/tmp/y;Ljava/lang/Object;JJ)V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class AppRequest<T> {
    @NotNull
    private final y cmd;
    private final long cmdID;
    private final long cmdTimeMils;
    private final T params;
    private long requestTimeMills;

    public AppRequest(@NotNull y yVar, T t10, long j10, long j11) {
        f0.p(yVar, "cmd");
        this.cmd = yVar;
        this.params = t10;
        this.cmdID = j10;
        this.cmdTimeMils = j11;
    }

    @Nullable
    public final <T> T buildPayloadResult(@Nullable byte[] bArr, @NotNull Class<T> cls) {
        f0.p(cls, "clazz");
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return null;
        }
        return this.cmd.e() ? w.b().c(bArr, cls) : w.a().n(new String(bArr, d.f92868b), cls);
    }

    @NotNull
    public final g buildTMPRequest() {
        T t10;
        byte[] bArr = null;
        if (this.cmd.k()) {
            t10 = new TMPParams((Object) null, (Long) null, 3, (u) null);
            this.requestTimeMills = System.currentTimeMillis();
            t10.setParams(this.params);
            t10.setConfigVersion(Long.valueOf(this.requestTimeMills));
        } else {
            t10 = this.params;
        }
        if (this.cmd.e()) {
            short opCode = getOpCode();
            if (t10 != null) {
                bArr = w.b().g(t10);
            }
            return new g(opCode, bArr, this.cmd.j());
        }
        short opCode2 = getOpCode();
        String z10 = w.a().z(t10);
        f0.o(z10, "UNIFIED_GSON.toJson(payload)");
        byte[] bytes = z10.getBytes(d.f92868b);
        f0.o(bytes, "this as java.lang.String).getBytes(charset)");
        return new g(opCode2, bytes, this.cmd.j());
    }

    @NotNull
    public final <T> TMPResult<T> buildTMPResult(@NotNull h hVar, @NotNull Class<T> cls) {
        T t10;
        f0.p(hVar, "response");
        f0.p(cls, "clazz");
        T t11 = null;
        if (this.cmd.k()) {
            Class[] clsArr = {cls};
            Class cls2 = TMPResult.class;
            a aVar = new a(cls2, (Type[]) clsArr, (Type) null);
            if (this.cmd.e()) {
                byte[] c10 = hVar.c();
                if (c10 != null) {
                    t10 = w.b().c(c10, cls2);
                    f0.n(t10, "null cannot be cast to non-null type com.tplink.apps.network.tmp.bean.TMPResult<T of com.tplink.apps.network.tmp.bean.AppRequest.buildTMPResult$lambda$1>");
                }
            } else {
                Gson a10 = w.a();
                byte[] c11 = hVar.c();
                f0.o(c11, "response.payload");
                t10 = a10.o(new String(c11, d.f92868b), aVar);
            }
            t11 = (TMPResult) t10;
        } else {
            T tMPResult = new TMPResult(0, (String) null, (Object) null, 7, (u) null);
            if (this.cmd.e()) {
                byte[] c12 = hVar.c();
                if (c12 != null) {
                    t11 = w.b().c(c12, cls);
                }
            } else {
                Gson a11 = w.a();
                byte[] c13 = hVar.c();
                f0.o(c13, "response.payload");
                t11 = a11.n(new String(c13, d.f92868b), cls);
            }
            tMPResult.setResult(t11);
            t11 = tMPResult;
        }
        return t11 == null ? new TMPResult(0, (String) null, (Object) null, 7, (u) null) : t11;
    }

    @NotNull
    public final y getCmd() {
        return this.cmd;
    }

    public final long getCmdID() {
        return this.cmdID;
    }

    @NotNull
    public final String getCmdParamsMd5() {
        String r10 = xd.a.r(w.a().z(this.params));
        f0.o(r10, "getMD5String(UNIFIED_GSON.toJson(params))");
        return r10;
    }

    public final long getCmdTimeMils() {
        return this.cmdTimeMils;
    }

    @NotNull
    public final i getJsonElement() {
        k kVar = new k();
        kVar.W("opCode", Integer.toHexString(getOpCode()) + '(' + this.cmd.a() + ')');
        kVar.Q("params", w.a().G(this.params));
        kVar.V("config_version", Long.valueOf(this.requestTimeMills));
        kVar.V("cmdID", Long.valueOf(this.cmdID));
        kVar.W("cmd start time", pd.a.q(this.cmdTimeMils));
        return kVar;
    }

    public final short getOpCode() {
        return this.cmd.l();
    }

    public final T getParams() {
        return this.params;
    }

    public final long getRequestTimeMills() {
        return this.requestTimeMills;
    }

    @NotNull
    public String toString() {
        String iVar = getJsonElement().toString();
        f0.o(iVar, "jsonElement.toString()");
        return iVar;
    }
}
