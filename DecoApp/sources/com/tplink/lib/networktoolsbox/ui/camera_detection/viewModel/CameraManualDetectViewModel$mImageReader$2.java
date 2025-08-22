package com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel;

import android.media.ImageReader;
import android.util.Size;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/media/ImageReader;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class CameraManualDetectViewModel$mImageReader$2 extends Lambda implements a<ImageReader> {
    final /* synthetic */ CameraManualDetectViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraManualDetectViewModel$mImageReader$2(CameraManualDetectViewModel cameraManualDetectViewModel) {
        super(0);
        this.this$0 = cameraManualDetectViewModel;
    }

    @NotNull
    public final ImageReader invoke() {
        Size mCurrentSelectSize = this.this$0.getMCurrentSelectSize();
        f0.m(mCurrentSelectSize);
        int width = mCurrentSelectSize.getWidth();
        Size mCurrentSelectSize2 = this.this$0.getMCurrentSelectSize();
        f0.m(mCurrentSelectSize2);
        ImageReader newInstance = ImageReader.newInstance(width, mCurrentSelectSize2.getHeight(), 35, 2);
        f0.o(newInstance, "newInstance(\n           …,\n            2\n        )");
        return newInstance;
    }
}
