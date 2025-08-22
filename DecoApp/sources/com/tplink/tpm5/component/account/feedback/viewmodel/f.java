package com.tplink.tpm5.component.account.feedback.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Build;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtputility.log.tiny.d;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.bean.FaqsParamBean;
import com.tplink.tpm5.component.core.h;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.jetbrains.annotations.NotNull;

public class f extends h {

    /* renamed from: o  reason: collision with root package name */
    private static final String f58478o = "http://192.168.1.1:30000/log_export/feedback.log";

    /* renamed from: e  reason: collision with root package name */
    private com.tplink.tpm5.component.account.feedback.repository.b f58479e;

    /* renamed from: f  reason: collision with root package name */
    private final MeshNetworkManager f58480f = ((MeshNetworkManager) c.c(this.f60392b).a(MeshNetworkManager.class));

    /* renamed from: g  reason: collision with root package name */
    private final AppDataStoreDAO f58481g = AppDataStoreDAO.A();

    /* renamed from: h  reason: collision with root package name */
    private String f58482h;

    /* renamed from: i  reason: collision with root package name */
    private final AtomicBoolean f58483i;

    /* renamed from: j  reason: collision with root package name */
    private String f58484j;

    /* renamed from: k  reason: collision with root package name */
    private final AtomicBoolean f58485k;

    /* renamed from: l  reason: collision with root package name */
    private io.reactivex.disposables.b f58486l;

    /* renamed from: m  reason: collision with root package name */
    private io.reactivex.disposables.b f58487m;

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f58488n = new f0<>();

    private static class b implements X509TrustManager {
        private b() {
        }

        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            if (x509CertificateArr == null || x509CertificateArr.length == 0) {
                throw new IllegalArgumentException("Certificate is null or empty");
            } else if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("Authtype is null or empty");
            } else if (!str.equalsIgnoreCase("ECDHE_RSA") && !str.equalsIgnoreCase("ECDHE_ECDSA") && !str.equalsIgnoreCase("RSA") && !str.equalsIgnoreCase("ECDSA")) {
                throw new CertificateException("Certificate is not trust");
            }
        }

        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public f(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        com.tplink.libtpnetwork.mesh.context.c cVar2 = this.f60585c;
        if (cVar2 != null) {
            this.f58479e = (com.tplink.tpm5.component.account.feedback.repository.b) t.a(cVar2, com.tplink.tpm5.component.account.feedback.repository.b.class);
        }
        this.f58482h = "";
        this.f58484j = "";
        this.f58483i = new AtomicBoolean(false);
        this.f58485k = new AtomicBoolean(false);
    }

    private String i() {
        try {
            return getApplication().getResources().getConfiguration().locale.getCountry();
        } catch (Exception unused) {
            return "EN";
        }
    }

    private String m() {
        try {
            String language = getApplication().getResources().getConfiguration().locale.getLanguage();
            return language.equalsIgnoreCase("pt_BR") ? "br" : language;
        } catch (Exception unused) {
            return "en";
        }
    }

    private String p(String str) throws Exception {
        String headerField;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(false);
        httpURLConnection.setRequestMethod("GET");
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode != 200) {
            return (responseCode != 307 || (headerField = httpURLConnection.getHeaderField("Location")) == null || !headerField.contains("https")) ? "" : q(headerField);
        }
        int contentLength = httpURLConnection.getContentLength();
        byte[] bArr = new byte[contentLength];
        byte[] bArr2 = new byte[1024];
        InputStream inputStream = httpURLConnection.getInputStream();
        int i10 = 0;
        while (true) {
            int read = inputStream.read(bArr2);
            if (read == -1) {
                break;
            }
            System.arraycopy(bArr2, 0, bArr, i10, read);
            i10 += read;
        }
        return i10 != contentLength ? "" : Base64.encodeToString(bArr, 2);
    }

    private String q(String str) throws Exception {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
        httpsURLConnection.setConnectTimeout(5000);
        httpsURLConnection.setReadTimeout(5000);
        httpsURLConnection.setDoInput(true);
        httpsURLConnection.setDoOutput(false);
        httpsURLConnection.setRequestMethod("GET");
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init((KeyManager[]) null, new TrustManager[]{new b()}, new SecureRandom());
        httpsURLConnection.setSSLSocketFactory(instance.getSocketFactory());
        httpsURLConnection.setHostnameVerifier(new e());
        if (httpsURLConnection.getResponseCode() != 200) {
            return "";
        }
        int contentLength = httpsURLConnection.getContentLength();
        byte[] bArr = new byte[contentLength];
        byte[] bArr2 = new byte[1024];
        InputStream inputStream = httpsURLConnection.getInputStream();
        int i10 = 0;
        while (true) {
            int read = inputStream.read(bArr2);
            if (read == -1) {
                break;
            }
            System.arraycopy(bArr2, 0, bArr, i10, read);
            i10 += read;
        }
        return i10 != contentLength ? "" : Base64.encodeToString(bArr, 2);
    }

    private z<String> readAppLogSync() {
        return z.fromFuture(d.g(getApplication()).e()).doOnNext(new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 t(Boolean bool) throws Exception {
        return bool.booleanValue() ? z.just(Boolean.TRUE) : this.f58481g.v();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Boolean bool) throws Exception {
        this.f58488n.n(bool);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean v(String str, SSLSession sSLSession) {
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(String str) throws Exception {
        this.f58482h = str;
        this.f58483i.set(true);
    }

    /* access modifiers changed from: private */
    public void y(String str) throws Exception {
        this.f58484j = p(str);
        this.f58485k.set(true);
    }

    public boolean A() {
        return !this.f58480f.d2() && this.f60585c.y0() != null && "other".equals(this.f60585c.y0().getProvider());
    }

    public String getAppEncryptLog() {
        return this.f58482h;
    }

    public void h() {
        this.f58481g.X0(true);
    }

    public boolean isAppLogEnable() {
        return this.f58483i.get();
    }

    public boolean isFirstTimeApplyCameraPermission() {
        return this.f58481g.h0();
    }

    public String j() {
        return this.f58484j;
    }

    public FaqsParamBean k(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        TCAccountBean d10 = this.f60392b.d();
        String m10 = m();
        String format = new SimpleDateFormat("yyyyMMddHHmm", Locale.US).format(new Timestamp(System.currentTimeMillis()));
        String i10 = i();
        String m11 = PlatformUtils.m(getApplication());
        String lowerCase = (AppPlatform.ANDROID + Build.VERSION.RELEASE).toLowerCase();
        if (d10 != null) {
            str3 = d10.getCloudUserName() == null ? "" : d10.getCloudUserName();
            str2 = d10.getNickName() == null ? "" : d10.getNickName();
            str4 = d10.getToken() == null ? "" : d10.getToken();
        } else {
            str4 = "";
            str3 = str4;
            str2 = str3;
        }
        GenericDevice l10 = l();
        String hardwareVersion = l10 == null ? "" : l10.getHardwareVersion();
        String firmwareVersion = l10 == null ? "" : l10.getFirmwareVersion();
        String deviceModel = l10 == null ? "" : l10.getDeviceModel();
        String deviceId = l10 == null ? "" : l10.getDeviceId();
        String deviceType = l10 == null ? "HOMEWIFISYSTEM" : l10.getDeviceType();
        String str9 = Build.BRAND;
        if (str9 == null || (str8 = Build.MODEL) == null) {
            str7 = "";
            str5 = deviceType;
        } else {
            str7 = "";
            String str10 = Build.DEVICE;
            str5 = deviceType;
            if (str10 != null) {
                str6 = str9 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str8 + "(" + str10 + ")";
                FaqsParamBean faqsParamBean = new FaqsParamBean();
                faqsParamBean.setModeltype(getApplication().getString(R.string.app_name));
                faqsParamBean.setArea(m10);
                faqsParamBean.setTimeStamp(format);
                faqsParamBean.setCountry(i10);
                faqsParamBean.setAppVersion(m11);
                faqsParamBean.setMobileOsVersion(lowerCase);
                faqsParamBean.setId(str3);
                faqsParamBean.setName(str2);
                faqsParamBean.setProductModel(deviceModel);
                faqsParamBean.setHardwareVersion(hardwareVersion);
                faqsParamBean.setFirmwareVersion(firmwareVersion);
                faqsParamBean.setMobileType(str6);
                faqsParamBean.setToken(str4);
                faqsParamBean.setAuthorization(str4);
                faqsParamBean.setAppType(getApplication().getString(R.string.app_name));
                faqsParamBean.setPlatform("Android");
                faqsParamBean.setDeviceId(deviceId);
                faqsParamBean.setShowISPContactInfo(Boolean.valueOf(A()));
                faqsParamBean.setErrorInfoJson(str);
                faqsParamBean.setProductType(str5);
                faqsParamBean.setUploadLogSupport(Boolean.TRUE);
                faqsParamBean.setAppLogFileName("Deco".toLowerCase() + m11 + "_" + lowerCase + "_sys_log_app.log");
                faqsParamBean.setDutLogFileName("Deco".toLowerCase() + m11 + "_" + lowerCase + "_sys_log_dut.log");
                return faqsParamBean;
            }
        }
        str6 = str7;
        FaqsParamBean faqsParamBean2 = new FaqsParamBean();
        faqsParamBean2.setModeltype(getApplication().getString(R.string.app_name));
        faqsParamBean2.setArea(m10);
        faqsParamBean2.setTimeStamp(format);
        faqsParamBean2.setCountry(i10);
        faqsParamBean2.setAppVersion(m11);
        faqsParamBean2.setMobileOsVersion(lowerCase);
        faqsParamBean2.setId(str3);
        faqsParamBean2.setName(str2);
        faqsParamBean2.setProductModel(deviceModel);
        faqsParamBean2.setHardwareVersion(hardwareVersion);
        faqsParamBean2.setFirmwareVersion(firmwareVersion);
        faqsParamBean2.setMobileType(str6);
        faqsParamBean2.setToken(str4);
        faqsParamBean2.setAuthorization(str4);
        faqsParamBean2.setAppType(getApplication().getString(R.string.app_name));
        faqsParamBean2.setPlatform("Android");
        faqsParamBean2.setDeviceId(deviceId);
        faqsParamBean2.setShowISPContactInfo(Boolean.valueOf(A()));
        faqsParamBean2.setErrorInfoJson(str);
        faqsParamBean2.setProductType(str5);
        faqsParamBean2.setUploadLogSupport(Boolean.TRUE);
        faqsParamBean2.setAppLogFileName("Deco".toLowerCase() + m11 + "_" + lowerCase + "_sys_log_app.log");
        faqsParamBean2.setDutLogFileName("Deco".toLowerCase() + m11 + "_" + lowerCase + "_sys_log_dut.log");
        return faqsParamBean2;
    }

    public GenericDevice l() {
        com.tplink.libtpnetwork.mesh.context.c cVar = this.f60585c;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    public LiveData<Boolean> n() {
        return this.f58488n;
    }

    public void o() {
        this.f58481g.V().flatMap(new c(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new d(this));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        io.reactivex.disposables.b bVar = this.f58486l;
        if (bVar != null && !bVar.isDisposed()) {
            this.f58486l.isDisposed();
            this.f58486l = null;
        }
        io.reactivex.disposables.b bVar2 = this.f58487m;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f58487m.isDisposed();
            this.f58487m = null;
        }
    }

    public boolean r() {
        com.tplink.libtpnetwork.mesh.context.c cVar = this.f60585c;
        return cVar != null && !cVar.G() && this.f60585c.O2();
    }

    public void readAppEncryptLog() {
        this.f58486l = readAppLogSync().subscribe();
    }

    public boolean s() {
        return this.f58485k.get();
    }

    public void setCameraPermissionApply() {
        this.f58481g.Q0();
    }

    public void x() {
        if (this.f58479e != null && r() && l() != null) {
            this.f58487m = this.f58479e.f().onErrorReturnItem(f58478o).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new b(this));
        }
    }

    public void z() {
        this.f58481g.G1();
    }
}
