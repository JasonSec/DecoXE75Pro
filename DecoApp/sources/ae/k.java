package ae;

import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.nbu.bean.notification.NotificationClientDeleteParams;
import com.tplink.nbu.bean.notification.NotificationClientUpdateParams;
import com.tplink.nbu.bean.notification.NotificationFeatureBatchParams;
import com.tplink.nbu.bean.notification.NotificationFeatureBatchResult;
import com.tplink.nbu.bean.notification.NotificationFeatureListResult;
import com.tplink.nbu.bean.notification.NotificationFeatureParams;
import com.tplink.nbu.bean.notification.NotificationInfoListResult;
import com.tplink.nbu.bean.notification.NotificationInfoParams;
import com.tplink.nbu.bean.notification.NotificationInfoUpdateParams;
import com.tplink.nbu.bean.notification.NotificationResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface k {

    /* renamed from: a  reason: collision with root package name */
    public static final String f53527a = "checkNotificationFeature";

    /* renamed from: b  reason: collision with root package name */
    public static final String f53528b = "batchCheckNotificationFeature";

    /* renamed from: c  reason: collision with root package name */
    public static final String f53529c = "getNotificationInfoList";

    /* renamed from: d  reason: collision with root package name */
    public static final String f53530d = "setNotificationInfo";

    /* renamed from: e  reason: collision with root package name */
    public static final String f53531e = "addClient";

    /* renamed from: f  reason: collision with root package name */
    public static final String f53532f = "modifyClient";

    /* renamed from: g  reason: collision with root package name */
    public static final String f53533g = "deleteClient";

    @POST("{url}/v1/app")
    @Headers({"Authorization-Required:false"})
    z<NotificationResult<NotificationFeatureListResult>> a(@Path(encoded = true, value = "url") String str, @Body CloudParams<NotificationFeatureParams> cloudParams);

    @POST("{url}/v1/app")
    @Headers({"Authorization-Required:false"})
    z<NotificationResult> b(@Path(encoded = true, value = "url") String str, @Body CloudParams<NotificationClientUpdateParams> cloudParams);

    @POST("{url}/v1/app")
    z<NotificationResult<NotificationFeatureBatchResult>> c(@Path(encoded = true, value = "url") String str, @Body CloudParams<NotificationFeatureBatchParams> cloudParams);

    @POST("{url}/v1/app")
    @Headers({"Authorization-Required:false"})
    z<NotificationResult> d(@Path(encoded = true, value = "url") String str, @Body CloudParams<NotificationClientDeleteParams> cloudParams);

    @POST("{url}/v1/app")
    @Headers({"Authorization-Required:false"})
    z<NotificationResult> e(@Path(encoded = true, value = "url") String str, @Body CloudParams<NotificationClientUpdateParams> cloudParams);

    @POST("{url}/v1/app")
    @Headers({"Authorization-Required:false"})
    z<NotificationResult> f(@Path(encoded = true, value = "url") String str, @Body CloudParams<NotificationInfoUpdateParams> cloudParams);

    @POST("{url}/v1/app")
    @Headers({"Authorization-Required:false"})
    z<NotificationResult<NotificationInfoListResult>> g(@Path(encoded = true, value = "url") String str, @Body CloudParams<NotificationInfoParams> cloudParams);
}
