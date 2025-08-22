package com.tplink.libtpnetwork.vpn.api;

import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVPNTokenResult;
import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVpnCountryResult;
import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVpnServerResult;
import io.reactivex.z;
import java.util.List;
import okhttp3.e0;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.s;

public interface b {

    /* renamed from: a  reason: collision with root package name */
    public static final String f57021a = "https://api.nordvpn.com";

    @GET("https://api.nordvpn.com/v1/servers")
    @Headers({"query-params-required:false"})
    z<List<NordVpnServerResult>> a(@Query("filters[servers_technologies][pivot][status]") String str, @Query("filters[servers_technologies][id]") int i10, @Query("filters[country_id]") long j10, @Query("filters[country_city_id]") long j11);

    @GET("https://api.nordvpn.com/v1/users/services/credentials")
    @Headers({"query-params-required:false"})
    z<NordVPNTokenResult> b(@Header("Authorization") String str);

    @GET("https://api.nordvpn.com/v1/servers/{server_id}/technologies/35/configurations")
    @Headers({"query-params-required:false"})
    z<s<e0>> c(@Header("Authorization") String str, @Path("server_id") long j10);

    @GET("https://api.nordvpn.com/v1/servers/countries")
    @Headers({"query-params-required:false"})
    z<List<NordVpnCountryResult>> d();
}
