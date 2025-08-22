package lb;

import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.protocol.params.HelloCloudParams;
import com.tplink.cloud.bean.protocol.result.HelloCloudResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

@Deprecated
public interface p {
    @POST("/")
    @Headers({"token-required:false"})
    z<CloudResult<HelloCloudResult>> a(@Body CloudParams<HelloCloudParams> cloudParams);
}
