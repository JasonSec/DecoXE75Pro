package ae;

import com.tplink.nbu.bean.kidshield.ControlCommandParams;
import com.tplink.nbu.bean.kidshield.KidProfileInsightParams;
import com.tplink.nbu.bean.kidshield.KidProfileInsightsInfo;
import com.tplink.nbu.bean.kidshield.KidProfileInsightsListResult;
import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.bean.kidshield.PairTokenCheckParams;
import com.tplink.nbu.bean.kidshield.PairTokenCheckResult;
import com.tplink.nbu.bean.kidshield.ParentApprovalParams;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfileListParams;
import com.tplink.nbu.bean.kidshield.ProfileListResult;
import com.tplink.nbu.bean.kidshield.ProfilePairParams;
import com.tplink.nbu.bean.kidshield.ProfilePairResult;
import com.tplink.nbu.bean.kidshield.ProfileParams;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import com.tplink.nbu.bean.kidshield.TerminalPairPermissionBean;
import com.tplink.nbu.bean.kidshield.TerminalPairPermissionParams;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface l {
    @POST("{url}/v1/kids-insights/retrieve-period-insights")
    z<KidShieldResult<KidProfileInsightsInfo>> a(@Path(encoded = true, value = "url") String str, @Body KidProfileInsightParams kidProfileInsightParams);

    @POST("{url}/v1/profile/get-profile")
    z<KidShieldResult<ProfileDetailBean>> b(@Path(encoded = true, value = "url") String str, @Body ProfileParams profileParams);

    @POST("{url}/v1/profile/update-profile")
    z<KidShieldResult<Void>> c(@Path(encoded = true, value = "url") String str, @Body ProfileUpdateParams profileUpdateParams);

    @POST("{url}/v1/location/get-location")
    z<KidShieldResult<TerminalLocationBean>> d(@Path(encoded = true, value = "url") String str, @Body ProfileParams profileParams);

    @POST("{url}/v1/pairing/get-pairing")
    z<KidShieldResult<PairTokenCheckResult>> e(@Path(encoded = true, value = "url") String str, @Body PairTokenCheckParams pairTokenCheckParams);

    @POST("{url}/v1/pairing/generate-pairing-token")
    z<KidShieldResult<ProfilePairResult>> f(@Path(encoded = true, value = "url") String str, @Body ProfilePairParams profilePairParams);

    @POST("{url}/v1/terminal/get-pairing-permissions")
    z<KidShieldResult<TerminalPairPermissionBean>> g(@Path(encoded = true, value = "url") String str, @Body TerminalPairPermissionParams terminalPairPermissionParams);

    @POST("{url}/v1/command/deliver-command")
    z<KidShieldResult<Void>> h(@Path(encoded = true, value = "url") String str, @Body ControlCommandParams controlCommandParams);

    @POST("{url}/v1/application/handle-application")
    z<KidShieldResult<Void>> i(@Path(encoded = true, value = "url") String str, @Body ParentApprovalParams parentApprovalParams);

    @POST("{url}/v1/pairing/delete-pairing")
    z<KidShieldResult<Void>> j(@Path(encoded = true, value = "url") String str, @Body ProfileParams profileParams);

    @POST("{url}/v1/kids-insights/retrieve-daily-insights")
    z<KidShieldResult<KidProfileInsightsInfo>> k(@Path(encoded = true, value = "url") String str, @Body KidProfileInsightParams kidProfileInsightParams);

    @POST("{url}/v1/profile/list-profiles")
    z<KidShieldResult<ProfileListResult>> l(@Path(encoded = true, value = "url") String str, @Body ProfileListParams profileListParams);

    @POST("{url}/v1/kids-insights/get-daily-insights")
    z<KidShieldResult<KidProfileInsightsListResult>> m(@Path(encoded = true, value = "url") String str, @Body KidProfileInsightParams kidProfileInsightParams);
}
