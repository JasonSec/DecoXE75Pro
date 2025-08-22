package com.tplink.apps.data.iot.onboarding.repository;

import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "t", "", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$1 extends Lambda implements l<Throwable, List<? extends byte[]>> {

    /* renamed from: a  reason: collision with root package name */
    public static final AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$1 f28485a = new AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$1();

    AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<byte[]> invoke(@NotNull Throwable th2) {
        f0.p(th2, "t");
        String T = AbstractIoTMatterConnectRepository.f28467n;
        a.g(T, "requestPAAList fail : " + th2);
        return new ArrayList();
    }
}
