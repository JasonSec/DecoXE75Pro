package mf;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.exception.LoginErrResult;
import com.tplink.cloud.bean.webservice.result.AccountAvatarResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import yf.b;
import yf.d;

public class s extends com.tplink.tpm5.component.core.a {

    /* renamed from: o  reason: collision with root package name */
    public static final int f67338o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f67339p = 1;

    /* renamed from: q  reason: collision with root package name */
    public static final int f67340q = -1;

    /* renamed from: r  reason: collision with root package name */
    private static final int f67341r = 204800;

    /* renamed from: s  reason: collision with root package name */
    private static final String f67342s = "/image_cache/";

    /* renamed from: c  reason: collision with root package name */
    private final TCAccountRepository f67343c;

    /* renamed from: d  reason: collision with root package name */
    private final TcMFAIntegratedRepository f67344d;

    /* renamed from: e  reason: collision with root package name */
    private final MeshNetworkManager f67345e;

    /* renamed from: f  reason: collision with root package name */
    private final b f67346f = b.m();

    /* renamed from: g  reason: collision with root package name */
    private final d f67347g = d.l();

    /* renamed from: h  reason: collision with root package name */
    private final d0<TCAccountBean> f67348h;

    /* renamed from: i  reason: collision with root package name */
    private final f0<Integer> f67349i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<a> f67350j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<Boolean> f67351k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<Integer> f67352l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private String f67353m = null;

    /* renamed from: n  reason: collision with root package name */
    private LoginErrResult f67354n = null;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f67355a;

        /* renamed from: b  reason: collision with root package name */
        private Bitmap f67356b;

        public a(int i10) {
            this.f67355a = i10;
        }

        public a(int i10, Bitmap bitmap) {
            this.f67355a = i10;
            this.f67356b = bitmap;
        }

        public int a() {
            return this.f67355a;
        }

        public Bitmap b() {
            return this.f67356b;
        }
    }

    public s(@NonNull Application application, m0 m0Var, mb.d dVar) {
        super(application, m0Var, dVar);
        d0<TCAccountBean> d0Var = new d0<>();
        this.f67348h = d0Var;
        TCAccountRepository tCAccountRepository = (TCAccountRepository) c.a(dVar, TCAccountRepository.class);
        this.f67343c = tCAccountRepository;
        this.f67344d = (TcMFAIntegratedRepository) c.a(dVar, TcMFAIntegratedRepository.class);
        this.f67345e = (MeshNetworkManager) c.a(dVar, MeshNetworkManager.class);
        d0Var.r(tCAccountRepository.L(), new r(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f67351k.n(Boolean.TRUE);
        this.f67346f.c();
        this.f67347g.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null) {
            this.f67353m = tCAccountBean.getCloudUserName();
        }
        this.f67348h.q(tCAccountBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ byte[] C(Matrix matrix, Uri uri) throws Exception {
        Bitmap a10 = f7.a.a(getApplication(), uri, matrix);
        this.f67350j.n(new a(-1, a10));
        return l(a10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 D(byte[] bArr) throws Exception {
        TCAccountRepository tCAccountRepository = this.f67343c;
        return tCAccountRepository.v0("image/png", bArr, new File(getApplication().getCacheDir().getAbsolutePath() + f67342s));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(AccountAvatarResult accountAvatarResult) throws Exception {
        this.f67350j.n(new a(0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th2) throws Exception {
        this.f67350j.n(new a(1));
    }

    private byte[] l(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream;
        BufferedOutputStream bufferedOutputStream;
        if (bitmap == null) {
            return new byte[0];
        }
        Matrix matrix = new Matrix();
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount > f67341r) {
            float sqrt = (float) (1.0d / Math.sqrt(((double) allocationByteCount) / 163840.0d));
            matrix.postScale(sqrt, sqrt);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        }
        File file = new File(getApplication().getCacheDir().getAbsolutePath() + f67342s + "avatar.png");
        td.a.e("cache", file.getAbsolutePath());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
                bufferedOutputStream.flush();
                fileOutputStream.flush();
                bufferedOutputStream.close();
                fileOutputStream.close();
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } catch (IOException e10) {
            td.a.f(e10.toString());
        } catch (Throwable th3) {
            th2.addSuppressed(th3);
        }
        byte[] bArr = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
        } catch (IOException e11) {
            td.a.f(e11.toString());
        } catch (Throwable th4) {
            th.addSuppressed(th4);
        }
        return bArr;
        throw th;
        throw th;
    }

    private int v(String str) {
        int i10;
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                i10 = 180;
            } else if (attributeInt == 6) {
                i10 = 90;
            } else if (attributeInt != 8) {
                return 0;
            } else {
                i10 = 270;
            }
            return i10;
        } catch (IOException e10) {
            td.a.f(e10.toString());
            return 0;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(io.reactivex.disposables.b bVar) throws Exception {
        this.f67352l.q(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() throws Exception {
        this.f67352l.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        this.f67352l.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(io.reactivex.disposables.b bVar) throws Exception {
        this.f67351k.q(null);
    }

    public void G() {
        this.f67345e.L3().N0(io.reactivex.schedulers.b.d()).R(new i(this)).L(new j(this)).J0();
    }

    public void H() {
        if (this.f67343c.isCloudAvailable()) {
            TCAccountRepository tCAccountRepository = this.f67343c;
            tCAccountRepository.R0(tCAccountRepository.i1().getCloudUserName()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public void I(Uri uri, Matrix matrix) {
        z.just(uri).map(new k(this, matrix)).flatMap(new l(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new m(this), new n(this));
    }

    public void J(File file) {
        if (file == null) {
            this.f67350j.q(new a(1));
            return;
        }
        int v10 = v(file.getAbsolutePath());
        Matrix matrix = new Matrix();
        matrix.postRotate((float) v10);
        I(Uri.fromFile(file), matrix);
    }

    public boolean isFirstTimeApplyCameraPermission() {
        return this.f67343c.l5();
    }

    public void m(String str) {
        if (!this.f67343c.isCloudAvailable()) {
            this.f67352l.q(null);
        } else {
            this.f67343c.j0(str).N0(io.reactivex.schedulers.b.d()).R(new o(this)).L0(new p(this), new q(this));
        }
    }

    public LiveData<TCAccountBean> n() {
        return this.f67348h;
    }

    public LiveData<a> o() {
        return this.f67350j;
    }

    public LoginErrResult p() {
        return this.f67354n;
    }

    public LiveData<Boolean> q() {
        return this.f67351k;
    }

    public LiveData<Boolean> r() {
        return this.f67344d.e3();
    }

    public void s() {
        this.f67344d.y(this.f60392b.d().getCloudUserName()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void setCameraPermissionApply() {
        this.f67343c.q5();
    }

    public LiveData<Integer> t() {
        return this.f67352l;
    }

    public LiveData<Integer> u() {
        return this.f67349i;
    }
}
