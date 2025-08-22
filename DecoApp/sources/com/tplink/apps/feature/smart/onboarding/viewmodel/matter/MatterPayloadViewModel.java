package com.tplink.apps.feature.smart.onboarding.viewmodel.matter;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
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
import com.tplink.apps.data.iot.onboarding.repository.d0;
import com.tplink.apps.feature.smart.onboarding.bean.OcrAnalyzeResultBean;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.j0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"RestrictedApi"})
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u00013B\u001b\b\u0007\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b1\u00102J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0014J\u0016\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u000fR\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001f\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-¨\u00064"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/MatterPayloadViewModel;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/IoTOnboardingFlowBaseViewModel;", "Landroidx/core/util/d;", "Landroidx/camera/mlkit/vision/c$a;", "t", "Lkotlin/d1;", "q", "k", "onCleared", "Landroid/graphics/Rect;", "scanRect", "Landroidx/camera/view/PreviewView;", "previewView", "Landroidx/camera/core/ImageAnalysis$a;", "o", "", "manualCode", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "r", "qrcode", "s", "Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "e", "Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "ioTMatterConnectRepository", "Landroidx/lifecycle/f0;", "Lcom/tplink/apps/feature/smart/onboarding/bean/OcrAnalyzeResultBean;", "f", "Landroidx/lifecycle/f0;", "m", "()Landroidx/lifecycle/f0;", "mAnalysisLiveData", "Lio/reactivex/disposables/a;", "g", "Lio/reactivex/disposables/a;", "mCompositeDisposable", "Lcom/google/mlkit/vision/barcode/a;", "h", "Lkotlin/p;", "p", "()Lcom/google/mlkit/vision/barcode/a;", "qrCodeScanner", "Landroidx/camera/mlkit/vision/c;", "i", "n", "()Landroidx/camera/mlkit/vision/c;", "mlKitAnalyzer", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/iot/onboarding/repository/d0;)V", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class MatterPayloadViewModel extends IoTOnboardingFlowBaseViewModel implements d<c.a> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d0 f42139e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final f0<OcrAnalyzeResultBean> f42140f = new f0<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final io.reactivex.disposables.a f42141g = new io.reactivex.disposables.a();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f42142h = r.a(MatterPayloadViewModel$qrCodeScanner$2.f42150a);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final p f42143i = r.a(new MatterPayloadViewModel$mlKitAnalyzer$2(this));

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\u0001\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u000e\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/MatterPayloadViewModel$a;", "Landroidx/camera/core/ImageAnalysis$a;", "Landroidx/camera/core/q1;", "image", "Lkotlin/d1;", "d", "Landroid/util/Size;", "a", "", "b", "Landroid/graphics/Matrix;", "matrix", "c", "Landroidx/camera/core/ImageAnalysis$a;", "realAnalyzer", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "scanRect", "Landroidx/camera/view/PreviewView;", "Landroidx/camera/view/PreviewView;", "previewView", "scaledRect", "e", "rotatedRect", "<init>", "(Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/MatterPayloadViewModel;Landroidx/camera/core/ImageAnalysis$a;Landroid/graphics/Rect;Landroidx/camera/view/PreviewView;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public final class a implements ImageAnalysis.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final ImageAnalysis.a f42144a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Rect f42145b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final PreviewView f42146c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final Rect f42147d = new Rect();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final Rect f42148e = new Rect();

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ MatterPayloadViewModel f42149f;

        public a(@NotNull MatterPayloadViewModel matterPayloadViewModel, @NotNull ImageAnalysis.a aVar, @NotNull Rect rect, PreviewView previewView) {
            kotlin.jvm.internal.f0.p(aVar, "realAnalyzer");
            kotlin.jvm.internal.f0.p(rect, "scanRect");
            kotlin.jvm.internal.f0.p(previewView, "previewView");
            this.f42149f = matterPayloadViewModel;
            this.f42144a = aVar;
            this.f42145b = rect;
            this.f42146c = previewView;
        }

        @Nullable
        public Size a() {
            return this.f42144a.a();
        }

        public int b() {
            return this.f42144a.b();
        }

        public void c(@Nullable Matrix matrix) {
            this.f42144a.c(matrix);
        }

        public void d(@NotNull q1 q1Var) {
            kotlin.jvm.internal.f0.p(q1Var, CaptivePortalBean.BackgroundType.IMAGE);
            double max = ((double) Math.max(this.f42146c.getMeasuredWidth(), this.f42146c.getMeasuredHeight())) / ((double) Math.max(q1Var.getWidth(), q1Var.getHeight()));
            if (max <= 0.0d) {
                q1Var.close();
            }
            Rect rect = this.f42147d;
            Rect rect2 = this.f42145b;
            rect.left = (int) (((double) rect2.left) / max);
            rect.top = (int) (((double) rect2.top) / max);
            rect.right = (int) (((double) rect2.right) / max);
            rect.bottom = (int) (((double) rect2.bottom) / max);
            int height = q1Var.getHeight();
            Rect rect3 = this.f42148e;
            Rect rect4 = this.f42147d;
            rect3.left = rect4.top;
            rect3.top = height - rect4.right;
            rect3.right = rect4.bottom;
            rect3.bottom = height - rect4.left;
            q1Var.V0(rect3);
            try {
                this.f42144a.d(q1Var);
            } catch (Exception e10) {
                td.a.i(e10, "OcrKitAnalyzer", new Object[0]);
                this.f42149f.accept(new c.a(u0.z(), q1Var.e3().d(), t0.k(j0.a(this.f42149f.p(), e10))));
                q1Var.close();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public MatterPayloadViewModel(@Nullable m0 m0Var, @NotNull d0 d0Var) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(d0Var, "ioTMatterConnectRepository");
        this.f42139e = d0Var;
    }

    private final c n() {
        return (c) this.f42143i.getValue();
    }

    /* access modifiers changed from: private */
    public final com.google.mlkit.vision.barcode.a p() {
        return (com.google.mlkit.vision.barcode.a) this.f42142h.getValue();
    }

    private final void q(c.a aVar) {
        Collection collection = (Collection) aVar.d(p());
        if ((collection == null || collection.isEmpty()) || aVar.b(p()) != null) {
            this.f42140f.n(null);
            return;
        }
        List<Barcode> list = (List) aVar.d(p());
        if (list != null) {
            for (Barcode l10 : list) {
                String l11 = l10.l();
                if (l11 != null) {
                    f0<OcrAnalyzeResultBean> f0Var = this.f42140f;
                    kotlin.jvm.internal.f0.o(l11, "detectedResult");
                    f0Var.n(new OcrAnalyzeResultBean(l11, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, v.g.f6263r, (u) null));
                }
            }
        }
    }

    /* renamed from: k */
    public void accept(@Nullable c.a aVar) {
        if (aVar != null) {
            q(aVar);
        }
    }

    @NotNull
    public final f0<OcrAnalyzeResultBean> m() {
        return this.f42140f;
    }

    @NotNull
    public final ImageAnalysis.a o(@NotNull Rect rect, @NotNull PreviewView previewView) {
        kotlin.jvm.internal.f0.p(rect, "scanRect");
        kotlin.jvm.internal.f0.p(previewView, "previewView");
        return new a(this, n(), rect, previewView);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f42141g.e();
        p().close();
    }

    @Nullable
    public final IotMatterInfoBean r(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "manualCode");
        return this.f42139e.c(str, false);
    }

    @Nullable
    public final IotMatterInfoBean s(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, a.c.F3);
        return this.f42139e.c(str, true);
    }
}
