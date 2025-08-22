package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import android.graphics.drawable.Drawable;
import com.tplink.tpm5.R;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/drawable/Drawable;", "a", "()Landroid/graphics/drawable/Drawable;"}, k = 3, mv = {1, 7, 1})
final class OcrScanView$scanDrawable$2 extends Lambda implements a<Drawable> {
    final /* synthetic */ OcrScanView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OcrScanView$scanDrawable$2(OcrScanView ocrScanView) {
        super(0);
        this.this$0 = ocrScanView;
    }

    @Nullable
    /* renamed from: a */
    public final Drawable invoke() {
        return e.a.b(this.this$0.getContext(), R.drawable.mp_shape_ocr_scan_line);
    }
}
