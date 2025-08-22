package com.tplink.apps.network.cloud.basic.repo.app;

import androidx.lifecycle.f0;
import com.tplink.apps.network.cloud.basic.repo.AbstractCloudStoreRepository;
import com.tplink.cloud.bean.update.params.AppVersionsParams;
import com.tplink.cloud.bean.update.result.AppVersionResult;
import com.tplink.cloud.bean.update.result.AppVersionsResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.u;
import lb.d;
import ob.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\u00020\u0001:\u0001'B\u0017\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0002J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006("}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/app/TcAppUpdateIntegratedRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/AbstractCloudStoreRepository;", "Lcom/tplink/cloud/bean/update/result/AppVersionsResult;", "appVersionsResult", "", "versionCode", "Lio/reactivex/z;", "Lcom/tplink/cloud/bean/update/result/AppVersionResult;", "L2", "", "appVersionList", "F2", "verCode", "Lkotlin/d1;", "J2", "", "shown", "K2", "Landroidx/lifecycle/f0;", "G2", "", "appPackageName", "platform", "D2", "b", "Landroidx/lifecycle/f0;", "mNewestAppUpgradeData", "Llb/d;", "kotlin.jvm.PlatformType", "c", "Llb/d;", "mAppUpdateApi", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "d", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class TcAppUpdateIntegratedRepository extends AbstractCloudStoreRepository {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f43716d = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final Comparator<AppVersionResult> f43717e = new a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final String f43718f = "shown_newest_app_upgrade_tip";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f43719g = "shown_newest_app_upgrade_version";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f0<AppVersionResult> f43720b = new f0<>();

    /* renamed from: c  reason: collision with root package name */
    private d f43721c;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\nR.\u0010\u0005\u001a\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00028\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR \u0010\f\u001a\u00020\u000b8\u0006XD¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u0010\u0010\n\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u00020\u000b8\u0006XD¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u0012\u0004\b\u0013\u0010\n\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/app/TcAppUpdateIntegratedRepository$a;", "", "Ljava/util/Comparator;", "Lcom/tplink/cloud/bean/update/result/AppVersionResult;", "kotlin.jvm.PlatformType", "APP_VERSION_COMPARATOR", "Ljava/util/Comparator;", "a", "()Ljava/util/Comparator;", "getAPP_VERSION_COMPARATOR$annotations", "()V", "", "SHOWN_NEWEST_APP_UPGRADE_TIP", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getSHOWN_NEWEST_APP_UPGRADE_TIP$annotations", "SHOWN_NEWEST_APP_UPGRADE_VERSION", "e", "getSHOWN_NEWEST_APP_UPGRADE_VERSION$annotations", "<init>", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void b() {
        }

        @JvmStatic
        public static /* synthetic */ void d() {
        }

        @JvmStatic
        public static /* synthetic */ void f() {
        }

        @NotNull
        public final Comparator<AppVersionResult> a() {
            return TcAppUpdateIntegratedRepository.f43717e;
        }

        @NotNull
        public final String c() {
            return TcAppUpdateIntegratedRepository.f43718f;
        }

        @NotNull
        public final String e() {
            return TcAppUpdateIntegratedRepository.f43719g;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TcAppUpdateIntegratedRepository(@NotNull mb.d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "cloudStore");
        this.f43721c = (d) dVar.h().m(d.class);
    }

    @NotNull
    public static final Comparator<AppVersionResult> C2() {
        return f43716d.a();
    }

    /* access modifiers changed from: private */
    public static final e0 E2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final int F2(List<? extends AppVersionResult> list) {
        int i10 = 0;
        for (AppVersionResult appVersionResult : list) {
            if (appVersionResult.getAppUpdateType() > i10) {
                i10 = appVersionResult.getAppUpdateType();
            }
        }
        return i10;
    }

    @NotNull
    public static final String H2() {
        return f43716d.c();
    }

    @NotNull
    public static final String I2() {
        return f43716d.e();
    }

    /* access modifiers changed from: private */
    public final z<AppVersionResult> L2(AppVersionsResult appVersionsResult, int i10) {
        List<AppVersionResult> appVersions = appVersionsResult.getAppVersions();
        Collections.sort(appVersions, f43717e);
        kotlin.jvm.internal.f0.o(appVersions, "appVersionList");
        if (!appVersions.isEmpty()) {
            AppVersionResult clone = appVersions.get(0).clone();
            kotlin.jvm.internal.f0.o(clone, "appVersionList[0].clone()");
            clone.setAppUpdateType(F2(appVersions));
            int versionCode = clone.getVersionCode();
            Integer num = (Integer) q2(f43719g, 0);
            int intValue = num != null ? num.intValue() : 0;
            Boolean bool = (Boolean) q2(f43718f, Boolean.FALSE);
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            if (versionCode > i10 && versionCode > intValue) {
                K2(false);
                if (clone.getAppUpdateType() > 0) {
                    this.f43720b.n(clone);
                }
                z<AppVersionResult> just = z.just(clone);
                kotlin.jvm.internal.f0.o(just, "just(appVerResult)");
                return just;
            } else if (!booleanValue && clone.getAppUpdateType() > 1) {
                z<AppVersionResult> just2 = z.just(clone);
                kotlin.jvm.internal.f0.o(just2, "just(appVerResult)");
                return just2;
            }
        }
        z<AppVersionResult> empty = z.empty();
        kotlin.jvm.internal.f0.o(empty, "empty()");
        return empty;
    }

    /* access modifiers changed from: private */
    public static final int x2(AppVersionResult appVersionResult, AppVersionResult appVersionResult2) {
        kotlin.jvm.internal.f0.p(appVersionResult, "appVerResult1");
        kotlin.jvm.internal.f0.p(appVersionResult2, "appVerResult2");
        return appVersionResult2.getVersionCode() - appVersionResult.getVersionCode();
    }

    @NotNull
    public final z<AppVersionResult> D2(@Nullable String str, @NotNull String str2, int i10) {
        kotlin.jvm.internal.f0.p(str2, "platform");
        z<R> flatMap = this.f43721c.b(this.mAccountContext.g(), new AppVersionsParams(str, str2, c.a(Locale.getDefault()), i10)).flatMap(new b(new TcAppUpdateIntegratedRepository$getAppVersions$1(this, i10)));
        kotlin.jvm.internal.f0.o(flatMap, "fun getAppVersions(\n    …sionCode)\n        }\n    }");
        return flatMap;
    }

    @NotNull
    public final f0<AppVersionResult> G2() {
        return this.f43720b;
    }

    public final void J2(int i10) {
        K2(true);
        q2(f43719g, Integer.valueOf(i10));
    }

    public final void K2(boolean z10) {
        u2(f43718f, Boolean.valueOf(z10));
    }
}
