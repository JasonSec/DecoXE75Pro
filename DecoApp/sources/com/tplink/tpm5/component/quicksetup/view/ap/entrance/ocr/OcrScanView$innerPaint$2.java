package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/Paint;", "a", "()Landroid/graphics/Paint;"}, k = 3, mv = {1, 7, 1})
final class OcrScanView$innerPaint$2 extends Lambda implements a<Paint> {
    final /* synthetic */ OcrScanView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OcrScanView$innerPaint$2(OcrScanView ocrScanView) {
        super(0);
        this.this$0 = ocrScanView;
    }

    @NotNull
    /* renamed from: a */
    public final Paint invoke() {
        Paint paint = new Paint(this.this$0.f76554a);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        return paint;
    }
}
