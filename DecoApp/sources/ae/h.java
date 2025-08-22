package ae;

import com.tplink.nbu.bean.kidshield.HomeShieldUrlResult;
import com.tplink.nbu.bean.kidshield.KidCheckPasswordParams;
import com.tplink.nbu.bean.kidshield.KidRequestParams;
import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.bean.kidshield.ProfileCreateParams;
import com.tplink.nbu.bean.kidshield.ProfileCreateResult;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfileParams;
import com.tplink.nbu.bean.kidshield.ProfileTerminalCreateParams;
import com.tplink.nbu.bean.kidshield.TerminalInsightsBean;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import com.tplink.nbu.bean.kidshield.TerminalRefreshResult;
import com.tplink.nbu.bean.kidshield.TerminalUpdateParams;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface h {
    @POST("{url}/v1/location/update-location")
    @Headers({"Authorization-Name:Terminal-Token"})
    z<KidShieldResult<Void>> a(@Path(encoded = true, value = "url") String str, @Body TerminalLocationBean terminalLocationBean);

    @POST("{url}/v1/profile/get-profile")
    @Headers({"Authorization-Name:Terminal-Token"})
    z<KidShieldResult<ProfileDetailBean>> b(@Path(encoded = true, value = "url") String str, @Body ProfileParams profileParams);

    @POST("{url}/v1/check-parent-password")
    @Headers({"Authorization-Name:Terminal-Token"})
    z<KidShieldResult<Void>> c(@Path(encoded = true, value = "url") String str, @Body KidCheckPasswordParams kidCheckPasswordParams);

    @POST("{url}/v1/pairing/create-pairing")
    @Headers({"Authorization-Required:false"})
    z<KidShieldResult<ProfileCreateResult>> d(@Path(encoded = true, value = "url") String str, @Header("Pairing-Token") String str2, @Body ProfileCreateParams profileCreateParams);

    @POST("{url}/v1/terminal/create-terminal")
    z<KidShieldResult<Void>> e(@Path(encoded = true, value = "url") String str, @Body ProfileTerminalCreateParams profileTerminalCreateParams);

    @POST("{url}/v1/get-homeshield-url")
    @Headers({"Authorization-Required:false"})
    z<KidShieldResult<HomeShieldUrlResult>> f(@Path(encoded = true, value = "url") String str, @Header("Pairing-Token") String str2);

    @POST("{url}/v1/application/send-application")
    @Headers({"Authorization-Name:Terminal-Token"})
    z<KidShieldResult<Void>> g(@Path(encoded = true, value = "url") String str, @Body KidRequestParams kidRequestParams);

    @POST("{url}/v1/terminal/refresh-terminal-token")
    @Headers({"Authorization-Name:Terminal-Token"})
    z<KidShieldResult<TerminalRefreshResult>> h(@Path(encoded = true, value = "url") String str);

    @POST("{url}/v1/kids-insights/upload-insights")
    @Headers({"Authorization-Name:Terminal-Token"})
    z<KidShieldResult<Void>> i(@Path(encoded = true, value = "url") String str, @Body TerminalInsightsBean terminalInsightsBean);

    @POST("{url}/v1/terminal/update-terminal")
    @Headers({"Authorization-Name:Terminal-Token"})
    z<KidShieldResult<Void>> j(@Path(encoded = true, value = "url") String str, @Body TerminalUpdateParams terminalUpdateParams);
}
