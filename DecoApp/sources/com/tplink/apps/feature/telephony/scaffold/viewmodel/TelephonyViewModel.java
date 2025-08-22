package com.tplink.apps.feature.telephony.scaffold.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.telephony.model.TelephonyFeatureCategory;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import s6.b;
import t6.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002J\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/feature/telephony/scaffold/viewmodel/TelephonyViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Landroidx/lifecycle/LiveData;", "", "Ls6/a;", "g", "", "Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "Ls6/b;", "h", "", "i", "Lkotlin/d1;", "j", "Lt6/a;", "c", "Lt6/a;", "voipRepository", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lt6/a;)V", "telephony_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class TelephonyViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f43182c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TelephonyViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "voipRepository");
        this.f43182c = aVar;
    }

    @NotNull
    public final LiveData<List<s6.a>> g() {
        return this.f43182c.d();
    }

    @NotNull
    public final LiveData<Map<TelephonyFeatureCategory, b>> h() {
        return this.f43182c.a();
    }

    public final boolean i() {
        return this.f43182c.b();
    }

    public final void j() {
        this.f43182c.c();
    }
}
