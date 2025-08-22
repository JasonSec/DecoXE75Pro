package com.tplink.lib.networktoolsbox.common.utils.media;

import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import b.b;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.media.MediaManager;
import java.io.File;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.b;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u001d\u0010\b\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J \u0010\u000f\u001a\u00020\u00022\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fH\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\u0006\u0010\u0011\u001a\u00020\u0002R\u0014\u0010\u0014\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u001b\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006)"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/media/h;", "Lcom/tplink/lib/networktoolsbox/common/utils/media/MediaManager;", "Lkotlin/d1;", "I", "H", "", "", "permissions", "z", "([Ljava/lang/String;)V", "J", "F", "", "", "permissionsResult", "y", "B", "E", "h", "Ljava/lang/String;", "permissionCamera", "i", "permissionReadStorage", "j", "permissionWriteStorage", "k", "Z", "mIsFirstApplyCamera", "Ljava/io/File;", "l", "Ljava/io/File;", "mTakenPhoto", "Lcom/tplink/lib/networktoolsbox/common/utils/media/m;", "m", "Lcom/tplink/lib/networktoolsbox/common/utils/media/m;", "mOnCameraPhotoListener", "Landroidx/fragment/app/FragmentActivity;", "activityContext", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class h extends MediaManager {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f54115h = "android.permission.CAMERA";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f54116i = "android.permission.READ_EXTERNAL_STORAGE";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f54117j = "android.permission.WRITE_EXTERNAL_STORAGE";
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f54118k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private File f54119l;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public m f54120m;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\f\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000e\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016J\u0006\u0010\u0010\u001a\u00020\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/media/h$a;", "Lcom/tplink/lib/networktoolsbox/common/utils/media/MediaManager$a;", "Lcom/tplink/lib/networktoolsbox/common/utils/media/m;", "listener", "g", "", "isFirst", "e", "", "message", "d", "Lcom/tplink/lib/networktoolsbox/common/utils/media/l;", "f", "Lcom/tplink/lib/networktoolsbox/common/utils/media/n;", "h", "Lkotlin/d1;", "i", "Lcom/tplink/lib/networktoolsbox/common/utils/media/h;", "b", "Lcom/tplink/lib/networktoolsbox/common/utils/media/h;", "cameraManager", "Landroidx/fragment/app/FragmentActivity;", "lifecycleContextWrapper", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static class a extends MediaManager.a {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final h f54121b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
            f0.p(fragmentActivity, "lifecycleContextWrapper");
            this.f54121b = new h(fragmentActivity);
        }

        @NotNull
        /* renamed from: d */
        public a a(@NotNull String str) {
            f0.p(str, "message");
            this.f54121b.k(str);
            return this;
        }

        @NotNull
        public final a e(boolean z10) {
            this.f54121b.f54118k = z10;
            return this;
        }

        @NotNull
        /* renamed from: f */
        public a b(@Nullable l lVar) {
            this.f54121b.l(lVar);
            return this;
        }

        @NotNull
        public final a g(@Nullable m mVar) {
            this.f54121b.f54120m = mVar;
            return this;
        }

        @NotNull
        /* renamed from: h */
        public a c(@Nullable n nVar) {
            this.f54121b.m(nVar);
            return this;
        }

        public final void i() {
            this.f54121b.E();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        f0.p(fragmentActivity, "activityContext");
    }

    /* access modifiers changed from: private */
    public static final void A(h hVar, Map map) {
        f0.p(hVar, "this$0");
        hVar.y(map);
    }

    private final void B() {
        s0 s0Var = s0.f92571a;
        String string = e().getString(c.r.tools_camera_permission_message);
        f0.o(string, "lifecycleContextWrapper.…amera_permission_message)");
        String format = String.format(string, Arrays.copyOf(new Object[]{e().getString(c.r.tools_app_name)}, 1));
        f0.o(format, "format(format, *args)");
        j();
        b m02 = new b(e()).J(c.r.tools_camera_permission_title).n(format).B(c.r.tools_monitor_settings, new f(this)).r(c.r.tools_common_cancel, new g());
        f0.o(m02, "MaterialAlertDialogBuild… dialogCamera.dismiss() }");
        m02.O();
    }

    /* access modifiers changed from: private */
    public static final void C(h hVar, DialogInterface dialogInterface, int i10) {
        f0.p(hVar, "this$0");
        hVar.i();
    }

    /* access modifiers changed from: private */
    public static final void D(DialogInterface dialogInterface, int i10) {
        f0.p(dialogInterface, "dialogCamera");
        dialogInterface.dismiss();
    }

    private final void F() {
        this.f54119l = new File(e().getExternalFilesDir(Environment.DIRECTORY_PICTURES), System.currentTimeMillis() + ".jpg");
        File file = this.f54119l;
        f0.m(file);
        Uri f10 = FileProvider.f(e(), e().getPackageName() + ".provider", file);
        b.p pVar = new b.p();
        f0.o(f10, "photoUri");
        q(pVar, f10, new d(this));
    }

    /* access modifiers changed from: private */
    public static final void G(h hVar, boolean z10) {
        f0.p(hVar, "this$0");
        if (z10) {
            m mVar = hVar.f54120m;
            if (mVar != null) {
                File file = hVar.f54119l;
                f0.m(file);
                mVar.a(file);
                return;
            }
            return;
        }
        hVar.j();
    }

    private final void H() {
        if (ContextCompat.checkSelfPermission(e(), this.f54116i) == 0 && ContextCompat.checkSelfPermission(e(), this.f54117j) == 0 && ContextCompat.checkSelfPermission(e(), this.f54115h) == 0) {
            J();
            return;
        }
        z(new String[]{this.f54116i, this.f54117j, this.f54115h});
    }

    private final void I() {
        if (ContextCompat.checkSelfPermission(e(), this.f54115h) == 0) {
            J();
            return;
        }
        z(new String[]{this.f54115h});
    }

    private final void J() {
        if (f0.g(Environment.getExternalStorageState(), "mounted")) {
            F();
        } else {
            com.tplink.design.dialog.b.f46261a.u(e(), (Integer) null, f());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0024, code lost:
        if (kotlin.jvm.internal.f0.g(r3.get(r2.f54115h), java.lang.Boolean.TRUE) != false) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void y(java.util.Map<java.lang.String, java.lang.Boolean> r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x000b
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L_0x0009
            goto L_0x000b
        L_0x0009:
            r0 = 0
            goto L_0x000c
        L_0x000b:
            r0 = 1
        L_0x000c:
            if (r0 == 0) goto L_0x0012
            r2.B()
            return
        L_0x0012:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L_0x002a
            java.lang.String r0 = r2.f54115h
            java.lang.Object r3 = r3.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r0)
            if (r3 == 0) goto L_0x0055
        L_0x0026:
            r2.J()
            goto L_0x0058
        L_0x002a:
            java.lang.String r0 = r2.f54115h
            java.lang.Object r0 = r3.get(r0)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0055
            java.lang.String r0 = r2.f54116i
            java.lang.Object r0 = r3.get(r0)
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0051
            java.lang.String r0 = r2.f54117j
            java.lang.Object r3 = r3.get(r0)
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r1)
            if (r3 == 0) goto L_0x0051
            goto L_0x0026
        L_0x0051:
            r2.n()
            goto L_0x0058
        L_0x0055:
            r2.B()
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.media.h.y(java.util.Map):void");
    }

    private final void z(String[] strArr) {
        q(new b.l(), strArr, new e(this));
    }

    public final void E() {
        int i10 = Build.VERSION.SDK_INT;
        if (!this.f54118k && !e().shouldShowRequestPermissionRationale(this.f54115h) && ContextCompat.checkSelfPermission(e(), this.f54115h) != 0) {
            B();
        } else if (i10 >= 33) {
            I();
        } else {
            H();
        }
    }
}
