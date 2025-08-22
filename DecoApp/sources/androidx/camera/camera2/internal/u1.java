package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.p0;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.b0;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

@RequiresApi(21)
class u1 {
    private u1() {
    }

    private static String a(p0 p0Var, Integer num, List<String> list) throws CameraAccessExceptionCompat {
        if (num == null || !list.contains("0") || !list.contains(TerminalMeta.ANDROID)) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) p0Var.d("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return TerminalMeta.ANDROID;
            }
            return null;
        } else if (num.intValue() == 0 && ((Integer) p0Var.d(TerminalMeta.ANDROID).a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return "0";
        } else {
            return null;
        }
    }

    static List<String> b(@NonNull z zVar, @Nullable CameraSelector cameraSelector) throws InitializationException {
        String str;
        try {
            ArrayList arrayList = new ArrayList();
            List<String> asList = Arrays.asList(zVar.a().e());
            if (cameraSelector == null) {
                for (String add : asList) {
                    arrayList.add(add);
                }
                return arrayList;
            }
            try {
                str = a(zVar.a(), cameraSelector.d(), asList);
            } catch (IllegalStateException unused) {
                str = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : asList) {
                if (!str2.equals(str)) {
                    arrayList2.add(zVar.e(str2));
                }
            }
            Iterator<CameraInfo> it2 = cameraSelector.b(arrayList2).iterator();
            while (it2.hasNext()) {
                arrayList.add(((b0) it2.next()).b());
            }
            return arrayList;
        } catch (CameraAccessExceptionCompat e10) {
            throw new InitializationException((Throwable) w1.a(e10));
        } catch (CameraUnavailableException e11) {
            throw new InitializationException((Throwable) e11);
        }
    }
}
