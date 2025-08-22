package lb;

import com.tplink.cloud.bean.common.CloudParams;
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
import retrofit2.http.POST;

@Deprecated
public interface r {
    @POST("/")
    z<CloudResult<ShareBlacklistUpdateResult>> a(@Body CloudParams<ShareBlacklistUpdateParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceShareListResult>> b(@Body CloudParams<DeviceShareListParams> cloudParams);

    @POST("/")
    z<CloudResult<ShareDeviceListResult>> c(@Body CloudParams<ShareDeviceParams> cloudParams);

    @POST("/")
    z<CloudResult<ShareBlacklistUpdateResult>> d(@Body CloudParams<ShareBlacklistUpdateParams> cloudParams);

    @POST("/")
    z<CloudResult<DeviceShareActionListResult>> e(@Body CloudParams<DeviceShareActionListParams> cloudParams);

    @POST("/")
    z<CloudResult<ShareBlacklistResult>> f(@Body CloudParams<ShareBlacklistParams> cloudParams);
}
