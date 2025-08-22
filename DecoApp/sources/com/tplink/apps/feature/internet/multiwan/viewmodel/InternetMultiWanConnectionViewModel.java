package com.tplink.apps.feature.internet.multiwan.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.internet.wan.model.d;
import com.tplink.apps.feature.internet.wan.viewmodel.a;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0004\u001a\u00020\u0003R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/internet/multiwan/viewmodel/InternetMultiWanConnectionViewModel;", "Lcom/tplink/apps/feature/internet/wan/viewmodel/a;", "Lcom/tplink/apps/data/internet/wan/model/d;", "Lkotlin/d1;", "u", "Lu4/a;", "e", "Lu4/a;", "internetMultiWanRepository", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lu4/a;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class InternetMultiWanConnectionViewModel extends a<d> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final u4.a f31317e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public InternetMultiWanConnectionViewModel(@NotNull m0 m0Var, @NotNull @Named("internet") u4.a aVar) {
        super(m0Var, aVar);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "internetMultiWanRepository");
        this.f31317e = aVar;
        g().r(aVar.p(), new a(new l<d, d1>(this) {
            final /* synthetic */ InternetMultiWanConnectionViewModel this$0;

            {
                this.this$0 = r1;
            }

            public final void a(d dVar) {
                this.this$0.g().n(dVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((d) obj);
                return d1.f92397a;
            }
        }));
    }

    /* access modifiers changed from: private */
    public static final void s(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void u() {
        this.f31317e.C().subscribe();
    }
}
