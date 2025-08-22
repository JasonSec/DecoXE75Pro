package com.tplink.apps.network.kasa.base.client.klap;

import io.reactivex.z;
import okhttp3.c0;
import okhttp3.e0;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.s;

public interface n {
    @POST("/app/request")
    z<s<e0>> a(@Query("seq") int i10, @Body c0 c0Var, @Header("Cookie") String str);

    @POST("/app/handshake1")
    z<s<e0>> b(@Body c0 c0Var);

    @POST("/app/handshake2")
    z<s<e0>> c(@Body c0 c0Var, @Header("Cookie") String str);
}
