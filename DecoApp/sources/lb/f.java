package lb;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceAliasParams;
import com.tplink.cloud.bean.device.params.DeviceConfigInfoParams;
import com.tplink.cloud.bean.device.params.DeviceFeatureParams;
import com.tplink.cloud.bean.device.params.DeviceInfoParams;
import com.tplink.cloud.bean.device.params.DeviceListPageParams;
import com.tplink.cloud.bean.device.params.DeviceListParams;
import com.tplink.cloud.bean.device.params.DeviceOwnershipParams;
import com.tplink.cloud.bean.device.params.DeviceProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyListParams;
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
import com.tplink.cloud.bean.device.result.DeviceProvisioneeListResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyListResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisioneeListResult;
import com.tplink.cloud.bean.device.result.DeviceTokenResult;
import com.tplink.cloud.bean.device.result.DeviceUnbindFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceUserListResult;
import com.tplink.cloud.bean.device.result.DeviceUserNumberLimitListResult;
import com.tplink.cloud.bean.device.result.DeviceWebTokenResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface f {
    @POST("{url}/api/v2/common/removeDeviceUser")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> A(@Path(encoded = true, value = "url") String str, @Body DeviceUserParams deviceUserParams);

    @POST("{url}/api/v2/common/getDeviceConfigInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceConfigInfoListResult>> B(@Path(encoded = true, value = "url") String str, @Body DeviceConfigInfoParams deviceConfigInfoParams);

    @POST("{url}/api/v2/common/getDeviceFeatureInfo")
    @Headers({"signature-required:true", "X-CloudDef-Accept-Encoding:gzip"})
    z<CloudResult<DeviceFeatureResult>> C(@Path(encoded = true, value = "url") String str, @Body DeviceFeatureParams deviceFeatureParams);

    @POST("{url}/api/v2/common/unbindDeviceListWithFeatureInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceUnbindFeatureResult>> a(@Path(encoded = true, value = "url") String str, @Body DeviceFeatureParams deviceFeatureParams);

    @POST("{url}/api/v2/common/getDeviceListByPage")
    @Headers({"signature-required:true", "X-CloudDef-Accept-Encoding:gzip"})
    z<CloudResult<DeviceListPageResult>> b(@Path(encoded = true, value = "url") String str, @Body DeviceListPageParams deviceListPageParams);

    @POST("{url}/api/v2/common/getDeviceUserInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceUserListResult>> c(@Path(encoded = true, value = "url") String str, @Body DeviceInfoParams deviceInfoParams);

    @POST("{url}/api/v2/common/removeDeviceUsers")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> d(@Path(encoded = true, value = "url") String str, @Body DeviceUsersParams deviceUsersParams);

    @POST("{url}/api/v2/common/checkDeviceToken")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<DeviceTokenResult>> e(@Path(encoded = true, value = "url") String str, @Body DeviceTokenParams deviceTokenParams);

    @POST("{url}/api/v2/common/setAlias")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> f(@Path(encoded = true, value = "url") String str, @Body DeviceAliasParams deviceAliasParams);

    @POST("{url}/api/v2/common/getDeviceListByPage")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceListPageResult>> g(@Path(encoded = true, value = "url") String str, @Body DeviceListPageParams deviceListPageParams);

    @POST("{url}/api/v2/common/getDeviceFeatureInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceFeatureResult>> h(@Path(encoded = true, value = "url") String str, @Body DeviceFeatureParams deviceFeatureParams);

    @POST("{url}/api/v2/common/getDeviceList")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceListResult>> i(@Path(encoded = true, value = "url") String str, @Body DeviceListParams deviceListParams);

    @POST("{url}/api/v2/common/batchGetDeviceUserNumberLimit")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceUserNumberLimitListResult>> j(@Path(encoded = true, value = "url") String str, @Body DeviceUserNumberLimitParams deviceUserNumberLimitParams);

    @POST("{url}/api/v2/common/transferDeviceOwnership")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> k(@Path(encoded = true, value = "url") String str, @Body DeviceOwnershipParams deviceOwnershipParams);

    @POST("{url}/api/v2/common/batchRemoveDeviceUser")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> l(@Path(encoded = true, value = "url") String str, @Body DeviceUserBatchParams deviceUserBatchParams);

    @POST("{url}/api/v2/common/notifyDeviceForTSSV2")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceTSSV2NotifyListResult>> m(@Path(encoded = true, value = "url") String str, @Body DeviceTSSV2ProvisioneeNotifyListParams deviceTSSV2ProvisioneeNotifyListParams);

    @POST("{url}/api/v2/common/addDeviceUser")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> n(@Path(encoded = true, value = "url") String str, @Body DeviceUserParams deviceUserParams);

    @POST("{url}/api/v2/common/unbindDevice")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> o(@Path(encoded = true, value = "url") String str, @Body DeviceUnbindParams deviceUnbindParams);

    @POST("{url}/api/v2/common/unbindDeviceWithFeatureInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> p(@Path(encoded = true, value = "url") String str, @Body DeviceUnbindParams deviceUnbindParams);

    @POST("{url}/api/v2/common/notifyDeviceForTSS")
    @Deprecated
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> q(@Path(encoded = true, value = "url") String str, @Body DeviceProvisioneeNotifyParams deviceProvisioneeNotifyParams);

    @POST("{url}/api/v2/common/getDeviceOwnerInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceOwnerInfoResult>> r(@Path(encoded = true, value = "url") String str, @Body DeviceInfoParams deviceInfoParams);

    @POST("{url}/api/v2/common/getDeviceInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceInfoResult>> s(@Path(encoded = true, value = "url") String str, @Body DeviceInfoParams deviceInfoParams);

    @POST("{url}/api/v2/common/batchAddDeviceUser")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> t(@Path(encoded = true, value = "url") String str, @Body DeviceUserBatchParams deviceUserBatchParams);

    @POST("{url}/api/v2/common/getProvisioneesForTSSV2")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceTSSV2ProvisioneeListResult>> u(@Path(encoded = true, value = "url") String str);

    @POST("{url}/api/v2/common/abandonDeviceUserRole")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> v(@Path(encoded = true, value = "url") String str, @Body DeviceUserRoleParams deviceUserRoleParams);

    @POST("{url}/api/v2/common/getProvisioneesForTSS")
    @Deprecated
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceProvisioneeListResult>> w(@Path(encoded = true, value = "url") String str);

    @POST("{url}/api/v2/common/addDeviceUsers")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> x(@Path(encoded = true, value = "url") String str, @Body DeviceUsersParams deviceUsersParams);

    @POST("{url}/api/v2/common/getWebToken")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceWebTokenResult>> y(@Path(encoded = true, value = "url") String str, @Body DeviceWebTokenParams deviceWebTokenParams);

    @POST("{url}/api/v2/common/notifyDeviceForRemoteIp")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> z(@Path(encoded = true, value = "url") String str, @Body DeviceInfoParams deviceInfoParams);
}
