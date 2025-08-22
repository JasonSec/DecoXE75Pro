package com.airbnb.lottie.parser;

import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class j0 {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17111a = JsonReader.a.a("s", "e", "o", "nm", "m", "hd");

    private j0() {
    }

    static ShapeTrimPath a(JsonReader jsonReader, f fVar) throws IOException {
        String str = null;
        ShapeTrimPath.Type type = null;
        b bVar = null;
        b bVar2 = null;
        b bVar3 = null;
        boolean z10 = false;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17111a);
            if (B == 0) {
                bVar = d.f(jsonReader, fVar, false);
            } else if (B == 1) {
                bVar2 = d.f(jsonReader, fVar, false);
            } else if (B == 2) {
                bVar3 = d.f(jsonReader, fVar, false);
            } else if (B == 3) {
                str = jsonReader.x();
            } else if (B == 4) {
                type = ShapeTrimPath.Type.forId(jsonReader.q());
            } else if (B != 5) {
                jsonReader.D();
            } else {
                z10 = jsonReader.l();
            }
        }
        return new ShapeTrimPath(str, type, bVar, bVar2, bVar3, z10);
    }
}
