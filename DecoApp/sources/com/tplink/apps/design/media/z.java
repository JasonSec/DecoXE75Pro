package com.tplink.apps.design.media;

import android.content.Context;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import b.b;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \r2\u00020\u0001:\u0003\u000e\u000f\u0010B\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0003R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/design/media/z;", "Lcom/tplink/apps/design/media/MediaManager;", "Lkotlin/d1;", "C", "D", "Lcom/tplink/apps/design/media/z$c;", "j", "Lcom/tplink/apps/design/media/z$c;", "noNeedRequestListener", "Landroidx/fragment/app/FragmentActivity;", "activityContext", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "k", "a", "b", "c", "design_release"}, k = 1, mv = {1, 7, 1})
public final class z extends MediaManager {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final b f29609k = new b((u) null);
    /* access modifiers changed from: private */
    @RequiresApi(33)
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f29610l = "android.permission.POST_NOTIFICATIONS";
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public c f29611j;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0007R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/design/media/z$a;", "", "Lkotlin/d1;", "a", "Lcom/tplink/apps/design/media/z$c;", "listener", "b", "Lcom/tplink/apps/design/media/w;", "c", "Lcom/tplink/apps/design/media/z;", "Lcom/tplink/apps/design/media/z;", "notificationManager", "Landroidx/fragment/app/FragmentActivity;", "activityContext", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "design_release"}, k = 1, mv = {1, 7, 1})
    public static class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final z f29612a;

        public a(@NotNull FragmentActivity fragmentActivity) {
            f0.p(fragmentActivity, "activityContext");
            this.f29612a = new z(fragmentActivity);
        }

        public final void a() {
            this.f29612a.C();
        }

        @NotNull
        public final a b(@Nullable c cVar) {
            this.f29612a.f29611j = cVar;
            return this;
        }

        @NotNull
        public final a c(@Nullable w wVar) {
            this.f29612a.q(wVar);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R \u0010\u0007\u001a\u00020\u00068\u0006XD¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/design/media/z$b;", "", "Landroid/content/Context;", "context", "", "c", "", "POST_NOTIFICATION", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getPOST_NOTIFICATION$annotations", "()V", "<init>", "design_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void b() {
        }

        @NotNull
        public final String a() {
            return z.f29610l;
        }

        @JvmStatic
        public final boolean c(@NotNull Context context) {
            f0.p(context, "context");
            return Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(context, a()) == 0;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/design/media/z$c;", "", "Lkotlin/d1;", "a", "design_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void a();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        f0.p(fragmentActivity, "activityContext");
    }

    @NotNull
    public static final String A() {
        return f29609k.a();
    }

    @JvmStatic
    public static final boolean B(@NotNull Context context) {
        return f29609k.c(context);
    }

    /* access modifiers changed from: private */
    public final void C() {
        if (Build.VERSION.SDK_INT < 33 || f29609k.c(e())) {
            c cVar = this.f29611j;
            if (cVar != null) {
                cVar.a();
                return;
            }
            return;
        }
        D();
    }

    @RequiresApi(33)
    private final void D() {
        u(new b.m(), f29610l, new y(this));
    }

    /* access modifiers changed from: private */
    public static final void E(z zVar, Boolean bool) {
        f0.p(zVar, "this$0");
        w j10 = zVar.j();
        if (j10 != null) {
            j10.a();
        }
    }
}
