package ae;

import com.tplink.nbu.bean.cert.CertificateResult;
import com.tplink.nbu.bean.cert.NocCertificateParams;
import com.tplink.nbu.bean.cert.NocCertificateResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface e {
    @POST("{url}/v1/certificate/noc/app/apply")
    z<CertificateResult<NocCertificateResult>> a(@Path(encoded = true, value = "url") String str, @Body NocCertificateParams nocCertificateParams);
}
