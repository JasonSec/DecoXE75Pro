package lb;

import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceAliasParams;
import com.tplink.cloud.bean.device.params.DeviceConfigInfoParams;
import com.tplink.cloud.bean.device.params.DeviceFeatureParams;
import com.tplink.cloud.bean.device.params.DeviceInfoParams;
import com.tplink.cloud.bean.device.params.DeviceListPageParams;
import com.tplink.cloud.bean.device.params.DeviceListParams;
import com.tplink.cloud.bean.device.params.DeviceOwnershipParams;
import com.tplink.cloud.bean.device.params.DeviceOwnershipTransferParams;
import com.tplink.cloud.bean.device.params.DeviceTokenParams;
import com.tplink.cloud.bean.device.params.DeviceUnbindParams;
import com.tplink.cloud.bean.device.params.DeviceUserBatchParams;
import com.tplink.cloud.bean.device.params.DeviceUserNumberLimitParams;
import com.tplink.cloud.bean.device.params.DeviceUserParams;
import com.tplink.cloud.bean.device.params.DeviceUserRoleParams;
import com.tplink.cloud.bean.device.params.DeviceUsersParams;
import com.tplink.cloud.bean.device.params.DeviceWebTokenParams;
import com.tplink.cloud.bean.device.result.DeviceConfigInfoListResult;
import com.tplink.cloud.bean.device.result.DeviceFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.cloud.bean.device.result.DeviceListPageResult;
import com.tplink.cloud.bean.device.result.DeviceListResult;
import com.tplink.cloud.bean.device.result.DeviceOwnerInfoResult;
import com.tplink.cloud.bean.device.result.DeviceTokenResult;
import com.tplink.cloud.bean.device.result.DeviceUnbindFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceUserListResult;
import com.tplink.cloud.bean.device.result.DeviceUserNumberLimitListResult;
import com.tplink.cloud.bean.device.result.DeviceWebTokenResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

@Deprecated
public interface e {
    @POST("/")
    z<CloudResult<Void>> A(@Body CloudParams<DeviceUserParams> cloudParams);

    @POST
    @Headers({"X-CloudDef-Accept-Encoding:gzip"})
    z<CloudResult<DeviceFeatureResult>> B(@Url String str, @Body CloudParams<DeviceFeatureParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceListResult>> a(@Body CloudParams<DeviceListParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceUserNumberLimitListResult>> b(@Body CloudParams<DeviceUserNumberLimitParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceOwnerInfoResult>> c(@Body CloudParams<DeviceInfoParams> cloudParams);

    @POST("/")
    @Headers({"token-required:false"})
    z<CloudResult<DeviceTokenResult>> d(@Body CloudParams<DeviceTokenParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> e(@Body CloudParams<DeviceAliasParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceConfigInfoListResult>> f(@Body CloudParams<DeviceConfigInfoParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> g(@Body CloudParams<DeviceUserRoleParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> h(@Body CloudParams<DeviceUnbindParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> i(@Body CloudParams<DeviceOwnershipParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> j(@Body CloudParams<DeviceUnbindParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceUnbindFeatureResult>> k(@Body CloudParams<DeviceFeatureParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> l(@Body CloudParams<DeviceUserParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceWebTokenResult>> m(@Body CloudParams<DeviceWebTokenParams> cloudParams);

    @POST
    z<CloudResult<Void>> n(@Url String str, @Body CloudParams<DeviceAliasParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> o(@Body CloudParams<DeviceUserBatchParams> cloudParams);

    @POST
    z<CloudResult<DeviceFeatureResult>> p(@Url String str, @Body CloudParams<DeviceFeatureParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> q(@Body CloudParams<DeviceOwnershipTransferParams> cloudParams);

    @POST
    z<CloudResult<Void>> r(@Url String str, @Body CloudParams<DeviceUnbindParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceListPageResult>> s(@Body CloudParams<DeviceListPageParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceInfoResult>> t(@Body CloudParams<DeviceInfoParams> cloudParams);

    @POST
    z<CloudResult<DeviceInfoResult>> u(@Url String str, @Body CloudParams<DeviceInfoParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> v(@Body CloudParams<DeviceUserBatchParams> cloudParams);

    @POST("/")
    @Headers({"X-CloudDef-Accept-Encoding:gzip"})
    z<CloudResult<DeviceListPageResult>> w(@Body CloudParams<DeviceListPageParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceUserListResult>> x(@Body CloudParams<DeviceInfoParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> y(@Body CloudParams<DeviceUsersParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> z(@Body CloudParams<DeviceUsersParams> cloudParams);
}
