package ae;

import com.tplink.nbu.bean.provider.DcmpCommonResult;
import com.tplink.nbu.bean.provider.DeviceBindParams;
import com.tplink.nbu.bean.provider.DeviceBindResult;
import com.tplink.nbu.bean.provider.DeviceBindStatusParams;
import com.tplink.nbu.bean.provider.DeviceBindStatusResult;
import com.tplink.nbu.bean.provider.IspContactInfoResult;
import com.tplink.nbu.bean.provider.IspLogoResult;
import com.tplink.nbu.bean.provider.IspPpTouFaqUrlResult;
import com.tplink.nbu.bean.provider.IspSpeedTestConfigResult;
import com.tplink.nbu.bean.provider.LoginParams;
import com.tplink.nbu.bean.provider.LoginResult;
import com.tplink.nbu.bean.provider.SpeedTestConfigParams;
import io.reactivex.a;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.s;

public interface m {
    @POST("{url}/v1/isp-users/login")
    @Deprecated
    @Headers({"Authorization-Required:false"})
    z<LoginResult> a(@Path(encoded = true, value = "url") String str, @Body LoginParams loginParams);

    @POST("{url}/v1/quick-networks")
    @Headers({"Authorization-Format:Bearer %s"})
    z<DeviceBindResult> b(@Path(encoded = true, value = "url") String str, @Body DeviceBindParams deviceBindParams);

    @POST("{url}/v1/quick-networks/status")
    @Headers({"Authorization-Format:Bearer %s"})
    z<DeviceBindStatusResult> c(@Path(encoded = true, value = "url") String str, @Body DeviceBindStatusParams deviceBindStatusParams);

    @GET("{url}/v1/isp-contact-information/{deviceId}")
    @Headers({"Authorization-Format:Bearer %s"})
    z<IspContactInfoResult> d(@Path(encoded = true, value = "url") String str, @Path("deviceId") String str2);

    @GET("{url}/v1/app-setting/isp-pp-tou-faq/{deviceId}")
    @Headers({"Authorization-Format:Bearer %s"})
    z<IspPpTouFaqUrlResult> e(@Path(encoded = true, value = "url") String str, @Path("deviceId") String str2);

    @GET("{url}/v1/isp-logo/download/{deviceId}")
    @Headers({"Authorization-Format:Bearer %s"})
    z<s<IspLogoResult>> f(@Path(encoded = true, value = "url") String str, @Header("If-None-Match") String str2, @Header("If-Modified-Since") String str3, @Path("deviceId") String str4);

    @GET("{url}/v1/app/isp-users/info")
    @Headers({"Authorization-Format:Bearer %s"})
    z<DcmpCommonResult<LoginResult>> g(@Path(encoded = true, value = "url") String str);

    @POST("{url}/v1/isp-users/logout")
    @Deprecated
    @Headers({"Authorization-Format:Bearer %s"})
    a h(@Path(encoded = true, value = "url") String str);

    @POST("{url}/v1/system-app-speedtest")
    @Headers({"Authorization-Format:Bearer %s"})
    z<DcmpCommonResult<IspSpeedTestConfigResult>> i(@Path(encoded = true, value = "url") String str, @Body SpeedTestConfigParams speedTestConfigParams);
}
