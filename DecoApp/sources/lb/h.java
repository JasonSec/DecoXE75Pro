package lb;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.firmware.params.FirmwareInfoParams;
import com.tplink.cloud.bean.firmware.result.FirmwareListResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface h {
    @POST("{url}/api/v2/common/getIntlFwVersions")
    @Headers({"signature-required:true"})
    z<CloudResult<FirmwareListResult>> a(@Path(encoded = true, value = "url") String str, @Body FirmwareInfoParams firmwareInfoParams);

    @POST("{url}/api/v2/common/getIntlFwList")
    @Headers({"signature-required:true"})
    z<CloudResult<FirmwareListResult>> b(@Path(encoded = true, value = "url") String str, @Body FirmwareInfoParams firmwareInfoParams);
}
