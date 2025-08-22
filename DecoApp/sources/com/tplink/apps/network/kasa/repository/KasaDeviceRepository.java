package com.tplink.apps.network.kasa.repository;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.protocol.Request;
import com.tplink.apps.network.kasa.base.response.AndroidResponseHandler;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import la.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\f\u001a\u00020\u0006R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/network/kasa/repository/KasaDeviceRepository;", "", "Lcom/tplink/apps/network/kasa/base/protocol/Request;", "request", "Lcom/tplink/apps/network/kasa/base/response/AndroidResponseHandler;", "responseHandler", "Lkotlin/d1;", "b", "(Lcom/tplink/apps/network/kasa/base/protocol/Request;Lcom/tplink/apps/network/kasa/base/response/AndroidResponseHandler;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lio/reactivex/z;", "Lcom/tplink/apps/network/kasa/base/protocol/IOTResponse;", "d", "c", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "a", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "deviceContext", "Lcom/tplink/apps/network/kasa/repository/a;", "Lcom/tplink/apps/network/kasa/repository/a;", "kasaClient", "<init>", "(Lcom/tplink/apps/network/kasa/base/common/DeviceContext;)V", "kasa_release"}, k = 1, mv = {1, 7, 1})
public class KasaDeviceRepository {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final DeviceContext f44248a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final a f44249b;

    public KasaDeviceRepository(@NotNull DeviceContext deviceContext) {
        f0.p(deviceContext, "deviceContext");
        this.f44248a = deviceContext;
        this.f44249b = new a(deviceContext);
    }

    @Nullable
    public final Object b(@Nullable Request request, @Nullable AndroidResponseHandler androidResponseHandler, @NotNull c<? super d1> cVar) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new KasaDeviceRepository$invoke$2(this, request, androidResponseHandler, (c<? super KasaDeviceRepository$invoke$2>) null), cVar);
        return withContext == b.h() ? withContext : d1.f92397a;
    }

    public final void c() {
        if (this.f44248a.isBleSupport() != null) {
            Boolean isBleSupport = this.f44248a.isBleSupport();
            f0.o(isBleSupport, "deviceContext.isBleSupport");
            if (isBleSupport.booleanValue()) {
                String bleAddress = this.f44248a.getBleAddress();
                if (!(bleAddress == null || bleAddress.length() == 0)) {
                    d.b(this.f44248a.getBleAddress());
                }
            }
        }
    }

    @NotNull
    public final z<IOTResponse<?>> d(@Nullable Request request) {
        z<IOTResponse> subscribeOn = this.f44249b.f(request).subscribeOn(b.d());
        f0.o(subscribeOn, "kasaClient.postRequest(r…scribeOn(Schedulers.io())");
        return subscribeOn;
    }
}
