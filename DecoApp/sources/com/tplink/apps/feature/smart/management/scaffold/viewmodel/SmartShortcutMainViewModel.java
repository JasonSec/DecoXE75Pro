package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSetBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.z;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import k5.a;
import p6.b;

@HiltViewModel
public class SmartShortcutMainViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private b f40665c;

    /* renamed from: d  reason: collision with root package name */
    private a f40666d;

    /* renamed from: e  reason: collision with root package name */
    private k5.b f40667e;

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f40668f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<ShortcutSetBean> f40669g = new SingleLiveEvent2<>();

    @Inject
    public SmartShortcutMainViewModel(m0 m0Var, b bVar, a aVar, k5.b bVar2) {
        super(m0Var);
        this.f40665c = bVar;
        this.f40666d = aVar;
        this.f40667e = bVar2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(Throwable th2) throws Exception {
        this.f40669g.n(null);
    }

    public LiveData<Boolean> h() {
        return this.f40668f;
    }

    public List<ShortcutSceneBean> i() {
        return this.f40665c.h();
    }

    public void j() {
        this.f40665c.c().subscribe();
    }

    public LiveData<Boolean> k() {
        return this.f40665c.a();
    }

    public LiveData<ShortcutSetBean> l() {
        return this.f40669g;
    }

    public LiveData<Boolean> m() {
        return this.f40666d.t();
    }

    public boolean n() {
        return this.f40667e.J();
    }

    public void p() {
        this.f40666d.g().subscribe();
    }

    public void q() {
        this.f40668f.n(Boolean.TRUE);
    }

    public void r(String str) {
        z<ShortcutSetBean> e10 = this.f40665c.e(str);
        SingleLiveEvent2<ShortcutSetBean> singleLiveEvent2 = this.f40669g;
        Objects.requireNonNull(singleLiveEvent2);
        e10.doOnNext(new b0(singleLiveEvent2)).doOnError(new c0(this)).subscribe();
    }

    public void s() {
        this.f40666d.k();
    }
}
