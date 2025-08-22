package ae;

import com.tplink.nbu.bean.alexa.AccountLinkStatusResult;
import com.tplink.nbu.bean.alexa.ActivateParams;
import io.reactivex.a;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface c {
    @POST("{url}/v1/public/auth/tplink-router")
    a a(@Path(encoded = true, value = "url") String str, @Body ActivateParams activateParams);

    @GET("{url}/v1/public/auth/tplink-router")
    z<AccountLinkStatusResult> b(@Path(encoded = true, value = "url") String str);
}
