package androidx.fragment.app;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.collection.a;
import androidx.core.app.z4;
import androidx.transition.p;
import java.util.ArrayList;
import java.util.List;

class h0 {

    /* renamed from: a  reason: collision with root package name */
    static final j0 f11749a = new i0();

    /* renamed from: b  reason: collision with root package name */
    static final j0 f11750b = c();

    private h0() {
    }

    static void a(Fragment fragment, Fragment fragment2, boolean z10, a<String, View> aVar, boolean z11) {
        z4 enterTransitionCallback = z10 ? fragment2.getEnterTransitionCallback() : fragment.getEnterTransitionCallback();
        if (enterTransitionCallback != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = aVar == null ? 0 : aVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList2.add(aVar.l(i10));
                arrayList.add(aVar.p(i10));
            }
            if (z11) {
                enterTransitionCallback.g(arrayList2, arrayList, (List<View>) null);
            } else {
                enterTransitionCallback.f(arrayList2, arrayList, (List<View>) null);
            }
        }
    }

    static String b(a<String, String> aVar, String str) {
        int size = aVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (str.equals(aVar.p(i10))) {
                return aVar.l(i10);
            }
        }
        return null;
    }

    private static j0 c() {
        try {
            return p.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static void d(@NonNull a<String, String> aVar, @NonNull a<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.p(size))) {
                aVar.n(size);
            }
        }
    }

    static void e(ArrayList<View> arrayList, int i10) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i10);
            }
        }
    }

    static boolean f() {
        return (f11749a == null && f11750b == null) ? false : true;
    }
}
