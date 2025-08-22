package ae;

import com.tplink.nbu.bean.billing.BillingResult;
import com.tplink.nbu.bean.billing.DeviceSubscriptionParams;
import com.tplink.nbu.bean.billing.DeviceSubscriptionResult;
import com.tplink.nbu.bean.billing.MatchReceiptResult;
import com.tplink.nbu.bean.billing.ProductListResult;
import com.tplink.nbu.bean.billing.ReceiptParams;
import com.tplink.nbu.bean.billing.ServiceInfoParams;
import com.tplink.nbu.bean.billing.ServiceInfoResult;
import com.tplink.nbu.bean.billing.ServiceListResult;
import com.tplink.nbu.bean.billing.SubscriptionParams;
import com.tplink.nbu.bean.billing.SubscriptionResult;
import com.tplink.nbu.bean.billing.SubscriptionTrackParams;
import com.tplink.nbu.bean.billing.SubscriptionTrackResult;
import com.tplink.nbu.bean.billing.SwitchDeviceParams;
import com.tplink.nbu.bean.billing.SwitchDeviceResult;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import io.reactivex.z;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface d {
    @GET("{url}/v1/products")
    z<ProductListResult> a(@Path(encoded = true, value = "url") String str, @Query("platform") String str2);

    @PUT("{url}/v1/devices/service")
    z<Map<String, SwitchDeviceResult>> b(@Path(encoded = true, value = "url") String str, @Body SwitchDeviceParams switchDeviceParams);

    @POST("{url}/v1/subscription/track-subscription")
    z<SubscriptionTrackResult> c(@Path(encoded = true, value = "url") String str, @Body SubscriptionTrackParams subscriptionTrackParams);

    @POST("{url}/v1/receipt/verify")
    @Headers({"Authorization-Required:false"})
    z<VerifyReceiptResult> d(@Path(encoded = true, value = "url") String str, @Body ReceiptParams receiptParams);

    @POST("{url}/v1/receipt/match")
    z<MatchReceiptResult> e(@Path(encoded = true, value = "url") String str, @Body ReceiptParams receiptParams);

    @POST("{url}/v1/subscription/retrieve-device-subscription")
    z<BillingResult<DeviceSubscriptionResult>> f(@Path(encoded = true, value = "url") String str, @Body DeviceSubscriptionParams deviceSubscriptionParams);

    @POST("{url}/v1/subscription/update-subscription")
    z<BillingResult<SubscriptionResult>> g(@Path(encoded = true, value = "url") String str, @Body SubscriptionParams subscriptionParams);

    @GET("{url}/v1/services/status")
    z<ServiceListResult> h(@Path(encoded = true, value = "url") String str);

    @POST("{url}/v1/subscription/get-service-info")
    z<BillingResult<ServiceInfoResult>> i(@Path(encoded = true, value = "url") String str, @Body ServiceInfoParams serviceInfoParams);
}
