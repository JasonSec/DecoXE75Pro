package com.tplink.libtpnetwork.vpn.api;

import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnAccessTokenResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnCountryListResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerParams;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnUserInfoResult;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015J@\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0002H'J\u001e\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\b2\b\b\u0001\u0010\u000b\u001a\u00020\u0002H'J(\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f0\b2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u0002H'J(\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\f0\b2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0012H'¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/api/c;", "", "", "grantType", "clientId", "redirectUri", "codeVerifier", "code", "Lio/reactivex/z;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnAccessTokenResult;", "b", "token", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnUserInfoResult;", "c", "uuid", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnCountryListResult;", "d", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerParams;", "params", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerResult;", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public interface c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f57022a = a.f57025a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f57023b = "https://auth.purevpn.com";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f57024c = " https://affiliate.dialertoserver.com";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/api/c$a;", "", "", "b", "Ljava/lang/String;", "BASE_AUTH_URL", "c", "BASE_URL", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f57025a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f57026b = "https://auth.purevpn.com";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f57027c = " https://affiliate.dialertoserver.com";

        private a() {
        }
    }

    @NotNull
    @POST(" https://affiliate.dialertoserver.com/api/affiliate/servers")
    @Headers({"query-params-required:false"})
    z<PureVpnResult<PureVpnServerResult>> a(@NotNull @Header("Authorization") String str, @NotNull @Body PureVpnServerParams pureVpnServerParams);

    @NotNull
    @POST("https://auth.purevpn.com/oauth2/token")
    @Headers({"Content-Type:application/x-www-form-urlencoded", "query-params-required:false"})
    z<PureVpnAccessTokenResult> b(@NotNull @Query("grant_type") String str, @NotNull @Query("client_id") String str2, @NotNull @Query("redirect_uri") String str3, @NotNull @Query("code_verifier") String str4, @NotNull @Query("code") String str5);

    @NotNull
    @GET(" https://affiliate.dialertoserver.com/api/affiliate/userinfo")
    @Headers({"Content-Type:application/x-www-form-urlencoded", "query-params-required:false"})
    z<PureVpnResult<PureVpnUserInfoResult>> c(@NotNull @Header("Authorization") String str);

    @NotNull
    @GET(" https://affiliate.dialertoserver.com/api/affiliate/countries")
    @Headers({"query-params-required:false"})
    z<PureVpnResult<PureVpnCountryListResult>> d(@NotNull @Header("Authorization") String str, @NotNull @Query("uuid") String str2);
}
