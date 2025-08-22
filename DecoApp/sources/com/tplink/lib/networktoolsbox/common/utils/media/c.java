package com.tplink.lib.networktoolsbox.common.utils.media;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.activity.result.ActivityResult;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import b.b;
import com.tplink.lib.networktoolsbox.common.utils.media.MediaManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u001d\u0010\b\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J \u0010\u0011\u001a\u00020\u00022\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eH\u0002R\u0014\u0010\u0014\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/media/c;", "Lcom/tplink/lib/networktoolsbox/common/utils/media/MediaManager;", "Lkotlin/d1;", "x", "B", "", "", "permissions", "C", "([Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "y", "A", "", "", "permissionsResult", "w", "h", "Ljava/lang/String;", "permissionReadStorage", "i", "permissionWriteStorage", "Landroid/net/Uri;", "j", "Landroid/net/Uri;", "mPickedPicture", "Lcom/tplink/lib/networktoolsbox/common/utils/media/o;", "k", "Lcom/tplink/lib/networktoolsbox/common/utils/media/o;", "mPicturePickListener", "Landroidx/fragment/app/FragmentActivity;", "activityContext", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class c extends MediaManager {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f54107h = "android.permission.READ_EXTERNAL_STORAGE";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f54108i = "android.permission.WRITE_EXTERNAL_STORAGE";
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Uri f54109j;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    public o f54110k;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u000b\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0016J\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/media/c$a;", "Lcom/tplink/lib/networktoolsbox/common/utils/media/MediaManager$a;", "Lcom/tplink/lib/networktoolsbox/common/utils/media/o;", "listener", "h", "", "message", "e", "Lcom/tplink/lib/networktoolsbox/common/utils/media/l;", "f", "Lcom/tplink/lib/networktoolsbox/common/utils/media/n;", "g", "Lkotlin/d1;", "d", "Lcom/tplink/lib/networktoolsbox/common/utils/media/c;", "b", "Lcom/tplink/lib/networktoolsbox/common/utils/media/c;", "pictureManager", "Landroidx/fragment/app/FragmentActivity;", "lifecycleContextWrapper", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends MediaManager.a {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final c f54111b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
            f0.p(fragmentActivity, "lifecycleContextWrapper");
            this.f54111b = new c(fragmentActivity);
        }

        public final void d() {
            this.f54111b.x();
        }

        @NotNull
        /* renamed from: e */
        public a a(@NotNull String str) {
            f0.p(str, "message");
            this.f54111b.k(str);
            return this;
        }

        @NotNull
        /* renamed from: f */
        public a b(@Nullable l lVar) {
            this.f54111b.l(lVar);
            return this;
        }

        @NotNull
        /* renamed from: g */
        public a c(@Nullable n nVar) {
            this.f54111b.m(nVar);
            return this;
        }

        @NotNull
        public final a h(@Nullable o oVar) {
            this.f54111b.f54110k = oVar;
            return this;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        f0.p(fragmentActivity, "activityContext");
    }

    private final void A() {
        String str;
        Uri uri;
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
        y(intent);
    }

    private final void B() {
        if (ContextCompat.checkSelfPermission(e(), this.f54107h) == 0 && ContextCompat.checkSelfPermission(e(), this.f54108i) == 0) {
            A();
            return;
        }
        C(new String[]{this.f54107h, this.f54108i});
    }

    private final void C(String[] strArr) {
        q(new b.l(), strArr, new b(this));
    }

    /* access modifiers changed from: private */
    public static final void D(c cVar, Map map) {
        f0.p(cVar, "this$0");
        cVar.w(map);
    }

    private final void w(Map<String, Boolean> map) {
        if (map == null || map.isEmpty()) {
            n();
            return;
        }
        if (Build.VERSION.SDK_INT < 33) {
            Boolean bool = map.get(this.f54107h);
            Boolean bool2 = Boolean.TRUE;
            if (!f0.g(bool, bool2) || !f0.g(map.get(this.f54108i), bool2)) {
                n();
                return;
            }
        }
        A();
    }

    /* access modifiers changed from: private */
    public final void x() {
        if (Build.VERSION.SDK_INT >= 33) {
            A();
        } else {
            B();
        }
    }

    private final void y(Intent intent) {
        q(new b.n(), intent, new a(this));
    }

    /* access modifiers changed from: private */
    public static final void z(c cVar, ActivityResult activityResult) {
        f0.p(cVar, "this$0");
        f0.p(activityResult, "result");
        if (activityResult.c() != -1 || activityResult.b() == null) {
            cVar.j();
            return;
        }
        Intent b10 = activityResult.b();
        f0.m(b10);
        Uri data = b10.getData();
        cVar.f54109j = data;
        o oVar = cVar.f54110k;
        if (oVar != null) {
            oVar.a(data);
        }
    }
}
