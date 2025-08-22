package com.tplink.apps.design.media;

import android.net.Uri;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import b.b;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001d\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0002H\u0002J \u0010\r\u001a\u00020\u00022\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nH\u0002J\u0006\u0010\u000e\u001a\u00020\u0002R\u0014\u0010\u0011\u001a\u00020\u00058\u0002XD¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058\u0002XD¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/apps/design/media/o;", "Lcom/tplink/apps/design/media/MediaManager;", "Lkotlin/d1;", "E", "", "", "permissions", "F", "([Ljava/lang/String;)V", "C", "", "", "permissionsResult", "A", "B", "j", "Ljava/lang/String;", "permissionReadStorage", "k", "permissionWriteStorage", "l", "Z", "mIsFirstApplyStorage", "Landroid/net/Uri;", "m", "Landroid/net/Uri;", "mPickedDocument", "Lcom/tplink/apps/design/media/u;", "n", "Lcom/tplink/apps/design/media/u;", "mDocumentPickListener", "Landroidx/fragment/app/FragmentActivity;", "activityContext", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "a", "design_release"}, k = 1, mv = {1, 7, 1})
public final class o extends MediaManager {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f29597j = "android.permission.READ_EXTERNAL_STORAGE";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final String f29598k = "android.permission.WRITE_EXTERNAL_STORAGE";
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f29599l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Uri f29600m;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    public u f29601n;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\nJ\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/design/media/o$a;", "", "Lcom/tplink/apps/design/media/u;", "listener", "d", "", "isFirst", "b", "onlyCheckPermission", "g", "Lcom/tplink/apps/design/media/s;", "c", "Lcom/tplink/apps/design/media/w;", "f", "Lcom/tplink/apps/design/media/v;", "e", "Lkotlin/d1;", "a", "Lcom/tplink/apps/design/media/o;", "Lcom/tplink/apps/design/media/o;", "documentManager", "Landroidx/fragment/app/FragmentActivity;", "lifecycleContextWrapper", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "design_release"}, k = 1, mv = {1, 7, 1})
    public static class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final o f29602a;

        public a(@NotNull FragmentActivity fragmentActivity) {
            f0.p(fragmentActivity, "lifecycleContextWrapper");
            this.f29602a = new o(fragmentActivity);
        }

        public final void a() {
            this.f29602a.B();
        }

        @NotNull
        public final a b(boolean z10) {
            this.f29602a.f29599l = z10;
            return this;
        }

        @NotNull
        public final a c(@Nullable s sVar) {
            this.f29602a.n(sVar);
            return this;
        }

        @NotNull
        public final a d(@Nullable u uVar) {
            this.f29602a.f29601n = uVar;
            return this;
        }

        @NotNull
        public final a e(@NotNull v vVar) {
            f0.p(vVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f29602a.p(vVar);
            return this;
        }

        @NotNull
        public final a f(@Nullable w wVar) {
            this.f29602a.q(wVar);
            return this;
        }

        @NotNull
        public final a g(boolean z10) {
            this.f29602a.o(z10);
            return this;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        f0.p(fragmentActivity, "activityContext");
    }

    private final void A(Map<String, Boolean> map) {
        w j10 = j();
        if (j10 != null) {
            j10.a();
        }
        if (map == null || map.isEmpty()) {
            r();
            return;
        }
        if (Build.VERSION.SDK_INT < 33) {
            Boolean bool = map.get(this.f29597j);
            Boolean bool2 = Boolean.TRUE;
            if (!f0.g(bool, bool2) || !f0.g(map.get(this.f29598k), bool2)) {
                r();
                return;
            }
        }
        C();
    }

    private final void C() {
        v i10 = i();
        if (i10 != null) {
            i10.a();
        }
        if (!h()) {
            u(new b.f(), new String[]{"*/*"}, new n(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void D(o oVar, Uri uri) {
        f0.p(oVar, "this$0");
        oVar.f29600m = uri;
        u uVar = oVar.f29601n;
        if (uVar != null) {
            uVar.a(uri);
        }
    }

    private final void E() {
        if (ContextCompat.checkSelfPermission(e(), this.f29597j) == 0 && ContextCompat.checkSelfPermission(e(), this.f29598k) == 0) {
            C();
            return;
        }
        F(new String[]{this.f29597j, this.f29598k});
    }

    private final void F(String[] strArr) {
        u(new b.l(), strArr, new m(this));
    }

    /* access modifiers changed from: private */
    public static final void G(o oVar, Map map) {
        f0.p(oVar, "this$0");
        oVar.A(map);
    }

    public final void B() {
        if (Build.VERSION.SDK_INT >= 33) {
            C();
        } else {
            E();
        }
    }
}
