package com.tplink.apps.feature.iptv.wan.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.data.iptv.model.b;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import o5.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b+\u0010,J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\tJ\u0014\u0010\r\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002J\u0014\u0010\u000e\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002J\u001c\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002J\u0006\u0010\u0012\u001a\u00020\u0005J\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00020\u0013J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002J\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0018\u001a\u00020\u0016J\u0006\u0010\u0019\u001a\u00020\u0016R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R&\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/viewmodel/IPTVViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "Lcom/tplink/apps/data/iptv/model/a;", "l", "Lkotlin/d1;", "p", "", "n", "Lcom/tplink/apps/data/iptv/model/b;", "m", "Lcom/tplink/apps/data/iptv/model/PortItem;", "list", "v", "i", "", "deviceId", "u", "j", "", "k", "o", "", "s", "t", "r", "Lo5/a;", "c", "Lo5/a;", "iptvRepository", "", "d", "Ljava/util/List;", "portList", "", "e", "Ljava/util/Map;", "cachePortMap", "f", "Lcom/tplink/apps/data/iptv/model/b;", "iptvPortInfo", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lo5/a;)V", "iptv_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class IPTVViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f31919c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<PortItem> f31920d = new ArrayList();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, List<PortItem>> f31921e = new HashMap();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public b f31922f = new b((PortItem) null, (Integer) null, (Integer) null, (List) null, 15, (u) null);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public IPTVViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        f0.p(m0Var, "savedStateHandle");
        f0.p(aVar, "iptvRepository");
        this.f31919c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void i(@NotNull List<PortItem> list) {
        f0.p(list, "list");
        this.f31920d.addAll(list);
    }

    public final void j() {
        this.f31921e.clear();
    }

    @NotNull
    public final Map<String, List<PortItem>> k() {
        return this.f31921e;
    }

    @NotNull
    public final List<com.tplink.apps.data.iptv.model.a> l() {
        return this.f31919c.g();
    }

    @NotNull
    public final b m() {
        return this.f31922f;
    }

    public final int n() {
        Integer g10 = this.f31922f.g();
        return g10 != null ? g10.intValue() : this.f31919c.e();
    }

    @NotNull
    public final List<PortItem> o() {
        return this.f31920d;
    }

    public final void p() {
        this.f31919c.n().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new a(new IPTVViewModel$initData$1(this)));
    }

    public final boolean r() {
        return this.f31919c.b();
    }

    public final boolean s() {
        return this.f31919c.g().size() == 1;
    }

    public final boolean t() {
        return this.f31919c.c();
    }

    public final void u(@NotNull String str, @NotNull List<PortItem> list) {
        f0.p(str, "deviceId");
        f0.p(list, "list");
        this.f31921e.put(str, list);
    }

    public final void v(@NotNull List<PortItem> list) {
        f0.p(list, "list");
        this.f31920d.clear();
        this.f31920d.addAll(list);
    }
}
