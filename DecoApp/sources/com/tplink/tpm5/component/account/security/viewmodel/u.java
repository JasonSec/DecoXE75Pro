package com.tplink.tpm5.component.account.security.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.c;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.cloud.bean.mfa.result.TerminalInfoListByPageResult;
import com.tplink.tpm5.component.core.a;
import io.reactivex.schedulers.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import mb.d;

public class u extends a {

    /* renamed from: f  reason: collision with root package name */
    private static final int f59003f = 20;

    /* renamed from: c  reason: collision with root package name */
    protected final TcMFAIntegratedRepository f59004c = ((TcMFAIntegratedRepository) c.a(this.f60392b, TcMFAIntegratedRepository.class));

    /* renamed from: d  reason: collision with root package name */
    private final List<TerminalInfo> f59005d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final io.reactivex.disposables.a f59006e = new io.reactivex.disposables.a();

    public u(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
    }

    private void f(int i10, String str) {
        this.f59006e.b(this.f59004c.h0(i10, 20, str).subscribeOn(b.d()).doOnNext(new t(this, i10, str)).subscribe());
    }

    private void j(@NonNull CloudResult<TerminalInfoListByPageResult> cloudResult, int i10, String str) {
        if (cloudResult.getErrorCode() == 0) {
            TerminalInfoListByPageResult result = cloudResult.getResult();
            this.f59005d.addAll(result.getTerminalInfoList());
            int totalNum = result.getTotalNum();
            if (this.f59005d.size() >= totalNum || result.getCurrentIndex() >= totalNum) {
                p(this.f59005d);
            } else {
                f(i10, str);
            }
        } else {
            i();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(int i10, String str, CloudResult cloudResult) throws Exception {
        j(cloudResult, i10 + 20, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(io.reactivex.disposables.b bVar) throws Exception {
        this.f59005d.clear();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(String str, CloudResult cloudResult) throws Exception {
        j(cloudResult, 20, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Throwable th2) throws Exception {
        i();
    }

    private void p(@NonNull List<TerminalInfo> list) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (TerminalInfo next : list) {
            if (!hashSet.contains(next.getTerminalUUID())) {
                hashSet.add(next.getTerminalUUID());
                arrayList.add(next);
            }
        }
        String v10 = this.f60392b.i().v();
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i10 = -1;
                break;
            } else if (v10.equals(((TerminalInfo) arrayList.get(i10)).getTerminalUUID())) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 > 0 && i10 < arrayList.size()) {
            arrayList.add(0, (TerminalInfo) arrayList.remove(i10));
        }
        o(arrayList);
    }

    public void g(String str) {
        this.f59006e.b(this.f59004c.h0(0, 20, str).subscribeOn(b.d()).doOnSubscribe(new q(this)).doOnNext(new r(this, str)).doOnError(new s(this)).subscribe());
    }

    public String h() {
        return this.f60392b.i().v();
    }

    /* access modifiers changed from: protected */
    public void i() {
    }

    /* access modifiers changed from: protected */
    public void o(List<TerminalInfo> list) {
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f59006e.e();
    }
}
