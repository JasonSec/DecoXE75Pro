package ae;

import com.tplink.nbu.bean.traffic.TrafficResult;
import com.tplink.nbu.bean.traffic.TrafficUsageDetailParams;
import com.tplink.nbu.bean.traffic.TrafficUsageDetailResult;
import com.tplink.nbu.bean.traffic.TrafficUsageParams;
import com.tplink.nbu.bean.traffic.TrafficUsageResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface n {
    @POST("{url}/v1/traffic/retrieve-traffic-usage-detail")
    z<TrafficResult<TrafficUsageDetailResult>> a(@Path(encoded = true, value = "url") String str, @Body TrafficUsageDetailParams trafficUsageDetailParams);

    @POST("{url}/v1/traffic/page-traffic-usage")
    z<TrafficResult<TrafficUsageResult>> b(@Path(encoded = true, value = "url") String str, @Body TrafficUsageParams trafficUsageParams);
}
