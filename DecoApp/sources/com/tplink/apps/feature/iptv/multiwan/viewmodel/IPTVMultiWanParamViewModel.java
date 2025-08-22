package com.tplink.apps.feature.iptv.multiwan.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003J\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002J\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0002J\u0006\u0010\u000e\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0002J\u0010\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fJ\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0002J\u0014\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001aR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Landroidx/lifecycle/LiveData;", "", "i", "pageClass", "Lkotlin/d1;", "n", "", "h", "enable", "l", "(Ljava/lang/Boolean;)V", "j", "m", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "k", "profile", "p", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "g", "list", "o", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "c", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "mPageSwitchEvent", "d", "mEnableSaveEvent", "e", "mSaveClickEvent", "f", "mSelectedProfileData", "mEditedPortListData", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;)V", "iptv_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class IPTVMultiWanParamViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final SingleLiveEvent<String> f31812c = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f31813d = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f31814e = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<InternetMultiWanProfile> f31815f = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<List<PortItem>> f31816g = new SingleLiveEvent<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public IPTVMultiWanParamViewModel(@NotNull m0 m0Var) {
        super(m0Var);
        f0.p(m0Var, "savedStateHandle");
    }

    @NotNull
    public final LiveData<List<PortItem>> g() {
        return this.f31816g;
    }

    @NotNull
    public final LiveData<Boolean> h() {
        return this.f31813d;
    }

    @NotNull
    public final LiveData<String> i() {
        return this.f31812c;
    }

    @NotNull
    public final LiveData<Boolean> j() {
        return this.f31814e;
    }

    @NotNull
    public final LiveData<InternetMultiWanProfile> k() {
        return this.f31815f;
    }

    public final void l(@Nullable Boolean bool) {
        this.f31813d.n(bool);
    }

    public final void m() {
        this.f31814e.n(Boolean.TRUE);
    }

    public final void n(@NotNull String str) {
        f0.p(str, "pageClass");
        this.f31812c.n(str);
    }

    public final void o(@NotNull List<PortItem> list) {
        f0.p(list, "list");
        this.f31816g.n(list);
    }

    public final void p(@Nullable InternetMultiWanProfile internetMultiWanProfile) {
        this.f31815f.n(internetMultiWanProfile);
    }
}
