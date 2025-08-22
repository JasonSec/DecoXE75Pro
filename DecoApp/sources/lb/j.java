package lb;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.push.SilentModeRule;
import com.tplink.cloud.bean.push.SubscribeMsgBean;
import com.tplink.cloud.bean.push.params.AccountSubscribeMsgParams;
import com.tplink.cloud.bean.push.params.BadgeParams;
import com.tplink.cloud.bean.push.params.NotificationMsgIdListParams;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.cloud.bean.push.params.NotificationMsgTypeListParams;
import com.tplink.cloud.bean.push.params.NotificationParams;
import com.tplink.cloud.bean.push.params.PushInfoParams;
import com.tplink.cloud.bean.push.params.SilentModeDeleteParams;
import com.tplink.cloud.bean.push.params.SilentModeGetParams;
import com.tplink.cloud.bean.push.params.SubscribeMsgTypeParams;
import com.tplink.cloud.bean.push.params.UnsubscribeMsgParams;
import com.tplink.cloud.bean.push.result.NotificationMsgListResult;
import com.tplink.cloud.bean.push.result.SilentModeRuleListResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface j {
    @POST("{url}/api/v2/common/subscribeMsg")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> a(@Path(encoded = true, value = "url") String str, @Body SubscribeMsgBean subscribeMsgBean);

    @POST("{url}/api/v2/common/delAppNotification")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> b(@Path(encoded = true, value = "url") String str, @Body NotificationMsgTypeListParams notificationMsgTypeListParams);

    @POST("{url}/api/v2/common/deleteSilentModRule")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> c(@Path(encoded = true, value = "url") String str, @Body SilentModeDeleteParams silentModeDeleteParams);

    @POST("{url}/api/v2/common/unsubscribeNotification")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> d(@Path(encoded = true, value = "url") String str, @Body UnsubscribeMsgParams unsubscribeMsgParams);

    @POST("{url}/api/v2/common/getAppNotificationByPage")
    @Headers({"signature-required:true"})
    z<CloudResult<NotificationMsgListResult>> e(@Path(encoded = true, value = "url") String str, @Body NotificationParams notificationParams);

    @POST("{url}/api/v2/common/getSubscribeMsgType")
    @Headers({"signature-required:true"})
    z<CloudResult<SubscribeMsgBean>> f(@Path(encoded = true, value = "url") String str, @Body SubscribeMsgTypeParams subscribeMsgTypeParams);

    @POST("{url}/api/v2/common/setBadge")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> g(@Path(encoded = true, value = "url") String str, @Body BadgeParams badgeParams);

    @POST("{url}/api/v2/common/getDeviceMsgsByPage")
    @Headers({"signature-required:true"})
    z<CloudResult<NotificationMsgListResult>> h(@Path(encoded = true, value = "url") String str, @Body NotificationMsgParam notificationMsgParam);

    @POST("{url}/api/v2/common/postPushInfo")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> i(@Path(encoded = true, value = "url") String str, @Body PushInfoParams pushInfoParams);

    @POST("{url}/api/v2/common/setSilentModRule")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> j(@Path(encoded = true, value = "url") String str, @Body SilentModeRule silentModeRule);

    @POST("{url}/api/v2/common/delAppNotificationById")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> k(@Path(encoded = true, value = "url") String str, @Body NotificationMsgIdListParams notificationMsgIdListParams);

    @POST("{url}/api/v2/common/getAccountSubscription")
    @Headers({"signature-required:true"})
    z<CloudResult<AccountSubscribeMsgParams>> l(@Path(encoded = true, value = "url") String str, @Body AccountSubscribeMsgParams accountSubscribeMsgParams);

    @POST("{url}/api/v2/common/setAccountSubscription")
    @Headers({"signature-required:true"})
    z<CloudResult<Void>> m(@Path(encoded = true, value = "url") String str, @Body AccountSubscribeMsgParams accountSubscribeMsgParams);

    @POST("{url}/api/v2/common/getSilentModRule")
    @Headers({"signature-required:true"})
    z<CloudResult<SilentModeRuleListResult>> n(@Path(encoded = true, value = "url") String str, @Body SilentModeGetParams silentModeGetParams);
}
