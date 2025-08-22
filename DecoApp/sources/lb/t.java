package lb;

import com.tplink.cloud.bean.account.params.AppConfigInfoUploadParams;
import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceConfigInfoUploadParams;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.params.DataCollectRequestParams;
import com.tplink.cloud.bean.webservice.params.ServiceStatusInfoParams;
import com.tplink.cloud.bean.webservice.params.WebServiceInfoParams;
import com.tplink.cloud.bean.webservice.result.AccountAvatarResult;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlResult;
import com.tplink.cloud.bean.webservice.result.DeviceAvatarResult;
import com.tplink.cloud.bean.webservice.result.WebServiceInfoResult;
import io.reactivex.j;
import io.reactivex.z;
import java.util.Map;
import okhttp3.e0;
import okhttp3.y;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Streaming;
import retrofit2.http.Url;
import retrofit2.s;

@Deprecated
public interface t {
    @POST
    @Multipart
    z<CloudResult<AccountAvatarResult>> a(@Url String str, @Part y.b bVar);

    @Streaming
    @GET
    @Headers({"token-required:false"})
    j<s<e0>> b(@Url String str, @HeaderMap Map<String, String> map);

    @POST
    z<CloudResult<Void>> c(@Url String str, @Body AppConfigInfoUploadParams appConfigInfoUploadParams);

    @POST("{url}/api/data/app/uploadBasicData")
    @Headers({"Content-Encoding:gzip"})
    z<CloudResult> d(@Path(encoded = true, value = "url") String str, @Header("X-Authorization") String str2, @Body DataCollectRequestParams dataCollectRequestParams);

    @POST
    z<CloudResult<Void>> e(@Url String str, @Body DeviceConfigInfoUploadParams deviceConfigInfoUploadParams);

    @POST
    @Multipart
    z<CloudResult<DeviceAvatarResult>> f(@Url String str, @Query("deviceId") String str2, @Part y.b bVar);

    @POST("/")
    z<CloudResult<Void>> g(@Body CloudParams<ServiceStatusInfoParams> cloudParams);

    @POST("/")
    z<CloudResult<AppServiceUrlResult>> h(@Body CloudParams<AppServiceUrlParams> cloudParams);

    @POST("/")
    z<CloudResult<WebServiceInfoResult>> i(@Body CloudParams<WebServiceInfoParams> cloudParams);
}
