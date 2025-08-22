package com.tplink.cloud.repository;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.cloud.bean.account.params.LoginV2Params;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.cloud.https.h;
import io.reactivex.disposables.b;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicBoolean;
import mb.d;

public abstract class e extends com.tplink.cloud.core.repository.a {
    /* access modifiers changed from: private */
    public static final c<Boolean> mRefreshTokenSubject = PublishSubject.l();
    private static final AtomicBoolean mTokenRefreshing = new AtomicBoolean(false);
    /* access modifiers changed from: protected */
    public d mAccountContext;

    class a implements h.c {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(b bVar) throws Exception {
            e.this.refreshToken();
        }

        public z<Boolean> a(Throwable th2) {
            if (e.this.isTokenExpired(th2)) {
                TCAccountBean d10 = e.this.mAccountContext.d();
                if (!TextUtils.isEmpty(d10.getCloudUserName()) && !TextUtils.isEmpty(d10.getPassword())) {
                    return e.mRefreshTokenSubject.take(1).doOnSubscribe(new d(this));
                }
            }
            return z.just(Boolean.FALSE);
        }
    }

    public e(d dVar) {
        super(dVar.h());
        this.mAccountContext = dVar;
    }

    @NonNull
    private LoginV2Params getLoginParams() {
        LoginV2Params loginV2Params = new LoginV2Params();
        loginV2Params.setCloudUserName(this.mAccountContext.d().getCloudUserName());
        loginV2Params.setCloudPassword(this.mAccountContext.d().getPassword());
        loginV2Params.setPlatform(this.mAccountContext.i().r());
        loginV2Params.setAppType(this.mAccountContext.i().d());
        loginV2Params.setAppVersion(this.mAccountContext.i().f());
        loginV2Params.setTerminalUUID(this.mAccountContext.i().v());
        loginV2Params.setTerminalName(this.mAccountContext.i().x());
        loginV2Params.setTerminalMeta(this.mAccountContext.i().w());
        return loginV2Params;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshToken$0(CloudResult cloudResult) throws Exception {
        this.mAccountContext.h().o(((LoginV2Result) cloudResult.getResult()).getToken());
        this.mAccountContext.d().setToken(((LoginV2Result) cloudResult.getResult()).getToken());
        mRefreshTokenSubject.onNext(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public void refreshToken() {
        if (mTokenRefreshing.compareAndSet(false, true)) {
            ((lb.b) this.mAccountContext.h().m(lb.b.class)).g(this.mAccountContext.g(), getLoginParams()).doOnNext(new a(this)).doOnError(new b()).doFinally(new c()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public String getAccountAppServerUrl() {
        return this.mAccountContext.f();
    }

    /* access modifiers changed from: protected */
    public h.c getCloudEventListener() {
        return new a();
    }

    public boolean isCloudAvailable() {
        return this.mAccountContext.h().n();
    }

    /* access modifiers changed from: protected */
    public boolean isTokenExpired(Throwable th2) {
        return (th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20651;
    }
}
