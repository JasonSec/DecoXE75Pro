package com.airbnb.lottie;

import android.util.Log;
import androidx.collection.c;
import androidx.core.util.n;
import com.airbnb.lottie.utils.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private boolean f17082a = false;

    /* renamed from: b  reason: collision with root package name */
    private final Set<b> f17083b = new c();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, h> f17084c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Comparator<n<String, Float>> f17085d = new a();

    class a implements Comparator<n<String, Float>> {
        a() {
        }

        /* renamed from: a */
        public int compare(n<String, Float> nVar, n<String, Float> nVar2) {
            float floatValue = ((Float) nVar.f9453b).floatValue();
            float floatValue2 = ((Float) nVar2.f9453b).floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            return floatValue > floatValue2 ? -1 : 0;
        }
    }

    public interface b {
        void a(float f10);
    }

    public void a(b bVar) {
        this.f17083b.add(bVar);
    }

    public void b() {
        this.f17084c.clear();
    }

    public List<n<String, Float>> c() {
        if (!this.f17082a) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.f17084c.size());
        for (Map.Entry next : this.f17084c.entrySet()) {
            arrayList.add(new n(next.getKey(), Float.valueOf(((h) next.getValue()).b())));
        }
        Collections.sort(arrayList, this.f17085d);
        return arrayList;
    }

    public void d() {
        if (this.f17082a) {
            List<n<String, Float>> c10 = c();
            Log.d(e.f16782b, "Render times:");
            for (int i10 = 0; i10 < c10.size(); i10++) {
                n nVar = c10.get(i10);
                Log.d(e.f16782b, String.format("\t\t%30s:%.2f", new Object[]{nVar.f9452a, nVar.f9453b}));
            }
        }
    }

    public void e(String str, float f10) {
        if (this.f17082a) {
            h hVar = this.f17084c.get(str);
            if (hVar == null) {
                hVar = new h();
                this.f17084c.put(str, hVar);
            }
            hVar.a(f10);
            if (str.equals("__container")) {
                for (b a10 : this.f17083b) {
                    a10.a(f10);
                }
            }
        }
    }

    public void f(b bVar) {
        this.f17083b.remove(bVar);
    }

    /* access modifiers changed from: package-private */
    public void g(boolean z10) {
        this.f17082a = z10;
    }
}
