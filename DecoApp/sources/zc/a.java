package zc;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.DiscoverEntranceResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Event;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskParams;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import io.reactivex.z;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.s;

public interface a {
    @GET("{url}/app/v3/message/entrance")
    @Headers({"Authorization-Required:false", "nbu-signature-required:true"})
    z<s<DiscoverEntranceResult>> a(@Path(encoded = true, value = "url") String str, @Query("accountId") String str2, @Query("lastShowTime") long j10, @Query("disableDataAnalysisReport") int i10, @Header("x-country-code") String str3, @Header("X-Authorization-JWT") String str4, @Header("Authorization") String str5);

    @POST("{url}/app/v3/tasks/event")
    @Headers({"Authorization-Required:false", "nbu-signature-required:true"})
    io.reactivex.a b(@Path(encoded = true, value = "url") String str, @Body Event event, @Header("x-country-code") String str2, @Header("X-Authorization-JWT") String str3);

    @POST("{url}/app/v3/tasks/close")
    @Headers({"Authorization-Required:false", "nbu-signature-required:true"})
    io.reactivex.a c(@Path(encoded = true, value = "url") String str, @Body Event event, @Header("x-country-code") String str2, @Query("disableDataAnalysisReport") int i10, @Header("X-Authorization-JWT") String str3);

    @GET("{url}/v1/canary/terminal-user")
    @Headers({"Authorization-Required:false", "nbu-signature-required:true"})
    z<CanaryUserStatus> d(@Path(encoded = true, value = "url") String str, @Query("serviceId") String str2, @Query("terminalId") String str3, @Header("x-country-code") String str4);

    @POST("{url}/app/v3/tasks/count")
    @Headers({"Authorization-Required:false", "nbu-signature-required:true"})
    z<s<ShowedTaskResult>> e(@Path(encoded = true, value = "url") String str, @Body ShowedTaskParams showedTaskParams, @Header("x-country-code") String str2, @Header("X-Authorization-JWT") String str3, @Header("Authorization") String str4);

    @GET("{url}/app/v3/jwt")
    @Headers({"Authorization-Required:false", "nbu-signature-required:false"})
    z<TokenInfo> f(@Path(encoded = true, value = "url") String str, @Header("Authorization") String str2, @Header("x-country-code") String str3);

    @GET("{url}/app/v3/canary/user")
    @Headers({"Authorization-Required:false", "nbu-signature-required:true"})
    z<s<CanaryUserStatus>> g(@Path(encoded = true, value = "url") String str, @Query(encoded = true, value = "accountId") String str2, @Query("serviceId") String str3, @Header("x-country-code") String str4, @Header("X-Authorization-JWT") String str5, @Header("Authorization") String str6);

    @GET("{url}/app/v3/canary/user")
    @Headers({"Authorization-Required:false", "nbu-signature-required:true"})
    z<s<CanaryUserStatus>> h(@Path(encoded = true, value = "url") String str, @Query(encoded = true, value = "accountId") String str2, @Query("serviceId") List<String> list, @Header("x-country-code") String str3, @Header("X-Authorization-JWT") String str4, @Header("Authorization") String str5);

    @GET("{url}/app/v3/materials")
    @Headers({"Authorization-Required:false", "nbu-signature-required:false"})
    z<s<MaterialsResult>> i(@Path(encoded = true, value = "url") String str, @Query("accountId") String str2, @Query("materialType") String str3, @Header("x-country-code") String str4, @Header("X-Authorization-JWT") String str5, @Header("Authorization") String str6);
}
