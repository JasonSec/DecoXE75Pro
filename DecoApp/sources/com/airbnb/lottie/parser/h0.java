package com.airbnb.lottie.parser;

import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.h;
import com.airbnb.lottie.model.content.k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class h0 {

    /* renamed from: a  reason: collision with root package name */
    static JsonReader.a f17105a = JsonReader.a.a("nm", "ind", "ks", "hd");

    private h0() {
    }

    static k a(JsonReader jsonReader, f fVar) throws IOException {
        String str = null;
        int i10 = 0;
        boolean z10 = false;
        h hVar = null;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17105a);
            if (B == 0) {
                str = jsonReader.x();
            } else if (B == 1) {
                i10 = jsonReader.q();
            } else if (B == 2) {
                hVar = d.k(jsonReader, fVar);
            } else if (B != 3) {
                jsonReader.D();
            } else {
                z10 = jsonReader.l();
            }
        }
        return new k(str, i10, hVar, z10);
    }
}
