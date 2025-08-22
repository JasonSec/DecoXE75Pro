package ae;

import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import com.tplink.nbu.bean.abtest.AbTestResult;
import io.reactivex.z;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface a {
    @GET("{url}/v1/task/user")
    z<AbTestResult<AbTestInfoResult>> a(@Path(encoded = true, value = "url") String str, @Header("X-Authorization-JWT") String str2, @Query("accountId") String str3, @Query("testId") String str4, @Query("countryCode") String str5);
}
