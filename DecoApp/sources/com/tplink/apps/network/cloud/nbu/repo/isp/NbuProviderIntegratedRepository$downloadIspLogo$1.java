package com.tplink.apps.network.cloud.nbu.repo.isp;

import ga.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lga/a;", "it", "", "a", "(Lga/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class NbuProviderIntegratedRepository$downloadIspLogo$1 extends Lambda implements l<a, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuProviderIntegratedRepository$downloadIspLogo$1 f44005a = new NbuProviderIntegratedRepository$downloadIspLogo$1();

    NbuProviderIntegratedRepository$downloadIspLogo$1() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull a aVar) {
        f0.p(aVar, "it");
        return Boolean.valueOf((System.currentTimeMillis() / ((long) 1000)) - aVar.j() > 86400);
    }
}
