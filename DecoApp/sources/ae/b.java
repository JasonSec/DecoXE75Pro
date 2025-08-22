package ae;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.nbu.bean.routerserver.afc.AfcCountryBean;
import io.reactivex.z;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface b {
    @POST("{url}/v1/afc/retrieve-support-countries")
    z<CloudResult<AfcCountryBean>> a(@Path(encoded = true, value = "url") String str);
}
