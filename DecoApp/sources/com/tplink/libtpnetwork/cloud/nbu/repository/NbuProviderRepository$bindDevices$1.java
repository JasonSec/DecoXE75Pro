package com.tplink.libtpnetwork.cloud.nbu.repository;

import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import sk.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class NbuProviderRepository$bindDevices$1 extends Lambda implements l<Throwable, d1> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuProviderRepository$bindDevices$1 f56104a = new NbuProviderRepository$bindDevices$1();

    NbuProviderRepository$bindDevices$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        if ((th2 instanceof NbuCloudException) && ((NbuCloudException) th2).getStatus() == 401) {
            c.k().i();
        }
    }
}
