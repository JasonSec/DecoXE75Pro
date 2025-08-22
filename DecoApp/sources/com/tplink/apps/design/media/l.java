package com.tplink.apps.design.media;

import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import b.b;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u001d\u0010\b\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J \u0010\u000f\u001a\u00020\u00022\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fH\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\u0006\u0010\u0011\u001a\u00020\u0002R\u0014\u0010\u0014\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u001b\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006)"}, d2 = {"Lcom/tplink/apps/design/media/l;", "Lcom/tplink/apps/design/media/MediaManager;", "Lkotlin/d1;", "M", "L", "", "", "permissions", "D", "([Ljava/lang/String;)V", "N", "J", "", "", "permissionsResult", "C", "F", "I", "j", "Ljava/lang/String;", "permissionCamera", "k", "permissionReadStorage", "l", "permissionWriteStorage", "m", "Z", "mIsFirstApplyCamera", "Ljava/io/File;", "n", "Ljava/io/File;", "mTakenPhoto", "Lcom/tplink/apps/design/media/t;", "o", "Lcom/tplink/apps/design/media/t;", "mOnCameraPhotoListener", "Landroidx/fragment/app/FragmentActivity;", "activityContext", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "a", "design_release"}, k = 1, mv = {1, 7, 1})
public final class l extends MediaManager {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f29588j = "android.permission.CAMERA";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final String f29589k = "android.permission.READ_EXTERNAL_STORAGE";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final String f29590l = "android.permission.WRITE_EXTERNAL_STORAGE";
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f29591m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private File f29592n;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public t f29593o;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/design/media/l$a;", "", "Lcom/tplink/apps/design/media/t;", "listener", "d", "", "isFirst", "b", "onlyCheckPermission", "g", "", "message", "a", "Lcom/tplink/apps/design/media/s;", "c", "Lcom/tplink/apps/design/media/w;", "f", "Lcom/tplink/apps/design/media/v;", "e", "Lkotlin/d1;", "h", "Lcom/tplink/apps/design/media/l;", "Lcom/tplink/apps/design/media/l;", "cameraManager", "Landroidx/fragment/app/FragmentActivity;", "lifecycleContextWrapper", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "design_release"}, k = 1, mv = {1, 7, 1})
    public static class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final l f29594a;

        public a(@NotNull FragmentActivity fragmentActivity) {
            f0.p(fragmentActivity, "lifecycleContextWrapper");
            this.f29594a = new l(fragmentActivity);
        }

        @NotNull
        public final a a(@NotNull String str) {
            f0.p(str, "message");
            this.f29594a.m(str);
            return this;
        }

        @NotNull
        public final a b(boolean z10) {
            this.f29594a.f29591m = z10;
            return this;
        }

        @NotNull
        public final a c(@Nullable s sVar) {
            this.f29594a.n(sVar);
            return this;
        }

        @NotNull
        public final a d(@Nullable t tVar) {
            this.f29594a.f29593o = tVar;
            return this;
        }

        @NotNull
        public final a e(@NotNull v vVar) {
            f0.p(vVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f29594a.p(vVar);
            return this;
        }

        @NotNull
        public final a f(@Nullable w wVar) {
            this.f29594a.q(wVar);
            return this;
        }

        @NotNull
        public final a g(boolean z10) {
            this.f29594a.o(z10);
            return this;
        }

        public final void h() {
            this.f29594a.I();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        f0.p(fragmentActivity, "activityContext");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (kotlin.jvm.internal.f0.g(r3.get(r2.f29588j), java.lang.Boolean.TRUE) != false) goto L_0x002f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void C(java.util.Map<java.lang.String, java.lang.Boolean> r3) {
        /*
            r2 = this;
            com.tplink.apps.design.media.w r0 = r2.j()
            if (r0 == 0) goto L_0x0009
            r0.a()
        L_0x0009:
            if (r3 == 0) goto L_0x0014
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L_0x0012
            goto L_0x0014
        L_0x0012:
            r0 = 0
            goto L_0x0015
        L_0x0014:
            r0 = 1
        L_0x0015:
            if (r0 == 0) goto L_0x001b
            r2.F()
            return
        L_0x001b:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L_0x0033
            java.lang.String r0 = r2.f29588j
            java.lang.Object r3 = r3.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r0)
            if (r3 == 0) goto L_0x005e
        L_0x002f:
            r2.N()
            goto L_0x0061
        L_0x0033:
            java.lang.String r0 = r2.f29588j
            java.lang.Object r0 = r3.get(r0)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x005e
            java.lang.String r0 = r2.f29589k
            java.lang.Object r0 = r3.get(r0)
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x005a
            java.lang.String r0 = r2.f29590l
            java.lang.Object r3 = r3.get(r0)
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r1)
            if (r3 == 0) goto L_0x005a
            goto L_0x002f
        L_0x005a:
            r2.r()
            goto L_0x0061
        L_0x005e:
            r2.F()
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.design.media.l.C(java.util.Map):void");
    }

    private final void D(String[] strArr) {
        u(new b.l(), strArr, new k(this));
    }

    /* access modifiers changed from: private */
    public static final void E(l lVar, Map map) {
        f0.p(lVar, "this$0");
        lVar.C(map);
    }

    private final void F() {
        l();
        x2.b m02 = new x2.b(e()).J(c.k.account_deny_camera_permission_title).n(b7.a.a(e())).B(c.k.action_settings, new h(this)).r(c.k.common_cancel, new i());
        f0.o(m02, "MaterialAlertDialogBuild… dialogCamera.dismiss() }");
        m02.O();
    }

    /* access modifiers changed from: private */
    public static final void G(l lVar, DialogInterface dialogInterface, int i10) {
        f0.p(lVar, "this$0");
        lVar.k();
    }

    /* access modifiers changed from: private */
    public static final void H(DialogInterface dialogInterface, int i10) {
        f0.p(dialogInterface, "dialogCamera");
        dialogInterface.dismiss();
    }

    private final void J() {
        v i10 = i();
        if (i10 != null) {
            i10.a();
        }
        if (!h()) {
            this.f29592n = new File(e().getExternalFilesDir(Environment.DIRECTORY_PICTURES), System.currentTimeMillis() + ".jpg");
            File file = this.f29592n;
            f0.m(file);
            Uri f10 = FileProvider.f(e(), e().getPackageName() + ".provider", file);
            b.p pVar = new b.p();
            f0.o(f10, "photoUri");
            u(pVar, f10, new j(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void K(l lVar, boolean z10) {
        f0.p(lVar, "this$0");
        if (z10) {
            t tVar = lVar.f29593o;
            if (tVar != null) {
                File file = lVar.f29592n;
                f0.m(file);
                tVar.a(file);
                return;
            }
            return;
        }
        lVar.l();
    }

    private final void L() {
        if (ContextCompat.checkSelfPermission(e(), this.f29589k) == 0 && ContextCompat.checkSelfPermission(e(), this.f29590l) == 0 && ContextCompat.checkSelfPermission(e(), this.f29588j) == 0) {
            N();
            return;
        }
        D(new String[]{this.f29589k, this.f29590l, this.f29588j});
    }

    private final void M() {
        if (ContextCompat.checkSelfPermission(e(), this.f29588j) == 0) {
            N();
            return;
        }
        D(new String[]{this.f29588j});
    }

    private final void N() {
        if (f0.g(Environment.getExternalStorageState(), "mounted")) {
            J();
        } else {
            com.tplink.design.dialog.b.f46261a.u(e(), (Integer) null, f());
        }
    }

    public final void I() {
        if (Build.VERSION.SDK_INT >= 33) {
            M();
        } else {
            L();
        }
    }
}
