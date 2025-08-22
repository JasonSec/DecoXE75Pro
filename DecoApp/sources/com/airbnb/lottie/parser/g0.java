package com.airbnb.lottie.parser;

import com.airbnb.lottie.f;
import com.airbnb.lottie.model.content.b;
import com.airbnb.lottie.model.content.j;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

class g0 {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17102a = JsonReader.a.a("nm", "hd", "it");

    private g0() {
    }

    static j a(JsonReader jsonReader, f fVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String str = null;
        boolean z10 = false;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17102a);
            if (B == 0) {
                str = jsonReader.x();
            } else if (B == 1) {
                z10 = jsonReader.l();
            } else if (B != 2) {
                jsonReader.D();
            } else {
                jsonReader.c();
                while (jsonReader.j()) {
                    b a10 = g.a(jsonReader, fVar);
                    if (a10 != null) {
                        arrayList.add(a10);
                    }
                }
                jsonReader.g();
            }
        }
        return new j(str, arrayList, z10);
    }
}
