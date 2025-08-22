package lb;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.tool.params.IpLocationParams;
import com.tplink.cloud.bean.tool.params.LookupMacVendorParams;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import com.tplink.cloud.bean.tool.result.IpLocationResult;
import com.tplink.cloud.bean.tool.result.LookupMacVendorResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface l {
    @POST("{url}/api/v2/tool/lookupMacVendor")
    @Headers({"token-required:false", "signature-required:true"})
    z<CloudResult<LookupMacVendorResult>> a(@Path(encoded = true, value = "url") String str, @Body LookupMacVendorParams lookupMacVendorParams);

    @POST("{url}/api/v2/tool/getCurrentConnectionIpInfo")
    @Headers({"token-required:false", "signature-required:true"})
    z<CloudResult<ConnectionIpInfoResult>> b(@Path(encoded = true, value = "url") String str);

    @POST("{url}/api/v2/tool/getIpLocation")
    @Headers({"token-required:false", "signature-required:true"})
    z<CloudResult<IpLocationResult>> c(@Path(encoded = true, value = "url") String str, @Body IpLocationParams ipLocationParams);
}
