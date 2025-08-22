package com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Size;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.utils.a;
import com.tplink.toollibs.ToolLibsJni;
import ec.a;
import kotlin.Metadata;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.c;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010Q\u001a\u00020P\u0012\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007J\b\u0010\u000f\u001a\u00020\u0004H\u0014R%\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\b0\b0\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8FX\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010@\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010L¨\u0006V"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/camera_detection/viewModel/CameraManualDetectViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "", "timeMillis", "Lkotlin/d1;", "vibrateWithTime", "initChildThread", "initSelectCamera", "", "isCameraIDValid", "initHandlerMatchingSize", "initImageReader", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "mCameraDeviceStateCallback", "openCamera", "onCleared", "Landroidx/lifecycle/f0;", "kotlin.jvm.PlatformType", "warnIvVisible", "Landroidx/lifecycle/f0;", "getWarnIvVisible", "()Landroidx/lifecycle/f0;", "Landroid/os/Handler;", "mChildHandler", "Landroid/os/Handler;", "getMChildHandler", "()Landroid/os/Handler;", "setMChildHandler", "(Landroid/os/Handler;)V", "Landroid/hardware/camera2/CameraDevice;", "mCameraDevice", "Landroid/hardware/camera2/CameraDevice;", "getMCameraDevice", "()Landroid/hardware/camera2/CameraDevice;", "setMCameraDevice", "(Landroid/hardware/camera2/CameraDevice;)V", "Landroid/hardware/camera2/CameraManager;", "mCameraManager$delegate", "Lkotlin/p;", "getMCameraManager", "()Landroid/hardware/camera2/CameraManager;", "mCameraManager", "Landroid/media/ImageReader;", "mImageReader$delegate", "getMImageReader", "()Landroid/media/ImageReader;", "mImageReader", "", "mCurrentCameraId", "Ljava/lang/String;", "Landroid/hardware/camera2/CaptureRequest$Builder;", "mCaptureRequest", "Landroid/hardware/camera2/CaptureRequest$Builder;", "getMCaptureRequest", "()Landroid/hardware/camera2/CaptureRequest$Builder;", "setMCaptureRequest", "(Landroid/hardware/camera2/CaptureRequest$Builder;)V", "Landroid/util/Size;", "mCurrentSelectSize", "Landroid/util/Size;", "getMCurrentSelectSize", "()Landroid/util/Size;", "setMCurrentSelectSize", "(Landroid/util/Size;)V", "mStartTime", "J", "getMStartTime", "()J", "setMStartTime", "(J)V", "", "mViewWidth", "D", "getMViewWidth", "()D", "setMViewWidth", "(D)V", "mViewHeight", "getMViewHeight", "setMViewHeight", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class CameraManualDetectViewModel extends BaseViewModel {
    public CameraDevice mCameraDevice;
    @NotNull
    private final p mCameraManager$delegate = r.a(new CameraManualDetectViewModel$mCameraManager$2(this));
    @Nullable
    private CaptureRequest.Builder mCaptureRequest;
    public Handler mChildHandler;
    @Nullable
    private String mCurrentCameraId;
    @Nullable
    private Size mCurrentSelectSize;
    @NotNull
    private final p mImageReader$delegate = r.a(new CameraManualDetectViewModel$mImageReader$2(this));
    private long mStartTime;
    private double mViewHeight;
    private double mViewWidth;
    @NotNull
    private final f0<Boolean> warnIvVisible = new f0<>(Boolean.FALSE);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CameraManualDetectViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
    }

    private final CameraManager getMCameraManager() {
        return (CameraManager) this.mCameraManager$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public static final void initImageReader$lambda$1(CameraManualDetectViewModel cameraManualDetectViewModel, ImageReader imageReader) {
        kotlin.jvm.internal.f0.p(cameraManualDetectViewModel, "this$0");
        Image acquireLatestImage = imageReader.acquireLatestImage();
        if (acquireLatestImage != null) {
            if (System.currentTimeMillis() - cameraManualDetectViewModel.mStartTime >= 1000) {
                cameraManualDetectViewModel.mStartTime = System.currentTimeMillis();
                byte[] b10 = a.f54046a.b(acquireLatestImage, 2);
                int width = acquireLatestImage.getWidth();
                int height = acquireLatestImage.getHeight();
                acquireLatestImage.close();
                if (ToolLibsJni.infraredDetect(b10, b10.length, width, height).size() > 0) {
                    cameraManualDetectViewModel.warnIvVisible.n(Boolean.TRUE);
                    vibrateWithTime$default(cameraManualDetectViewModel, 0, 1, (Object) null);
                    c.k().w(a.b.f66003i, a.C0487a.H, a.c.P, 1L);
                    return;
                }
                cameraManualDetectViewModel.warnIvVisible.n(Boolean.FALSE);
                return;
            }
            acquireLatestImage.close();
        }
    }

    private final void vibrateWithTime(long j10) {
        Object systemService = getApp().getSystemService("vibrator");
        Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        if (Build.VERSION.SDK_INT >= 26) {
            if (vibrator != null) {
                vibrator.vibrate(VibrationEffect.createOneShot(j10, -1));
            }
        } else if (vibrator != null) {
            vibrator.vibrate(j10);
        }
    }

    static /* synthetic */ void vibrateWithTime$default(CameraManualDetectViewModel cameraManualDetectViewModel, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 200;
        }
        cameraManualDetectViewModel.vibrateWithTime(j10);
    }

    @NotNull
    public final CameraDevice getMCameraDevice() {
        CameraDevice cameraDevice = this.mCameraDevice;
        if (cameraDevice != null) {
            return cameraDevice;
        }
        kotlin.jvm.internal.f0.S("mCameraDevice");
        return null;
    }

    @Nullable
    public final CaptureRequest.Builder getMCaptureRequest() {
        return this.mCaptureRequest;
    }

    @NotNull
    public final Handler getMChildHandler() {
        Handler handler = this.mChildHandler;
        if (handler != null) {
            return handler;
        }
        kotlin.jvm.internal.f0.S("mChildHandler");
        return null;
    }

    @Nullable
    public final Size getMCurrentSelectSize() {
        return this.mCurrentSelectSize;
    }

    @NotNull
    public final ImageReader getMImageReader() {
        return (ImageReader) this.mImageReader$delegate.getValue();
    }

    public final long getMStartTime() {
        return this.mStartTime;
    }

    public final double getMViewHeight() {
        return this.mViewHeight;
    }

    public final double getMViewWidth() {
        return this.mViewWidth;
    }

    @NotNull
    public final f0<Boolean> getWarnIvVisible() {
        return this.warnIvVisible;
    }

    public final void initChildThread() {
        HandlerThread handlerThread = new HandlerThread("infraredCamera");
        handlerThread.start();
        setMChildHandler(new Handler(handlerThread.getLooper()));
    }

    public final void initHandlerMatchingSize() {
        try {
            CameraManager mCameraManager = getMCameraManager();
            String str = this.mCurrentCameraId;
            if (str == null) {
                str = "";
            }
            CameraCharacteristics cameraCharacteristics = mCameraManager.getCameraCharacteristics(str);
            kotlin.jvm.internal.f0.o(cameraCharacteristics, "mCameraManager.getCamera…s(mCurrentCameraId ?: \"\")");
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            Size[] outputSizes = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(35) : null;
            DisplayMetrics displayMetrics = getApp().getResources().getDisplayMetrics();
            kotlin.jvm.internal.f0.o(displayMetrics, "getApp().resources.displayMetrics");
            int i10 = displayMetrics.widthPixels;
            int i11 = displayMetrics.heightPixels;
            if (outputSizes != null) {
                int i12 = 1;
                while (i12 < 81) {
                    for (Size size : outputSizes) {
                        int i13 = i12 * 5;
                        if (size.getHeight() < i10 + i13 && size.getHeight() > i10 - i13) {
                            if (this.mCurrentSelectSize != null) {
                                int abs = Math.abs(i11 - size.getWidth());
                                Size size2 = this.mCurrentSelectSize;
                                kotlin.jvm.internal.f0.m(size2);
                                if (abs >= Math.abs(i11 - size2.getWidth())) {
                                }
                            }
                            this.mCurrentSelectSize = size;
                        }
                    }
                    if (this.mCurrentSelectSize == null) {
                        i12++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void initImageReader() {
        getMImageReader().setOnImageAvailableListener(new c(this), getMChildHandler());
    }

    public final void initSelectCamera() {
        try {
            String[] cameraIdList = getMCameraManager().getCameraIdList();
            kotlin.jvm.internal.f0.o(cameraIdList, "mCameraManager.cameraIdList");
            for (String str : cameraIdList) {
                CameraCharacteristics cameraCharacteristics = getMCameraManager().getCameraCharacteristics(str);
                kotlin.jvm.internal.f0.o(cameraCharacteristics, "mCameraManager.getCameraCharacteristics(itemId)");
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                if (num != null) {
                    if (num.intValue() == 1) {
                        this.mCurrentCameraId = str;
                        return;
                    }
                }
            }
        } catch (CameraAccessException e10) {
            e10.printStackTrace();
        }
    }

    public final boolean isCameraIDValid() {
        return !TextUtils.isEmpty(this.mCurrentCameraId) && !kotlin.jvm.internal.f0.g(this.mCurrentCameraId, "null");
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        getMImageReader().close();
        if (this.mCameraDevice != null) {
            getMCameraDevice().close();
        }
        getMChildHandler().removeCallbacksAndMessages((Object) null);
    }

    @SuppressLint({"MissingPermission"})
    public final void openCamera(@NotNull CameraDevice.StateCallback stateCallback) {
        kotlin.jvm.internal.f0.p(stateCallback, "mCameraDeviceStateCallback");
        try {
            CameraManager mCameraManager = getMCameraManager();
            String str = this.mCurrentCameraId;
            kotlin.jvm.internal.f0.m(str);
            mCameraManager.openCamera(str, stateCallback, getMChildHandler());
        } catch (CameraAccessException e10) {
            e10.printStackTrace();
        }
    }

    public final void setMCameraDevice(@NotNull CameraDevice cameraDevice) {
        kotlin.jvm.internal.f0.p(cameraDevice, "<set-?>");
        this.mCameraDevice = cameraDevice;
    }

    public final void setMCaptureRequest(@Nullable CaptureRequest.Builder builder) {
        this.mCaptureRequest = builder;
    }

    public final void setMChildHandler(@NotNull Handler handler) {
        kotlin.jvm.internal.f0.p(handler, "<set-?>");
        this.mChildHandler = handler;
    }

    public final void setMCurrentSelectSize(@Nullable Size size) {
        this.mCurrentSelectSize = size;
    }

    public final void setMStartTime(long j10) {
        this.mStartTime = j10;
    }

    public final void setMViewHeight(double d10) {
        this.mViewHeight = d10;
    }

    public final void setMViewWidth(double d10) {
        this.mViewWidth = d10;
    }
}
