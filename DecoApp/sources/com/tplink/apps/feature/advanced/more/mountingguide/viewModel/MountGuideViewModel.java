package com.tplink.apps.feature.advanced.more.mountingguide.viewModel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import javax.inject.Inject;
import k4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b=\u0010>J\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0004j\b\u0012\u0004\u0012\u00020\t`\u00062\u0006\u0010\b\u001a\u00020\u0005J-\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f0\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u0015\u001a\u00020\u0002R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001dR\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b'\u0010#R$\u0010/\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00105\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00108\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010*\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R\"\u0010:\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u00100\u001a\u0004\b)\u00102\"\u0004\b9\u00104¨\u0006?"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "v", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "l", "type", "Lcom/tplink/apps/data/advanced/more/mountingguide/model/a;", "k", "Landroid/content/Context;", "context", "Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;", "place", "", "", "j", "(Landroid/content/Context;Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;)[[Ljava/lang/CharSequence;", "", "i", "g", "Lk4/a;", "c", "Lk4/a;", "deviceRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "_exitDialogEvent", "Landroidx/lifecycle/LiveData;", "e", "Landroidx/lifecycle/LiveData;", "n", "()Landroidx/lifecycle/LiveData;", "exitDialogEvent", "f", "_finishEvent", "o", "finishEvent", "h", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "whichPageFrom", "Z", "p", "()Z", "t", "(Z)V", "outdoorHaveMounted", "m", "s", "deviceType", "r", "bothHaveOutdoorAndPoe", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lk4/a;)V", "more_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class MountGuideViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f30145c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f30146d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LiveData<Boolean> f30147e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f30148f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LiveData<Boolean> f30149g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f30150h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f30151i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private String f30152j = "OUTDOOR";

    /* renamed from: k  reason: collision with root package name */
    private boolean f30153k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public MountGuideViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        f0.p(m0Var, "savedStateHandle");
        f0.p(aVar, "deviceRepository");
        this.f30145c = aVar;
        SingleLiveEvent<Boolean> singleLiveEvent = new SingleLiveEvent<>();
        this.f30146d = singleLiveEvent;
        this.f30147e = singleLiveEvent;
        SingleLiveEvent<Boolean> singleLiveEvent2 = new SingleLiveEvent<>();
        this.f30148f = singleLiveEvent2;
        this.f30149g = singleLiveEvent2;
    }

    public final void g() {
        this.f30148f.n(Boolean.TRUE);
    }

    public final boolean h() {
        return this.f30153k;
    }

    @NotNull
    public final int[] i(@Nullable DeviceMountPlace deviceMountPlace) {
        return this.f30145c.d(deviceMountPlace);
    }

    @NotNull
    public final CharSequence[][] j(@NotNull Context context, @Nullable DeviceMountPlace deviceMountPlace) {
        f0.p(context, "context");
        return this.f30145c.a(context, deviceMountPlace);
    }

    @NotNull
    public final ArrayList<com.tplink.apps.data.advanced.more.mountingguide.model.a> k(@NotNull String str) {
        f0.p(str, "type");
        return this.f30145c.c(str);
    }

    @NotNull
    public final ArrayList<String> l() {
        return this.f30145c.b();
    }

    @NotNull
    public final String m() {
        return this.f30152j;
    }

    @NotNull
    public final LiveData<Boolean> n() {
        return this.f30147e;
    }

    @NotNull
    public final LiveData<Boolean> o() {
        return this.f30149g;
    }

    public final boolean p() {
        return this.f30151i;
    }

    @Nullable
    public final String q() {
        return this.f30150h;
    }

    public final void r(boolean z10) {
        this.f30153k = z10;
    }

    public final void s(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f30152j = str;
    }

    public final void t(boolean z10) {
        this.f30151i = z10;
    }

    public final void u(@Nullable String str) {
        this.f30150h = str;
    }

    public final void v() {
        this.f30146d.n(Boolean.TRUE);
    }
}
