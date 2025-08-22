package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.h1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

@RequiresApi(21)
public final class CameraSelector {

    /* renamed from: b  reason: collision with root package name */
    public static final int f3605b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f3606c = 1;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public static final CameraSelector f3607d = new a().d(0).b();
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public static final CameraSelector f3608e = new a().d(1).b();

    /* renamed from: a  reason: collision with root package name */
    private LinkedHashSet<p> f3609a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface LensFacing {
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final LinkedHashSet<p> f3610a;

        public a() {
            this.f3610a = new LinkedHashSet<>();
        }

        private a(@NonNull LinkedHashSet<p> linkedHashSet) {
            this.f3610a = new LinkedHashSet<>(linkedHashSet);
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static a c(@NonNull CameraSelector cameraSelector) {
            return new a(cameraSelector.c());
        }

        @NonNull
        public a a(@NonNull p pVar) {
            this.f3610a.add(pVar);
            return this;
        }

        @NonNull
        public CameraSelector b() {
            return new CameraSelector(this.f3610a);
        }

        @NonNull
        public a d(int i10) {
            this.f3610a.add(new h1(i10));
            return this;
        }
    }

    CameraSelector(LinkedHashSet<p> linkedHashSet) {
        this.f3609a = linkedHashSet;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public LinkedHashSet<CameraInternal> a(@NonNull LinkedHashSet<CameraInternal> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<CameraInternal> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().d());
        }
        List<CameraInfo> b10 = b(arrayList);
        LinkedHashSet<CameraInternal> linkedHashSet2 = new LinkedHashSet<>();
        Iterator<CameraInternal> it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            CameraInternal next = it3.next();
            if (b10.contains(next.d())) {
                linkedHashSet2.add(next);
            }
        }
        return linkedHashSet2;
    }

    @NonNull
    public List<CameraInfo> b(@NonNull List<CameraInfo> list) {
        List<CameraInfo> arrayList = new ArrayList<>(list);
        Iterator<p> it2 = this.f3609a.iterator();
        while (it2.hasNext()) {
            arrayList = it2.next().b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public LinkedHashSet<p> c() {
        return this.f3609a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Integer d() {
        Iterator<p> it2 = this.f3609a.iterator();
        Integer num = null;
        while (it2.hasNext()) {
            p next = it2.next();
            if (next instanceof h1) {
                Integer valueOf = Integer.valueOf(((h1) next).c());
                if (num == null) {
                    num = valueOf;
                } else if (!num.equals(valueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public CameraInternal e(@NonNull LinkedHashSet<CameraInternal> linkedHashSet) {
        Iterator<CameraInternal> it2 = a(linkedHashSet).iterator();
        if (it2.hasNext()) {
            return it2.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }
}
