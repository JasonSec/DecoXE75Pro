package com.tplink.apps.design.media;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.activity.result.ActivityResult;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import b.b;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u001d\u0010\b\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J \u0010\u0011\u001a\u00020\u00022\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eH\u0002R\u0014\u0010\u0014\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/apps/design/media/c;", "Lcom/tplink/apps/design/media/MediaManager;", "Lkotlin/d1;", "B", "F", "", "", "permissions", "G", "([Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "C", "E", "", "", "permissionsResult", "A", "j", "Ljava/lang/String;", "permissionReadStorage", "k", "permissionWriteStorage", "Landroid/net/Uri;", "l", "Landroid/net/Uri;", "mPickedPicture", "Lcom/tplink/apps/design/media/x;", "m", "Lcom/tplink/apps/design/media/x;", "mPicturePickListener", "Landroidx/fragment/app/FragmentActivity;", "activityContext", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "a", "design_release"}, k = 1, mv = {1, 7, 1})
public final class c extends MediaManager {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f29568j = "android.permission.READ_EXTERNAL_STORAGE";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final String f29569k = "android.permission.WRITE_EXTERNAL_STORAGE";
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private Uri f29570l;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public x f29571m;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/design/media/c$a;", "", "Lcom/tplink/apps/design/media/x;", "listener", "f", "", "message", "b", "", "onlyCheckPermission", "g", "Lcom/tplink/apps/design/media/s;", "c", "Lcom/tplink/apps/design/media/w;", "e", "Lcom/tplink/apps/design/media/v;", "d", "Lkotlin/d1;", "a", "Lcom/tplink/apps/design/media/c;", "Lcom/tplink/apps/design/media/c;", "pictureManager", "Landroidx/fragment/app/FragmentActivity;", "lifecycleContextWrapper", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "design_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final c f29572a;

        public a(@NotNull FragmentActivity fragmentActivity) {
            f0.p(fragmentActivity, "lifecycleContextWrapper");
            this.f29572a = new c(fragmentActivity);
        }

        public final void a() {
            this.f29572a.B();
        }

        @NotNull
        public final a b(@NotNull String str) {
            f0.p(str, "message");
            this.f29572a.m(str);
            return this;
        }

        @NotNull
        public final a c(@Nullable s sVar) {
            this.f29572a.n(sVar);
            return this;
        }

        @NotNull
        public final a d(@NotNull v vVar) {
            f0.p(vVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f29572a.p(vVar);
            return this;
        }

        @NotNull
        public final a e(@Nullable w wVar) {
            this.f29572a.q(wVar);
            return this;
        }

        @NotNull
        public final a f(@Nullable x xVar) {
            this.f29572a.f29571m = xVar;
            return this;
        }

        @NotNull
        public final a g(boolean z10) {
            this.f29572a.o(z10);
            return this;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull FragmentActivity fragmentActivity) {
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
            Boolean bool = map.get(this.f29568j);
            Boolean bool2 = Boolean.TRUE;
            if (!f0.g(bool, bool2) || !f0.g(map.get(this.f29569k), bool2)) {
                r();
                return;
            }
        }
        E();
    }

    /* access modifiers changed from: private */
    public final void B() {
        if (Build.VERSION.SDK_INT >= 33) {
            E();
        } else {
            F();
        }
    }

    private final void C(Intent intent) {
        u(new b.n(), intent, new a(this));
    }

    /* access modifiers changed from: private */
    public static final void D(c cVar, ActivityResult activityResult) {
        f0.p(cVar, "this$0");
        f0.p(activityResult, "result");
        if (activityResult.c() != -1 || activityResult.b() == null) {
            cVar.l();
            return;
        }
        Intent b10 = activityResult.b();
        f0.m(b10);
        Uri data = b10.getData();
        cVar.f29570l = data;
        x xVar = cVar.f29571m;
        if (xVar != null) {
            xVar.a(data);
        }
    }

    private final void E() {
        String str;
        Uri uri;
        v i10 = i();
        if (i10 != null) {
            i10.a();
        }
        if (!h()) {
            if (Build.VERSION.SDK_INT >= 29) {
                uri = MediaStore.Images.Media.getContentUri("external");
                str = "{\n            MediaStore…OLUME_EXTERNAL)\n        }";
            } else {
                uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                str = "{\n            MediaStore…NAL_CONTENT_URI\n        }";
            }
            f0.o(uri, str);
            Intent intent = new Intent("android.intent.action.PICK", uri);
            intent.setDataAndType(uri, "image/*");
            C(intent);
        }
    }

    private final void F() {
        if (ContextCompat.checkSelfPermission(e(), this.f29568j) == 0 && ContextCompat.checkSelfPermission(e(), this.f29569k) == 0) {
            E();
            return;
        }
        G(new String[]{this.f29568j, this.f29569k});
    }

    private final void G(String[] strArr) {
        u(new b.l(), strArr, new b(this));
    }

    /* access modifiers changed from: private */
    public static final void H(c cVar, Map map) {
        f0.p(cVar, "this$0");
        cVar.A(map);
    }
}
