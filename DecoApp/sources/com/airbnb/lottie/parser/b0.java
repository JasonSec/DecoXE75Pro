package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.m;
import com.airbnb.lottie.model.content.f;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class b0 {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17091a = JsonReader.a.a("nm", "p", "s", "r", "hd");

    private b0() {
    }

    static f a(JsonReader jsonReader, com.airbnb.lottie.f fVar) throws IOException {
        String str = null;
        m<PointF, PointF> mVar = null;
        com.airbnb.lottie.model.animatable.f fVar2 = null;
        b bVar = null;
        boolean z10 = false;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17091a);
            if (B == 0) {
                str = jsonReader.x();
            } else if (B == 1) {
                mVar = a.b(jsonReader, fVar);
            } else if (B == 2) {
                fVar2 = d.i(jsonReader, fVar);
            } else if (B == 3) {
                bVar = d.e(jsonReader, fVar);
            } else if (B != 4) {
                jsonReader.D();
            } else {
                z10 = jsonReader.l();
            }
        }
        return new f(str, mVar, fVar2, bVar, z10);
    }
}
