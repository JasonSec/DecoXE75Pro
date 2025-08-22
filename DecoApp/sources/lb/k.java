package lb;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.params.ChangeMfaEmailParams;
import com.tplink.cloud.bean.mfa.params.CheckOldMfaEmailParams;
import com.tplink.cloud.bean.mfa.params.EmailBindParams;
import com.tplink.cloud.bean.mfa.params.GetNewMfaEmailCodeParams;
import com.tplink.cloud.bean.mfa.params.MfaDisableParams;
import com.tplink.cloud.bean.mfa.params.MfaEnableParams;
import com.tplink.cloud.bean.mfa.params.TerminalInfoListByPageParams;
import com.tplink.cloud.bean.mfa.params.TerminalListParams;
import com.tplink.cloud.bean.mfa.params.TerminalParams;
import com.tplink.cloud.bean.mfa.params.TrustCandidateListParams;
import com.tplink.cloud.bean.mfa.params.TrustedTerminalRemoveParams;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfoResult;
import com.tplink.cloud.bean.mfa.result.CheckOldMFAEmailResult;
import com.tplink.cloud.bean.mfa.result.EmailBindResult;
import com.tplink.cloud.bean.mfa.result.MfaResult;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.cloud.bean.mfa.result.TerminalInfoListByPageResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface k {
    @POST("{url}/api/v2/account/getEmailVC4EnableMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> a(@Path(encoded = true, value = "url") String str, @Body TerminalParams terminalParams);

    @POST("{url}/api/v2/account/removeTerminalLoginActivity")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> b(@Path(encoded = true, value = "url") String str, @Body TerminalListParams terminalListParams);

    @POST("{url}/api/v2/account/checkSmsVC4EmailBind")
    @Headers({"signature-required:true"})
    z<CloudResult<EmailBindResult>> c(@Path(encoded = true, value = "url") String str, @Body EmailBindParams emailBindParams);

    @POST("{url}/api/v2/account/secureDisableMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> d(@Path(encoded = true, value = "url") String str, @Body MfaDisableParams mfaDisableParams);

    @POST("{url}/api/v2/account/getMFAFeatureStatus")
    @Headers({"signature-required:true"})
    z<CloudResult<MfaResult>> e(@Path(encoded = true, value = "url") String str);

    @POST("{url}/api/v2/account/getEmailVC4EmailBind")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> f(@Path(encoded = true, value = "url") String str, @Body EmailBindParams emailBindParams);

    @POST("{url}/api/v2/account/getCandidateTerminalInfoList")
    @Headers({"signature-required:true"})
    z<CloudResult<CandidateTerminalInfoResult>> g(@Path(encoded = true, value = "url") String str, @Body TerminalParams terminalParams);

    @POST("{url}/api/v2/account/getNewMFAEmailVC")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> h(@Path(encoded = true, value = "url") String str, @Body GetNewMfaEmailCodeParams getNewMfaEmailCodeParams);

    @POST("{url}/api/v2/account/trustCandidateTerminalList")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> i(@Path(encoded = true, value = "url") String str, @Body TrustCandidateListParams trustCandidateListParams);

    @POST("{url}/api/v2/account/disableMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> j(@Path(encoded = true, value = "url") String str, @Body MfaDisableParams mfaDisableParams);

    @POST("{url}/api/v2/account/changeMFAEmail")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> k(@Path(encoded = true, value = "url") String str, @Body ChangeMfaEmailParams changeMfaEmailParams);

    @POST("{url}/api/v2/account/getSmsVC4EmailBind")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> l(@Path(encoded = true, value = "url") String str, @Body EmailBindParams emailBindParams);

    @POST("{url}/api/v2/account/getSmsVC4EnableMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> m(@Path(encoded = true, value = "url") String str, @Body TerminalParams terminalParams);

    @POST("{url}/api/v2/account/getSmsVC4TerminalMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> n(@Path(encoded = true, value = "url") String str, @Body TerminalParams terminalParams);

    @POST("{url}/api/v2/account/getPushVC4TerminalMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> o(@Path(encoded = true, value = "url") String str, @Body TerminalParams terminalParams);

    @POST("{url}/api/v2/account/getOldMFAEmailVC")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> p(@Path(encoded = true, value = "url") String str, @Body TerminalParams terminalParams);

    @POST("{url}/api/v2/account/getSmsVC4DisableMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> q(@Path(encoded = true, value = "url") String str, @Body TerminalParams terminalParams);

    @POST("{url}/api/v2/account/getEmailVC4TerminalMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> r(@Path(encoded = true, value = "url") String str, @Body TerminalParams terminalParams);

    @POST("{url}/api/v2/account/bindEmail")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> s(@Path(encoded = true, value = "url") String str, @Body EmailBindParams emailBindParams);

    @POST("{url}/api/v2/account/getEmailVC4DisableMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> t(@Path(encoded = true, value = "url") String str, @Body TerminalParams terminalParams);

    @POST("{url}/api/v2/account/removeTrustedTerminalList")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> u(@Path(encoded = true, value = "url") String str, @Body TrustedTerminalRemoveParams trustedTerminalRemoveParams);

    @POST("{url}/api/v2/account/getTerminalInfoListByPage")
    @Headers({"signature-required:true"})
    z<CloudResult<TerminalInfoListByPageResult>> v(@Path(encoded = true, value = "url") String str, @Body TerminalInfoListByPageParams terminalInfoListByPageParams);

    @POST("{url}/api/v2/account/enableMFA")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> w(@Path(encoded = true, value = "url") String str, @Body MfaEnableParams mfaEnableParams);

    @POST("{url}/api/v2/account/checkOldMFAEmailVC")
    @Headers({"signature-required:true"})
    z<CloudResult<CheckOldMFAEmailResult>> x(@Path(encoded = true, value = "url") String str, @Body CheckOldMfaEmailParams checkOldMfaEmailParams);

    @POST("{url}/api/v2/account/getCurrentTerminalInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<TerminalInfo>> y(@Path(encoded = true, value = "url") String str);
}
