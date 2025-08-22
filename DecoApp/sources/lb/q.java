package lb;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.protocol.params.HelloCloudParams;
import com.tplink.cloud.bean.protocol.result.HelloCloudResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface q {
    @POST("/api/v2/common/helloCloud")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<HelloCloudResult>> a(@Body HelloCloudParams helloCloudParams);
}
