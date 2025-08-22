package lb;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.update.params.AppVersionParams;
import com.tplink.cloud.bean.update.params.AppVersionsParams;
import com.tplink.cloud.bean.update.result.AppVersionResult;
import com.tplink.cloud.bean.update.result.AppVersionsResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface d {
    @POST("{url}/api/v2/common/getNewestAppVersion")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<AppVersionResult>> a(@Path(encoded = true, value = "url") String str, @Body AppVersionParams appVersionParams);

    @POST("{url}/api/v2/common/getAppVersions")
    @Headers({"signature-required:true", "token-required:false"})
    z<CloudResult<AppVersionsResult>> b(@Path(encoded = true, value = "url") String str, @Body AppVersionsParams appVersionsParams);
}
