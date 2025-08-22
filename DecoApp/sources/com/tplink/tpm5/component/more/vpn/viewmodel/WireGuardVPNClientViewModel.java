package com.tplink.tpm5.component.more.vpn.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.net.Uri;
import android.util.Size;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.q1;
import androidx.camera.mlkit.vision.c;
import androidx.camera.view.PreviewView;
import androidx.core.util.d;
import androidx.lifecycle.m0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import gm.l;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.j0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"RestrictedApi"})
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 C2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002DEB#\u0012\u0006\u0010<\u001a\u00020;\u0012\b\u0010>\u001a\u0004\u0018\u00010=\u0012\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\bA\u0010BJ\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0016J\u0016\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019J\u0016\u0010!\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fJ\u0016\u0010#\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001fR\u001f\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060$8\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060$8\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\u001b\u00105\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0002¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00109¨\u0006F"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "Landroidx/core/util/d;", "Landroidx/camera/mlkit/vision/c$a;", "", "result", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "H1", "strRes", "", "C1", "v1", "x1", "z1", "D1", "B1", "w1", "y1", "A1", "Lkotlin/d1;", "onCleared", "t", "m1", "Landroid/graphics/Rect;", "scanRect", "Landroidx/camera/view/PreviewView;", "previewView", "Landroidx/camera/core/ImageAnalysis$a;", "K1", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "s1", "uri", "p1", "Lcom/tplink/libtpnetwork/utils/livedata/SingleLiveEvent;", "z", "Lcom/tplink/libtpnetwork/utils/livedata/SingleLiveEvent;", "F1", "()Lcom/tplink/libtpnetwork/utils/livedata/SingleLiveEvent;", "analysisReaderLiveData", "A", "G1", "analysisScannerLiveData", "B", "E1", "analysisConfigFileEvent", "Landroidx/camera/mlkit/vision/c;", "C", "Lkotlin/p;", "J1", "()Landroidx/camera/mlkit/vision/c;", "mlKitAnalyzer", "Lcom/google/mlkit/vision/barcode/a;", "D", "I1", "()Lcom/google/mlkit/vision/barcode/a;", "barCodeScanner", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "stateHandle", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "E", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class WireGuardVPNClientViewModel extends VPNClientViewModel implements d<c.a> {
    @NotNull
    public static final a E = new a((u) null);
    @NotNull
    private static final String F = "PrivateKey";
    @NotNull
    private static final String G = "Address";
    @NotNull
    private static final String H = "DNS";
    @NotNull
    private static final String I = "MTU";
    @NotNull
    private static final String J = "PublicKey";
    @NotNull
    private static final String K = "PresharedKey";
    @NotNull
    private static final String L = "AllowedIPs";
    @NotNull
    private static final String M = "Endpoint";
    @NotNull
    private static final String P = "PersistentKeepalive";
    @NotNull
    private final SingleLiveEvent<ServerSettingBean> A = new SingleLiveEvent<>();
    @NotNull
    private final SingleLiveEvent<ServerSettingBean> B = new SingleLiveEvent<>();
    @NotNull
    private final p C = r.a(new WireGuardVPNClientViewModel$mlKitAnalyzer$2(this));
    @NotNull
    private final p D = r.a(WireGuardVPNClientViewModel$barCodeScanner$2.f70164a);
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final SingleLiveEvent<ServerSettingBean> f70157z = new SingleLiveEvent<>();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\u000f"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel$a;", "", "", "ADDRESS", "Ljava/lang/String;", "ALLOWED_IPS", "DNS", "ENDPOINT", "MTU", "PERSISTENT_KEEP_ALIVE", "PRE_SHARED_KEY", "PRIVATE_KEY", "PUBLIC_KEY", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\u0001\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u000e\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel$b;", "Landroidx/camera/core/ImageAnalysis$a;", "Landroidx/camera/core/q1;", "image", "Lkotlin/d1;", "d", "Landroid/util/Size;", "a", "", "b", "Landroid/graphics/Matrix;", "matrix", "c", "Landroidx/camera/core/ImageAnalysis$a;", "realAnalyzer", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "scanRect", "Landroidx/camera/view/PreviewView;", "Landroidx/camera/view/PreviewView;", "previewView", "scaledRect", "e", "rotatedRect", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;Landroidx/camera/core/ImageAnalysis$a;Landroid/graphics/Rect;Landroidx/camera/view/PreviewView;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class b implements ImageAnalysis.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final ImageAnalysis.a f70158a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Rect f70159b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final PreviewView f70160c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final Rect f70161d = new Rect();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final Rect f70162e = new Rect();

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ WireGuardVPNClientViewModel f70163f;

        public b(@NotNull WireGuardVPNClientViewModel wireGuardVPNClientViewModel, @NotNull ImageAnalysis.a aVar, @NotNull Rect rect, PreviewView previewView) {
            f0.p(aVar, "realAnalyzer");
            f0.p(rect, "scanRect");
            f0.p(previewView, "previewView");
            this.f70163f = wireGuardVPNClientViewModel;
            this.f70158a = aVar;
            this.f70159b = rect;
            this.f70160c = previewView;
        }

        @Nullable
        public Size a() {
            return this.f70158a.a();
        }

        public int b() {
            return this.f70158a.b();
        }

        public void c(@Nullable Matrix matrix) {
            this.f70158a.c(matrix);
        }

        public void d(@NotNull q1 q1Var) {
            f0.p(q1Var, CaptivePortalBean.BackgroundType.IMAGE);
            double max = ((double) Math.max(this.f70160c.getMeasuredWidth(), this.f70160c.getMeasuredHeight())) / ((double) Math.max(q1Var.getWidth(), q1Var.getHeight()));
            if (max <= 0.0d) {
                q1Var.close();
            }
            Rect rect = this.f70161d;
            Rect rect2 = this.f70159b;
            rect.left = (int) (((double) rect2.left) / max);
            rect.top = (int) (((double) rect2.top) / max);
            rect.right = (int) (((double) rect2.right) / max);
            rect.bottom = (int) (((double) rect2.bottom) / max);
            int height = q1Var.getHeight();
            Rect rect3 = this.f70162e;
            Rect rect4 = this.f70161d;
            rect3.left = rect4.top;
            rect3.top = height - rect4.right;
            rect3.right = rect4.bottom;
            rect3.bottom = height - rect4.left;
            q1Var.V0(rect3);
            try {
                this.f70158a.d(q1Var);
            } catch (Exception e10) {
                td.a.i(e10, "OcrKitAnalyzer", new Object[0]);
                this.f70163f.accept(new c.a(u0.z(), q1Var.e3().d(), t0.k(j0.a(this.f70163f.I1(), e10))));
                q1Var.close();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WireGuardVPNClientViewModel(@NotNull Application application, @Nullable m0 m0Var, @Nullable com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        f0.p(application, "application");
    }

    private final boolean A1(String str) {
        return u.u2(str, P, false, 2, (Object) null) && str.length() > 20;
    }

    private final boolean B1(String str) {
        return u.u2(str, K, false, 2, (Object) null) && str.length() > 13;
    }

    private final boolean C1(String str) {
        return u.u2(str, F, false, 2, (Object) null) && str.length() > 11;
    }

    private final boolean D1(String str) {
        return u.u2(str, J, false, 2, (Object) null) && str.length() > 10;
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0284 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean H1(java.lang.String r51) {
        /*
            r50 = this;
            r1 = r50
            r0 = r51
            java.lang.String r2 = ","
            r3 = 1
            if (r0 == 0) goto L_0x0016
            int r5 = r51.length()
            if (r5 <= 0) goto L_0x0011
            r5 = r3
            goto L_0x0012
        L_0x0011:
            r5 = 0
        L_0x0012:
            if (r5 != r3) goto L_0x0016
            r5 = r3
            goto L_0x0017
        L_0x0016:
            r5 = 0
        L_0x0017:
            if (r5 == 0) goto L_0x0284
            java.io.StringReader r5 = new java.io.StringReader
            r5.<init>(r0)
            java.util.List r0 = kotlin.io.TextStreamsKt.j(r5)     // Catch:{ all -> 0x027b }
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ all -> 0x027b }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x027b }
            java.lang.String r7 = ""
            r8 = 25
            r9 = r7
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
        L_0x0039:
            boolean r19 = r0.hasNext()     // Catch:{ all -> 0x027b }
            if (r19 == 0) goto L_0x0193
            java.lang.Object r19 = r0.next()     // Catch:{ all -> 0x027b }
            r3 = r19
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x027b }
            kotlin.text.Regex r4 = new kotlin.text.Regex     // Catch:{ all -> 0x027b }
            java.lang.String r6 = "\\s"
            r4.<init>((java.lang.String) r6)     // Catch:{ all -> 0x027b }
            java.lang.String r3 = r4.replace((java.lang.CharSequence) r3, (java.lang.String) r7)     // Catch:{ all -> 0x027b }
            boolean r4 = r1.C1(r3)     // Catch:{ all -> 0x027b }
            r6 = 11
            r51 = r0
            java.lang.String r0 = "this as java.lang.String).substring(startIndex)"
            if (r4 == 0) goto L_0x0070
            java.lang.String r3 = r3.substring(r6)     // Catch:{ all -> 0x027b }
            kotlin.jvm.internal.f0.o(r3, r0)     // Catch:{ all -> 0x027b }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r3)     // Catch:{ all -> 0x027b }
            java.lang.String r9 = r0.toString()     // Catch:{ all -> 0x027b }
        L_0x006d:
            r6 = 1
            goto L_0x018e
        L_0x0070:
            boolean r4 = r1.v1(r3)     // Catch:{ all -> 0x027b }
            if (r4 == 0) goto L_0x0088
            r4 = 8
            java.lang.String r3 = r3.substring(r4)     // Catch:{ all -> 0x027b }
            kotlin.jvm.internal.f0.o(r3, r0)     // Catch:{ all -> 0x027b }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r3)     // Catch:{ all -> 0x027b }
            java.lang.String r10 = r0.toString()     // Catch:{ all -> 0x027b }
            goto L_0x006d
        L_0x0088:
            boolean r4 = r1.x1(r3)     // Catch:{ all -> 0x027b }
            r6 = 4
            if (r4 == 0) goto L_0x00ca
            java.lang.String r3 = r3.substring(r6)     // Catch:{ all -> 0x027b }
            kotlin.jvm.internal.f0.o(r3, r0)     // Catch:{ all -> 0x027b }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r3)     // Catch:{ all -> 0x027b }
            java.lang.String r15 = r0.toString()     // Catch:{ all -> 0x027b }
            r0 = 2
            r3 = 0
            r4 = 0
            boolean r0 = kotlin.text.StringsKt__StringsKt.V2(r15, r2, r4, r0, r3)     // Catch:{ all -> 0x027b }
            if (r0 == 0) goto L_0x006d
            java.lang.String[] r23 = new java.lang.String[]{r2}     // Catch:{ all -> 0x027b }
            r24 = 0
            r25 = 0
            r26 = 6
            r27 = 0
            r22 = r15
            java.util.List r0 = kotlin.text.StringsKt__StringsKt.T4(r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x027b }
            int r3 = r0.size()     // Catch:{ all -> 0x027b }
            r4 = 1
            if (r3 <= r4) goto L_0x006d
            r3 = 0
            java.lang.Object r15 = r0.get(r3)     // Catch:{ all -> 0x027b }
            java.lang.Object r16 = r0.get(r4)     // Catch:{ all -> 0x027b }
            goto L_0x006d
        L_0x00ca:
            boolean r4 = r1.z1(r3)     // Catch:{ all -> 0x027b }
            if (r4 == 0) goto L_0x00e4
            java.lang.String r3 = r3.substring(r6)     // Catch:{ all -> 0x027b }
            kotlin.jvm.internal.f0.o(r3, r0)     // Catch:{ all -> 0x027b }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r3)     // Catch:{ all -> 0x027b }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x027b }
            java.lang.Integer r17 = kotlin.text.t.X0(r0)     // Catch:{ all -> 0x027b }
            goto L_0x006d
        L_0x00e4:
            boolean r4 = r1.D1(r3)     // Catch:{ all -> 0x027b }
            if (r4 == 0) goto L_0x00fd
            r4 = 10
            java.lang.String r3 = r3.substring(r4)     // Catch:{ all -> 0x027b }
            kotlin.jvm.internal.f0.o(r3, r0)     // Catch:{ all -> 0x027b }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r3)     // Catch:{ all -> 0x027b }
            java.lang.String r11 = r0.toString()     // Catch:{ all -> 0x027b }
            goto L_0x006d
        L_0x00fd:
            boolean r4 = r1.B1(r3)     // Catch:{ all -> 0x027b }
            if (r4 == 0) goto L_0x0116
            r4 = 13
            java.lang.String r3 = r3.substring(r4)     // Catch:{ all -> 0x027b }
            kotlin.jvm.internal.f0.o(r3, r0)     // Catch:{ all -> 0x027b }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r3)     // Catch:{ all -> 0x027b }
            java.lang.String r18 = r0.toString()     // Catch:{ all -> 0x027b }
            goto L_0x006d
        L_0x0116:
            boolean r4 = r1.w1(r3)     // Catch:{ all -> 0x027b }
            if (r4 == 0) goto L_0x012f
            r4 = 11
            java.lang.String r3 = r3.substring(r4)     // Catch:{ all -> 0x027b }
            kotlin.jvm.internal.f0.o(r3, r0)     // Catch:{ all -> 0x027b }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r3)     // Catch:{ all -> 0x027b }
            java.lang.String r12 = r0.toString()     // Catch:{ all -> 0x027b }
            goto L_0x006d
        L_0x012f:
            boolean r4 = r1.y1(r3)     // Catch:{ all -> 0x027b }
            if (r4 == 0) goto L_0x016a
            r4 = 9
            java.lang.String r3 = r3.substring(r4)     // Catch:{ all -> 0x027b }
            kotlin.jvm.internal.f0.o(r3, r0)     // Catch:{ all -> 0x027b }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r3)     // Catch:{ all -> 0x027b }
            java.lang.String r22 = r0.toString()     // Catch:{ all -> 0x027b }
            java.lang.String r0 = ":"
            java.lang.String[] r23 = new java.lang.String[]{r0}     // Catch:{ all -> 0x027b }
            r24 = 0
            r25 = 0
            r26 = 6
            r27 = 0
            java.util.List r0 = kotlin.text.StringsKt__StringsKt.T4(r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x027b }
            int r3 = r0.size()     // Catch:{ all -> 0x027b }
            r4 = 2
            if (r3 != r4) goto L_0x006d
            r4 = 0
            java.lang.Object r13 = r0.get(r4)     // Catch:{ all -> 0x027b }
            r6 = 1
            java.lang.Object r14 = r0.get(r6)     // Catch:{ all -> 0x027b }
            goto L_0x018e
        L_0x016a:
            r4 = 0
            r6 = 1
            boolean r19 = r1.A1(r3)     // Catch:{ all -> 0x027b }
            if (r19 == 0) goto L_0x018e
            r4 = 20
            java.lang.String r3 = r3.substring(r4)     // Catch:{ all -> 0x027b }
            kotlin.jvm.internal.f0.o(r3, r0)     // Catch:{ all -> 0x027b }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r3)     // Catch:{ all -> 0x027b }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x027b }
            java.lang.Integer r0 = kotlin.text.t.X0(r0)     // Catch:{ all -> 0x027b }
            if (r0 == 0) goto L_0x018e
            int r0 = r0.intValue()     // Catch:{ all -> 0x027b }
            r8 = r0
        L_0x018e:
            r0 = r51
            r3 = r6
            goto L_0x0039
        L_0x0193:
            r6 = r3
            kotlin.d1 r0 = kotlin.d1.f92397a     // Catch:{ all -> 0x027b }
            r0 = 0
            kotlin.io.b.a(r5, r0)
            int r0 = r9.length()
            if (r0 != 0) goto L_0x01a2
            r4 = r6
            goto L_0x01a3
        L_0x01a2:
            r4 = 0
        L_0x01a3:
            if (r4 != 0) goto L_0x0279
            int r0 = r10.length()
            if (r0 != 0) goto L_0x01ad
            r4 = r6
            goto L_0x01ae
        L_0x01ad:
            r4 = 0
        L_0x01ae:
            if (r4 != 0) goto L_0x0279
            int r0 = r11.length()
            if (r0 != 0) goto L_0x01b8
            r4 = r6
            goto L_0x01b9
        L_0x01b8:
            r4 = 0
        L_0x01b9:
            if (r4 != 0) goto L_0x0279
            int r0 = r12.length()
            if (r0 != 0) goto L_0x01c3
            r4 = r6
            goto L_0x01c4
        L_0x01c3:
            r4 = 0
        L_0x01c4:
            if (r4 != 0) goto L_0x0279
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 != 0) goto L_0x01d1
            r4 = r6
            goto L_0x01d2
        L_0x01d1:
            r4 = 0
        L_0x01d2:
            if (r4 != 0) goto L_0x0279
            r0 = r14
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 != 0) goto L_0x01df
            r3 = r6
            goto L_0x01e0
        L_0x01df:
            r3 = 0
        L_0x01e0:
            if (r3 == 0) goto L_0x01e4
            goto L_0x0279
        L_0x01e4:
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = new com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean
            r20 = r0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 134217727(0x7ffffff, float:3.8518597E-34)
            r49 = 0
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49)
            r0.setPrivateKey(r9)
            r0.setAddress(r10)
            java.lang.String r15 = (java.lang.String) r15
            r0.setFirstDnsServer(r15)
            r2 = r16
            java.lang.String r2 = (java.lang.String) r2
            r0.setSecondaryDnsServer(r2)
            r6 = r17
            r0.setMtuSize(r6)
            r0.setPublicKey(r11)
            r6 = r18
            if (r6 == 0) goto L_0x024c
            com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean r2 = new com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean
            r2.<init>(r6)
            r0.setIpSec(r2)
        L_0x024c:
            r0.setAllowIps(r12)
            java.lang.String r13 = (java.lang.String) r13
            r0.setEndpointAddress(r13)
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Integer r2 = kotlin.text.t.X0(r14)
            r0.setEndpointPort(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r0.setKeepAlive(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "WireGuardVPN AnalyzeResult = "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            td.a.c(r2)
            return r0
        L_0x0279:
            r0 = 0
            return r0
        L_0x027b:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x027e }
        L_0x027e:
            r0 = move-exception
            r3 = r0
            kotlin.io.b.a(r5, r2)
            throw r3
        L_0x0284:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.WireGuardVPNClientViewModel.H1(java.lang.String):com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean");
    }

    /* access modifiers changed from: private */
    public final com.google.mlkit.vision.barcode.a I1() {
        return (com.google.mlkit.vision.barcode.a) this.D.getValue();
    }

    private final c J1() {
        return (c) this.C.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004d, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004e, code lost:
        kotlin.io.b.a(r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0051, code lost:
        throw r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void q1(android.content.Context r5, android.net.Uri r6, com.tplink.tpm5.component.more.vpn.viewmodel.WireGuardVPNClientViewModel r7) {
        /*
            java.lang.String r0 = "$context"
            kotlin.jvm.internal.f0.p(r5, r0)
            java.lang.String r0 = "$uri"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r7, r0)
            android.content.ContentResolver r5 = r5.getContentResolver()
            java.io.InputStream r5 = r5.openInputStream(r6)
            if (r5 == 0) goto L_0x0052
            r6 = 4096(0x1000, float:5.74E-42)
            byte[] r6 = new byte[r6]     // Catch:{ all -> 0x004b }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x004b }
            r0.<init>()     // Catch:{ all -> 0x004b }
        L_0x0022:
            int r1 = r5.read(r6)     // Catch:{ all -> 0x004b }
            if (r1 <= 0) goto L_0x0034
            java.lang.String r2 = new java.lang.String     // Catch:{ all -> 0x004b }
            java.nio.charset.Charset r3 = kotlin.text.d.f92868b     // Catch:{ all -> 0x004b }
            r4 = 0
            r2.<init>(r6, r4, r1, r3)     // Catch:{ all -> 0x004b }
            r0.append(r2)     // Catch:{ all -> 0x004b }
            goto L_0x0022
        L_0x0034:
            com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent<com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean> r6 = r7.B     // Catch:{ all -> 0x004b }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x004b }
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r7 = r7.H1(r0)     // Catch:{ all -> 0x004b }
            r6.n(r7)     // Catch:{ all -> 0x004b }
            r5.close()     // Catch:{ all -> 0x004b }
            kotlin.d1 r6 = kotlin.d1.f92397a     // Catch:{ all -> 0x004b }
            r6 = 0
            kotlin.io.b.a(r5, r6)
            goto L_0x0052
        L_0x004b:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x004d }
        L_0x004d:
            r7 = move-exception
            kotlin.io.b.a(r5, r6)
            throw r7
        L_0x0052:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.WireGuardVPNClientViewModel.q1(android.content.Context, android.net.Uri, com.tplink.tpm5.component.more.vpn.viewmodel.WireGuardVPNClientViewModel):void");
    }

    /* access modifiers changed from: private */
    public static final void r1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u1(WireGuardVPNClientViewModel wireGuardVPNClientViewModel, Exception exc) {
        f0.p(wireGuardVPNClientViewModel, "this$0");
        f0.p(exc, "it");
        td.a.c("analyzeLocalImage process failed");
        wireGuardVPNClientViewModel.f70157z.n(null);
    }

    private final boolean v1(String str) {
        return u.u2(str, G, false, 2, (Object) null) && str.length() > 8;
    }

    private final boolean w1(String str) {
        return u.u2(str, L, false, 2, (Object) null) && str.length() > 11;
    }

    private final boolean x1(String str) {
        return u.u2(str, H, false, 2, (Object) null) && str.length() > 4;
    }

    private final boolean y1(String str) {
        return u.u2(str, M, false, 2, (Object) null) && str.length() > 9;
    }

    private final boolean z1(String str) {
        return u.u2(str, I, false, 2, (Object) null) && str.length() > 4;
    }

    @NotNull
    public final SingleLiveEvent<ServerSettingBean> E1() {
        return this.B;
    }

    @NotNull
    public final SingleLiveEvent<ServerSettingBean> F1() {
        return this.f70157z;
    }

    @NotNull
    public final SingleLiveEvent<ServerSettingBean> G1() {
        return this.A;
    }

    @NotNull
    public final ImageAnalysis.a K1(@NotNull Rect rect, @NotNull PreviewView previewView) {
        f0.p(rect, "scanRect");
        f0.p(previewView, "previewView");
        return new b(this, J1(), rect, previewView);
    }

    /* renamed from: m1 */
    public void accept(@Nullable c.a aVar) {
        List<Barcode> list;
        if (aVar != null) {
            Collection collection = (Collection) aVar.d(I1());
            if (!(collection == null || collection.isEmpty()) && aVar.b(I1()) == null && (list = (List) aVar.d(I1())) != null) {
                for (Barcode l10 : list) {
                    String l11 = l10.l();
                    if (l11 != null) {
                        f0.o(l11, "rawValue");
                        this.A.n(H1(l11));
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        I1().close();
        super.onCleared();
    }

    public final void p1(@NotNull Context context, @NotNull Uri uri) {
        f0.p(context, "context");
        f0.p(uri, "uri");
        io.reactivex.a.V(new n4(context, uri, this)).N0(io.reactivex.schedulers.b.d()).O(new o4(new WireGuardVPNClientViewModel$analyzeConfigFile$2(this))).J0();
    }

    public final void s1(@NotNull Context context, @NotNull Uri uri) {
        f0.p(context, "context");
        f0.p(uri, "imageUri");
        try {
            InputImage d10 = InputImage.d(context, uri);
            f0.o(d10, "fromFilePath(context, imageUri)");
            I1().K(d10).addOnSuccessListener(new l4(new WireGuardVPNClientViewModel$analyzeLocalImage$1(this))).addOnFailureListener(new m4(this));
        } catch (Exception e10) {
            td.a.i(e10, "analyzeLocalImage fromFilePath failed", new Object[0]);
            this.f70157z.n(null);
        }
    }
}
