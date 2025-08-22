package lb;

import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.update.params.AppVersionParams;
import com.tplink.cloud.bean.update.params.AppVersionsParams;
import com.tplink.cloud.bean.update.result.AppVersionResult;
import com.tplink.cloud.bean.update.result.AppVersionsResult;
import com.tplink.cloud.bean.update.result.NoticeResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

@Deprecated
public interface c {
    @POST("/")
    @Headers({"token-required:false"})
    z<CloudResult<NoticeResult>> a(@Body CloudParams<Void> cloudParams);

    @POST("/")
    @Headers({"token-required:false"})
    z<CloudResult<AppVersionsResult>> b(@Body CloudParams<AppVersionsParams> cloudParams);

    @POST("/")
    @Headers({"token-required:false"})
    z<CloudResult<AppVersionResult>> c(@Body CloudParams<AppVersionParams> cloudParams);
}
