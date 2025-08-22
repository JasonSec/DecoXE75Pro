package com.airbnb.lottie.parser;

import androidx.annotation.Nullable;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.c;
import com.airbnb.lottie.model.animatable.g;
import com.airbnb.lottie.model.animatable.h;
import com.airbnb.lottie.model.animatable.j;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.a;
import com.airbnb.lottie.value.k;
import java.io.IOException;
import java.util.List;

public class d {
    private d() {
    }

    @Nullable
    private static <T> List<a<T>> a(JsonReader jsonReader, float f10, f fVar, k0<T> k0Var) throws IOException {
        return r.a(jsonReader, fVar, f10, k0Var);
    }

    @Nullable
    private static <T> List<a<T>> b(JsonReader jsonReader, f fVar, k0<T> k0Var) throws IOException {
        return r.a(jsonReader, fVar, 1.0f, k0Var);
    }

    static com.airbnb.lottie.model.animatable.a c(JsonReader jsonReader, f fVar) throws IOException {
        return new com.airbnb.lottie.model.animatable.a(b(jsonReader, fVar, f.f17099a));
    }

    static j d(JsonReader jsonReader, f fVar) throws IOException {
        return new j(b(jsonReader, fVar, h.f17103a));
    }

    public static b e(JsonReader jsonReader, f fVar) throws IOException {
        return f(jsonReader, fVar, true);
    }

    public static b f(JsonReader jsonReader, f fVar, boolean z10) throws IOException {
        return new b(a(jsonReader, z10 ? com.airbnb.lottie.utils.j.e() : 1.0f, fVar, i.f17106a));
    }

    static c g(JsonReader jsonReader, f fVar, int i10) throws IOException {
        return new c(b(jsonReader, fVar, new l(i10)));
    }

    static com.airbnb.lottie.model.animatable.d h(JsonReader jsonReader, f fVar) throws IOException {
        return new com.airbnb.lottie.model.animatable.d(b(jsonReader, fVar, o.f17179a));
    }

    static com.airbnb.lottie.model.animatable.f i(JsonReader jsonReader, f fVar) throws IOException {
        return new com.airbnb.lottie.model.animatable.f(a(jsonReader, com.airbnb.lottie.utils.j.e(), fVar, z.f17197a));
    }

    static g j(JsonReader jsonReader, f fVar) throws IOException {
        return new g((List<a<k>>) b(jsonReader, fVar, d0.f17095a));
    }

    static h k(JsonReader jsonReader, f fVar) throws IOException {
        return new h(a(jsonReader, com.airbnb.lottie.utils.j.e(), fVar, e0.f17097a));
    }
}
