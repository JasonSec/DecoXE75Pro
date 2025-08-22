package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.m;
import com.airbnb.lottie.model.content.a;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class e {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17096a = JsonReader.a.a("nm", "p", "s", "hd", "d");

    private e() {
    }

    static a a(JsonReader jsonReader, f fVar, int i10) throws IOException {
        boolean z10 = i10 == 3;
        boolean z11 = false;
        String str = null;
        m<PointF, PointF> mVar = null;
        com.airbnb.lottie.model.animatable.f fVar2 = null;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17096a);
            if (B == 0) {
                str = jsonReader.x();
            } else if (B == 1) {
                mVar = a.b(jsonReader, fVar);
            } else if (B == 2) {
                fVar2 = d.i(jsonReader, fVar);
            } else if (B == 3) {
                z11 = jsonReader.l();
            } else if (B != 4) {
                jsonReader.C();
                jsonReader.D();
            } else {
                z10 = jsonReader.q() == 3;
            }
        }
        return new a(str, mVar, fVar2, z10, z11);
    }
}
