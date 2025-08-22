package lb;

import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.firmware.params.FirmwareInfoParams;
import com.tplink.cloud.bean.firmware.result.FirmwareListResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.POST;

@Deprecated
public interface g {
    @POST("/")
    z<CloudResult<FirmwareListResult>> a(@Body CloudParams<FirmwareInfoParams> cloudParams);

    @POST("/")
    z<CloudResult<FirmwareListResult>> b(@Body CloudParams<FirmwareInfoParams> cloudParams);
}
