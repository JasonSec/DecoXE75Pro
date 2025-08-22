package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.p;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
final class z1 {
    private z1() {
    }

    static CameraCaptureSession.CaptureCallback a(o oVar) {
        if (oVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(oVar, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : u0.a(arrayList);
    }

    static void b(o oVar, List<CameraCaptureSession.CaptureCallback> list) {
        if (oVar instanceof p.a) {
            for (o b10 : ((p.a) oVar).d()) {
                b(b10, list);
            }
        } else if (oVar instanceof y1) {
            list.add(((y1) oVar).e());
        } else {
            list.add(new x1(oVar));
        }
    }
}
