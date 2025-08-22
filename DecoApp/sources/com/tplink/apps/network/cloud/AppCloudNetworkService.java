package com.tplink.apps.network.cloud;

import com.tplink.cloud.context.TCAccountBean;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.p;
import mb.c;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b'\u0010%J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0007\u001a\u00020\u0006H\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007J\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007J\n\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0007J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007J\u001a\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 R!\u0010&\u001a\u00020\u00068FX\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010 ¨\u0006)"}, d2 = {"Lcom/tplink/apps/network/cloud/AppCloudNetworkService;", "", "Lcom/tplink/apps/network/cloud/AppCloudNetworkService$a;", "contextProvider", "Lkotlin/d1;", "n", "Lmb/d;", "o", "j", "Lcom/tplink/cloud/context/TCAccountBean;", "accountBean", "", "needRefresh", "e", "", "", "i", "h", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "g", "b", "Lcom/tplink/apps/network/cloud/AppCloudNetworkService$a;", "appCloudContextProvider", "c", "Lmb/d;", "currentAccountContext", "", "d", "Ljava/util/Map;", "accountContextMap", "Lkotlin/p;", "m", "()Lmb/d;", "emptyAccountContext", "f", "k", "getDefaultAccountContext$annotations", "()V", "defaultAccountContext", "<init>", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class AppCloudNetworkService {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final AppCloudNetworkService f43611a = new AppCloudNetworkService();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public static a f43612b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private static d f43613c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Map<String, d> f43614d = new HashMap();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final p f43615e = r.a(AppCloudNetworkService$emptyAccountContext$2.f43618a);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final p f43616f = r.a(AppCloudNetworkService$defaultAccountContext$2.f43617a);

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\t\u001a\u0004\u0018\u00010\bH&J\n\u0010\n\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/AppCloudNetworkService$a;", "", "Lmb/c;", "a", "", "", "d", "b", "Lcom/tplink/cloud/context/TCAccountBean;", "c", "e", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "f", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        @Nullable
        c a();

        @Nullable
        String b();

        @Nullable
        TCAccountBean c();

        @NotNull
        List<String> d();

        @Nullable
        TCAccountBean e();

        @Nullable
        com.tplink.apps.network.cloud.basic.repo.a f(@NotNull d dVar);
    }

    private AppCloudNetworkService() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: mb.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: mb.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: java.util.HashMap} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: mb.c} */
    /* JADX WARNING: type inference failed for: r3v1 */
    /* JADX WARNING: type inference failed for: r3v2, types: [java.util.Map] */
    /* JADX WARNING: type inference failed for: r3v13 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final mb.d b(com.tplink.cloud.context.TCAccountBean r7, boolean r8) {
        /*
            r6 = this;
            com.tplink.apps.network.cloud.AppCloudNetworkService$a r0 = f43612b
            if (r0 == 0) goto L_0x008b
            java.util.Map<java.lang.String, mb.d> r0 = f43614d
            java.lang.String r1 = r7.getCloudUserName()
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r2 = ""
            r3 = 0
            if (r1 != 0) goto L_0x002e
            mb.d r1 = new mb.d
            com.tplink.apps.network.cloud.AppCloudNetworkService$a r8 = f43612b
            if (r8 == 0) goto L_0x001d
            mb.c r3 = r8.a()
        L_0x001d:
            r1.<init>(r7, r3)
            f43613c = r1
            java.lang.String r7 = r7.getCloudUserName()
            if (r7 != 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r2 = r7
        L_0x002a:
            r0.put(r2, r1)
            goto L_0x0088
        L_0x002e:
            if (r8 == 0) goto L_0x0038
            r8 = r1
            mb.d r8 = (mb.d) r8
            r8.k(r7)
            f43613c = r8
        L_0x0038:
            com.tplink.apps.network.cloud.AppCloudNetworkService$a r7 = f43612b
            if (r7 == 0) goto L_0x0046
            mb.c r7 = r7.a()
            if (r7 == 0) goto L_0x0046
            java.util.Map r3 = r7.j()
        L_0x0046:
            if (r3 != 0) goto L_0x004d
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L_0x004d:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.util.Set r8 = r3.keySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x005a:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x0082
            java.lang.Object r0 = r8.next()
            java.lang.String r0 = (java.lang.String) r0
            r3 = r1
            mb.d r3 = (mb.d) r3
            java.util.Map r3 = r3.e()
            boolean r3 = r3.containsKey(r0)
            if (r3 != 0) goto L_0x005a
            android.util.Pair r3 = new android.util.Pair
            r4 = 0
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r3.<init>(r2, r4)
            r7.put(r0, r3)
            goto L_0x005a
        L_0x0082:
            r8 = r1
            mb.d r8 = (mb.d) r8
            r8.l(r7)
        L_0x0088:
            mb.d r1 = (mb.d) r1
            return r1
        L_0x008b:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "appCloudContextProvider must be inited"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.AppCloudNetworkService.b(com.tplink.cloud.context.TCAccountBean, boolean):mb.d");
    }

    static /* synthetic */ d c(AppCloudNetworkService appCloudNetworkService, TCAccountBean tCAccountBean, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return appCloudNetworkService.b(tCAccountBean, z10);
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final d d(@NotNull TCAccountBean tCAccountBean) {
        f0.p(tCAccountBean, "accountBean");
        return f(tCAccountBean, false, 2, (Object) null);
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final d e(@NotNull TCAccountBean tCAccountBean, boolean z10) {
        f0.p(tCAccountBean, "accountBean");
        return f43611a.b(tCAccountBean, z10);
    }

    public static /* synthetic */ d f(TCAccountBean tCAccountBean, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return e(tCAccountBean, z10);
    }

    @JvmStatic
    @Nullable
    public static final com.tplink.apps.network.cloud.basic.repo.a g() {
        a aVar = f43612b;
        if (aVar != null) {
            return aVar.f(o());
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final String h() {
        a aVar = f43612b;
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.d();
     */
    @kotlin.jvm.JvmStatic
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List<java.lang.String> i() {
        /*
            com.tplink.apps.network.cloud.AppCloudNetworkService$a r0 = f43612b
            if (r0 == 0) goto L_0x000a
            java.util.List r0 = r0.d()
            if (r0 != 0) goto L_0x000f
        L_0x000a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x000f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.AppCloudNetworkService.i():java.util.List");
    }

    @JvmStatic
    @Nullable
    public static final d j() {
        return f43613c;
    }

    @NotNull
    public static final d k() {
        return (d) f43616f.getValue();
    }

    @JvmStatic
    public static /* synthetic */ void l() {
    }

    private final d m() {
        return (d) f43615e.getValue();
    }

    @JvmStatic
    public static final void n(@NotNull a aVar) {
        f0.p(aVar, "contextProvider");
        f43612b = aVar;
        TCAccountBean e10 = aVar.e();
        if (e10 != null) {
            f(e10, false, 2, (Object) null);
        }
    }

    @JvmStatic
    @NotNull
    public static final d o() {
        d dVar = f43613c;
        return dVar == null ? f43611a.m() : dVar;
    }
}
