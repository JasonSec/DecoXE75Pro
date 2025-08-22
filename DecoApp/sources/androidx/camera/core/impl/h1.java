package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.p;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public class h1 implements p {

    /* renamed from: b  reason: collision with root package name */
    private int f4252b;

    public h1(int i10) {
        this.f4252b = i10;
    }

    @NonNull
    public List<CameraInfo> b(@NonNull List<CameraInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (CameraInfo next : list) {
            r.b(next instanceof b0, "The camera info doesn't contain internal implementation.");
            Integer d10 = ((b0) next).d();
            if (d10 != null && d10.intValue() == this.f4252b) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public int c() {
        return this.f4252b;
    }
}
