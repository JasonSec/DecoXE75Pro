package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.extensions.resource.k;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.List;
import javax.inject.Inject;
import k5.a;
import p6.b;

@HiltViewModel
public class SmartScaffoldViewModel extends BaseSavedStateViewModel {

    /* renamed from: k  reason: collision with root package name */
    public static final int f40656k = 25;

    /* renamed from: c  reason: collision with root package name */
    private a f40657c;

    /* renamed from: d  reason: collision with root package name */
    private b f40658d;

    /* renamed from: e  reason: collision with root package name */
    private p6.a f40659e;

    /* renamed from: f  reason: collision with root package name */
    private k5.b f40660f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f40661g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f40662h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f40663i;

    /* renamed from: j  reason: collision with root package name */
    private final d0<Void> f40664j;

    @Inject
    public SmartScaffoldViewModel(m0 m0Var, a aVar, b bVar, p6.a aVar2, k5.b bVar2) {
        super(m0Var);
        d0<Void> d0Var = new d0<>();
        this.f40664j = d0Var;
        this.f40657c = aVar;
        this.f40658d = bVar;
        this.f40659e = aVar2;
        this.f40660f = bVar2;
        d0Var.r(aVar.j(), new v(this));
        d0Var.r(bVar.a(), new w(this));
        d0Var.r(aVar2.e(), new x(this));
    }

    private List<AutomationTaskBean> j() {
        return this.f40659e.o();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(List list) {
        if (list != null) {
            this.f40664j.n(null);
            this.f40663i = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Boolean bool) {
        if (bool.booleanValue()) {
            this.f40664j.n(null);
            this.f40661g = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(k kVar) {
        if (kVar != null) {
            this.f40664j.n(null);
            this.f40662h = true;
        }
    }

    public LiveData<Void> k() {
        return this.f40664j;
    }

    public List<ShortcutSceneBean> l() {
        return this.f40658d.h();
    }

    public boolean m() {
        return this.f40659e.o().isEmpty();
    }

    public boolean n() {
        return j().size() >= 25;
    }

    public boolean o() {
        return this.f40660f.J();
    }

    public boolean p() {
        return this.f40657c.o().isEmpty();
    }

    public boolean q() {
        if (!this.f40661g || !this.f40662h || !this.f40663i) {
            return false;
        }
        this.f40663i = false;
        this.f40662h = false;
        this.f40661g = false;
        return true;
    }

    public boolean r() {
        return l().size() >= 25;
    }

    public boolean s() {
        return this.f40658d.h().isEmpty();
    }
}
