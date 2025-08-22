package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.f;
import com.bumptech.glide.util.m;
import java.util.Collections;
import java.util.List;

public interface o<Model, Data> {

    public static class a<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final c f19174a;

        /* renamed from: b  reason: collision with root package name */
        public final List<c> f19175b;

        /* renamed from: c  reason: collision with root package name */
        public final d<Data> f19176c;

        public a(@NonNull c cVar, @NonNull d<Data> dVar) {
            this(cVar, Collections.emptyList(), dVar);
        }

        public a(@NonNull c cVar, @NonNull List<c> list, @NonNull d<Data> dVar) {
            this.f19174a = (c) m.d(cVar);
            this.f19175b = (List) m.d(list);
            this.f19176c = (d) m.d(dVar);
        }
    }

    boolean a(@NonNull Model model);

    @Nullable
    a<Data> b(@NonNull Model model, int i10, int i11, @NonNull f fVar);
}
