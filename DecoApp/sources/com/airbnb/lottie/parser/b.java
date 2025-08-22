package com.airbnb.lottie.parser;

import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.a;
import com.airbnb.lottie.model.animatable.k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17089a = JsonReader.a.a("a");

    /* renamed from: b  reason: collision with root package name */
    private static JsonReader.a f17090b = JsonReader.a.a("fc", "sc", "sw", "t");

    private b() {
    }

    public static k a(JsonReader jsonReader, f fVar) throws IOException {
        jsonReader.e();
        k kVar = null;
        while (jsonReader.j()) {
            if (jsonReader.B(f17089a) != 0) {
                jsonReader.C();
                jsonReader.D();
            } else {
                kVar = b(jsonReader, fVar);
            }
        }
        jsonReader.h();
        return kVar == null ? new k((a) null, (a) null, (com.airbnb.lottie.model.animatable.b) null, (com.airbnb.lottie.model.animatable.b) null) : kVar;
    }

    private static k b(JsonReader jsonReader, f fVar) throws IOException {
        jsonReader.e();
        a aVar = null;
        a aVar2 = null;
        com.airbnb.lottie.model.animatable.b bVar = null;
        com.airbnb.lottie.model.animatable.b bVar2 = null;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17090b);
            if (B == 0) {
                aVar = d.c(jsonReader, fVar);
            } else if (B == 1) {
                aVar2 = d.c(jsonReader, fVar);
            } else if (B == 2) {
                bVar = d.e(jsonReader, fVar);
            } else if (B != 3) {
                jsonReader.C();
                jsonReader.D();
            } else {
                bVar2 = d.e(jsonReader, fVar);
            }
        }
        jsonReader.h();
        return new k(aVar, aVar2, bVar, bVar2);
    }
}
