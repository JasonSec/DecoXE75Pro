package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.signature.e;

public class x<Model> implements o<Model, Model> {

    /* renamed from: a  reason: collision with root package name */
    private static final x<?> f19242a = new x<>();

    public static class a<Model> implements p<Model, Model> {

        /* renamed from: a  reason: collision with root package name */
        private static final a<?> f19243a = new a<>();

        public static <T> a<T> a() {
            return f19243a;
        }

        public void c() {
        }

        @NonNull
        public o<Model, Model> d(s sVar) {
            return x.c();
        }
    }

    private static class b<Model> implements d<Model> {

        /* renamed from: a  reason: collision with root package name */
        private final Model f19244a;

        b(Model model) {
            this.f19244a = model;
        }

        @NonNull
        public Class<Model> a() {
            return this.f19244a.getClass();
        }

        public void b() {
        }

        public void cancel() {
        }

        @NonNull
        public DataSource e() {
            return DataSource.LOCAL;
        }

        public void f(@NonNull Priority priority, @NonNull d.a<? super Model> aVar) {
            aVar.d(this.f19244a);
        }
    }

    public static <T> x<T> c() {
        return f19242a;
    }

    public boolean a(@NonNull Model model) {
        return true;
    }

    public o.a<Model> b(@NonNull Model model, int i10, int i11, @NonNull f fVar) {
        return new o.a<>(new e(model), new b(model));
    }
}
