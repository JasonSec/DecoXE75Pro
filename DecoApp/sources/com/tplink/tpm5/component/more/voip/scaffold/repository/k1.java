package com.tplink.tpm5.component.more.voip.scaffold.repository;

import android.annotation.SuppressLint;
import android.util.Base64;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceFileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceDownloadParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailListParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailModifyParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailUnreadListParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceDownloadResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailListResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailRemoveResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailUnreadListResult;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import ol.g;
import ol.o;

public class k1 extends d {

    /* renamed from: a  reason: collision with root package name */
    private VoiceMailListResult f68836a = null;

    /* renamed from: b  reason: collision with root package name */
    private VoiceMailSettingBean f68837b = null;

    /* renamed from: c  reason: collision with root package name */
    private VoiceMailUnreadListResult f68838c = null;

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<VoiceMailListResult>> f68839d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final f0<k<VoiceMailUnreadListResult>> f68840e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<k<VoiceMailSettingBean>> f68841f = new f0<>();

    static class a implements X509TrustManager {
        a() {
        }

        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    protected k1(c cVar) {
        super(cVar);
    }

    private String B(File file) {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = null;
        try {
            fileInputStream = new FileInputStream(file);
            messageDigest = MessageDigest.getInstance("MD5");
            while (true) {
                int read = fileInputStream.read(bArr, 0, 1024);
                if (read == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, read);
            }
            fileInputStream.close();
        } catch (IOException | NoSuchAlgorithmException e10) {
            e10.printStackTrace();
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        return messageDigest != null ? u(messageDigest.digest()) : "";
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoiceMailListResult L(String str, Boolean bool) throws Exception {
        VoiceMailListResult voiceMailListResult = this.f68836a;
        if (!(voiceMailListResult == null || voiceMailListResult.getVoiceMailList() == null)) {
            for (VoiceMailBean id2 : this.f68836a.getVoiceMailList()) {
                File file = new File(str + id2.getId());
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
            }
            this.f68836a.setVoiceMailList((List<VoiceMailBean>) null);
            VoiceMailUnreadListResult voiceMailUnreadListResult = this.f68838c;
            if (voiceMailUnreadListResult != null) {
                voiceMailUnreadListResult.setUnreadCount(0);
                this.f68838c.setVoiceMailList((List<VoiceMailBean>) null);
                this.f68840e.n(k.m(this.f68838c));
            }
        }
        return this.f68836a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z M(String str, boolean z10, String str2, String str3, String str4) throws Exception {
        File file = new File(str4);
        return (!file.exists() || !(B(file) == null ? "" : B(file)).equals(str)) ? A(z10, str2, str3) : z.just(new VoiceDownloadResult(str4, (String) null, (String) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoiceFileBean N(boolean z10, String str, String str2, VoiceDownloadResult voiceDownloadResult) throws Exception {
        if (z10) {
            return new VoiceFileBean(str, voiceDownloadResult.getAudioFile());
        }
        if (voiceDownloadResult.getRawKey() == null && voiceDownloadResult.getIvKey() == null) {
            return new VoiceFileBean(str, str2 + str);
        }
        return z(str2, str, voiceDownloadResult.getAudioFile(), voiceDownloadResult.getRawKey(), voiceDownloadResult.getIvKey());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean O(String str, SSLSession sSLSession) {
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoiceDownloadResult P(boolean z10, String str, String str2, VoiceDownloadResult voiceDownloadResult) throws Exception {
        if (z10) {
            return new VoiceDownloadResult(w(voiceDownloadResult.getAudioFile(), str, str2), voiceDownloadResult.getRawKey(), voiceDownloadResult.getIvKey());
        }
        return new VoiceDownloadResult((voiceDownloadResult.getProtocol() + "://" + ((c) this.networkContext).o() + ":" + voiceDownloadResult.getPort()) + voiceDownloadResult.getAudioFile(), voiceDownloadResult.getRawKey(), voiceDownloadResult.getIvKey());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int Q(VoiceMailBean voiceMailBean, VoiceMailBean voiceMailBean2) {
        return (int) (voiceMailBean2.getDate() - voiceMailBean.getDate());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoiceMailUnreadListResult R(VoiceMailUnreadListResult voiceMailUnreadListResult) throws Exception {
        this.f68838c = voiceMailUnreadListResult;
        Collections.sort(voiceMailUnreadListResult.getVoiceMailList(), new y0());
        return this.f68838c;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int S(VoiceMailBean voiceMailBean, VoiceMailBean voiceMailBean2) {
        return (int) (voiceMailBean2.getDate() - voiceMailBean.getDate());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoiceMailListResult T(VoiceMailListResult voiceMailListResult) throws Exception {
        this.f68836a = voiceMailListResult;
        Collections.sort(voiceMailListResult.getVoiceMailList(), new c1());
        return this.f68836a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoiceMailSettingBean U(VoiceMailSettingBean voiceMailSettingBean) throws Exception {
        this.f68837b = voiceMailSettingBean;
        return voiceMailSettingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoiceMailListResult W(String str, VoiceMailRemoveParams voiceMailRemoveParams, VoiceMailRemoveResult voiceMailRemoveResult) throws Exception {
        File file = new File(str + voiceMailRemoveParams.getVoiceMailList().get(0));
        if (file.exists() && file.isFile()) {
            file.delete();
        }
        e0(voiceMailRemoveParams, voiceMailRemoveResult);
        return this.f68836a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoiceMailSettingBean X(VoiceMailSettingBean voiceMailSettingBean, Boolean bool) throws Exception {
        this.f68837b = voiceMailSettingBean;
        return voiceMailSettingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VoiceMailSettingBean Y(Throwable th2) throws Exception {
        return this.f68837b;
    }

    private void b0(List<String> list) {
        for (String next : list) {
            Iterator<VoiceMailBean> it2 = this.f68836a.getVoiceMailList().iterator();
            while (it2.hasNext()) {
                if (next.equals(it2.next().getId())) {
                    it2.remove();
                }
            }
        }
        VoiceMailUnreadListResult voiceMailUnreadListResult = this.f68838c;
        if (voiceMailUnreadListResult != null && voiceMailUnreadListResult.getVoiceMailList() != null) {
            Iterator<VoiceMailBean> it3 = this.f68838c.getVoiceMailList().iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (!list.isEmpty() && it3.next().getId().equals(list.get(0))) {
                        it3.remove();
                        this.f68838c.setUnreadCountDecrease();
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f68840e.n(k.m(this.f68838c));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: d0 */
    public void V(VoiceMailModifyParams voiceMailModifyParams) {
        VoiceMailListResult voiceMailListResult = this.f68836a;
        if (voiceMailListResult != null && voiceMailListResult.getVoiceMailList() != null && voiceMailModifyParams != null && voiceMailModifyParams.getVoiceMailList() != null) {
            for (VoiceMailModifyParams.VoiceMailModifyBean next : voiceMailModifyParams.getVoiceMailList()) {
                Iterator<VoiceMailBean> it2 = this.f68836a.getVoiceMailList().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    VoiceMailBean next2 = it2.next();
                    if (voiceMailModifyParams.getVoiceMailList() != null && !voiceMailModifyParams.getVoiceMailList().isEmpty() && next2.getId().equals(next.getId())) {
                        next2.setStatus(next.getStatus());
                        break;
                    }
                }
            }
        }
    }

    private void e0(VoiceMailRemoveParams voiceMailRemoveParams, VoiceMailRemoveResult voiceMailRemoveResult) {
        VoiceMailListResult voiceMailListResult = this.f68836a;
        if (voiceMailListResult != null && voiceMailListResult.getVoiceMailList() != null) {
            ArrayList arrayList = new ArrayList();
            if (voiceMailRemoveResult == null || voiceMailRemoveResult.getVoiceMailList() == null) {
                arrayList.addAll(voiceMailRemoveParams.getVoiceMailList());
            } else {
                s(arrayList, voiceMailRemoveResult);
            }
            b0(arrayList);
        }
    }

    private void s(List<String> list, VoiceMailRemoveResult voiceMailRemoveResult) {
        for (VoiceMailRemoveResult.VoiceMailRemoveBean next : voiceMailRemoveResult.getVoiceMailList()) {
            if (next.getErrorCode() == 0) {
                list.add(next.getId());
            }
        }
    }

    private byte[] t(byte[] bArr, String str, String str2) throws Exception {
        return new com.tplink.libtputility.security.a(xd.a.v(str), xd.a.v(str2)).c(bArr);
    }

    public static String u(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() < 2) {
                sb2.append(0);
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    private void x(String str, String str2, String str3, String str4, byte[] bArr) {
        FileOutputStream fileOutputStream;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        byte[] bArr2 = new byte[0];
        try {
            bArr2 = t(bArr, str3, str4);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            fileOutputStream = new FileOutputStream(str + str2);
            fileOutputStream.write(bArr2);
            fileOutputStream.close();
            return;
        } catch (IOException e11) {
            td.a.i(e11, "", new Object[0]);
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    private VoiceFileBean z(String str, String str2, String str3, String str4, String str5) throws IOException, NoSuchAlgorithmException, KeyManagementException {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str3).openConnection();
        httpsURLConnection.setConnectTimeout(5000);
        httpsURLConnection.setReadTimeout(10000);
        httpsURLConnection.setDoInput(true);
        httpsURLConnection.setDoOutput(false);
        httpsURLConnection.setRequestMethod("GET");
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init((KeyManager[]) null, new TrustManager[]{new a()}, new SecureRandom());
        httpsURLConnection.setSSLSocketFactory(instance.getSocketFactory());
        httpsURLConnection.setHostnameVerifier(new b1());
        int responseCode = httpsURLConnection.getResponseCode();
        if (responseCode == 200) {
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
            if (i10 == contentLength) {
                x(str, str2, str4, str5, bArr);
                return new VoiceFileBean(str2, str + str2);
            }
        }
        throw new IOException("HTTP ResponseCode: " + responseCode);
    }

    public z<VoiceDownloadResult> A(boolean z10, String str, String str2) {
        return postRequestForGet((short) r.f56429s5, new VoiceDownloadParams(str, z10), VoiceDownloadResult.class, z10 ? 180 : 30).x0(new g1(this, z10, str, str2)).t1(b.d()).N1();
    }

    public z<VoiceMailUnreadListResult> C(int i10) {
        return postRequestForGet(r.f56440t5, new VoiceMailUnreadListParams(i10), VoiceMailUnreadListResult.class, new i1(this), (g<Throwable>) null, (String) null, this.f68840e).N1();
    }

    public z<VoiceMailListResult> D(int i10) {
        return postRequestForGet(r.f56363m5, new VoiceMailListParams(i10), VoiceMailListResult.class, new a1(this), (g<Throwable>) null, (String) null, this.f68839d).N1();
    }

    public LiveData<k<VoiceMailListResult>> E() {
        return this.f68839d;
    }

    public VoiceMailListResult F() {
        return this.f68836a;
    }

    public z<VoiceMailSettingBean> G() {
        return postRequestForGet(r.f56407q5, null, VoiceMailSettingBean.class, new w0(this), (g<Throwable>) null, (String) null, this.f68841f).N1();
    }

    public LiveData<k<VoiceMailSettingBean>> H() {
        return this.f68841f;
    }

    public VoiceMailSettingBean I() {
        if (this.f68837b == null) {
            this.f68837b = new VoiceMailSettingBean();
        }
        return this.f68837b;
    }

    public LiveData<k<VoiceMailUnreadListResult>> J() {
        return this.f68840e;
    }

    public VoiceMailUnreadListResult K() {
        return this.f68838c;
    }

    public io.reactivex.a Z(VoiceMailModifyParams voiceMailModifyParams) {
        return postRequestForSet(r.f56385o5, voiceMailModifyParams, Boolean.class).t0().M(new f1(this, voiceMailModifyParams));
    }

    public io.reactivex.a a0(String str, VoiceMailRemoveParams voiceMailRemoveParams) {
        return postRequestForSet(r.f56374n5, voiceMailRemoveParams, VoiceMailRemoveResult.class, VoiceMailListResult.class, new VoiceMailRemoveResult(), (Callable) null, new h1(this, str, voiceMailRemoveParams), (o) null, (String) null, this.f68839d).t0();
    }

    public io.reactivex.a c0(VoiceMailSettingBean voiceMailSettingBean) {
        return postRequestForSet(r.f56418r5, voiceMailSettingBean, Boolean.class, VoiceMailSettingBean.class, Boolean.TRUE, (Callable) null, new d1(this, voiceMailSettingBean), new e1(this), (String) null, this.f68841f).t0();
    }

    public io.reactivex.a v(String str) {
        return postRequestForSet(r.f56396p5, null, Boolean.class, VoiceMailListResult.class, Boolean.TRUE, (Callable) null, new z0(this, str), (o) null, (String) null, this.f68839d).t0();
    }

    public String w(String str, String str2, String str3) throws IOException {
        if (str == null) {
            return null;
        }
        String str4 = str3 + str2;
        File file = new File(str3);
        if (!file.exists()) {
            file.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(str4);
        try {
            fileOutputStream.write(Base64.decode(str, 0));
            fileOutputStream.close();
            return str4;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public z<VoiceFileBean> y(boolean z10, String str, String str2, String str3) {
        return z.just(str3 + str).flatMap(new j1(this, str2, z10, str, str3)).map(new x0(this, z10, str, str3));
    }
}
