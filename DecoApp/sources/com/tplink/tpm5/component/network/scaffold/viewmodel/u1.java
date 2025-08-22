package com.tplink.tpm5.component.network.scaffold.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.speedtest.viewmodel.n;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Objects;
import td.a;

public class u1 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<Uri> f75135e = new SingleLiveEvent2<>();

    public u1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    /* renamed from: h */
    public Uri f(Bitmap bitmap) {
        BufferedOutputStream bufferedOutputStream;
        Uri uri = null;
        if (bitmap != null) {
            String str = "wifi_share" + System.currentTimeMillis() + ".png";
            File file = new File(getApplication().getCacheDir() + "/image_cache/");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file + File.separator + str);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    fileOutputStream.flush();
                    uri = FileProvider.f(getApplication(), getApplication().getPackageName() + ".provider", file2);
                    bufferedOutputStream.close();
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    fileOutputStream.close();
                    throw th2;
                }
            } catch (Exception e10) {
                a.f(e10.getMessage());
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
        }
        return uri;
        throw th;
    }

    public LiveData<Uri> d() {
        return this.f75135e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0032, code lost:
        r0 = r1.lastIndexOf(64);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String e() {
        /*
            r3 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            mb.d r0 = r0.g()
            com.tplink.cloud.context.TCAccountBean r0 = r0.d()
            java.lang.String r1 = r0.getNickName()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x0018
            java.lang.String r1 = r0.getUserName()
        L_0x0018:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x0022
            java.lang.String r1 = r0.getCloudUserName()
        L_0x0022:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x0040
            java.lang.String r0 = r0.getNickName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0040
            r0 = 64
            int r0 = r1.lastIndexOf(r0)
            r2 = -1
            if (r0 == r2) goto L_0x0040
            r2 = 0
            java.lang.String r1 = r1.substring(r2, r0)
        L_0x0040:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scaffold.viewmodel.u1.e():java.lang.String");
    }

    public void g(Bitmap bitmap) {
        z subscribeOn = z.fromCallable(new t1(this, bitmap)).subscribeOn(b.d());
        SingleLiveEvent2<Uri> singleLiveEvent2 = this.f75135e;
        Objects.requireNonNull(singleLiveEvent2);
        subscribeOn.subscribe(new n(singleLiveEvent2));
    }
}
