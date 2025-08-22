package ac;

import android.view.View;
import com.tplink.lib.networktoolsbox.common.model.camera_detection.CameraDevicesItem;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f53459a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevicesItem f53460b;

    public /* synthetic */ a(b bVar, CameraDevicesItem cameraDevicesItem) {
        this.f53459a = bVar;
        this.f53460b = cameraDevicesItem;
    }

    public final void onClick(View view) {
        b.g(this.f53459a, this.f53460b, view);
    }
}
