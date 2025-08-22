package com.tplink.apps.feature.security.norton.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTip;
import com.tplink.apps.data.security.norton.repository.c;
import com.tplink.apps.feature.security.norton.analysis.NortonCommonInfo;
import com.tplink.apps.feature.security.norton.analysis.NortonState;
import com.tplink.apps.feature.security.norton.bean.NortonTabEntryGroup;
import com.tplink.apps.feature.security.norton.bean.NortonTabEntryType;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import p8.d;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b*\u0010+J\u0006\u0010\u0003\u001a\u00020\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\u0002J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u0006\u0010\u0016\u001a\u00020\fJ\b\u0010\u0017\u001a\u00020\u0002H\u0014J\u0006\u0010\u0018\u001a\u00020\u0002J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\tJ\u0006\u0010\u001d\u001a\u00020\u0002R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8FX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lcom/tplink/apps/feature/security/norton/viewmodel/NortonTabViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "t", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "n", "Lio/reactivex/z;", "v", "", "q", "y", "", "k", "x", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "type", "s", "p", "", "Lp8/d;", "m", "o", "onCleared", "w", "", "j", "l", "r", "h", "Lcom/tplink/apps/data/security/norton/repository/c;", "c", "Lcom/tplink/apps/data/security/norton/repository/c;", "nortonSecurityRepository", "Lio/reactivex/disposables/a;", "d", "Lkotlin/p;", "i", "()Lio/reactivex/disposables/a;", "compositeDisposable", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/security/norton/repository/c;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class NortonTabViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final c f39920c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f39921d = r.a(NortonTabViewModel$compositeDisposable$2.f39922a);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public NortonTabViewModel(@NotNull m0 m0Var, @NotNull c cVar) {
        super(m0Var);
        f0.p(m0Var, "savedStateHandle");
        f0.p(cVar, "nortonSecurityRepository");
        this.f39920c = cVar;
    }

    /* access modifiers changed from: private */
    public static final void u(NortonTabViewModel nortonTabViewModel) {
        f0.p(nortonTabViewModel, "this$0");
        nortonTabViewModel.x();
    }

    public final void h() {
        this.f39920c.h();
    }

    @NotNull
    public final a i() {
        return (a) this.f39921d.getValue();
    }

    @NotNull
    public final String j() {
        return new NortonCommonInfo(this.f39920c.m(), this.f39920c.l()).toString();
    }

    public final int k() {
        return this.f39920c.r();
    }

    @NotNull
    public final String l() {
        return new NortonState(this.f39920c.b(), this.f39920c.m(), this.f39920c.l()).toString();
    }

    @NotNull
    public final List<d> m() {
        NortonTabEntryGroup[] values = NortonTabEntryGroup.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (NortonTabEntryGroup nortonTabEntryGroup : values) {
            d dVar = new d(nortonTabEntryGroup.getStringId(), nortonTabEntryGroup.getIconId(), nortonTabEntryGroup.getEntryType(), false, 8, (u) null);
            if (dVar.j() == NortonTabEntryType.REALTIME_PROTECTION) {
                dVar.k(this.f39920c.j());
            }
            arrayList.add(dVar);
        }
        return arrayList;
    }

    @NotNull
    public final LiveData<NortonSecurityScanInfo> n() {
        return this.f39920c.e();
    }

    public final int o() {
        int i10 = 0;
        for (NortonSecurityTip nortonSecurityTip : NortonSecurityTip.values()) {
            if (!q() && s(nortonSecurityTip)) {
                i10++;
            }
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        if (!i().isDisposed()) {
            i().e();
        }
    }

    public final void p(@NotNull NortonSecurityTip nortonSecurityTip) {
        f0.p(nortonSecurityTip, "type");
        this.f39920c.p(nortonSecurityTip);
    }

    public final boolean q() {
        return this.f39920c.a();
    }

    public final boolean r() {
        return this.f39920c.q();
    }

    public final boolean s(@NotNull NortonSecurityTip nortonSecurityTip) {
        f0.p(nortonSecurityTip, "type");
        return this.f39920c.d(nortonSecurityTip);
    }

    public final void t() {
        i().b(v().doOnComplete(new o(this)).subscribe());
    }

    @NotNull
    public final z<NortonSecurityScanInfo> v() {
        return this.f39920c.g();
    }

    public final void w() {
        if (this.f39920c.j()) {
            this.f39920c.c();
        }
    }

    public final void x() {
        this.f39920c.f();
    }

    public final boolean y() {
        return this.f39920c.i();
    }
}
