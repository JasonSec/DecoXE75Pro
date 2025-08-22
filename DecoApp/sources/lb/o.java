package lb;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.passthrough.params.PassThroughParams;
import com.tplink.cloud.bean.passthrough.result.PassThroughResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface o {
    @POST("{url}/api/v2/common/passthrough")
    @Headers({"signature-required:true"})
    z<CloudResult<PassThroughResult>> a(@Path(encoded = true, value = "url") String str, @Body PassThroughParams passThroughParams);

    @POST("{url}/api/v2/common/passthroughWithRemoteIp")
    @Headers({"signature-required:true"})
    z<CloudResult<PassThroughResult>> b(@Path(encoded = true, value = "url") String str, @Body PassThroughParams passThroughParams);
}
