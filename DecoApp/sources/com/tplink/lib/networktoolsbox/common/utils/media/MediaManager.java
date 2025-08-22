package com.tplink.lib.networktoolsbox.common.utils.media;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.tplink.lib.networktoolsbox.c;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.b;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b6\u00107JC\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\tH\u0004J\b\u0010\r\u001a\u00020\tH\u0004J\b\u0010\u000e\u001a\u00020\tH\u0004R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010'\u001a\u0004\u0018\u00010!8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00105\u001a\u0004\u0018\u0001008\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b#\u00101\u001a\u0004\b)\u00102\"\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/media/MediaManager;", "", "I", "O", "Lb/a;", "contract", "input", "Landroidx/activity/result/a;", "callback", "Lkotlin/d1;", "q", "(Lb/a;Ljava/lang/Object;Landroidx/activity/result/a;)V", "i", "j", "n", "Landroidx/fragment/app/FragmentActivity;", "a", "Landroidx/fragment/app/FragmentActivity;", "e", "()Landroidx/fragment/app/FragmentActivity;", "lifecycleContextWrapper", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextLocalRequestCode", "Landroidx/activity/result/ActivityResultRegistry;", "c", "Landroidx/activity/result/ActivityResultRegistry;", "registry", "Landroidx/lifecycle/Lifecycle;", "d", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lcom/tplink/lib/networktoolsbox/common/utils/media/l;", "Lcom/tplink/lib/networktoolsbox/common/utils/media/l;", "g", "()Lcom/tplink/lib/networktoolsbox/common/utils/media/l;", "l", "(Lcom/tplink/lib/networktoolsbox/common/utils/media/l;)V", "mInterruptListener", "Lcom/tplink/lib/networktoolsbox/common/utils/media/n;", "f", "Lcom/tplink/lib/networktoolsbox/common/utils/media/n;", "h", "()Lcom/tplink/lib/networktoolsbox/common/utils/media/n;", "m", "(Lcom/tplink/lib/networktoolsbox/common/utils/media/n;)V", "mPermissionFinishListener", "", "Ljava/lang/String;", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "mExternalMountMessage", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public class MediaManager {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final FragmentActivity f54095a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f54096b = new AtomicInteger();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ActivityResultRegistry f54097c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final Lifecycle f54098d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private l f54099e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private n f54100f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f54101g;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\bH\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/media/MediaManager$a;", "", "", "message", "a", "Lcom/tplink/lib/networktoolsbox/common/utils/media/l;", "listener", "b", "Lcom/tplink/lib/networktoolsbox/common/utils/media/n;", "c", "Lcom/tplink/lib/networktoolsbox/common/utils/media/MediaManager;", "Lcom/tplink/lib/networktoolsbox/common/utils/media/MediaManager;", "mediaManager", "Landroidx/fragment/app/FragmentActivity;", "lifecycleContextWrapper", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final MediaManager f54102a;

        public a(@NotNull FragmentActivity fragmentActivity) {
            f0.p(fragmentActivity, "lifecycleContextWrapper");
            this.f54102a = new MediaManager(fragmentActivity);
        }

        @NotNull
        public a a(@NotNull String str) {
            f0.p(str, "message");
            this.f54102a.k(str);
            return this;
        }

        @NotNull
        public a b(@Nullable l lVar) {
            this.f54102a.l(lVar);
            return this;
        }

        @NotNull
        public a c(@Nullable n nVar) {
            this.f54102a.m(nVar);
            return this;
        }
    }

    public MediaManager(@NotNull FragmentActivity fragmentActivity) {
        f0.p(fragmentActivity, "lifecycleContextWrapper");
        this.f54095a = fragmentActivity;
        ActivityResultRegistry n10 = fragmentActivity.n();
        f0.o(n10, "lifecycleContextWrapper.activityResultRegistry");
        this.f54097c = n10;
        Lifecycle lifecycle = fragmentActivity.getLifecycle();
        f0.o(lifecycle, "lifecycleContextWrapper.lifecycle");
        this.f54098d = lifecycle;
    }

    /* access modifiers changed from: private */
    public static final void o(MediaManager mediaManager, DialogInterface dialogInterface, int i10) {
        f0.p(mediaManager, "this$0");
        mediaManager.i();
    }

    /* access modifiers changed from: private */
    public static final void p(DialogInterface dialogInterface, int i10) {
        f0.p(dialogInterface, "dialog");
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void r(Ref.ObjectRef objectRef, MediaManager mediaManager, MediaManager$startContractForResult$observer$1 mediaManager$startContractForResult$observer$1, androidx.activity.result.a aVar, Object obj) {
        f0.p(objectRef, "$launcher");
        f0.p(mediaManager, "this$0");
        f0.p(mediaManager$startContractForResult$observer$1, "$observer");
        f0.p(aVar, "$callback");
        g gVar = (g) objectRef.element;
        if (gVar != null) {
            gVar.d();
        }
        mediaManager.f54098d.c(mediaManager$startContractForResult$observer$1);
        aVar.a(obj);
    }

    @NotNull
    public final FragmentActivity e() {
        return this.f54095a;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String f() {
        return this.f54101g;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final l g() {
        return this.f54099e;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final n h() {
        return this.f54100f;
    }

    /* access modifiers changed from: protected */
    public final void i() {
        this.f54095a.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + this.f54095a.getPackageName())));
    }

    /* access modifiers changed from: protected */
    public final void j() {
        l lVar = this.f54099e;
        if (lVar != null) {
            f0.m(lVar);
            lVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public final void k(@Nullable String str) {
        this.f54101g = str;
    }

    /* access modifiers changed from: protected */
    public final void l(@Nullable l lVar) {
        this.f54099e = lVar;
    }

    /* access modifiers changed from: protected */
    public final void m(@Nullable n nVar) {
        this.f54100f = nVar;
    }

    /* access modifiers changed from: protected */
    public final void n() {
        String string;
        String str;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            string = this.f54095a.getString(c.r.tools_storage_permission_message_api33);
            str = "{\n            lifecycleC…_message_api33)\n        }";
        } else if (i10 > 29) {
            string = this.f54095a.getString(c.r.tools_storage_permission_message_api29);
            str = "{\n            lifecycleC…_message_api29)\n        }";
        } else {
            string = this.f54095a.getString(c.r.tools_storage_permission_message);
            str = "{\n            lifecycleC…ission_message)\n        }";
        }
        f0.o(string, str);
        j();
        b m02 = new b(this.f54095a).J(c.r.tools_storage_permission_title).n(string).B(c.r.tools_monitor_settings, new i(this)).r(c.r.tools_common_cancel, new j());
        f0.o(m02, "MaterialAlertDialogBuild…Int -> dialog.dismiss() }");
        m02.O();
    }

    public final <I, O> void q(@NotNull b.a<I, O> aVar, I i10, @NotNull androidx.activity.result.a<O> aVar2) {
        f0.p(aVar, "contract");
        f0.p(aVar2, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        MediaManager$startContractForResult$observer$1 mediaManager$startContractForResult$observer$1 = new MediaManager$startContractForResult$observer$1(objectRef, this);
        this.f54098d.a(mediaManager$startContractForResult$observer$1);
        T j10 = this.f54097c.j("activity_rq_for_result#" + this.f54096b.getAndIncrement(), aVar, new k(objectRef, this, mediaManager$startContractForResult$observer$1, aVar2));
        objectRef.element = j10;
        j10.b(i10);
    }
}
