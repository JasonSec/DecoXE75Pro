package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.bumptech.glide.signature.e;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.wireless.bean.CaptivePortalImageBean;
import com.tplink.tpm5.component.more.wireless.bean.CaptivePortalPreviewBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.repository.i;
import com.tplink.tpm5.component.more.wireless.view.CaptivePortalLoginPageLogoSettingFragment;
import com.tplink.tpm5.component.more.wireless.view.CaptivePortalLoginPageSettingFragment;
import com.tplink.tpm5.util.glide.f;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import td.a;

public class a0 extends h {
    public static final String A = "title";
    public static final String B = "button";
    public static final String C = "terms";
    public static final String D = "background";

    /* renamed from: q  reason: collision with root package name */
    public static final Integer f71678q = 0;

    /* renamed from: r  reason: collision with root package name */
    public static final Integer f71679r = 1;

    /* renamed from: s  reason: collision with root package name */
    public static final String f71680s = "captive_portal_cache.png";

    /* renamed from: t  reason: collision with root package name */
    public static final String f71681t = "captive_portal_cache.jpg";

    /* renamed from: u  reason: collision with root package name */
    public static final String f71682u = "deco_captive_portal";

    /* renamed from: v  reason: collision with root package name */
    public static final long f71683v = 512000;

    /* renamed from: w  reason: collision with root package name */
    public static final long f71684w = 2097152;

    /* renamed from: x  reason: collision with root package name */
    public static final int f71685x = 1;

    /* renamed from: y  reason: collision with root package name */
    public static final int f71686y = 2;

    /* renamed from: z  reason: collision with root package name */
    public static final String f71687z = "logo";

    /* renamed from: e  reason: collision with root package name */
    private final i f71688e;

    /* renamed from: f  reason: collision with root package name */
    private CaptivePortalBean f71689f = null;

    /* renamed from: g  reason: collision with root package name */
    private CaptivePortalBean.LoginPageBean f71690g = null;

    /* renamed from: h  reason: collision with root package name */
    private CaptivePortalBean.LoginPageBean f71691h = null;

    /* renamed from: i  reason: collision with root package name */
    private final d0<CaptivePortalBean> f71692i;

    /* renamed from: j  reason: collision with root package name */
    private final f0<Integer> f71693j;

    /* renamed from: k  reason: collision with root package name */
    private final f0<CaptivePortalImageBean> f71694k;

    /* renamed from: l  reason: collision with root package name */
    private final f0<n<String, CaptivePortalBean.LoginPageBean>> f71695l;

    /* renamed from: m  reason: collision with root package name */
    private final f0<n<String, Integer>> f71696m;

    /* renamed from: n  reason: collision with root package name */
    private final d0<CaptivePortalBean.LoginPageBean> f71697n;

    /* renamed from: o  reason: collision with root package name */
    private b f71698o;

    /* renamed from: p  reason: collision with root package name */
    private b f71699p;

    public a0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<CaptivePortalBean> d0Var = new d0<>();
        this.f71692i = d0Var;
        this.f71693j = new f0<>();
        this.f71694k = new f0<>();
        this.f71695l = new f0<>();
        this.f71696m = new f0<>();
        this.f71697n = new d0<>();
        this.f71698o = null;
        this.f71699p = null;
        i iVar = (i) t.a(this.f60585c, i.class);
        this.f71688e = iVar;
        d0Var.r(iVar.i(), new s(this));
    }

    private boolean F(CaptivePortalBean.AuthenticationBean authenticationBean, CaptivePortalBean.AuthenticationBean authenticationBean2) {
        return authenticationBean2 != null ? !authenticationBean2.equals(authenticationBean) : authenticationBean != null;
    }

    private boolean J(CaptivePortalBean.LoginPageBean loginPageBean, CaptivePortalBean.LoginPageBean loginPageBean2) {
        return loginPageBean2 != null ? !loginPageBean2.equals(loginPageBean) : loginPageBean != null;
    }

    private boolean M(CaptivePortalBean.RedirectUrlBean redirectUrlBean, CaptivePortalBean.RedirectUrlBean redirectUrlBean2) {
        return redirectUrlBean2 != null ? !redirectUrlBean2.equals(redirectUrlBean) : redirectUrlBean != null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(CaptivePortalBean captivePortalBean) throws Exception {
        d0(captivePortalBean.getBackgroundCustomImage());
        d0(captivePortalBean.getLogoCustomImage());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CaptivePortalImageBean P(String str, Bitmap bitmap) throws Exception {
        long j10;
        int i10;
        File file = new File(getApplication().getExternalFilesDir(Environment.DIRECTORY_PICTURES), f71682u);
        if (file.exists() || file.mkdirs()) {
            String str2 = file + File.separator + "img_" + System.currentTimeMillis();
            if (CaptivePortalLoginPageLogoSettingFragment.f71094i1.equals(str)) {
                j10 = f71683v;
                i10 = 1;
            } else if (!CaptivePortalLoginPageSettingFragment.V1.equals(str)) {
                return null;
            } else {
                j10 = 2097152;
                i10 = 2;
            }
            return k(str2, bitmap, j10, i10);
        }
        a.g("captive picture zoom", "fail to create cache file folder: path -> " + file.getPath());
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 Q(CaptivePortalImageBean captivePortalImageBean) throws Exception {
        Throwable th2;
        if (captivePortalImageBean == null || captivePortalImageBean.getImagePath() == null) {
            th2 = new Throwable("file path error!!!");
        } else {
            File file = new File(captivePortalImageBean.getImagePath());
            if (file.exists()) {
                if (!file.delete()) {
                    a.g("captive picture zoom", "fail to delete cache file: path -> " + captivePortalImageBean.getImagePath());
                }
                return z.just(captivePortalImageBean);
            }
            th2 = new Throwable("file resolve error!!!");
        }
        return z.error(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        this.f71694k.n(new CaptivePortalImageBean());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(b bVar) throws Exception {
        this.f71693j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(CaptivePortalBean captivePortalBean) throws Exception {
        this.f71693j.n(f71678q);
        p.t().n0(captivePortalBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        this.f71693j.n(f71679r);
    }

    private void Y(CaptivePortalBean captivePortalBean) {
        this.f71688e.n(captivePortalBean).R(new t(this)).L0(new u(this, captivePortalBean), new v(this));
    }

    private void d0(CaptivePortalBean.CustomImageBean customImageBean) {
        if (customImageBean != null && customImageBean.getImageUrl() != null && customImageBean.getImage() == null) {
            com.tplink.tpm5.util.glide.a.j(getApplication()).o(new f(customImageBean.getImageUrl())).K0(new e(customImageBean.getImageMd5())).O1(Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    private CaptivePortalImageBean k(String str, Bitmap bitmap, long j10, int i10) {
        CaptivePortalImageBean captivePortalImageBean = new CaptivePortalImageBean();
        try {
            File file = new File(str + f71680s);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            long length = file.length();
            if (length > j10) {
                if (file.exists() && !file.delete()) {
                    a.g("captive picture zoom", "fail to delete cache file: path -> " + file.getPath());
                }
                return l(str, bitmap, j10, i10);
            }
            String d10 = f7.a.d(bitmap, Bitmap.CompressFormat.PNG);
            String f10 = f7.a.f(bitmap, Bitmap.CompressFormat.PNG);
            captivePortalImageBean.setBase64Data(d10);
            captivePortalImageBean.setImageMd5(f10);
            captivePortalImageBean.setImagePath(file.getPath());
            captivePortalImageBean.setSize(Long.valueOf(length));
            return captivePortalImageBean;
        } catch (IOException e10) {
            e10.printStackTrace();
            return captivePortalImageBean;
        }
    }

    private CaptivePortalImageBean l(String str, Bitmap bitmap, long j10, int i10) {
        CaptivePortalImageBean captivePortalImageBean = new CaptivePortalImageBean();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(i10 == 1 ? f71680s : f71681t);
        String sb3 = sb2.toString();
        Bitmap.CompressFormat compressFormat = i10 == 1 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        n<Long, Bitmap> q10 = q(sb3, bitmap, j10, compressFormat);
        if (q10 != null) {
            String d10 = f7.a.d((Bitmap) q10.f9453b, compressFormat);
            String f10 = f7.a.f((Bitmap) q10.f9453b, compressFormat);
            captivePortalImageBean.setBase64Data(d10);
            captivePortalImageBean.setImageMd5(f10);
            captivePortalImageBean.setSize((Long) q10.f9452a);
            if (!((Bitmap) q10.f9453b).isRecycled()) {
                ((Bitmap) q10.f9453b).recycle();
            }
        }
        captivePortalImageBean.setImagePath(sb3);
        return captivePortalImageBean;
    }

    private CaptivePortalBean.LoginPageBean m(CaptivePortalBean.LoginPageBean loginPageBean, CaptivePortalBean.LoginPageBean loginPageBean2) {
        boolean z10;
        CaptivePortalBean.LoginPageBean loginPageBean3;
        boolean z11 = true;
        boolean equals = loginPageBean.getLogo() != null ? loginPageBean.getLogo().equals(loginPageBean2.getLogo()) : loginPageBean2.getLogo() == null;
        boolean equals2 = loginPageBean.getTitle() != null ? loginPageBean.getTitle().equals(loginPageBean2.getTitle()) : loginPageBean2.getTitle() == null;
        boolean equals3 = loginPageBean.getButton() != null ? loginPageBean.getButton().equals(loginPageBean2.getButton()) : loginPageBean2.getButton() == null;
        boolean equals4 = loginPageBean.getTerms() != null ? loginPageBean.getTerms().equals(loginPageBean2.getTerms()) : loginPageBean2.getTerms() == null;
        if (loginPageBean.getBackground() != null) {
            z10 = loginPageBean.getBackground().equals(loginPageBean2.getBackground());
        } else {
            if (loginPageBean2.getBackground() != null) {
                z11 = false;
            }
            z10 = z11;
        }
        if (!equals) {
            loginPageBean3 = new CaptivePortalBean.LoginPageBean();
            if (loginPageBean2.getLogoCustomImage() != null && (loginPageBean2.getLogo().getType().equals("default") || loginPageBean2.getLogoCustomImage().equals(this.f71689f.getLogoCustomImage()))) {
                loginPageBean2.getLogo().setCustomImage((CaptivePortalBean.CustomImageBean) null);
            }
            loginPageBean3.setLogo(loginPageBean2.getLogo());
        } else {
            loginPageBean3 = null;
        }
        if (!equals2) {
            if (loginPageBean3 == null) {
                loginPageBean3 = new CaptivePortalBean.LoginPageBean();
            }
            loginPageBean3.setTitle(loginPageBean2.getTitle());
        }
        if (!equals3) {
            if (loginPageBean3 == null) {
                loginPageBean3 = new CaptivePortalBean.LoginPageBean();
            }
            loginPageBean3.setButton(loginPageBean2.getButton());
        }
        if (!equals4) {
            if (loginPageBean3 == null) {
                loginPageBean3 = new CaptivePortalBean.LoginPageBean();
            }
            loginPageBean3.setTerms(loginPageBean2.getTerms());
        }
        if (!z10) {
            if (loginPageBean3 == null) {
                loginPageBean3 = new CaptivePortalBean.LoginPageBean();
            }
            if (loginPageBean2.getBackgroundCustomImage() != null && (loginPageBean2.getBackground().getType().equals("color") || loginPageBean2.getBackgroundCustomImage().equals(this.f71689f.getBackgroundCustomImage()))) {
                loginPageBean2.getBackground().setCustomImage((CaptivePortalBean.CustomImageBean) null);
            }
            loginPageBean3.setBackground(loginPageBean2.getBackground());
        }
        return loginPageBean3;
    }

    private n<Long, Bitmap> q(String str, Bitmap bitmap, long j10, Bitmap.CompressFormat compressFormat) {
        try {
            File file = new File(str);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(compressFormat, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            long length = file.length();
            return length > j10 ? r(str, bitmap, j10, length, compressFormat) : new n<>(Long.valueOf(length), bitmap);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private n<Long, Bitmap> r(String str, Bitmap bitmap, long j10, long j11, Bitmap.CompressFormat compressFormat) {
        long j12 = j10;
        float x10 = x(Math.sqrt((double) ((((float) j12) * 1.0f) / ((float) j11))));
        Matrix matrix = new Matrix();
        matrix.setScale(x10, x10);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        try {
            File file = new File(str);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            createBitmap.compress(compressFormat, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            long length = file.length();
            return length > j12 ? r(str, createBitmap, j10, length, compressFormat) : new n<>(Long.valueOf(length), createBitmap);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    public void t(k<CaptivePortalBean> kVar) {
        if (kVar != null && kVar.c() != null) {
            CaptivePortalBean c10 = kVar.c();
            this.f71689f = c10;
            this.f71692i.n(c10);
        }
    }

    private float x(double d10) {
        String[] split = new BigDecimal(String.valueOf(d10)).toString().split("\\.");
        int length = split.length <= 1 ? 0 : split[1].length();
        return length >= 6 ? new BigDecimal(d10).setScale(5, RoundingMode.DOWN).floatValue() : length > 0 ? (float) (d10 - (1.0d / Math.pow(10.0d, (double) length))) : (float) d10;
    }

    public LiveData<n<String, CaptivePortalBean.LoginPageBean>> A() {
        return this.f71695l;
    }

    public LiveData<CaptivePortalImageBean> B() {
        return this.f71694k;
    }

    public LiveData<Integer> C() {
        return this.f71693j;
    }

    public String D(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.contains(AppInfo.f17638o)) {
            return str;
        }
        if (!str.contains(AppInfo.f17638o) || str.split(AppInfo.f17638o).length != 2 || TextUtils.isEmpty(str.split(AppInfo.f17638o)[1])) {
            return null;
        }
        return str.split(AppInfo.f17638o)[1];
    }

    public void E(CaptivePortalBean.LoginPageBean loginPageBean) {
        this.f71690g = loginPageBean;
        CaptivePortalBean.LoginPageBean loginPageBean2 = (CaptivePortalBean.LoginPageBean) com.tplink.libtputility.serialize.a.a(loginPageBean);
        this.f71691h = loginPageBean2;
        this.f71697n.n(loginPageBean2);
    }

    public boolean G(boolean z10, Integer num, CaptivePortalBean.AuthenticationBean authenticationBean, CaptivePortalBean.RedirectUrlBean redirectUrlBean, CaptivePortalBean.LoginPageBean loginPageBean) {
        CaptivePortalBean captivePortalBean = this.f71689f;
        if (captivePortalBean != null) {
            return z10 ? !Objects.equals(captivePortalBean.getEnable(), Boolean.TRUE) || !Objects.equals(num, this.f71689f.getTimeLimit()) || J(loginPageBean, this.f71689f.getLoginPage()) || F(authenticationBean, this.f71689f.getAuthentication()) || M(redirectUrlBean, this.f71689f.getRedirectUrl()) : captivePortalBean.isEnable();
        }
        a.f("portal_test_data_change: mSourceBean is null !!!");
        return false;
    }

    public boolean H() {
        return this.f60585c.O1();
    }

    public boolean I() {
        return J(this.f71691h, this.f71690g);
    }

    public boolean K() {
        CaptivePortalBean.LoginPageBean loginPageBean = this.f71691h;
        return (loginPageBean == null || loginPageBean.getBackground() == null) ? false : true;
    }

    public boolean L() {
        CaptivePortalBean.LoginPageBean loginPageBean = this.f71691h;
        return (loginPageBean == null || loginPageBean.getLogo() == null || !this.f71691h.getLogo().isSupported()) ? false : true;
    }

    public boolean N() {
        return this.f60585c.a8();
    }

    public String V(String str) {
        if (str == null) {
            return "FFFFFFFF";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str.length() < 8) {
            for (int i10 = 0; i10 < 8 - str.length(); i10++) {
                sb2.append("F");
            }
        }
        String str2 = sb2 + str;
        String substring = str2.substring(0, 2);
        return str2.substring(2) + substring;
    }

    public void W(Bitmap bitmap, String str) {
        b bVar = this.f71698o;
        if (bVar != null) {
            bVar.dispose();
            this.f71698o = null;
        }
        this.f71694k.n(null);
        z flatMap = z.fromCallable(new w(this, str, bitmap)).subscribeOn(io.reactivex.schedulers.b.d()).observeOn(io.reactivex.schedulers.b.d()).flatMap(new x());
        f0<CaptivePortalImageBean> f0Var = this.f71694k;
        Objects.requireNonNull(f0Var);
        this.f71698o = flatMap.subscribe(new y(f0Var), new z(this));
    }

    public void X(boolean z10, Integer num, CaptivePortalBean.AuthenticationBean authenticationBean, CaptivePortalBean.RedirectUrlBean redirectUrlBean, CaptivePortalBean.LoginPageBean loginPageBean) {
        CaptivePortalBean captivePortalBean = new CaptivePortalBean();
        captivePortalBean.setEnable(Boolean.valueOf(z10));
        if (z10) {
            captivePortalBean.setTimeLimit(num);
            CaptivePortalBean captivePortalBean2 = this.f71689f;
            if (captivePortalBean2 == null || captivePortalBean2.getLoginPage() == null) {
                captivePortalBean.setLoginPage(loginPageBean);
            } else if (J(this.f71689f.getLoginPage(), loginPageBean)) {
                captivePortalBean.setLoginPage(m(this.f71689f.getLoginPage(), loginPageBean));
            }
            CaptivePortalBean captivePortalBean3 = this.f71689f;
            if (captivePortalBean3 == null || captivePortalBean3.getAuthentication() == null || !this.f71689f.getAuthentication().equals(authenticationBean)) {
                captivePortalBean.setAuthentication(authenticationBean);
            }
            CaptivePortalBean captivePortalBean4 = this.f71689f;
            if (captivePortalBean4 == null || captivePortalBean4.getRedirectUrl() == null || !this.f71689f.getRedirectUrl().equals(redirectUrlBean)) {
                captivePortalBean.setRedirectUrl(redirectUrlBean);
            }
        }
        Y(captivePortalBean);
    }

    public void Z(String str, String str2) {
        if (this.f71691h == null) {
            this.f71691h = new CaptivePortalBean.LoginPageBean();
        }
        if (this.f71691h.getButton() == null) {
            this.f71691h.setButton(new CaptivePortalBean.ButtonBean());
        }
        if (str2 != null && str2.length() >= 1 && str2.length() <= 16) {
            this.f71691h.getButton().setText(str2);
        }
        this.f71691h.getButton().setBgColor(str);
        h0(new n(B, this.f71691h));
    }

    public void a0(String str) {
        if (this.f71691h == null) {
            this.f71691h = new CaptivePortalBean.LoginPageBean();
        }
        if (this.f71691h.getBackground() == null) {
            this.f71691h.setBackground(new CaptivePortalBean.BackgroundBean());
        }
        this.f71691h.getBackground().setBgColor(str);
        this.f71691h.getBackground().setType("color");
        h0(new n("background", this.f71691h));
    }

    public void b0() {
        CaptivePortalBean.LoginPageBean loginPageBean = this.f71691h;
        if (!(loginPageBean == null || loginPageBean.getLogo() == null)) {
            this.f71691h.getLogo().setType("default");
        }
        h0(new n(f71687z, this.f71691h));
    }

    public void c0(String str, String str2) {
        if (this.f71691h == null) {
            this.f71691h = new CaptivePortalBean.LoginPageBean();
        }
        if (this.f71691h.getBackground() == null) {
            this.f71691h.setBackground(new CaptivePortalBean.BackgroundBean());
        }
        if (this.f71691h.getBackground().getCustomImage() == null) {
            this.f71691h.getBackground().setCustomImage(new CaptivePortalBean.CustomImageBean());
        }
        this.f71691h.getBackground().setType(CaptivePortalBean.BackgroundType.IMAGE);
        this.f71691h.getBackground().getCustomImage().setImage(str);
        this.f71691h.getBackground().getCustomImage().setImageMd5(str2);
        h0(new n("background", this.f71691h));
    }

    public void e0(String str, String str2) {
        if (this.f71691h == null) {
            this.f71691h = new CaptivePortalBean.LoginPageBean();
        }
        if (this.f71691h.getLogo() == null) {
            this.f71691h.setLogo(new CaptivePortalBean.LogoBean());
        }
        if (this.f71691h.getLogo().getCustomImage() == null) {
            this.f71691h.getLogo().setCustomImage(new CaptivePortalBean.CustomImageBean());
        }
        this.f71691h.getLogo().setType("custom");
        this.f71691h.getLogo().getCustomImage().setImage(str);
        this.f71691h.getLogo().getCustomImage().setImageMd5(str2);
        h0(new n(f71687z, this.f71691h));
    }

    public void f0() {
        this.f71690g = (CaptivePortalBean.LoginPageBean) com.tplink.libtputility.serialize.a.a(this.f71691h);
    }

    public void g0(n<String, Integer> nVar) {
        this.f71696m.n(nVar);
    }

    public void h0(n<String, CaptivePortalBean.LoginPageBean> nVar) {
        this.f71695l.n(nVar);
    }

    public void i0(boolean z10, String str) {
        if (this.f71691h == null) {
            this.f71691h = new CaptivePortalBean.LoginPageBean();
        }
        if (this.f71691h.getTerms() == null) {
            this.f71691h.setTerms(new CaptivePortalBean.TermsBean());
        }
        this.f71691h.getTerms().setEnable(Boolean.valueOf(z10));
        if (z10 && str.length() >= 1 && str.length() <= 500) {
            this.f71691h.getTerms().setPopContents(str);
        }
        h0(new n(C, this.f71691h));
    }

    public void j0(String str, String str2) {
        if (this.f71691h == null) {
            this.f71691h = new CaptivePortalBean.LoginPageBean();
        }
        if (this.f71691h.getTitle() == null) {
            this.f71691h.setTitle(new CaptivePortalBean.TitleBean());
        }
        if (str2 != null && str2.length() >= 1 && str2.length() <= 32) {
            this.f71691h.getTitle().setText(str2);
        }
        this.f71691h.getTitle().setColor(str);
        h0(new n("title", this.f71691h));
    }

    public CaptivePortalPreviewBean n() {
        CaptivePortalPreviewBean captivePortalPreviewBean = new CaptivePortalPreviewBean();
        captivePortalPreviewBean.setPreviewType(CaptivePortalPreviewBean.PreviewType.ALL_PAGE);
        boolean equals = CaptivePortalBean.BackgroundType.IMAGE.equals(this.f71691h.getBackground().getType());
        captivePortalPreviewBean.setBackgroundCustom(Boolean.valueOf(equals));
        if (equals) {
            if (this.f71691h.getBackground().getCustomImage() != null) {
                captivePortalPreviewBean.setBackgroundMd5(this.f71691h.getBackground().getCustomImage().getImageMd5());
                String D2 = D(this.f71691h.getBackground().getCustomImage().getImage());
                if (!TextUtils.isEmpty(D2)) {
                    captivePortalPreviewBean.setBackgroundBitmap(f7.a.e(D2));
                } else if (this.f71691h.getBackground().getCustomImage().getImageUrl() != null) {
                    captivePortalPreviewBean.setBackgroundUrl(this.f71691h.getBackground().getCustomImage().getImageUrl());
                }
            }
        } else if (this.f71691h.getBackground().getBgColor() != null) {
            captivePortalPreviewBean.setBackgroundColor(Integer.valueOf(w(this.f71691h.getBackground().getBgColor())));
        }
        return captivePortalPreviewBean;
    }

    public String o(String str) {
        if (str == null) {
            return "FFFFFFFF";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str.length() < 8) {
            for (int i10 = 0; i10 < 8 - str.length(); i10++) {
                sb2.append("F");
            }
        }
        String str2 = str + sb2;
        String substring = str2.substring(0, 6);
        return str2.substring(6) + substring;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f71698o;
        if (bVar != null) {
            bVar.dispose();
            this.f71698o = null;
        }
        b bVar2 = this.f71699p;
        if (bVar2 != null) {
            bVar2.dispose();
            this.f71699p = null;
        }
    }

    public String p(Integer num) {
        if (num == null) {
            return "FFFFFFFF";
        }
        String hexString = Integer.toHexString(num.intValue());
        StringBuilder sb2 = new StringBuilder();
        if (hexString.length() < 8) {
            for (int i10 = 0; i10 < 8 - hexString.length(); i10++) {
                sb2.append("F");
            }
        }
        return sb2 + hexString;
    }

    public LiveData<CaptivePortalBean.LoginPageBean> s() {
        return this.f71697n;
    }

    public void u() {
        this.f71688e.j().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new r(this));
    }

    public LiveData<CaptivePortalBean> v() {
        return this.f71692i;
    }

    public int w(String str) {
        if (str == null) {
            return 0;
        }
        StringBuilder sb2 = new StringBuilder();
        if (str.length() < 8) {
            for (int i10 = 0; i10 < 8 - str.length(); i10++) {
                sb2.append("F");
            }
            str = str + sb2;
        }
        if (str.length() > 8) {
            str = str.substring(str.length() - 8);
        }
        String substring = str.substring(0, 6);
        return Color.parseColor("#" + str.substring(6) + substring);
    }

    public CaptivePortalBean.LoginPageBean y() {
        return this.f71690g;
    }

    public LiveData<n<String, Integer>> z() {
        return this.f71696m;
    }
}
