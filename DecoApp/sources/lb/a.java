package lb;

import com.tplink.cloud.bean.account.params.AccountTokenParams;
import com.tplink.cloud.bean.account.params.AppConfigInfoParams;
import com.tplink.cloud.bean.account.params.ChangeEmailParams;
import com.tplink.cloud.bean.account.params.CheckPasswordParams;
import com.tplink.cloud.bean.account.params.CloudUserEmailParams;
import com.tplink.cloud.bean.account.params.CloudUserParams;
import com.tplink.cloud.bean.account.params.LoginParams;
import com.tplink.cloud.bean.account.params.ModifyCloudPasswordParams;
import com.tplink.cloud.bean.account.params.RefreshTokenParams;
import com.tplink.cloud.bean.account.params.RegisterParams;
import com.tplink.cloud.bean.account.params.TopicSubscriptionParams;
import com.tplink.cloud.bean.account.params.UpdateAccountInfoParams;
import com.tplink.cloud.bean.account.params.UpdateTopicSubscriptionParams;
import com.tplink.cloud.bean.account.result.AccountClientListResult;
import com.tplink.cloud.bean.account.result.AccountStatusResult;
import com.tplink.cloud.bean.account.result.AppConfigInfoResult;
import com.tplink.cloud.bean.account.result.CheckPasswordResult;
import com.tplink.cloud.bean.account.result.CheckPasswordV1Result;
import com.tplink.cloud.bean.account.result.CloudUserResult;
import com.tplink.cloud.bean.account.result.LoginResult;
import com.tplink.cloud.bean.account.result.LoginV1Result;
import com.tplink.cloud.bean.account.result.RefreshTokenResult;
import com.tplink.cloud.bean.account.result.TopicSubscriptionResult;
import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

@Deprecated
public interface a {
    @POST
    @Headers({"query-params-required:false", "Accept:text/plain"})
    z<CloudResult<AccountClientListResult>> a(@Url String str, @Body AccountTokenParams accountTokenParams);

    @POST("/")
    z<CloudResult<Void>> b(@Body CloudParams<CloudUserParams> cloudParams);

    @POST("/")
    z<CloudResult<CloudUserResult>> c(@Body CloudParams<CloudUserParams> cloudParams);

    @POST("/")
    @Headers({"token-required:false"})
    z<CloudResult<Void>> d(@Body CloudParams<CloudUserEmailParams> cloudParams);

    @POST("/")
    z<CloudResult<AppConfigInfoResult>> e(@Body CloudParams<AppConfigInfoParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> f(@Body CloudParams<UpdateTopicSubscriptionParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> g(@Body CloudParams<UpdateAccountInfoParams> cloudParams);

    @POST("/")
    z<CloudResult<RefreshTokenResult>> h(@Body CloudParams<RefreshTokenParams> cloudParams);

    @POST("/")
    @Headers({"token-required:false"})
    z<CloudResult<Void>> i(@Body CloudParams<CloudUserEmailParams> cloudParams);

    @POST("/")
    @Deprecated
    @Headers({"token-required:false"})
    z<CloudResult<CheckPasswordResult>> j(@Body CloudParams<CheckPasswordParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> k(@Body CloudParams<CloudUserParams> cloudParams);

    @POST("/")
    @Headers({"token-required:false"})
    z<CloudResult<Void>> l(@Body CloudParams<RegisterParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> m(@Body CloudParams<ChangeEmailParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> n(@Body CloudParams<ModifyCloudPasswordParams> cloudParams);

    @POST("/")
    @Headers({"token-required:false"})
    z<CloudResult<AccountStatusResult>> o(@Body CloudParams<CloudUserParams> cloudParams);

    @POST("/")
    z<CloudResult<TopicSubscriptionResult>> p(@Body CloudParams<TopicSubscriptionParams> cloudParams);

    @POST("/api/v1/account")
    @Headers({"token-required:false"})
    z<CloudResult<CheckPasswordV1Result>> q(@Body CloudParams<CheckPasswordParams> cloudParams);

    @POST("/api/v1/account")
    @Headers({"token-required:false"})
    z<CloudResult<LoginV1Result>> r(@Body CloudParams<LoginParams> cloudParams);

    @POST("/")
    @Deprecated
    @Headers({"token-required:false"})
    z<CloudResult<LoginResult>> s(@Body CloudParams<LoginParams> cloudParams);
}
