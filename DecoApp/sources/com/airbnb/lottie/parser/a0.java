package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.m;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class a0 {

    /* renamed from: a  reason: collision with root package name */
    private static final JsonReader.a f17088a = JsonReader.a.a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd");

    private a0() {
    }

    static PolystarShape a(JsonReader jsonReader, f fVar) throws IOException {
        String str = null;
        PolystarShape.Type type = null;
        b bVar = null;
        m<PointF, PointF> mVar = null;
        b bVar2 = null;
        b bVar3 = null;
        b bVar4 = null;
        b bVar5 = null;
        b bVar6 = null;
        boolean z10 = false;
        while (jsonReader.j()) {
            switch (jsonReader.B(f17088a)) {
                case 0:
                    str = jsonReader.x();
                    break;
                case 1:
                    type = PolystarShape.Type.forValue(jsonReader.q());
                    break;
                case 2:
                    bVar = d.f(jsonReader, fVar, false);
                    break;
                case 3:
                    mVar = a.b(jsonReader, fVar);
                    break;
                case 4:
                    bVar2 = d.f(jsonReader, fVar, false);
                    break;
                case 5:
                    bVar4 = d.e(jsonReader, fVar);
                    break;
                case 6:
                    bVar6 = d.f(jsonReader, fVar, false);
                    break;
                case 7:
                    bVar3 = d.e(jsonReader, fVar);
                    break;
                case 8:
                    bVar5 = d.f(jsonReader, fVar, false);
                    break;
                case 9:
                    z10 = jsonReader.l();
                    break;
                default:
                    jsonReader.C();
                    jsonReader.D();
                    break;
            }
        }
        return new PolystarShape(str, type, bVar, mVar, bVar2, bVar3, bVar4, bVar5, bVar6, z10);
    }
}
