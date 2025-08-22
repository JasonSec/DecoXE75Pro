package lb;

import com.tplink.cloud.bean.account.params.AccountBindParams;
import com.tplink.cloud.bean.account.params.AccountStatusAndUrlParams;
import com.tplink.cloud.bean.account.params.AccountTokenParams;
import com.tplink.cloud.bean.account.params.CheckMFACodeParams;
import com.tplink.cloud.bean.account.params.CheckPasswordParams;
import com.tplink.cloud.bean.account.params.CloudUserEmailParams;
import com.tplink.cloud.bean.account.params.CloudUserParams;
import com.tplink.cloud.bean.account.params.CountryCallingCodesParams;
import com.tplink.cloud.bean.account.params.LoginV2Params;
import com.tplink.cloud.bean.account.params.ModifyCloudPasswordParams;
import com.tplink.cloud.bean.account.params.RegisterV2Params;
import com.tplink.cloud.bean.account.params.RegisterVeriCodeParams;
import com.tplink.cloud.bean.account.params.ResetCloudPasswordParams;
import com.tplink.cloud.bean.account.params.TopicSubscriptionParams;
import com.tplink.cloud.bean.account.params.UpdateAccountInfoParams;
import com.tplink.cloud.bean.account.params.UpdateTopicSubscriptionParams;
import com.tplink.cloud.bean.account.result.AccountBindResult;
import com.tplink.cloud.bean.account.result.AccountClientListResult;
import com.tplink.cloud.bean.account.result.AccountStatusAndUrlResult;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.bean.account.result.CloudUserResult;
import com.tplink.cloud.bean.account.result.CountryCallingCodesResult;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.account.result.RegisterV2Result;
import com.tplink.cloud.bean.account.result.TopicSubscriptionResult;
import com.tplink.cloud.bean.common.CloudResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Url;

public interface b {
    @POST
    @Headers({"query-params-required:false", "Accept:text/plain"})
    z<CloudResult<AccountClientListResult>> a(@Url String str, @Body AccountTokenParams accountTokenParams);

    @POST("{url}/api/v2/account/modifyCloudPassword")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> b(@Path(encoded = true, value = "url") String str, @Body ModifyCloudPasswordParams modifyCloudPasswordParams);

    @POST("{url}/api/v2/account/checkResetPasswordVeriCode")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<Void>> c(@Path(encoded = true, value = "url") String str, @Body ResetCloudPasswordParams resetCloudPasswordParams);

    @POST("{url}/api/v2/account/checkRegVeriCode")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<Void>> d(@Path(encoded = true, value = "url") String str, @Body RegisterVeriCodeParams registerVeriCodeParams);

    @POST("{url}/api/v2/account/getResetPasswordVeriCode")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<Void>> e(@Path(encoded = true, value = "url") String str, @Body ResetCloudPasswordParams resetCloudPasswordParams);

    @POST("{url}/api/v2/account/getTopicSubscription")
    @Headers({"signature-required:true"})
    z<CloudResult<TopicSubscriptionResult>> f(@Path(encoded = true, value = "url") String str, @Body TopicSubscriptionParams topicSubscriptionParams);

    @POST("{url}/api/v2/account/captchaLogin")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<LoginV2Result>> g(@Path(encoded = true, value = "url") String str, @Body LoginV2Params loginV2Params);

    @POST("{url}/api/v2/account/updateTopicSubscription")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> h(@Path(encoded = true, value = "url") String str, @Body UpdateTopicSubscriptionParams updateTopicSubscriptionParams);

    @POST("{url}/api/v2/account/login")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<LoginV2Result>> i(@Path(encoded = true, value = "url") String str, @Body LoginV2Params loginV2Params);

    @POST("{url}/api/v2/account/getAccountInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<CloudUserResult>> j(@Path(encoded = true, value = "url") String str, @Body CloudUserParams cloudUserParams);

    @POST("{url}/api/v2/account/bindEmailOrMobileInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<AccountBindResult>> k(@Path(encoded = true, value = "url") String str, @Body AccountBindParams accountBindParams);

    @POST("{url}/api/v2/account/login")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> l(@Path(encoded = true, value = "url") String str, @Body CloudUserParams cloudUserParams);

    @POST("{url}/api/v2/account/sendBindVerifyCode")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> m(@Path(encoded = true, value = "url") String str, @Body AccountBindParams accountBindParams);

    @POST("{url}/api/v2/account/getCountryCallingCodes")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<CountryCallingCodesResult>> n(@Path(encoded = true, value = "url") String str, @Body CountryCallingCodesParams countryCallingCodesParams);

    @POST("{url}/api/v2/account/checkMFACodeAndLogin")
    @Headers({"signature-required:true"})
    z<CloudResult<LoginV2Result>> o(@Path(encoded = true, value = "url") String str, @Body CheckMFACodeParams checkMFACodeParams);

    @POST("{url}/api/v2/account/updateAccountInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> p(@Path(encoded = true, value = "url") String str, @Body UpdateAccountInfoParams updateAccountInfoParams);

    @POST("{url}/api/v2/account/resendRegEmail")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<Void>> q(@Path(encoded = true, value = "url") String str, @Body CloudUserEmailParams cloudUserEmailParams);

    @POST("{url}/api/v2/account/getRegVeriCode")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<Void>> r(@Path(encoded = true, value = "url") String str, @Body RegisterVeriCodeParams registerVeriCodeParams);

    @POST("{url}/api/v2/account/getResetPasswordEmail")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<Void>> s(@Path(encoded = true, value = "url") String str, @Body CloudUserEmailParams cloudUserEmailParams);

    @POST("{url}/api/v2/account/register")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<RegisterV2Result>> t(@Path(encoded = true, value = "url") String str, @Body RegisterV2Params registerV2Params);

    @POST("{url}/api/v2/account/checkPassword")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<CheckPasswordV2Result>> u(@Path(encoded = true, value = "url") String str, @Body CheckPasswordParams checkPasswordParams);

    @POST("/api/v2/account/getAccountStatusAndUrl")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<AccountStatusAndUrlResult>> v(@Body AccountStatusAndUrlParams accountStatusAndUrlParams);

    @POST("{url}/api/v2/account/logout")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> w(@Path(encoded = true, value = "url") String str, @Body CloudUserParams cloudUserParams);

    @POST("{url}/api/v2/account/resetCloudPassword")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<Void>> x(@Path(encoded = true, value = "url") String str, @Body ResetCloudPasswordParams resetCloudPasswordParams);
}
