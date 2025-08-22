package com.tplink.apps.network.tapo.transport.http.api;

import com.tplink.apps.network.tapo.TPIoTRequest;
import com.tplink.apps.network.tapo.transport.http.bean.handshake.HandShakeResponse;
import com.tplink.apps.network.tapo.transport.http.bean.secure.SecurePassThroughRequest;
import com.tplink.apps.network.tapo.transport.http.bean.secure.SecurePassThroughResponse;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IoTHttpApi {
    @POST("app")
    z<HandShakeResponse> handShake(@Body TPIoTRequest tPIoTRequest);

    @POST("app")
    z<SecurePassThroughResponse> login(@Body SecurePassThroughRequest securePassThroughRequest);

    @POST("app")
    z<SecurePassThroughResponse> securePassThrough(@Query("token") String str, @Body SecurePassThroughRequest securePassThroughRequest);
}
