package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.libtpnetwork.cloud.basic.bean.AppConfigureParams;
import com.tplink.libtpnetwork.cloud.basic.bean.AppConfigureResult;
import com.tplink.nbu.bean.homecare.ReportCommonResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface c {
    @POST("{url}/v1/cloud-config/get-app-configuration")
    @Headers({"signature-required:true"})
    z<ReportCommonResult<AppConfigureResult>> a(@Path(encoded = true, value = "url") String str, @Body AppConfigureParams appConfigureParams);
}
