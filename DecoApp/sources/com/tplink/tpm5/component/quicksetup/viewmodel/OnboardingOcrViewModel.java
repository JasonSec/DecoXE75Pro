package com.tplink.tpm5.component.quicksetup.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.text.TextUtils;
import android.util.Size;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.q1;
import androidx.camera.mlkit.vision.c;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.util.d;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.text.b;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult;
import gm.l;
import io.reactivex.z;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.j0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"RestrictedApi"})
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0004\u0001\u0001B)\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u001a\u0010\r\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J \u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u0012\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\b\u0010!\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"H\u0002J\u0012\u0010%\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010&\u001a\u00020\u0005H\u0014J\u000e\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'J\u0006\u0010*\u001a\u00020\u0005J\u0006\u0010+\u001a\u00020\u0013J\u0006\u0010,\u001a\u00020\u0005J\u0016\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/J\u000e\u00103\u001a\u00020\u00132\u0006\u0010(\u001a\u00020'J\u0016\u00107\u001a\u0002062\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u000204J\u000e\u00109\u001a\u0002042\u0006\u00108\u001a\u000206J\u0006\u0010:\u001a\u00020\u0005R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010\u001aR\u0016\u0010?\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010\u001aR\u0016\u0010@\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0016\u0010B\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010\u001aR\u0016\u0010D\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010\u0011R\u0016\u0010F\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010\u0011R\u0016\u0010I\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010MR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00130O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001f\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180O8\u0006¢\u0006\f\n\u0004\b\u0017\u0010Q\u001a\u0004\bU\u0010SR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00130O8\u0006¢\u0006\f\n\u0004\bU\u0010Q\u001a\u0004\bW\u0010SR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00130O8\u0006¢\u0006\f\n\u0004\b9\u0010Q\u001a\u0004\b\u0004\u0010SR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010c\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010bR\u001b\u0010h\u001a\u00020d8BX\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\be\u0010gR\u0014\u0010k\u001a\u00020i8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010jR\u001b\u0010o\u001a\u00020l8BX\u0002¢\u0006\f\n\u0004\b7\u0010f\u001a\u0004\bm\u0010nR\u001b\u0010q\u001a\u00020l8BX\u0002¢\u0006\f\n\u0004\bp\u0010f\u001a\u0004\b^\u0010nR\u001b\u0010u\u001a\u00020r8BX\u0002¢\u0006\f\n\u0004\b2\u0010f\u001a\u0004\bs\u0010tR\u001b\u0010x\u001a\u00020v8BX\u0002¢\u0006\f\n\u0004\bm\u0010f\u001a\u0004\bp\u0010wR\u0016\u0010z\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010yR\u0016\u0010{\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010yR\u0016\u0010|\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010yR\u0016\u0010}\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010yR\u0016\u0010\u001a\u00020i8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010jR\u0018\u0010\u0001\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010HR'\u0010\u0001\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\b3\u0010H\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/viewmodel/OnboardingOcrViewModel;", "Lcom/tplink/tpm5/component/core/a;", "Landroidx/core/util/d;", "Landroidx/camera/mlkit/vision/c$a;", "t", "Lkotlin/d1;", "B", "A", "C", "", "detectedResult", "Lcom/google/mlkit/vision/text/b$b;", "line", "j", "it", "", "textConfidence", "I", "L", "", "notifyType", "G", "strRes", "m", "Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OcrAnalyzeResult;", "newResult", "J", "ocrAnalyzeResult", "isCommonScan", "P", "S", "O", "Q", "R", "Landroid/hardware/camera2/CameraManager;", "cameraManager", "p", "e", "onCleared", "Landroid/content/Context;", "context", "D", "k", "isFirstTimeApplyCameraPermission", "setCameraPermissionApply", "Landroid/graphics/Rect;", "scanRect", "Landroidx/camera/view/PreviewView;", "previewView", "Landroidx/camera/core/ImageAnalysis$a;", "w", "F", "", "imageFormat", "Landroid/util/Size;", "u", "size", "o", "M", "", "c", "startScanTime", "d", "startStayTime", "lastUnmatchedTime", "f", "lastContentErrorTime", "g", "unmatchedCount", "h", "contentCount", "i", "Z", "isScanTimeout", "Ljava/lang/Boolean;", "isScanEmpty", "Lcom/tplink/tpm5/component/quicksetup/bean/OnboardingDeviceModel;", "Lcom/tplink/tpm5/component/quicksetup/bean/OnboardingDeviceModel;", "deviceModel", "Landroidx/lifecycle/f0;", "l", "Landroidx/lifecycle/f0;", "r", "()Landroidx/lifecycle/f0;", "checkDistanceTipsLiveData", "n", "analysisLiveData", "z", "tipLiveData", "mCountDownLiveData", "Lwj/b;", "Lwj/b;", "ocrMacStrategy", "Lwj/d;", "q", "Lwj/d;", "ocrSSIDStrategy", "Lwj/c;", "Lwj/c;", "ocrModelStrategy", "Lcom/tplink/libtpnetwork/cloud/basic/repository/TCAccountRepository;", "s", "Lkotlin/p;", "()Lcom/tplink/libtpnetwork/cloud/basic/repository/TCAccountRepository;", "mAccountRepository", "Lio/reactivex/disposables/a;", "Lio/reactivex/disposables/a;", "compositeDisposable", "Lcom/google/mlkit/vision/barcode/a;", "x", "()Lcom/google/mlkit/vision/barcode/a;", "qrCodeScanner", "v", "barcodeScanner", "Lcom/google/mlkit/vision/text/d;", "y", "()Lcom/google/mlkit/vision/text/d;", "textRecognizer", "Landroidx/camera/mlkit/vision/c;", "()Landroidx/camera/mlkit/vision/c;", "mlKitAnalyzer", "Ljava/lang/String;", "textModel", "textSsid", "textMac", "textType", "password", "mCountDownDispose", "E", "mSentCloserTips", "()Z", "K", "(Z)V", "isImageHighPriority", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "stateHandle", "Lmb/d;", "accountContext", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;Lmb/d;)V", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class OnboardingOcrViewModel extends com.tplink.tpm5.component.core.a implements d<c.a> {
    @NotNull
    private static final a G = new a((u) null);
    @Deprecated
    public static final int H = 5;
    @Deprecated
    public static final int I = 10;
    @Deprecated
    public static final int J = 50;
    @Deprecated
    public static final int K = 100;
    @NotNull
    private String A;
    @NotNull
    private String B;
    @Nullable
    private String C;
    @NotNull
    private io.reactivex.disposables.a D;
    /* access modifiers changed from: private */
    public boolean E;
    private boolean F;

    /* renamed from: c  reason: collision with root package name */
    private long f78529c;

    /* renamed from: d  reason: collision with root package name */
    private long f78530d;

    /* renamed from: e  reason: collision with root package name */
    private long f78531e;

    /* renamed from: f  reason: collision with root package name */
    private long f78532f;

    /* renamed from: g  reason: collision with root package name */
    private int f78533g;

    /* renamed from: h  reason: collision with root package name */
    private int f78534h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f78535i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Boolean f78536j = Boolean.TRUE;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private OnboardingDeviceModel f78537k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final f0<Boolean> f78538l = new f0<>();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final f0<OcrAnalyzeResult> f78539m = new f0<>();
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f78540n = new f0<>();
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f78541o = new f0<>();
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final wj.b f78542p = new wj.b();
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final wj.d f78543q = new wj.d();
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final wj.c f78544r = new wj.c();
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final p f78545s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final io.reactivex.disposables.a f78546t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final p f78547u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final p f78548v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final p f78549w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final p f78550x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private String f78551y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private String f78552z;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/viewmodel/OnboardingOcrViewModel$a;", "", "", "CONTENT_ERROR_LIMIT", "I", "SCAN_TIMEOUT", "STAY_TIMEOUT", "UNMATCHED_LIMIT", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u0001\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0014\u0010\r\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/viewmodel/OnboardingOcrViewModel$b;", "Landroidx/camera/core/ImageAnalysis$a;", "Landroidx/camera/core/q1;", "image", "Lkotlin/d1;", "d", "", "b", "Landroid/graphics/Matrix;", "matrix", "c", "a", "Landroidx/camera/core/ImageAnalysis$a;", "realAnalyzer", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "scanRect", "Landroidx/camera/view/PreviewView;", "Landroidx/camera/view/PreviewView;", "previewView", "realRectOnImage", "<init>", "(Lcom/tplink/tpm5/component/quicksetup/viewmodel/OnboardingOcrViewModel;Landroidx/camera/core/ImageAnalysis$a;Landroid/graphics/Rect;Landroidx/camera/view/PreviewView;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class b implements ImageAnalysis.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final ImageAnalysis.a f78553a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Rect f78554b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final PreviewView f78555c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final Rect f78556d = new Rect();

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ OnboardingOcrViewModel f78557e;

        public b(@NotNull OnboardingOcrViewModel onboardingOcrViewModel, @NotNull ImageAnalysis.a aVar, @NotNull Rect rect, PreviewView previewView) {
            kotlin.jvm.internal.f0.p(aVar, "realAnalyzer");
            kotlin.jvm.internal.f0.p(rect, "scanRect");
            kotlin.jvm.internal.f0.p(previewView, "previewView");
            this.f78557e = onboardingOcrViewModel;
            this.f78553a = aVar;
            this.f78554b = rect;
            this.f78555c = previewView;
        }

        public int b() {
            return this.f78553a.b();
        }

        public void c(@Nullable Matrix matrix) {
            this.f78553a.c(matrix);
        }

        public void d(@NotNull q1 q1Var) {
            kotlin.jvm.internal.f0.p(q1Var, CaptivePortalBean.BackgroundType.IMAGE);
            float right = ((float) this.f78554b.left) / ((float) this.f78555c.getRight());
            float right2 = ((float) this.f78554b.right) / ((float) this.f78555c.getRight());
            float bottom = ((float) this.f78554b.top) / ((float) this.f78555c.getBottom());
            float bottom2 = ((float) this.f78554b.bottom) / ((float) this.f78555c.getBottom());
            Rect t22 = q1Var.t2();
            kotlin.jvm.internal.f0.o(t22, "image.cropRect");
            Rect rect = this.f78556d;
            int i10 = t22.left;
            int i11 = t22.right;
            rect.left = i10 + ((int) (((float) (i11 - i10)) * bottom));
            int i12 = t22.left;
            rect.right = i12 + ((int) (((float) (i11 - i12)) * bottom2));
            int i13 = t22.top;
            int i14 = t22.bottom;
            float f10 = (float) 1;
            rect.top = i13 + ((int) (((float) (i14 - i13)) * (f10 - right2)));
            int i15 = t22.top;
            rect.bottom = i15 + ((int) (((float) (i14 - i15)) * (f10 - right)));
            q1Var.V0(rect);
            try {
                this.f78553a.d(q1Var);
            } catch (Exception e10) {
                td.a.i(e10, "OcrKitAnalyzer", new Object[0]);
                this.f78557e.accept(new c.a(u0.z(), q1Var.e3().d(), u0.W(j0.a(this.f78557e.x(), e10), j0.a(this.f78557e.q(), e10), j0.a(this.f78557e.y(), e10))));
                q1Var.close();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OnboardingOcrViewModel(@NotNull Application application, @Nullable m0 m0Var, @NotNull mb.d dVar) {
        super(application, m0Var, dVar);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        this.f78545s = r.a(new OnboardingOcrViewModel$mAccountRepository$2(dVar));
        this.f78546t = new io.reactivex.disposables.a();
        this.f78547u = r.a(OnboardingOcrViewModel$qrCodeScanner$2.f78559a);
        this.f78548v = r.a(OnboardingOcrViewModel$barcodeScanner$2.f78558a);
        this.f78549w = r.a(OnboardingOcrViewModel$textRecognizer$2.f78560a);
        this.f78550x = r.a(new OnboardingOcrViewModel$mlKitAnalyzer$2(this));
        this.f78551y = "";
        this.f78552z = "";
        this.A = "";
        this.B = "";
        this.D = new io.reactivex.disposables.a();
    }

    private final void A(c.a aVar) {
        Collection collection = (Collection) aVar.d(q());
        if ((collection == null || collection.isEmpty()) || aVar.b(q()) != null) {
            this.f78539m.n(null);
            return;
        }
        List<Barcode> list = (List) aVar.d(q());
        if (list != null) {
            for (Barcode l10 : list) {
                String l11 = l10.l();
                if (l11 != null) {
                    kotlin.jvm.internal.f0.o(l11, "detectedResult");
                    Pattern compile = Pattern.compile(wj.b.f87489g);
                    kotlin.jvm.internal.f0.o(compile, "compile(OcrMacStrategyBean.OCR_MAC_REGEX)");
                    if (new Regex(compile).matches(l11)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Deco_");
                        String substring = l11.substring(l11.length() - 4);
                        kotlin.jvm.internal.f0.o(substring, "this as java.lang.String).substring(startIndex)");
                        sb2.append(substring);
                        this.f78552z = sb2.toString();
                        this.A = CollectionsKt___CollectionsKt.h3(StringsKt___StringsKt.t6(l11, 2), "-", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null);
                    } else {
                        Pattern compile2 = Pattern.compile(wj.d.f87497i);
                        kotlin.jvm.internal.f0.o(compile2, "compile(OcrSSIDStrategyBean.OCR_SSID_REGEX)");
                        if (new Regex(compile2).matches(l11)) {
                            this.f78552z = l11;
                        }
                    }
                    L(l11);
                }
            }
        }
    }

    private final void B(c.a aVar) {
        OcrAnalyzeResult ocrAnalyzeResult;
        c.a aVar2 = aVar;
        Collection collection = (Collection) aVar2.d(x());
        if ((collection == null || collection.isEmpty()) || aVar2.b(x()) != null) {
            this.f78539m.n(null);
            return;
        }
        List<Barcode> list = (List) aVar2.d(x());
        if (list != null) {
            for (Barcode l10 : list) {
                String l11 = l10.l();
                if (l11 != null) {
                    td.a.c("## qrCode detectedResult = " + l11);
                    kotlin.jvm.internal.f0.o(l11, "detectedResult");
                    OcrAnalyzeResult ocrAnalyzeResult2 = r5;
                    OcrAnalyzeResult ocrAnalyzeResult3 = new OcrAnalyzeResult(l11, l11, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, v.g.f6261p, (u) null);
                    if (ocrAnalyzeResult2.isQrCodeResultValid()) {
                        String substring = l11.substring(5, StringsKt__StringsKt.F3(l11, ";", 0, false, 6, (Object) null) - 1);
                        kotlin.jvm.internal.f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        for (String str : StringsKt__StringsKt.T4(substring, new String[]{";"}, false, 0, 6, (Object) null)) {
                            if (str.length() >= 2) {
                                String substring2 = str.substring(0, 2);
                                kotlin.jvm.internal.f0.o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                int hashCode = substring2.hashCode();
                                if (hashCode == 2135) {
                                    ocrAnalyzeResult = ocrAnalyzeResult2;
                                    if (substring2.equals("C:")) {
                                        String substring3 = str.substring(2);
                                        kotlin.jvm.internal.f0.o(substring3, "this as java.lang.String).substring(startIndex)");
                                        ocrAnalyzeResult.setDeviceCountry(substring3);
                                    }
                                } else if (hashCode == 2445) {
                                    ocrAnalyzeResult = ocrAnalyzeResult2;
                                    if (substring2.equals("M:")) {
                                        String substring4 = str.substring(2);
                                        kotlin.jvm.internal.f0.o(substring4, "this as java.lang.String).substring(startIndex)");
                                        ocrAnalyzeResult.setDeviceModel(substring4);
                                    }
                                } else if (hashCode == 2538) {
                                    ocrAnalyzeResult = ocrAnalyzeResult2;
                                    if (substring2.equals("P:")) {
                                        String substring5 = str.substring(2);
                                        kotlin.jvm.internal.f0.o(substring5, "this as java.lang.String).substring(startIndex)");
                                        ocrAnalyzeResult.setPassword(substring5);
                                    }
                                } else if (hashCode == 2631) {
                                    ocrAnalyzeResult = ocrAnalyzeResult2;
                                    if (substring2.equals("S:")) {
                                        String substring6 = str.substring(2);
                                        kotlin.jvm.internal.f0.o(substring6, "this as java.lang.String).substring(startIndex)");
                                        ocrAnalyzeResult.setSsid(substring6);
                                    }
                                } else if (hashCode == 2662) {
                                    ocrAnalyzeResult = ocrAnalyzeResult2;
                                    if (substring2.equals("T:")) {
                                        String substring7 = str.substring(2);
                                        kotlin.jvm.internal.f0.o(substring7, "this as java.lang.String).substring(startIndex)");
                                        ocrAnalyzeResult.setType(substring7);
                                    }
                                } else if (hashCode == 2724 && substring2.equals("V:")) {
                                    String substring8 = str.substring(2);
                                    kotlin.jvm.internal.f0.o(substring8, "this as java.lang.String).substring(startIndex)");
                                    ocrAnalyzeResult = ocrAnalyzeResult2;
                                    ocrAnalyzeResult.setDeviceHwVer(substring8);
                                }
                                ocrAnalyzeResult2 = ocrAnalyzeResult;
                            }
                            ocrAnalyzeResult = ocrAnalyzeResult2;
                            ocrAnalyzeResult2 = ocrAnalyzeResult;
                        }
                    }
                    J(ocrAnalyzeResult2);
                }
            }
        }
    }

    private final void C(c.a aVar) {
        com.google.mlkit.vision.text.b bVar;
        List<b.e> b10;
        com.google.mlkit.vision.text.b bVar2 = (com.google.mlkit.vision.text.b) aVar.d(y());
        String str = null;
        String a10 = bVar2 != null ? bVar2.a() : null;
        if ((a10 == null || a10.length() == 0) || aVar.b(y()) != null) {
            this.f78539m.n(null);
            return;
        }
        com.google.mlkit.vision.text.b bVar3 = (com.google.mlkit.vision.text.b) aVar.d(y());
        if (bVar3 != null) {
            str = bVar3.a();
        }
        if (!TextUtils.isEmpty(str) && (bVar = (com.google.mlkit.vision.text.b) aVar.d(y())) != null && (b10 = bVar.b()) != null) {
            for (b.e e10 : b10) {
                for (b.C0278b next : e10.e()) {
                    kotlin.jvm.internal.f0.o(next, "line");
                    j(str, next);
                }
            }
        }
    }

    private final void G(boolean z10) {
        if (!this.E) {
            this.E = true;
            this.D.b(z.timer(2, TimeUnit.SECONDS).doOnNext(new h(new OnboardingOcrViewModel$notifyTipsInfo$1(this, z10))).subscribe());
        }
    }

    /* access modifiers changed from: private */
    public static final void H(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c4, code lost:
        if ((r0.length() > 0) == true) goto L_0x00c8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void I(java.lang.String r22, java.lang.String r23, float r24) {
        /*
            r21 = this;
            r1 = r21
            r0 = r23
            wj.c r2 = r1.f78544r
            java.lang.Boolean r2 = r2.b(r0)
            java.lang.String r3 = "ocrModelStrategy.containElementInSample(it)"
            kotlin.jvm.internal.f0.o(r2, r3)
            boolean r2 = r2.booleanValue()
            java.lang.String r3 = "camera"
            if (r2 == 0) goto L_0x004e
            wj.c r2 = r1.f78544r     // Catch:{ Exception -> 0x0033 }
            java.lang.Float r4 = java.lang.Float.valueOf(r24)     // Catch:{ Exception -> 0x0033 }
            java.lang.String r0 = r2.c(r0, r4)     // Catch:{ Exception -> 0x0033 }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x0033 }
            if (r2 != 0) goto L_0x002e
            java.lang.String r2 = "speculateModel"
            kotlin.jvm.internal.f0.o(r0, r2)     // Catch:{ Exception -> 0x0033 }
            r1.f78551y = r0     // Catch:{ Exception -> 0x0033 }
        L_0x002e:
            r21.L(r22)     // Catch:{ Exception -> 0x0033 }
            goto L_0x0144
        L_0x0033:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "replace model "
        L_0x003b:
            r2.append(r4)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            td.a.g(r3, r0)
            goto L_0x0144
        L_0x004e:
            wj.d r2 = r1.f78543q
            java.lang.Boolean r2 = r2.b(r0)
            java.lang.String r4 = "ocrSSIDStrategy.containElementInSample(it)"
            kotlin.jvm.internal.f0.o(r2, r4)
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0084
            wj.d r2 = r1.f78543q     // Catch:{ Exception -> 0x007b }
            java.lang.Float r4 = java.lang.Float.valueOf(r24)     // Catch:{ Exception -> 0x007b }
            java.lang.String r0 = r2.c(r0, r4)     // Catch:{ Exception -> 0x007b }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x007b }
            if (r2 != 0) goto L_0x0076
            java.lang.String r2 = "speculateSSID"
            kotlin.jvm.internal.f0.o(r0, r2)     // Catch:{ Exception -> 0x007b }
            r1.f78552z = r0     // Catch:{ Exception -> 0x007b }
        L_0x0076:
            r21.L(r22)     // Catch:{ Exception -> 0x007b }
            goto L_0x0144
        L_0x007b:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "replace ssid "
            goto L_0x003b
        L_0x0084:
            boolean r2 = r1.m(r0)
            java.lang.String r8 = "this as java.lang.String).substring(startIndex)"
            if (r2 == 0) goto L_0x00d5
            java.lang.String r3 = ":"
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            r2 = r23
            int r2 = kotlin.text.StringsKt__StringsKt.F3(r2, r3, r4, r5, r6, r7)
            r3 = 1
            int r2 = r2 + r3
            if (r2 <= 0) goto L_0x00b5
            int r4 = r23.length()
            if (r2 >= r4) goto L_0x00b5
            java.lang.String r9 = r0.substring(r2)
            kotlin.jvm.internal.f0.o(r9, r8)
            java.lang.String r10 = " "
            java.lang.String r11 = ""
            r12 = 0
            r13 = 4
            r14 = 0
            java.lang.String r0 = kotlin.text.u.k2(r9, r10, r11, r12, r13, r14)
            goto L_0x00b6
        L_0x00b5:
            r0 = 0
        L_0x00b6:
            r1.C = r0
            r2 = 0
            if (r0 == 0) goto L_0x00c7
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x00c3
            r0 = r3
            goto L_0x00c4
        L_0x00c3:
            r0 = r2
        L_0x00c4:
            if (r0 != r3) goto L_0x00c7
            goto L_0x00c8
        L_0x00c7:
            r3 = r2
        L_0x00c8:
            if (r3 == 0) goto L_0x00cd
            java.lang.String r0 = "WPA"
            goto L_0x00cf
        L_0x00cd:
            java.lang.String r0 = ""
        L_0x00cf:
            r1.B = r0
            r21.L(r22)
            goto L_0x0144
        L_0x00d5:
            wj.b r2 = r1.f78542p
            java.lang.Boolean r2 = r2.b(r0)
            java.lang.String r4 = "ocrMacStrategy.containElementInSample(it)"
            kotlin.jvm.internal.f0.o(r2, r4)
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0144
            wj.b r2 = r1.f78542p     // Catch:{ Exception -> 0x013a }
            java.lang.Float r4 = java.lang.Float.valueOf(r24)     // Catch:{ Exception -> 0x013a }
            java.lang.String r9 = r2.c(r0, r4)     // Catch:{ Exception -> 0x013a }
            boolean r0 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x013a }
            if (r0 != 0) goto L_0x0136
            java.lang.String r0 = "speculateMac"
            kotlin.jvm.internal.f0.o(r9, r0)     // Catch:{ Exception -> 0x013a }
            r1.A = r9     // Catch:{ Exception -> 0x013a }
            java.lang.String r10 = "-"
            java.lang.String r11 = ""
            r12 = 0
            r13 = 4
            r14 = 0
            java.lang.String r15 = kotlin.text.u.k2(r9, r10, r11, r12, r13, r14)     // Catch:{ Exception -> 0x013a }
            java.lang.String r16 = " "
            java.lang.String r17 = ""
            r18 = 0
            r19 = 4
            r20 = 0
            java.lang.String r0 = kotlin.text.u.k2(r15, r16, r17, r18, r19, r20)     // Catch:{ Exception -> 0x013a }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x013a }
            r2.<init>()     // Catch:{ Exception -> 0x013a }
            java.lang.String r4 = "Deco_"
            r2.append(r4)     // Catch:{ Exception -> 0x013a }
            int r4 = r0.length()     // Catch:{ Exception -> 0x013a }
            int r4 = r4 + -4
            java.lang.String r0 = r0.substring(r4)     // Catch:{ Exception -> 0x013a }
            kotlin.jvm.internal.f0.o(r0, r8)     // Catch:{ Exception -> 0x013a }
            r2.append(r0)     // Catch:{ Exception -> 0x013a }
            java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x013a }
            r1.f78552z = r0     // Catch:{ Exception -> 0x013a }
        L_0x0136:
            r21.L(r22)     // Catch:{ Exception -> 0x013a }
            goto L_0x0144
        L_0x013a:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "replace mac address "
            goto L_0x003b
        L_0x0144:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.viewmodel.OnboardingOcrViewModel.I(java.lang.String, java.lang.String, float):void");
    }

    private final void J(OcrAnalyzeResult ocrAnalyzeResult) {
        if (ocrAnalyzeResult == null || this.f78539m.f() == null || !kotlin.jvm.internal.f0.g(String.valueOf(this.f78539m.f()), ocrAnalyzeResult.toString())) {
            this.f78539m.n(ocrAnalyzeResult);
        }
        if (ocrAnalyzeResult != null) {
            td.a.c("AnalysisData = " + ocrAnalyzeResult);
            if (kotlin.jvm.internal.f0.g(this.f78536j, Boolean.TRUE)) {
                this.f78536j = Boolean.FALSE;
            }
            if (ocrAnalyzeResult.getQrText() != null && !ocrAnalyzeResult.isQrCodeResultValid()) {
                com.tplink.tpm5.component.analysis.p t10 = com.tplink.tpm5.component.analysis.p.t();
                OnboardingDeviceModel onboardingDeviceModel = this.f78537k;
                t10.X0(onboardingDeviceModel != null ? onboardingDeviceModel.getModel() : null, ocrAnalyzeResult);
            } else if (ocrAnalyzeResult.isOnboardingDeviceModelValid()) {
                OnboardingDeviceModel onboardingDeviceModel2 = this.f78537k;
                boolean z10 = true;
                if (onboardingDeviceModel2 == null) {
                    P(ocrAnalyzeResult, true);
                } else {
                    if (onboardingDeviceModel2 == null || !onboardingDeviceModel2.similarTo(ocrAnalyzeResult.getDeviceModelAbbr())) {
                        z10 = false;
                    }
                    if (!z10) {
                        S(ocrAnalyzeResult);
                    } else if (ocrAnalyzeResult.isDefaultSsidValid()) {
                        P(ocrAnalyzeResult, false);
                    }
                }
            } else {
                O(ocrAnalyzeResult);
            }
            if (this.f78529c <= 0) {
                this.f78529c = System.currentTimeMillis();
            }
        }
        if (ocrAnalyzeResult == null) {
            ocrAnalyzeResult = new OcrAnalyzeResult("", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, v.g.f6263r, (u) null);
        }
        Q(ocrAnalyzeResult);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x005c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void L(java.lang.String r18) {
        /*
            r17 = this;
            r0 = r17
            java.lang.String r1 = r0.f78551y
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0018
            java.lang.String r1 = r0.f78552z
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0018
            r0.G(r3)
            goto L_0x002b
        L_0x0018:
            java.lang.String r1 = r0.f78551y
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x002b
            java.lang.String r1 = r0.f78552z
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x002b
            r0.G(r2)
        L_0x002b:
            java.lang.String r1 = r0.f78551y
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x0035
            r1 = r3
            goto L_0x0036
        L_0x0035:
            r1 = r2
        L_0x0036:
            r4 = 0
            if (r1 == 0) goto L_0x0059
            java.lang.String r1 = r0.f78552z
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x0042
            r2 = r3
        L_0x0042:
            if (r2 == 0) goto L_0x0059
            com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult r1 = new com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 510(0x1fe, float:7.15E-43)
            r16 = 0
            r5 = r1
            r6 = r18
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L_0x005a
        L_0x0059:
            r1 = r4
        L_0x005a:
            if (r1 == 0) goto L_0x0099
            java.lang.String r2 = r0.f78552z
            r1.setSsid(r2)
            java.lang.String r2 = r0.C
            r1.setPassword(r2)
            java.lang.String r2 = r0.B
            r1.setType(r2)
            java.lang.String r2 = r0.f78551y
            r1.setDeviceModel(r2)
            java.lang.String r2 = r0.A
            int r2 = r2.length()
            r3 = 12
            if (r2 != r3) goto L_0x0093
            java.lang.String r2 = r0.A
            r3 = 2
            java.util.List r2 = kotlin.text.StringsKt___StringsKt.t6(r2, r3)
            r3 = r2
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.String r4 = "-"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 62
            r11 = 0
            java.lang.String r2 = kotlin.collections.CollectionsKt___CollectionsKt.h3(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L_0x0095
        L_0x0093:
            java.lang.String r2 = r0.A
        L_0x0095:
            r1.setDeviceMac(r2)
            r4 = r1
        L_0x0099:
            r0.J(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.viewmodel.OnboardingOcrViewModel.L(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public static final void N(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void O(OcrAnalyzeResult ocrAnalyzeResult) {
        if (this.f78534h < 100 && System.currentTimeMillis() - this.f78532f >= 100) {
            this.f78534h++;
            this.f78532f = System.currentTimeMillis();
            com.tplink.tpm5.component.analysis.p t10 = com.tplink.tpm5.component.analysis.p.t();
            OnboardingDeviceModel onboardingDeviceModel = this.f78537k;
            t10.X0(onboardingDeviceModel != null ? onboardingDeviceModel.getModel() : null, ocrAnalyzeResult);
        }
    }

    private final void P(OcrAnalyzeResult ocrAnalyzeResult, boolean z10) {
        long j10 = (long) 1000;
        com.tplink.tpm5.component.analysis.p.t().d1(a.C0470a.R2, z10 ? null : ocrAnalyzeResult.getDeviceModelAbbr(), ocrAnalyzeResult, String.valueOf((int) ((System.currentTimeMillis() - this.f78529c) / j10)), String.valueOf((int) ((System.currentTimeMillis() - this.f78530d) / j10)));
    }

    private final void Q(OcrAnalyzeResult ocrAnalyzeResult) {
        if (!this.f78535i && this.f78529c > 0 && (System.currentTimeMillis() - this.f78529c) / ((long) 1000) > 5) {
            this.f78535i = true;
            com.tplink.tpm5.component.analysis.p t10 = com.tplink.tpm5.component.analysis.p.t();
            OnboardingDeviceModel onboardingDeviceModel = this.f78537k;
            t10.f1(onboardingDeviceModel != null ? onboardingDeviceModel.getModel() : null, ocrAnalyzeResult);
        }
    }

    private final void R() {
        if (kotlin.jvm.internal.f0.g(this.f78536j, Boolean.TRUE) && (System.currentTimeMillis() - this.f78530d) / ((long) 1000) > 10) {
            String str = null;
            this.f78536j = null;
            com.tplink.tpm5.component.analysis.p t10 = com.tplink.tpm5.component.analysis.p.t();
            OnboardingDeviceModel onboardingDeviceModel = this.f78537k;
            if (onboardingDeviceModel != null) {
                str = onboardingDeviceModel.getModel();
            }
            t10.Y0(str);
        }
    }

    private final void S(OcrAnalyzeResult ocrAnalyzeResult) {
        if (this.f78533g < 50 && System.currentTimeMillis() - this.f78531e >= 200) {
            this.f78533g++;
            this.f78531e = System.currentTimeMillis();
            com.tplink.tpm5.component.analysis.p t10 = com.tplink.tpm5.component.analysis.p.t();
            OnboardingDeviceModel onboardingDeviceModel = this.f78537k;
            t10.g1(onboardingDeviceModel != null ? onboardingDeviceModel.getModel() : null, ocrAnalyzeResult);
        }
    }

    private final void j(String str, b.C0278b bVar) {
        Boolean b10 = this.f78542p.b(bVar.h());
        kotlin.jvm.internal.f0.o(b10, "ocrMacStrategy.containElementInSample(line.text)");
        if (!b10.booleanValue()) {
            Boolean b11 = this.f78543q.b(bVar.h());
            kotlin.jvm.internal.f0.o(b11, "ocrSSIDStrategy.containElementInSample(line.text)");
            if (!b11.booleanValue()) {
                Boolean b12 = this.f78544r.b(bVar.h());
                kotlin.jvm.internal.f0.o(b12, "ocrModelStrategy.containElementInSample(line.text)");
                if (b12.booleanValue()) {
                    if (!this.f78544r.a(bVar).booleanValue()) {
                        return;
                    }
                } else if (bVar.f() <= 0.7f) {
                    return;
                }
            } else if (!this.f78543q.a(bVar).booleanValue()) {
                return;
            }
        } else if (!this.f78542p.a(bVar).booleanValue()) {
            return;
        }
        kotlin.jvm.internal.f0.m(str);
        String h10 = bVar.h();
        kotlin.jvm.internal.f0.o(h10, "line.text");
        I(str, h10, bVar.f());
    }

    /* access modifiers changed from: private */
    public static final void l(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean m(String str) {
        return (StringsKt__StringsKt.V2(str, "PASSWORD", false, 2, (Object) null) || StringsKt__StringsKt.V2(str, "Password", false, 2, (Object) null)) && str.length() > 9;
    }

    private final String p(CameraManager cameraManager) {
        String[] cameraIdList = cameraManager.getCameraIdList();
        kotlin.jvm.internal.f0.o(cameraIdList, "cameraManager.cameraIdList");
        for (String str : cameraIdList) {
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            kotlin.jvm.internal.f0.o(cameraCharacteristics, "cameraManager.getCameraCharacteristics(id)");
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num != null && num.intValue() == 1) {
                return str;
            }
        }
        return "";
    }

    /* access modifiers changed from: private */
    public final com.google.mlkit.vision.barcode.a q() {
        return (com.google.mlkit.vision.barcode.a) this.f78548v.getValue();
    }

    private final TCAccountRepository s() {
        return (TCAccountRepository) this.f78545s.getValue();
    }

    private final c v() {
        return (c) this.f78550x.getValue();
    }

    /* access modifiers changed from: private */
    public final com.google.mlkit.vision.barcode.a x() {
        return (com.google.mlkit.vision.barcode.a) this.f78547u.getValue();
    }

    /* access modifiers changed from: private */
    public final com.google.mlkit.vision.text.d y() {
        return (com.google.mlkit.vision.text.d) this.f78549w.getValue();
    }

    public final void D(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        long currentTimeMillis = System.currentTimeMillis();
        this.f78530d = currentTimeMillis;
        this.f78531e = currentTimeMillis;
        this.f78532f = currentTimeMillis;
        this.F = F(context);
    }

    public final boolean E() {
        return this.F;
    }

    public final boolean F(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        return o(u(context, 34)) >= o(new Size(1920, 1080));
    }

    public final void K(boolean z10) {
        this.F = z10;
    }

    public final void M() {
        this.D.e();
        this.D.b(z.interval(3, 3, TimeUnit.SECONDS).doOnNext(new i(new OnboardingOcrViewModel$startFocusTimer$1(this))).subscribe());
    }

    /* renamed from: e */
    public void accept(@Nullable c.a aVar) {
        if (aVar != null) {
            B(aVar);
            A(aVar);
            C(aVar);
            R();
        }
    }

    public final boolean isFirstTimeApplyCameraPermission() {
        return s().l5();
    }

    public final void k() {
        io.reactivex.disposables.a aVar = this.f78546t;
        mb.d dVar = this.f60392b;
        kotlin.jvm.internal.f0.o(dVar, "mAccountContext");
        aVar.b(((MeshNetworkManager) com.tplink.apps.network.cloud.c.a(dVar, MeshNetworkManager.class)).K2().subscribe(new g(new OnboardingOcrViewModel$checkOnboardingOcrTipShown$1(this))));
    }

    @NotNull
    public final f0<OcrAnalyzeResult> n() {
        return this.f78539m;
    }

    public final int o(@NotNull Size size) {
        kotlin.jvm.internal.f0.p(size, "size");
        return size.getWidth() * size.getHeight();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f78546t.e();
        this.D.e();
        x().close();
        q().close();
        y().close();
    }

    @NotNull
    public final f0<Boolean> r() {
        return this.f78538l;
    }

    public final void setCameraPermissionApply() {
        s().q5();
    }

    @NotNull
    public final f0<Boolean> t() {
        return this.f78541o;
    }

    @NotNull
    public final Size u(@NotNull Context context, int i10) {
        kotlin.jvm.internal.f0.p(context, "context");
        Size size = new Size(0, 0);
        Object systemService = context.getSystemService(ModuleType.MODULE_TYPE.CAMERA);
        kotlin.jvm.internal.f0.n(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager cameraManager = (CameraManager) systemService;
        String p10 = p(cameraManager);
        if (TextUtils.isEmpty(p10)) {
            return size;
        }
        kotlin.jvm.internal.f0.m(p10);
        CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(p10);
        kotlin.jvm.internal.f0.o(cameraCharacteristics, "cameraManager.getCameraC…teristics(backCameraId!!)");
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        Size[] outputSizes = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(i10) : null;
        if (outputSizes != null) {
            for (Size size2 : outputSizes) {
                int o10 = o(size);
                kotlin.jvm.internal.f0.o(size2, "size");
                if (o10 < o(size2)) {
                    size = size2;
                }
            }
        }
        return size;
    }

    @NotNull
    public final ImageAnalysis.a w(@NotNull Rect rect, @NotNull PreviewView previewView) {
        kotlin.jvm.internal.f0.p(rect, "scanRect");
        kotlin.jvm.internal.f0.p(previewView, "previewView");
        return new b(this, v(), rect, previewView);
    }

    @NotNull
    public final f0<Boolean> z() {
        return this.f78540n;
    }
}
