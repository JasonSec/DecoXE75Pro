package com.tplink.lib.networktoolsbox.common.repository;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.cloud.bean.tool.params.IpLocationParams;
import com.tplink.cloud.bean.tool.params.LookupMacVendorParams;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import com.tplink.cloud.bean.tool.result.IpLocationResult;
import com.tplink.cloud.bean.tool.result.LookupMacVendorResult;
import com.tplink.cloud.repository.e;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import lb.l;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.a;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u00062\u0006\u0010\u000b\u001a\u00020\nJ \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00070\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000eJ1\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\u0018R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#\u0002\u0004\n\u0002\b\u0019¨\u0006("}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "Lcom/tplink/cloud/repository/e;", "Lcom/tplink/lib/networktoolsbox/common/repository/Repository;", "Lorg/koin/core/a;", "Lkotlin/d1;", "clear", "Lio/reactivex/z;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/tool/result/ConnectionIpInfoResult;", "getCurrentConnectionIpInfo", "", "ip", "Lcom/tplink/cloud/bean/tool/result/IpLocationResult;", "getIpLocation", "", "ouis", "Lcom/tplink/cloud/bean/tool/result/LookupMacVendorResult;", "lookupMacVendorCloud", "Ljava/util/ArrayList;", "Lcom/tplink/cloud/bean/tool/MacVendorBean;", "Lkotlin/collections/ArrayList;", "lookupMacVendorLocal", "(Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "fileName", "Landroid/content/Context;", "context", "readFromAssets", "Llb/l;", "networkToolApi", "Llb/l;", "connectionIpInfo", "Lcom/tplink/cloud/bean/tool/result/ConnectionIpInfoResult;", "getConnectionIpInfo", "()Lcom/tplink/cloud/bean/tool/result/ConnectionIpInfoResult;", "setConnectionIpInfo", "(Lcom/tplink/cloud/bean/tool/result/ConnectionIpInfoResult;)V", "Lmb/d;", "accountContext", "<init>", "(Lmb/d;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class CloudRepository extends e implements Repository, a {
    @Nullable
    private ConnectionIpInfoResult connectionIpInfo;
    @NotNull
    private final l networkToolApi;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CloudRepository(@NotNull d dVar) {
        super(dVar);
        f0.p(dVar, "accountContext");
        Object m10 = dVar.h().m(l.class);
        f0.o(m10, "accountContext.cloudClie…tworkToolApi::class.java)");
        this.networkToolApi = (l) m10;
    }

    public void clear() {
        this.connectionIpInfo = null;
    }

    @Nullable
    public final ConnectionIpInfoResult getConnectionIpInfo() {
        return this.connectionIpInfo;
    }

    @NotNull
    public final z<CloudResult<ConnectionIpInfoResult>> getCurrentConnectionIpInfo() {
        z<CloudResult<ConnectionIpInfoResult>> subscribeOn = this.networkToolApi.b(this.mAccountContext.i().m()).subscribeOn(b.d());
        f0.o(subscribeOn, "networkToolApi.getCurren…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public final z<CloudResult<IpLocationResult>> getIpLocation(@NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<CloudResult<IpLocationResult>> subscribeOn = this.networkToolApi.c(this.mAccountContext.i().m(), new IpLocationParams(str)).subscribeOn(b.d());
        f0.o(subscribeOn, "networkToolApi.getIpLoca…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public Koin getKoin() {
        return a.C0728a.a(this);
    }

    @NotNull
    public final z<CloudResult<LookupMacVendorResult>> lookupMacVendorCloud(@NotNull List<String> list) {
        f0.p(list, "ouis");
        z<CloudResult<LookupMacVendorResult>> subscribeOn = this.networkToolApi.a(this.mAccountContext.i().m(), new LookupMacVendorParams(list)).subscribeOn(b.d());
        f0.o(subscribeOn, "networkToolApi.lookupMac…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @Nullable
    public final Object lookupMacVendorLocal(@NotNull List<String> list, @NotNull c<? super ArrayList<MacVendorBean>> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new CloudRepository$lookupMacVendorLocal$2(this, list, (c<? super CloudRepository$lookupMacVendorLocal$2>) null), cVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x005e A[SYNTHETIC, Splitter:B:32:0x005e] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0063 A[Catch:{ IOException -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0068 A[Catch:{ IOException -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0074 A[SYNTHETIC, Splitter:B:43:0x0074] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x007c A[Catch:{ IOException -> 0x0078 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0081 A[Catch:{ IOException -> 0x0078 }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String readFromAssets(@org.jetbrains.annotations.Nullable java.lang.String r5, @org.jetbrains.annotations.NotNull android.content.Context r6) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            android.content.res.Resources r6 = r6.getResources()     // Catch:{ Exception -> 0x0054, all -> 0x0050 }
            android.content.res.AssetManager r6 = r6.getAssets()     // Catch:{ Exception -> 0x0054, all -> 0x0050 }
            kotlin.jvm.internal.f0.m(r5)     // Catch:{ Exception -> 0x0054, all -> 0x0050 }
            java.io.InputStream r5 = r6.open(r5)     // Catch:{ Exception -> 0x0054, all -> 0x0050 }
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x004b, all -> 0x0048 }
            r6.<init>(r5)     // Catch:{ Exception -> 0x004b, all -> 0x0048 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0043, all -> 0x0041 }
            r2.<init>(r6)     // Catch:{ Exception -> 0x0043, all -> 0x0041 }
        L_0x0024:
            java.lang.String r1 = r2.readLine()     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x002e
            r0.append(r1)     // Catch:{ Exception -> 0x003f }
            goto L_0x0024
        L_0x002e:
            r2.close()     // Catch:{ IOException -> 0x003a }
            r6.close()     // Catch:{ IOException -> 0x003a }
            if (r5 == 0) goto L_0x006b
            r5.close()     // Catch:{ IOException -> 0x003a }
            goto L_0x006b
        L_0x003a:
            r5 = move-exception
            r5.printStackTrace()
            goto L_0x006b
        L_0x003f:
            r1 = move-exception
            goto L_0x0059
        L_0x0041:
            r0 = move-exception
            goto L_0x0072
        L_0x0043:
            r2 = move-exception
            r3 = r2
            r2 = r1
            r1 = r3
            goto L_0x0059
        L_0x0048:
            r0 = move-exception
            r6 = r1
            goto L_0x0072
        L_0x004b:
            r6 = move-exception
            r2 = r1
            r1 = r6
            r6 = r2
            goto L_0x0059
        L_0x0050:
            r0 = move-exception
            r5 = r1
            r6 = r5
            goto L_0x0072
        L_0x0054:
            r5 = move-exception
            r6 = r1
            r2 = r6
            r1 = r5
            r5 = r2
        L_0x0059:
            r1.printStackTrace()     // Catch:{ all -> 0x0070 }
            if (r2 == 0) goto L_0x0061
            r2.close()     // Catch:{ IOException -> 0x003a }
        L_0x0061:
            if (r6 == 0) goto L_0x0066
            r6.close()     // Catch:{ IOException -> 0x003a }
        L_0x0066:
            if (r5 == 0) goto L_0x006b
            r5.close()     // Catch:{ IOException -> 0x003a }
        L_0x006b:
            java.lang.String r5 = r0.toString()
            return r5
        L_0x0070:
            r0 = move-exception
            r1 = r2
        L_0x0072:
            if (r1 == 0) goto L_0x007a
            r1.close()     // Catch:{ IOException -> 0x0078 }
            goto L_0x007a
        L_0x0078:
            r5 = move-exception
            goto L_0x0085
        L_0x007a:
            if (r6 == 0) goto L_0x007f
            r6.close()     // Catch:{ IOException -> 0x0078 }
        L_0x007f:
            if (r5 == 0) goto L_0x0088
            r5.close()     // Catch:{ IOException -> 0x0078 }
            goto L_0x0088
        L_0x0085:
            r5.printStackTrace()
        L_0x0088:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.repository.CloudRepository.readFromAssets(java.lang.String, android.content.Context):java.lang.String");
    }

    public final void setConnectionIpInfo(@Nullable ConnectionIpInfoResult connectionIpInfoResult) {
        this.connectionIpInfo = connectionIpInfoResult;
    }
}
