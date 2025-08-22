package ae;

import com.tplink.nbu.bean.homecare.AdFilteringInsight;
import com.tplink.nbu.bean.homecare.AntivirusCommonResult;
import com.tplink.nbu.bean.homecare.AntivirusDetailStateResult;
import com.tplink.nbu.bean.homecare.AntivirusStateBean;
import com.tplink.nbu.bean.homecare.AntivirusStateModifyParams;
import com.tplink.nbu.bean.homecare.AntivirusStateModifyResult;
import com.tplink.nbu.bean.homecare.AppInfoListResult;
import com.tplink.nbu.bean.homecare.AppInfoParams;
import com.tplink.nbu.bean.homecare.AviraResult;
import com.tplink.nbu.bean.homecare.BlockedAdUrlsParams;
import com.tplink.nbu.bean.homecare.BlockedAdUrlsResult;
import com.tplink.nbu.bean.homecare.DeviceComponentResult;
import com.tplink.nbu.bean.homecare.DpiAppUsagesInfo;
import com.tplink.nbu.bean.homecare.DpiClientUsagesInfo;
import com.tplink.nbu.bean.homecare.DpiMonthlyReportResult;
import com.tplink.nbu.bean.homecare.DpiReportParams;
import com.tplink.nbu.bean.homecare.DurationResult;
import com.tplink.nbu.bean.homecare.FirmwareProviderInfoBean;
import com.tplink.nbu.bean.homecare.InsightsResult;
import com.tplink.nbu.bean.homecare.MaliciousContentListResult;
import com.tplink.nbu.bean.homecare.MaliciousContentParams;
import com.tplink.nbu.bean.homecare.MaliciousContentResult;
import com.tplink.nbu.bean.homecare.MessageConfigParams;
import com.tplink.nbu.bean.homecare.MessageConfigResult;
import com.tplink.nbu.bean.homecare.MessageResult;
import com.tplink.nbu.bean.homecare.MonthlyReportResult;
import com.tplink.nbu.bean.homecare.ProfileAvatarCompleteParams;
import com.tplink.nbu.bean.homecare.ProfileAvatarListParams;
import com.tplink.nbu.bean.homecare.ProfileAvatarListResult;
import com.tplink.nbu.bean.homecare.ProfileAvatarResult;
import com.tplink.nbu.bean.homecare.ProfileAvatarUpdateParams;
import com.tplink.nbu.bean.homecare.ProfileAvatarUploadParams;
import com.tplink.nbu.bean.homecare.ProfileAvatarUploadResult;
import com.tplink.nbu.bean.homecare.ProfileAvatarUrlBean;
import com.tplink.nbu.bean.homecare.ProfileElapsedTimeInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightParams;
import com.tplink.nbu.bean.homecare.ProfileInsightsInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsListResult;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import com.tplink.nbu.bean.homecare.PurchaseQualificationParams;
import com.tplink.nbu.bean.homecare.PurchaseQualificationResult;
import com.tplink.nbu.bean.homecare.ReportCommonResult;
import com.tplink.nbu.bean.homecare.SecurityEventsParams;
import com.tplink.nbu.bean.homecare.SecurityEventsResult;
import com.tplink.nbu.bean.homecare.TransitionFirmwareParams;
import com.tplink.nbu.bean.homecare.TransitionFirmwareResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface g {
    @GET("{url}/v1/services/insights-website")
    z<InsightsResult> A(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2, @Query("profileId") String str3, @Query("date") String str4, @Query("isAllFilterWebsite") boolean z10);

    @GET("{url}/v1/services/antivirus")
    z<AntivirusStateBean> B(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2);

    @GET("{url}/v1/protection/filtered-ads")
    z<AntivirusCommonResult<AdFilteringInsight>> C(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2);

    @GET("{url}/v1/services/duration")
    z<DurationResult> D(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2);

    @GET("{url}/v1/devices/components")
    z<DeviceComponentResult> E(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2, @Query("locale") String str3);

    @GET("{url}/v1/messages")
    z<MessageResult> F(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2, @Query("startTime") long j10, @Query("messageType") int... iArr);

    @POST("{url}/v1/profile/complete-avatar-upload")
    z<ProfileAvatarResult<ProfileAvatarUrlBean>> G(@Path(encoded = true, value = "url") String str, @Body ProfileAvatarCompleteParams profileAvatarCompleteParams);

    @POST("{url}/v1/services/list-malicious-contents")
    z<AntivirusCommonResult<MaliciousContentResult>> a(@Path(encoded = true, value = "url") String str, @Body MaliciousContentParams maliciousContentParams);

    @POST("{url}/v1/services/retrieve-period-insights")
    z<ProfileInsightsResult<ProfileInsightsInfo>> b(@Path(encoded = true, value = "url") String str, @Body ProfileInsightParams profileInsightParams);

    @PUT("{url}/v1/services/modify-antivirus-status")
    z<AntivirusCommonResult<AntivirusStateModifyResult>> c(@Path(encoded = true, value = "url") String str, @Body AntivirusStateModifyParams antivirusStateModifyParams);

    @POST("{url}/v1/services/get-daily-insights")
    z<ProfileInsightsResult<ProfileInsightsListResult>> d(@Path(encoded = true, value = "url") String str, @Body ProfileInsightParams profileInsightParams);

    @GET("{url}/v1/protection/blocked-ad-urls")
    z<AntivirusCommonResult<BlockedAdUrlsResult>> e(@Path(encoded = true, value = "url") String str, @Body BlockedAdUrlsParams blockedAdUrlsParams);

    @POST("{url}/v1/services/retrieve-daily-insights")
    z<ProfileInsightsResult<ProfileInsightsInfo>> f(@Path(encoded = true, value = "url") String str, @Body ProfileInsightParams profileInsightParams);

    @POST("{url}/v1/dpi/retrieve-period-report")
    z<ReportCommonResult<DpiMonthlyReportResult>> g(@Path(encoded = true, value = "url") String str, @Body DpiReportParams dpiReportParams);

    @POST("{url}/v1/dpi/retrieve-profile-app-usages")
    z<ProfileInsightsResult<DpiAppUsagesInfo>> h(@Path(encoded = true, value = "url") String str, @Body ProfileInsightParams profileInsightParams);

    @GET("{url}/v1/services/malicious-content-list")
    z<MaliciousContentListResult> i(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2);

    @GET("{url}/v1/messages/config")
    z<MessageConfigResult> j(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2);

    @GET("{url}/v1/services/get-antivirus-status")
    z<AntivirusCommonResult<AntivirusDetailStateResult>> k(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2);

    @POST("{url}/v1/services/retrieve-daily-elapsed-time")
    z<ProfileInsightsResult<ProfileElapsedTimeInfo>> l(@Path(encoded = true, value = "url") String str, @Body ProfileInsightParams profileInsightParams);

    @POST("{url}/v1/dpi/retrieve-profile-client-usages")
    z<ProfileInsightsResult<DpiClientUsagesInfo>> m(@Path(encoded = true, value = "url") String str, @Body ProfileInsightParams profileInsightParams);

    @POST("{url}/v1/services/list-security-events")
    z<AntivirusCommonResult<SecurityEventsResult>> n(@Path(encoded = true, value = "url") String str, @Body SecurityEventsParams securityEventsParams);

    @GET("{url}/v1/remote-token")
    z<AviraResult> o(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2);

    @POST("{url}/v1/profile/update-avatars")
    z<ProfileAvatarResult<Void>> p(@Path(encoded = true, value = "url") String str, @Body ProfileAvatarUpdateParams profileAvatarUpdateParams);

    @POST("{url}/v1/dpi/retrieve-profile-insights")
    z<ProfileInsightsResult<ProfileInsightsInfo>> q(@Path(encoded = true, value = "url") String str, @Body ProfileInsightParams profileInsightParams);

    @PUT("{url}/v1/messages/config")
    z<MessageConfigResult> r(@Path(encoded = true, value = "url") String str, @Body MessageConfigParams messageConfigParams);

    @POST("{url}/v1/profile/retrieve-changed-avatars")
    z<ProfileAvatarResult<ProfileAvatarListResult>> s(@Path(encoded = true, value = "url") String str, @Body ProfileAvatarListParams profileAvatarListParams);

    @PUT("{url}/v1/services/antivirus")
    z<AntivirusStateBean> t(@Path(encoded = true, value = "url") String str, @Body AntivirusStateBean antivirusStateBean);

    @POST("{url}/v1/dpi/list-app-icon-urls")
    z<ReportCommonResult<AppInfoListResult>> u(@Path(encoded = true, value = "url") String str, @Body AppInfoParams appInfoParams);

    @POST("{url}/v1/device/retrieve-supported-providers")
    z<ReportCommonResult<FirmwareProviderInfoBean>> v(@Path(encoded = true, value = "url") String str, @Body FirmwareProviderInfoBean firmwareProviderInfoBean);

    @POST("{url}/v1/profile/create-avatar-info")
    z<ProfileAvatarResult<ProfileAvatarUploadResult>> w(@Path(encoded = true, value = "url") String str, @Body ProfileAvatarUploadParams profileAvatarUploadParams);

    @POST("{url}/v1/account/list-purchase-qualifications")
    z<ReportCommonResult<PurchaseQualificationResult>> x(@Path(encoded = true, value = "url") String str, @Body PurchaseQualificationParams purchaseQualificationParams);

    @GET("{url}/v1/services/monthly-report")
    z<MonthlyReportResult> y(@Path(encoded = true, value = "url") String str, @Query("deviceId") String str2, @Query("rangeOfDate") String str3);

    @POST("{url}/app/transition-firmware")
    @Headers({"Authorization-Required:false"})
    z<TransitionFirmwareResult> z(@Path(encoded = true, value = "url") String str, @Body TransitionFirmwareParams transitionFirmwareParams);
}
