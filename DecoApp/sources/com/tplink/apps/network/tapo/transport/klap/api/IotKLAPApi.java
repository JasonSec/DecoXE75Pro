package com.tplink.apps.network.tapo.transport.klap.api;

import io.reactivex.a;
import io.reactivex.z;
import kotlin.Metadata;
import okhttp3.c0;
import okhttp3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'J\u0014\u0010\t\u001a\u00020\b2\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002H'J$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u000b\u001a\u00020\n2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/tapo/transport/klap/api/IotKLAPApi;", "", "Lokhttp3/c0;", "requestBody", "Lio/reactivex/z;", "Lokhttp3/e0;", "klapHandshake1", "appConfirm", "Lio/reactivex/a;", "klapHandshake2", "", "seq", "klapRequest", "tapo_release"}, k = 1, mv = {1, 7, 1})
public interface IotKLAPApi {
    @NotNull
    @POST("app/handshake1")
    z<e0> klapHandshake1(@Body @Nullable c0 c0Var);

    @NotNull
    @POST("app/handshake2")
    a klapHandshake2(@Body @Nullable c0 c0Var);

    @NotNull
    @POST("app/request")
    z<e0> klapRequest(@Query("seq") int i10, @Body @Nullable c0 c0Var);
}
