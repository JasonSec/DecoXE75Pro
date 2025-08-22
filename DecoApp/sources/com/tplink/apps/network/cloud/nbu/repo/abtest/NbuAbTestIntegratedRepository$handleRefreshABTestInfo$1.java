package com.tplink.apps.network.cloud.nbu.repo.abtest;

import android.text.TextUtils;
import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import com.tplink.nbu.bean.abtest.AbTestResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "it", "Lcom/tplink/nbu/bean/abtest/AbTestResult;", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lcom/tplink/nbu/bean/abtest/AbTestResult;"}, k = 3, mv = {1, 7, 1})
final class NbuAbTestIntegratedRepository$handleRefreshABTestInfo$1 extends Lambda implements l<String, AbTestResult<AbTestInfoResult>> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuAbTestIntegratedRepository$handleRefreshABTestInfo$1 f43845a = new NbuAbTestIntegratedRepository$handleRefreshABTestInfo$1();

    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/tplink/apps/network/cloud/nbu/repo/abtest/NbuAbTestIntegratedRepository$handleRefreshABTestInfo$1$a", "Lcom/google/gson/reflect/a;", "Lcom/tplink/nbu/bean/abtest/AbTestResult;", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.google.gson.reflect.a<AbTestResult<AbTestInfoResult>> {
        a() {
        }
    }

    NbuAbTestIntegratedRepository$handleRefreshABTestInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final AbTestResult<AbTestInfoResult> invoke(@NotNull String str) {
        f0.p(str, "it");
        if (TextUtils.isEmpty(str)) {
            AbTestResult<AbTestInfoResult> abTestResult = new AbTestResult<>();
            abTestResult.setErrorCode(0);
            return abTestResult;
        }
        Object o10 = b.a().o(str, new a().getType());
        f0.o(o10, "{\n                    Gs…      )\n                }");
        return (AbTestResult) o10;
    }
}
