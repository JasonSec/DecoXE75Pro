package com.tplink.libtpnetwork.vpn.api;

import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginParams;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginResult;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkOpenVPNResult;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkPublicKeyRegisterParams;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkPublicKeyRegisterResult;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkServerBean;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurkSharkMfaParams;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface d {

    /* renamed from: a  reason: collision with root package name */
    public static final String f57028a = "https://api.surfshark.com";

    @POST("https://api.surfshark.com/v1/auth/activate")
    @Headers({"User-Agent:RouterTPLink/1", "x-device-brand:TP-Link", "query-params-required:false"})
    a a(@Header("x-device-model") String str, @Header("x-device-id") String str2, @Header("Authorization") String str3, @Body SurkSharkMfaParams surkSharkMfaParams);

    @POST("https://api.surfshark.com/v1/auth/login")
    @Headers({"User-Agent:RouterTPLink/1", "x-device-brand:TP-Link", "query-params-required:false"})
    z<SurfSharkAccountLoginResult> b(@Header("x-device-model") String str, @Header("x-device-id") String str2, @Body SurfSharkAccountLoginParams surfSharkAccountLoginParams);

    @POST("https://api.surfshark.com/v1/account/users/public-keys")
    @Headers({"User-Agent:RouterTPLink/1", "x-device-brand:TP-Link", "query-params-required:false"})
    z<SurfSharkPublicKeyRegisterResult> c(@Header("x-device-model") String str, @Header("x-device-id") String str2, @Header("Authorization") String str3, @Body SurfSharkPublicKeyRegisterParams surfSharkPublicKeyRegisterParams);

    @GET("https://api.surfshark.com/v1/account/users/me")
    @Headers({"User-Agent:RouterTPLink/1", "x-device-brand:TP-Link", "query-params-required:false"})
    z<SurfSharkOpenVPNResult> d(@Header("x-device-model") String str, @Header("x-device-id") String str2, @Header("Authorization") String str3);

    @GET("https://api.surfshark.com/v4/server/clusters/generic")
    @Headers({"User-Agent:RouterTPLink/1", "x-device-brand:TP-Link", "query-params-required:false"})
    z<List<SurfSharkServerBean>> e(@Header("x-device-model") String str, @Header("x-device-id") String str2);
}
