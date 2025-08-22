package androidx.camera.extensions.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.j;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.impl.d2;
import androidx.camera.core.y1;
import androidx.camera.extensions.impl.AutoImageCaptureExtenderImpl;
import androidx.camera.extensions.impl.AutoPreviewExtenderImpl;
import androidx.camera.extensions.impl.BeautyImageCaptureExtenderImpl;
import androidx.camera.extensions.impl.BeautyPreviewExtenderImpl;
import androidx.camera.extensions.impl.BokehImageCaptureExtenderImpl;
import androidx.camera.extensions.impl.BokehPreviewExtenderImpl;
import androidx.camera.extensions.impl.HdrImageCaptureExtenderImpl;
import androidx.camera.extensions.impl.HdrPreviewExtenderImpl;
import androidx.camera.extensions.impl.ImageCaptureExtenderImpl;
import androidx.camera.extensions.impl.NightImageCaptureExtenderImpl;
import androidx.camera.extensions.impl.NightPreviewExtenderImpl;
import androidx.camera.extensions.impl.PreviewExtenderImpl;
import androidx.camera.extensions.internal.compat.workaround.a;
import androidx.core.util.r;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
public class g implements m {

    /* renamed from: f  reason: collision with root package name */
    private static final String f5030f = "BasicVendorExtender";

    /* renamed from: a  reason: collision with root package name */
    private final a f5031a = new a();

    /* renamed from: b  reason: collision with root package name */
    private final int f5032b;

    /* renamed from: c  reason: collision with root package name */
    private PreviewExtenderImpl f5033c = null;

    /* renamed from: d  reason: collision with root package name */
    private ImageCaptureExtenderImpl f5034d = null;

    /* renamed from: e  reason: collision with root package name */
    private CameraInfo f5035e;

    public g(int i10) {
        AutoImageCaptureExtenderImpl bokehImageCaptureExtenderImpl;
        this.f5032b = i10;
        if (i10 == 1) {
            this.f5033c = new BokehPreviewExtenderImpl();
            bokehImageCaptureExtenderImpl = new BokehImageCaptureExtenderImpl();
        } else if (i10 == 2) {
            this.f5033c = new HdrPreviewExtenderImpl();
            bokehImageCaptureExtenderImpl = new HdrImageCaptureExtenderImpl();
        } else if (i10 == 3) {
            this.f5033c = new NightPreviewExtenderImpl();
            bokehImageCaptureExtenderImpl = new NightImageCaptureExtenderImpl();
        } else if (i10 == 4) {
            this.f5033c = new BeautyPreviewExtenderImpl();
            bokehImageCaptureExtenderImpl = new BeautyImageCaptureExtenderImpl();
        } else if (i10 == 5) {
            try {
                this.f5033c = new AutoPreviewExtenderImpl();
                bokehImageCaptureExtenderImpl = new AutoImageCaptureExtenderImpl();
            } catch (NoClassDefFoundError unused) {
                y1.c(f5030f, "OEM implementation for extension mode " + i10 + "does not exist!");
                return;
            }
        } else {
            throw new IllegalArgumentException("Should not activate ExtensionMode.NONE");
        }
        this.f5034d = bokehImageCaptureExtenderImpl;
    }

    private int h() {
        ImageCaptureExtenderImpl imageCaptureExtenderImpl = this.f5034d;
        return (imageCaptureExtenderImpl == null || imageCaptureExtenderImpl.getCaptureProcessor() == null) ? 256 : 35;
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    private Size[] j(int i10) {
        return ((StreamConfigurationMap) j.b(this.f5035e).c(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(i10);
    }

    private int l() {
        return 34;
    }

    @NonNull
    public List<Pair<Integer, Size[]>> a() {
        r.m(this.f5035e, "VendorExtender#init() must be called first");
        if (this.f5034d != null && i.b().compareTo(o.f5068b) >= 0) {
            try {
                List<Pair<Integer, Size[]>> supportedResolutions = this.f5034d.getSupportedResolutions();
                if (supportedResolutions != null) {
                    return supportedResolutions;
                }
            } catch (NoSuchMethodError unused) {
            }
        }
        int h10 = h();
        return Arrays.asList(new Pair[]{new Pair(Integer.valueOf(h10), j(h10))});
    }

    @NonNull
    public List<Pair<Integer, Size[]>> b() {
        r.m(this.f5035e, "VendorExtender#init() must be called first");
        if (this.f5033c != null && i.b().compareTo(o.f5068b) >= 0) {
            try {
                List<Pair<Integer, Size[]>> supportedResolutions = this.f5033c.getSupportedResolutions();
                if (supportedResolutions != null) {
                    return supportedResolutions;
                }
            } catch (NoSuchMethodError unused) {
            }
        }
        int l10 = l();
        return Arrays.asList(new Pair[]{new Pair(Integer.valueOf(l10), j(l10))});
    }

    @Nullable
    public d2 c(@NonNull Context context) {
        r.m(this.f5035e, "VendorExtender#init() must be called first");
        return null;
    }

    @Nullable
    public Range<Long> d(@Nullable Size size) {
        r.m(this.f5035e, "VendorExtender#init() must be called first");
        if (this.f5034d == null || i.b().compareTo(o.f5069c) < 0) {
            return null;
        }
        try {
            return this.f5034d.getEstimatedCaptureLatencyRange(size);
        } catch (NoSuchMethodError unused) {
            return null;
        }
    }

    public boolean e(@NonNull String str, @NonNull Map<String, CameraCharacteristics> map) {
        if (this.f5031a.a(str, this.f5032b) || this.f5033c == null || this.f5034d == null) {
            return false;
        }
        CameraCharacteristics cameraCharacteristics = map.get(str);
        return this.f5033c.isExtensionAvailable(str, cameraCharacteristics) && this.f5034d.isExtensionAvailable(str, cameraCharacteristics);
    }

    @NonNull
    public Size[] f() {
        r.m(this.f5035e, "VendorExtender#init() must be called first");
        return j(35);
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void g(@NonNull CameraInfo cameraInfo) {
        this.f5035e = cameraInfo;
        if (this.f5033c != null && this.f5034d != null) {
            String e10 = j.b(cameraInfo).e();
            CameraCharacteristics a10 = j.a(cameraInfo);
            this.f5033c.init(e10, a10);
            this.f5034d.init(e10, a10);
            y1.a(f5030f, "Extension init Mode = " + this.f5032b);
            y1.a(f5030f, "PreviewExtender processorType= " + this.f5033c.getProcessorType());
            y1.a(f5030f, "ImageCaptureExtender processor= " + this.f5034d.getCaptureProcessor());
        }
    }

    @Nullable
    public ImageCaptureExtenderImpl i() {
        return this.f5034d;
    }

    @Nullable
    public PreviewExtenderImpl k() {
        return this.f5033c;
    }
}
