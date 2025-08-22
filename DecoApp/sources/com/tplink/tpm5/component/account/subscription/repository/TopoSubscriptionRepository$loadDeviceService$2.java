package com.tplink.tpm5.component.account.subscription.repository;

import com.tplink.apps.data.subscription.model.SubscriptionException;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class TopoSubscriptionRepository$loadDeviceService$2 extends Lambda implements l<Throwable, g> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoSubscriptionRepository$loadDeviceService$2 f59039a = new TopoSubscriptionRepository$loadDeviceService$2();

    TopoSubscriptionRepository$loadDeviceService$2() {
        super(1);
    }

    /* renamed from: a */
    public final g invoke(@NotNull Throwable th2) {
        f0.p(th2, "it");
        if (th2 instanceof NetworkConnectException) {
            NetworkConnectException networkConnectException = (NetworkConnectException) th2;
            int errCode = networkConnectException.getErrCode();
            if (errCode == 5) {
                th2 = new SubscriptionException(1001, networkConnectException.getMsg());
            } else if (errCode == 8) {
                th2 = new SubscriptionException(1002, networkConnectException.getMsg());
            } else if (errCode == 9) {
                th2 = new SubscriptionException(1003, networkConnectException.getMsg());
            }
        }
        return a.T(th2);
    }
}
