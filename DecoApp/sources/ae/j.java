package ae;

import com.tplink.nbu.bean.matter.MatterICACParams;
import com.tplink.nbu.bean.matter.MatterICACResult;
import com.tplink.nbu.bean.matter.MatterNodeIdParams;
import com.tplink.nbu.bean.matter.MatterNodeIdResult;
import com.tplink.nbu.bean.matter.MatterPaaListResult;
import com.tplink.nbu.bean.matter.MatterResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface j {

    /* renamed from: a  reason: collision with root package name */
    public static final String f53526a = "https://on.dcl.csa-iot.org";

    @POST("{url}/v1/matter-setup/app/controllee/info")
    z<MatterResult<MatterNodeIdResult>> a(@Path(encoded = true, value = "url") String str, @Body MatterNodeIdParams matterNodeIdParams);

    @POST("{url}/v1/matter-setup/app/controller/info")
    z<MatterResult<MatterICACResult>> b(@Path(encoded = true, value = "url") String str, @Body MatterICACParams matterICACParams);

    @GET("{url}/dcl/pki/certificates")
    @Headers({"query-params-required:false"})
    z<MatterPaaListResult> c(@Path(encoded = true, value = "url") String str);
}
