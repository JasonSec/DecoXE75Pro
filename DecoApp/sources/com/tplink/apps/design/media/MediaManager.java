package com.tplink.apps.design.media;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.a;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.tplink.apps.design.c;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.b;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\bD\u0010EJC\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\tH\u0004J\b\u0010\r\u001a\u00020\tH\u0004J\b\u0010\u000e\u001a\u00020\tH\u0004R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010'\u001a\u0004\u0018\u00010!8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00106\u001a\u0004\u0018\u0001008\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b#\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010=\u001a\u0004\u0018\u0001078\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b)\u0010:\"\u0004\b;\u0010<R\"\u0010C\u001a\u00020>8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b2\u0010?\u001a\u0004\b8\u0010@\"\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/tplink/apps/design/media/MediaManager;", "", "I", "O", "Lb/a;", "contract", "input", "Landroidx/activity/result/a;", "callback", "Lkotlin/d1;", "u", "(Lb/a;Ljava/lang/Object;Landroidx/activity/result/a;)V", "k", "l", "r", "Landroidx/fragment/app/FragmentActivity;", "a", "Landroidx/fragment/app/FragmentActivity;", "e", "()Landroidx/fragment/app/FragmentActivity;", "lifecycleContextWrapper", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextLocalRequestCode", "Landroidx/activity/result/ActivityResultRegistry;", "c", "Landroidx/activity/result/ActivityResultRegistry;", "registry", "Landroidx/lifecycle/Lifecycle;", "d", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lcom/tplink/apps/design/media/s;", "Lcom/tplink/apps/design/media/s;", "g", "()Lcom/tplink/apps/design/media/s;", "n", "(Lcom/tplink/apps/design/media/s;)V", "mInterruptListener", "Lcom/tplink/apps/design/media/w;", "f", "Lcom/tplink/apps/design/media/w;", "j", "()Lcom/tplink/apps/design/media/w;", "q", "(Lcom/tplink/apps/design/media/w;)V", "mPermissionFinishListener", "Lcom/tplink/apps/design/media/v;", "Lcom/tplink/apps/design/media/v;", "i", "()Lcom/tplink/apps/design/media/v;", "p", "(Lcom/tplink/apps/design/media/v;)V", "mPermissionCheckResultListener", "", "h", "Ljava/lang/String;", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "mExternalMountMessage", "", "Z", "()Z", "o", "(Z)V", "mOnlyCheckPermission", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "design_release"}, k = 1, mv = {1, 7, 1})
public class MediaManager {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final FragmentActivity f29555a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f29556b = new AtomicInteger();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ActivityResultRegistry f29557c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final Lifecycle f29558d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private s f29559e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private w f29560f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private v f29561g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f29562h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f29563i;

    public MediaManager(@NotNull FragmentActivity fragmentActivity) {
        f0.p(fragmentActivity, "lifecycleContextWrapper");
        this.f29555a = fragmentActivity;
        ActivityResultRegistry n10 = fragmentActivity.n();
        f0.o(n10, "lifecycleContextWrapper.activityResultRegistry");
        this.f29557c = n10;
        Lifecycle lifecycle = fragmentActivity.getLifecycle();
        f0.o(lifecycle, "lifecycleContextWrapper.lifecycle");
        this.f29558d = lifecycle;
    }

    /* access modifiers changed from: private */
    public static final void s(MediaManager mediaManager, DialogInterface dialogInterface, int i10) {
        f0.p(mediaManager, "this$0");
        mediaManager.k();
    }

    /* access modifiers changed from: private */
    public static final void t(DialogInterface dialogInterface, int i10) {
        f0.p(dialogInterface, "dialog");
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void v(Ref.ObjectRef objectRef, MediaManager mediaManager, MediaManager$startContractForResult$observer$1 mediaManager$startContractForResult$observer$1, a aVar, Object obj) {
        f0.p(objectRef, "$launcher");
        f0.p(mediaManager, "this$0");
        f0.p(mediaManager$startContractForResult$observer$1, "$observer");
        f0.p(aVar, "$callback");
        g gVar = (g) objectRef.element;
        if (gVar != null) {
            gVar.d();
        }
        mediaManager.f29558d.c(mediaManager$startContractForResult$observer$1);
        aVar.a(obj);
    }

    @NotNull
    public final FragmentActivity e() {
        return this.f29555a;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String f() {
        return this.f29562h;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final s g() {
        return this.f29559e;
    }

    /* access modifiers changed from: protected */
    public final boolean h() {
        return this.f29563i;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final v i() {
        return this.f29561g;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final w j() {
        return this.f29560f;
    }

    /* access modifiers changed from: protected */
    public final void k() {
        this.f29555a.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + this.f29555a.getPackageName())));
    }

    /* access modifiers changed from: protected */
    public final void l() {
        s sVar = this.f29559e;
        if (sVar != null) {
            f0.m(sVar);
            sVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public final void m(@Nullable String str) {
        this.f29562h = str;
    }

    /* access modifiers changed from: protected */
    public final void n(@Nullable s sVar) {
        this.f29559e = sVar;
    }

    /* access modifiers changed from: protected */
    public final void o(boolean z10) {
        this.f29563i = z10;
    }

    /* access modifiers changed from: protected */
    public final void p(@Nullable v vVar) {
        this.f29561g = vVar;
    }

    /* access modifiers changed from: protected */
    public final void q(@Nullable w wVar) {
        this.f29560f = wVar;
    }

    /* access modifiers changed from: protected */
    public final void r() {
        l();
        b m02 = new b(this.f29555a).J(c.k.login_deny_storage_permission_title).n(b7.a.h(this.f29555a)).B(c.k.action_settings, new q(this)).r(c.k.common_cancel, new r());
        f0.o(m02, "MaterialAlertDialogBuild…Int -> dialog.dismiss() }");
        m02.O();
    }

    public final <I, O> void u(@NotNull b.a<I, O> aVar, I i10, @NotNull a<O> aVar2) {
        f0.p(aVar, "contract");
        f0.p(aVar2, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        MediaManager$startContractForResult$observer$1 mediaManager$startContractForResult$observer$1 = new MediaManager$startContractForResult$observer$1(objectRef, this);
        this.f29558d.a(mediaManager$startContractForResult$observer$1);
        T j10 = this.f29557c.j("activity_rq_for_result#" + this.f29556b.getAndIncrement(), aVar, new p(objectRef, this, mediaManager$startContractForResult$observer$1, aVar2));
        objectRef.element = j10;
        j10.b(i10);
    }
}
