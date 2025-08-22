package androidx.camera.extensions.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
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
import androidx.camera.extensions.impl.advanced.AdvancedExtenderImpl;
import androidx.camera.extensions.impl.advanced.AutoAdvancedExtenderImpl;
import androidx.camera.extensions.impl.advanced.BeautyAdvancedExtenderImpl;
import androidx.camera.extensions.impl.advanced.BokehAdvancedExtenderImpl;
import androidx.camera.extensions.impl.advanced.HdrAdvancedExtenderImpl;
import androidx.camera.extensions.impl.advanced.NightAdvancedExtenderImpl;
import androidx.camera.extensions.internal.compat.workaround.a;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
public class e implements m {

    /* renamed from: a  reason: collision with root package name */
    private final a f5022a = new a();

    /* renamed from: b  reason: collision with root package name */
    private final AdvancedExtenderImpl f5023b;

    /* renamed from: c  reason: collision with root package name */
    private String f5024c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5025d;

    public e(int i10) {
        AutoAdvancedExtenderImpl bokehAdvancedExtenderImpl;
        this.f5025d = i10;
        if (i10 == 1) {
            bokehAdvancedExtenderImpl = new BokehAdvancedExtenderImpl();
        } else if (i10 == 2) {
            bokehAdvancedExtenderImpl = new HdrAdvancedExtenderImpl();
        } else if (i10 == 3) {
            bokehAdvancedExtenderImpl = new NightAdvancedExtenderImpl();
        } else if (i10 == 4) {
            bokehAdvancedExtenderImpl = new BeautyAdvancedExtenderImpl();
        } else if (i10 == 5) {
            try {
                bokehAdvancedExtenderImpl = new AutoAdvancedExtenderImpl();
            } catch (NoClassDefFoundError unused) {
                throw new IllegalArgumentException("AdvancedExtenderImpl does not exist");
            }
        } else {
            throw new IllegalArgumentException("Should not active ExtensionMode.NONE");
        }
        this.f5023b = bokehAdvancedExtenderImpl;
    }

    @NonNull
    private List<Pair<Integer, Size[]>> h(@NonNull Map<Integer, List<Size>> map) {
        ArrayList arrayList = new ArrayList();
        for (Integer next : map.keySet()) {
            arrayList.add(new Pair(next, (Size[]) map.get(next).toArray(new Size[0])));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @NonNull
    public List<Pair<Integer, Size[]>> a() {
        r.m(this.f5024c, "VendorExtender#init() must be called first");
        return h(this.f5023b.getSupportedCaptureOutputResolutions(this.f5024c));
    }

    @NonNull
    public List<Pair<Integer, Size[]>> b() {
        r.m(this.f5024c, "VendorExtender#init() must be called first");
        return h(this.f5023b.getSupportedPreviewOutputResolutions(this.f5024c));
    }

    @Nullable
    public d2 c(@NonNull Context context) {
        r.m(this.f5024c, "VendorExtender#init() must be called first");
        return new androidx.camera.extensions.internal.sessionprocessor.a(this.f5023b.createSessionProcessor(), context);
    }

    @Nullable
    public Range<Long> d(@Nullable Size size) {
        r.m(this.f5024c, "VendorExtender#init() must be called first");
        return this.f5023b.getEstimatedCaptureLatencyRange(this.f5024c, size, 256);
    }

    public boolean e(@NonNull String str, @NonNull Map<String, CameraCharacteristics> map) {
        if (this.f5022a.a(str, this.f5025d)) {
            return false;
        }
        return this.f5023b.isExtensionAvailable(str, map);
    }

    @NonNull
    public Size[] f() {
        r.m(this.f5024c, "VendorExtender#init() must be called first");
        List supportedYuvAnalysisResolutions = this.f5023b.getSupportedYuvAnalysisResolutions(this.f5024c);
        return supportedYuvAnalysisResolutions == null ? new Size[0] : (Size[]) supportedYuvAnalysisResolutions.toArray(new Size[0]);
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void g(@NonNull CameraInfo cameraInfo) {
        this.f5024c = j.b(cameraInfo).e();
        this.f5023b.init(this.f5024c, j.b(cameraInfo).d());
    }
}
