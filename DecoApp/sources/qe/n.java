package qe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import pe.g;

public class n {

    /* renamed from: a  reason: collision with root package name */
    private int[] f67917a;

    /* renamed from: b  reason: collision with root package name */
    private int f67918b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f67919c;

    /* renamed from: d  reason: collision with root package name */
    private final List<g<?>> f67920d;

    public n(int i10, int i11, int i12, boolean z10, List<g<?>> list) {
        this(z10, list);
        if (i10 > 0) {
            int[] iArr = new int[i10];
            this.f67917a = iArr;
            Arrays.fill(iArr, i11);
        }
        this.f67918b = i12;
    }

    public n(boolean z10, List<g<?>> list) {
        this.f67917a = new int[]{300, 300, 300, 600, 600};
        this.f67918b = 900;
        ArrayList arrayList = new ArrayList();
        this.f67920d = arrayList;
        this.f67919c = z10;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    public n(int[] iArr, int i10, boolean z10, List<g<?>> list) {
        this(z10, list);
        this.f67917a = iArr;
        this.f67918b = i10;
    }

    public int a() {
        return this.f67918b;
    }

    public List<g<?>> b() {
        return this.f67920d;
    }

    public int[] c() {
        return this.f67917a;
    }

    public boolean d() {
        return this.f67919c;
    }
}
