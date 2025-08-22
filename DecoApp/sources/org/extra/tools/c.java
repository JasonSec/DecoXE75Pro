package org.extra.tools;

import android.app.Fragment;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public class c extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    private final Set f102634a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final Object f102635b = new Object();

    public void a(d dVar) {
        synchronized (this.f102635b) {
            this.f102634a.add(dVar);
        }
    }

    public void onResume() {
        super.onResume();
        synchronized (this.f102635b) {
            for (d dVar : this.f102634a) {
                if (dVar != null) {
                    dVar.onResume();
                }
            }
        }
    }
}
