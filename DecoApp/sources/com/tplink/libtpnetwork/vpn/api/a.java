package com.tplink.libtpnetwork.vpn.api;

import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishAccountLoginParams;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishAccountLoginResult;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishConfigParams;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishServerResult;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardResult;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\b\u001a\u00020\u0007H'J\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u000bH'¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/api/a;", "", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishAccountLoginParams;", "params", "Lio/reactivex/z;", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishAccountLoginResult;", "a", "", "token", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishServerResult;", "b", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishConfigParams;", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardResult;", "c", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0450a f57017a = C0450a.f57019a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f57018b = "https://api.ipvanish.com";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/api/a$a;", "", "", "b", "Ljava/lang/String;", "BASE_URL", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.libtpnetwork.vpn.api.a$a  reason: collision with other inner class name */
    public static final class C0450a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ C0450a f57019a = new C0450a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f57020b = "https://api.ipvanish.com";

        private C0450a() {
        }
    }

    @NotNull
    @POST("https://api.ipvanish.com/api/v3/login")
    @Headers({"X-API-Version:3.3", "query-params-required:false"})
    z<IPVanishAccountLoginResult> a(@NotNull @Body IPVanishAccountLoginParams iPVanishAccountLoginParams);

    @NotNull
    @GET("https://api.ipvanish.com/api/v3/servers?simple_type=true")
    @Headers({"X-API-Version:3.3", "query-params-required:false"})
    z<IPVanishServerResult> b(@NotNull @Header("Authorization") String str);

    @NotNull
    @POST("https://api.ipvanish.com/api/v3/wireguard")
    @Headers({"X-API-Version:3.3", "query-params-required:false"})
    z<IPVanishWireGuardResult> c(@NotNull @Header("Authorization") String str, @NotNull @Body IPVanishConfigParams iPVanishConfigParams);
}
