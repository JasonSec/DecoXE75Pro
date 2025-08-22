package com.tplink.apps.feature.advanced.more.operationmode.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.feature.advanced.more.operationmode.bean.analysis.OperationModeAnalysis;
import com.tplink.apps.feature.advanced.more.operationmode.bean.analysis.OperationModelUploadResult;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001*B\u0019\b\u0007\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b'\u0010(J\u0019\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0002R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128FX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128FX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128FX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R'\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001e0\u00128FX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016R\u0011\u0010$\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/operationmode/viewmodel/OperationModeViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "isNeedToUpload", "Lkotlin/d1;", "s", "(Ljava/lang/Boolean;)V", "", "mode", "w", "q", "Lm4/a;", "c", "Lm4/a;", "repository", "d", "Z", "isIspModeTP3", "Landroidx/lifecycle/f0;", "e", "Lkotlin/p;", "n", "()Landroidx/lifecycle/f0;", "lteOpMode", "f", "m", "loadingFailLiveData", "g", "r", "isSupportMeshMode", "Lcom/tplink/apps/extensions/livedata/a;", "h", "o", "lteOpModeSetEvent", "p", "()Z", "isEditable", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lm4/a;)V", "i", "a", "more_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class OperationModeViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f30177i = new a((u) null);

    /* renamed from: j  reason: collision with root package name */
    public static final int f30178j = 1;

    /* renamed from: k  reason: collision with root package name */
    public static final int f30179k = 2;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final m4.a f30180c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f30181d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f30182e = r.a(OperationModeViewModel$lteOpMode$2.f30188a);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f30183f = r.a(OperationModeViewModel$loadingFailLiveData$2.f30187a);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f30184g = r.a(OperationModeViewModel$isSupportMeshMode$2.f30186a);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f30185h = r.a(OperationModeViewModel$lteOpModeSetEvent$2.f30189a);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/operationmode/viewmodel/OperationModeViewModel$a;", "", "", "AUTO_CONNECT_AND_NEED_CHECK_TMP_CONNECTION", "I", "IGNORE_AUTO_CONNECT", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public OperationModeViewModel(@NotNull m0 m0Var, @NotNull m4.a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "repository");
        this.f30180c = aVar;
        this.f30181d = aVar.a();
    }

    public static /* synthetic */ void t(OperationModeViewModel operationModeViewModel, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        operationModeViewModel.s(bool);
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x(OperationModeViewModel operationModeViewModel, String str) {
        f0.p(operationModeViewModel, "this$0");
        f0.p(str, "$mode");
        operationModeViewModel.o().n(new com.tplink.apps.extensions.livedata.a(Boolean.TRUE));
        operationModeViewModel.e(OperationModeAnalysis.CATEGORY_OPERATION_MODE, "Save", b.a().z(new OperationModelUploadResult(str, "success", (String) null)));
    }

    /* access modifiers changed from: private */
    public static final void y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final androidx.lifecycle.f0<Boolean> m() {
        return (androidx.lifecycle.f0) this.f30183f.getValue();
    }

    @NotNull
    public final androidx.lifecycle.f0<String> n() {
        return (androidx.lifecycle.f0) this.f30182e.getValue();
    }

    @NotNull
    public final androidx.lifecycle.f0<com.tplink.apps.extensions.livedata.a<Boolean>> o() {
        return (androidx.lifecycle.f0) this.f30185h.getValue();
    }

    public final boolean p() {
        return !this.f30180c.b();
    }

    public final boolean q() {
        return this.f30180c.c();
    }

    @NotNull
    public final androidx.lifecycle.f0<Boolean> r() {
        return (androidx.lifecycle.f0) this.f30184g.getValue();
    }

    public final void s(@Nullable Boolean bool) {
        this.f30180c.d().subscribe(new c(new OperationModeViewModel$lteOpModeGet$1(this, bool)), new d(new OperationModeViewModel$lteOpModeGet$2(this)));
    }

    public final void w(@NotNull String str) {
        f0.p(str, "mode");
        this.f30180c.e(str).L0(new a(this, str), new b(new OperationModeViewModel$lteOpModeSet$2(this, str)));
    }
}
