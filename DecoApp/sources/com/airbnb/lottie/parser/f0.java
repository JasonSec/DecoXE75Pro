package com.airbnb.lottie.parser;

import android.graphics.Path;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.a;
import com.airbnb.lottie.model.animatable.d;
import com.airbnb.lottie.model.content.i;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class f0 {

    /* renamed from: a  reason: collision with root package name */
    private static final JsonReader.a f17100a = JsonReader.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    private f0() {
    }

    static i a(JsonReader jsonReader, f fVar) throws IOException {
        String str = null;
        a aVar = null;
        d dVar = null;
        boolean z10 = false;
        boolean z11 = false;
        int i10 = 1;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17100a);
            if (B == 0) {
                str = jsonReader.x();
            } else if (B == 1) {
                aVar = d.c(jsonReader, fVar);
            } else if (B == 2) {
                dVar = d.h(jsonReader, fVar);
            } else if (B == 3) {
                z10 = jsonReader.l();
            } else if (B == 4) {
                i10 = jsonReader.q();
            } else if (B != 5) {
                jsonReader.C();
                jsonReader.D();
            } else {
                z11 = jsonReader.l();
            }
        }
        return new i(str, z10, i10 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVar, dVar, z11);
    }
}
