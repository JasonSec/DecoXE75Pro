package lb;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.share.params.DeviceShareActionListParams;
import com.tplink.cloud.bean.share.params.DeviceShareListParams;
import com.tplink.cloud.bean.share.params.ShareBlacklistParams;
import com.tplink.cloud.bean.share.params.ShareBlacklistUpdateParams;
import com.tplink.cloud.bean.share.params.ShareDeviceParams;
import com.tplink.cloud.bean.share.result.DeviceShareActionListResult;
import com.tplink.cloud.bean.share.result.DeviceShareListResult;
import com.tplink.cloud.bean.share.result.ShareBlacklistResult;
import com.tplink.cloud.bean.share.result.ShareBlacklistUpdateResult;
import com.tplink.cloud.bean.share.result.ShareDeviceListResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface s {
    @POST("{url}/api/v2/common/launchDeviceShare")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceShareListResult>> a(@Path(encoded = true, value = "url") String str, @Body DeviceShareListParams deviceShareListParams);

    @POST("{url}/api/v2/common/removeShareBlackList")
    @Headers({"signature-required:true"})
    z<CloudResult<ShareBlacklistUpdateResult>> b(@Path(encoded = true, value = "url") String str, @Body ShareBlacklistUpdateParams shareBlacklistUpdateParams);

    @POST("{url}/api/v2/common/getShareBlackListByPage")
    @Headers({"signature-required:true"})
    z<CloudResult<ShareBlacklistResult>> c(@Path(encoded = true, value = "url") String str, @Body ShareBlacklistParams shareBlacklistParams);

    @POST("{url}/api/v2/common/handleDeviceShare")
    @Headers({"signature-required:true"})
    z<CloudResult<DeviceShareActionListResult>> d(@Path(encoded = true, value = "url") String str, @Body DeviceShareActionListParams deviceShareActionListParams);

    @POST("{url}/api/v2/common/getShareDeviceListByPage")
    @Headers({"signature-required:true"})
    z<CloudResult<ShareDeviceListResult>> e(@Path(encoded = true, value = "url") String str, @Body ShareDeviceParams shareDeviceParams);

    @POST("{url}/api/v2/common/addShareBlackList")
    @Headers({"signature-required:true"})
    z<CloudResult<ShareBlacklistUpdateResult>> f(@Path(encoded = true, value = "url") String str, @Body ShareBlacklistUpdateParams shareBlacklistUpdateParams);
}
