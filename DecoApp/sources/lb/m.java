package lb;

import com.tplink.cloud.bean.ota.params.AppPluginParams;
import com.tplink.cloud.bean.ota.params.AppResourceParams;
import com.tplink.cloud.bean.ota.result.AppPluginResult;
import com.tplink.cloud.bean.ota.result.AppResourceResult;
import com.tplink.cloud.bean.ota.result.OtaResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface m {
    @POST("{url}/v1/hot-update/app-resource/batch-get-latest-app-resource")
    @Headers({"signature-required:true", "token-required:false", "cloud_header_required:true"})
    z<OtaResult<AppResourceResult>> a(@Path(encoded = true, value = "url") String str, @Body AppResourceParams appResourceParams);

    @POST("{url}/v1/hot-update/list-app-plugin-version")
    @Headers({"signature-required:true", "token-required:false"})
    z<OtaResult<AppPluginResult>> b(@Path(encoded = true, value = "url") String str, @Body AppPluginParams appPluginParams);
}
