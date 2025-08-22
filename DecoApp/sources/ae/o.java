package ae;

import io.reactivex.z;
import java.util.Map;
import okhttp3.c0;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.PartMap;
import retrofit2.http.Url;
import retrofit2.s;

public interface o {
    @PUT
    @Multipart
    @Headers({"nbu-headers-required:false"})
    z<s<Void>> a(@Url String str, @HeaderMap Map<String, String> map, @PartMap Map<String, c0> map2);

    @POST
    @Headers({"nbu-headers-required:false"})
    z<s<Void>> b(@Url String str, @HeaderMap Map<String, String> map, @Body c0 c0Var);

    @Multipart
    @POST
    @Headers({"nbu-headers-required:false"})
    z<s<Void>> c(@Url String str, @HeaderMap Map<String, String> map, @PartMap Map<String, c0> map2);

    @PUT
    @Headers({"nbu-headers-required:false"})
    z<s<Void>> d(@Url String str, @HeaderMap Map<String, String> map, @Body c0 c0Var);
}
