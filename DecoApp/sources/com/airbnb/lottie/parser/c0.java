package com.airbnb.lottie.parser;

import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.l;
import com.airbnb.lottie.model.content.g;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class c0 {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17094a = JsonReader.a.a("nm", "c", "o", "tr", "hd");

    private c0() {
    }

    static g a(JsonReader jsonReader, f fVar) throws IOException {
        String str = null;
        b bVar = null;
        b bVar2 = null;
        l lVar = null;
        boolean z10 = false;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17094a);
            if (B == 0) {
                str = jsonReader.x();
            } else if (B == 1) {
                bVar = d.f(jsonReader, fVar, false);
            } else if (B == 2) {
                bVar2 = d.f(jsonReader, fVar, false);
            } else if (B == 3) {
                lVar = c.g(jsonReader, fVar);
            } else if (B != 4) {
                jsonReader.D();
            } else {
                z10 = jsonReader.l();
            }
        }
        return new g(str, bVar, bVar2, lVar, z10);
    }
}
