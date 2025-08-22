package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@RequiresApi(21)
public final class h2 {

    /* renamed from: a  reason: collision with root package name */
    private final List<SurfaceConfig> f4253a = new ArrayList();

    private static void b(List<int[]> list, int i10, int[] iArr, int i11) {
        boolean z10;
        if (i11 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    z10 = false;
                    break;
                } else if (i12 == iArr[i13]) {
                    z10 = true;
                    break;
                } else {
                    i13++;
                }
            }
            if (!z10) {
                iArr[i11] = i12;
                b(list, i10, iArr, i11 + 1);
            }
        }
    }

    private List<int[]> c(int i10) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i10, new int[i10], 0);
        return arrayList;
    }

    public boolean a(@NonNull SurfaceConfig surfaceConfig) {
        return this.f4253a.add(surfaceConfig);
    }

    @NonNull
    public List<SurfaceConfig> d() {
        return this.f4253a;
    }

    public boolean e(@NonNull List<SurfaceConfig> list) {
        if (list.isEmpty()) {
            return true;
        }
        if (list.size() > this.f4253a.size()) {
            return false;
        }
        Iterator<int[]> it2 = c(this.f4253a.size()).iterator();
        while (it2.hasNext()) {
            int[] next = it2.next();
            boolean z10 = true;
            int i10 = 0;
            while (i10 < this.f4253a.size() && (next[i10] >= list.size() || ((z10 = z10 & this.f4253a.get(i10).e(list.get(next[i10])))))) {
                i10++;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public boolean f(@NonNull SurfaceConfig surfaceConfig) {
        return this.f4253a.remove(surfaceConfig);
    }
}
