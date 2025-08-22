package com.tplink.lib.networktoolsbox.ui.settings.viewModel;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.util.Base64;
import androidx.lifecycle.m0;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.StorageRepository;
import com.tplink.lib.networktoolsbox.ui.settings.model.FaqsParamBean;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import com.tplink.libtputility.security.c;
import gm.l;
import io.netty.handler.codec.http.HttpHeaders;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import up.a;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 02\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u000fJ\u0006\u0010\u0016\u001a\u00020\u0003J\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u0018\u001a\u00020\u000fR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010\"\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00061"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/viewModel/SettingsViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lio/reactivex/z;", "", "readAppLogSync", "urlParams", "enc", "urlParamsEncode", "originData", "getRsaEncryptData", "getFaqsPostData", "Landroid/content/Context;", "ct", "getCountry", "getLanguage", "Lkotlin/d1;", "onCleared", "context", "", "initPrivacySetting", "isAppLogEnable", "readAppEncryptLog", "getFaqsPostBody", "isFirstTimeApplyCameraPermission", "setCameraPermissionApply", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "storageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "Lio/reactivex/disposables/b;", "disposableAppLog", "Lio/reactivex/disposables/b;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isAppLogRead$delegate", "Lkotlin/p;", "isAppLogRead", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "appEncryptLog", "Ljava/lang/String;", "getAppEncryptLog", "()Ljava/lang/String;", "setAppEncryptLog", "(Ljava/lang/String;)V", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SettingsViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    @NotNull
    private static final String FIRST_TIME_APPLY_CAMERA_PERMISSION = "first_time_apply_camera_permission";
    @Nullable
    private String appEncryptLog = "";
    @Nullable
    private b disposableAppLog;
    @NotNull
    private final p isAppLogRead$delegate = r.a(SettingsViewModel$isAppLogRead$2.INSTANCE);
    @NotNull
    private final StorageRepository storageRepo = ((StorageRepository) getKoin().y().t(n0.d(StorageRepository.class), (a) null, (gm.a<tp.a>) null));

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/viewModel/SettingsViewModel$Companion;", "", "()V", "FIRST_TIME_APPLY_CAMERA_PERMISSION", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SettingsViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        f0.p(application, "application");
        f0.p(m0Var, "savedStateHandle");
    }

    private final String getCountry(Context context) {
        try {
            String country = context.getResources().getConfiguration().locale.getCountry();
            f0.o(country, "{\n            ct.resourc….locale.country\n        }");
            return country;
        } catch (Exception unused) {
            return "EN";
        }
    }

    private final String getFaqsPostData() {
        String str;
        String str2;
        String str3;
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMddHHmmss", locale);
        String format = simpleDateFormat.format(timestamp);
        String str4 = Build.BRAND;
        if (str4 == null || (str2 = Build.MODEL) == null || (str3 = Build.DEVICE) == null) {
            str = "";
        } else {
            str = str4 + ' ' + str2 + '(' + str3 + ')';
        }
        FaqsParamBean faqsParamBean = new FaqsParamBean("wifi-toolkit");
        faqsParamBean.setAppLogFileName("app_log_" + simpleDateFormat2.format(timestamp) + ".log");
        faqsParamBean.setAppVersion(PlatformUtils.n(getApplication(), getApp().getPackageName()));
        Application application = getApplication();
        f0.o(application, "getApplication()");
        faqsParamBean.setArea(getLanguage(application));
        Application application2 = getApplication();
        f0.o(application2, "getApplication()");
        faqsParamBean.setCountry(getCountry(application2));
        Locale locale2 = Locale.getDefault();
        f0.o(locale2, "getDefault()");
        String lowerCase = (AppPlatform.ANDROID + Build.VERSION.RELEASE).toLowerCase(locale2);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        faqsParamBean.setMobileOsVersion(lowerCase);
        faqsParamBean.setMobileType(str);
        faqsParamBean.setTimeStamp(format);
        faqsParamBean.setUploadLogSupport(Boolean.TRUE);
        return faqsParamBean.toString();
    }

    private final String getLanguage(Context context) {
        try {
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (u.K1(language, "pt_BR", true)) {
                language = "br";
            }
            f0.o(language, "{\n            val langua…} else language\n        }");
            return language;
        } catch (Exception unused) {
            return "en";
        }
    }

    private final String getRsaEncryptData(String str) {
        td.a.c(str);
        try {
            byte[] encode = Base64.encode(new c.b().d(PlainEncryptKeyDelegate.e()).a().i(str), 2);
            f0.o(encode, HttpHeaders.Values.BASE64);
            return new String(encode, d.f92868b);
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* access modifiers changed from: private */
    public final AtomicBoolean isAppLogRead() {
        return (AtomicBoolean) this.isAppLogRead$delegate.getValue();
    }

    private final z<String> readAppLogSync() {
        z<T> doOnNext = z.fromFuture(com.tplink.libtputility.log.tiny.d.g(getApplication()).e()).doOnNext(new a(new SettingsViewModel$readAppLogSync$1(this)));
        f0.o(doOnNext, "private fun readAppLogSy…set(true)\n        }\n    }");
        return doOnNext;
    }

    /* access modifiers changed from: private */
    public static final void readAppLogSync$lambda$0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String urlParamsEncode(String str, String str2) {
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    @Nullable
    public final String getAppEncryptLog() {
        return this.appEncryptLog;
    }

    @NotNull
    public final String getFaqsPostBody() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params", urlParamsEncode(getRsaEncryptData(getFaqsPostData()), "UTF-8"));
            str = jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            str = "";
        }
        f0.o(str, "try {\n            jsonOb…\n            \"\"\n        }");
        return str;
    }

    public final boolean initPrivacySetting(@NotNull Context context) {
        f0.p(context, "context");
        return com.tplink.lib.networktoolsbox.common.utils.b.f54049a.a(context);
    }

    public final boolean isAppLogEnable() {
        return isAppLogRead().get();
    }

    public final boolean isFirstTimeApplyCameraPermission() {
        return this.storageRepo.getSPBoolean(FIRST_TIME_APPLY_CAMERA_PERMISSION, true);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.disposableAppLog;
        if (bVar != null) {
            f0.m(bVar);
            if (!bVar.isDisposed()) {
                b bVar2 = this.disposableAppLog;
                f0.m(bVar2);
                bVar2.isDisposed();
                this.disposableAppLog = null;
            }
        }
    }

    public final void readAppEncryptLog() {
        this.disposableAppLog = readAppLogSync().subscribe();
    }

    public final void setAppEncryptLog(@Nullable String str) {
        this.appEncryptLog = str;
    }

    public final void setCameraPermissionApply() {
        this.storageRepo.setSPBoolean(FIRST_TIME_APPLY_CAMERA_PERMISSION, false);
    }
}
