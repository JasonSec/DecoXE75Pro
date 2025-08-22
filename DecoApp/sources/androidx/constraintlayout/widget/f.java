package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class f {

    /* renamed from: c  reason: collision with root package name */
    public static final int f7997c = -1;

    /* renamed from: a  reason: collision with root package name */
    private SparseIntArray f7998a = new SparseIntArray();

    /* renamed from: b  reason: collision with root package name */
    private HashMap<Integer, HashSet<WeakReference<a>>> f7999b = new HashMap<>();

    public interface a {
        void a(int i10, int i11, int i12);
    }

    public void a(int i10, a aVar) {
        HashSet hashSet = this.f7999b.get(Integer.valueOf(i10));
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f7999b.put(Integer.valueOf(i10), hashSet);
        }
        hashSet.add(new WeakReference(aVar));
    }

    public void b() {
        this.f7999b.clear();
    }

    public void c(int i10, int i11) {
        int i12 = this.f7998a.get(i10, -1);
        if (i12 != i11) {
            this.f7998a.put(i10, i11);
            HashSet hashSet = this.f7999b.get(Integer.valueOf(i10));
            if (hashSet != null) {
                Iterator it2 = hashSet.iterator();
                boolean z10 = false;
                while (it2.hasNext()) {
                    a aVar = (a) ((WeakReference) it2.next()).get();
                    if (aVar != null) {
                        aVar.a(i10, i11, i12);
                    } else {
                        z10 = true;
                    }
                }
                if (z10) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it3 = hashSet.iterator();
                    while (it3.hasNext()) {
                        WeakReference weakReference = (WeakReference) it3.next();
                        if (((a) weakReference.get()) == null) {
                            arrayList.add(weakReference);
                        }
                    }
                    hashSet.removeAll(arrayList);
                }
            }
        }
    }

    public int d(int i10) {
        return this.f7998a.get(i10, -1);
    }

    public void e(int i10, a aVar) {
        HashSet hashSet = this.f7999b.get(Integer.valueOf(i10));
        if (hashSet != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                WeakReference weakReference = (WeakReference) it2.next();
                a aVar2 = (a) weakReference.get();
                if (aVar2 == null || aVar2 == aVar) {
                    arrayList.add(weakReference);
                }
            }
            hashSet.removeAll(arrayList);
        }
    }

    public void f(a aVar) {
        for (Integer intValue : this.f7999b.keySet()) {
            e(intValue.intValue(), aVar);
        }
    }
}
