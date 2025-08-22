package lb;

import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.push.SubscribeMsgBean;
import com.tplink.cloud.bean.push.params.AccountSubscribeMsgParams;
import com.tplink.cloud.bean.push.params.BadgeParams;
import com.tplink.cloud.bean.push.params.NotificationMsgIdListParams;
import com.tplink.cloud.bean.push.params.NotificationMsgTypeListParams;
import com.tplink.cloud.bean.push.params.NotificationParams;
import com.tplink.cloud.bean.push.params.PushInfoParams;
import com.tplink.cloud.bean.push.params.SubscribeMsgTypeParams;
import com.tplink.cloud.bean.push.params.UnsubscribeMsgParams;
import com.tplink.cloud.bean.push.result.NotificationMsgListResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.POST;

@Deprecated
public interface i {
    @POST("/")
    z<CloudResult<Void>> a(@Body CloudParams<PushInfoParams> cloudParams);

    @POST("/")
    z<CloudResult<SubscribeMsgBean>> b(@Body CloudParams<SubscribeMsgTypeParams> cloudParams);

    @POST("/")
    z<CloudResult<AccountSubscribeMsgParams>> c(@Body CloudParams<AccountSubscribeMsgParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> d(@Body CloudParams<AccountSubscribeMsgParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> e(@Body CloudParams<BadgeParams> cloudParams);

    @POST("/")
    z<CloudResult<NotificationMsgListResult>> f(@Body CloudParams<NotificationParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> g(@Body CloudParams<NotificationMsgTypeListParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> h(@Body CloudParams<NotificationMsgIdListParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> i(@Body CloudParams<UnsubscribeMsgParams> cloudParams);

    @POST("/")
    z<CloudResult<Void>> j(@Body CloudParams<SubscribeMsgBean> cloudParams);
}
