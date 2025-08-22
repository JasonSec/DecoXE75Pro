package com.airbnb.lottie.parser;

import android.graphics.Path;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.c;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.d;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class m {

    /* renamed from: a  reason: collision with root package name */
    private static final JsonReader.a f17114a = JsonReader.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* renamed from: b  reason: collision with root package name */
    private static final JsonReader.a f17115b = JsonReader.a.a("p", "k");

    private m() {
    }

    static d a(JsonReader jsonReader, f fVar) throws IOException {
        Path.FillType fillType = Path.FillType.WINDING;
        String str = null;
        GradientType gradientType = null;
        c cVar = null;
        com.airbnb.lottie.model.animatable.d dVar = null;
        com.airbnb.lottie.model.animatable.f fVar2 = null;
        com.airbnb.lottie.model.animatable.f fVar3 = null;
        boolean z10 = false;
        while (jsonReader.j()) {
            switch (jsonReader.B(f17114a)) {
                case 0:
                    str = jsonReader.x();
                    break;
                case 1:
                    jsonReader.e();
                    int i10 = -1;
                    while (jsonReader.j()) {
                        int B = jsonReader.B(f17115b);
                        if (B == 0) {
                            i10 = jsonReader.q();
                        } else if (B != 1) {
                            jsonReader.C();
                            jsonReader.D();
                        } else {
                            cVar = d.g(jsonReader, fVar, i10);
                        }
                    }
                    jsonReader.h();
                    break;
                case 2:
                    dVar = d.h(jsonReader, fVar);
                    break;
                case 3:
                    gradientType = jsonReader.q() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    fVar2 = d.i(jsonReader, fVar);
                    break;
                case 5:
                    fVar3 = d.i(jsonReader, fVar);
                    break;
                case 6:
                    fillType = jsonReader.q() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    z10 = jsonReader.l();
                    break;
                default:
                    jsonReader.C();
                    jsonReader.D();
                    break;
            }
        }
        return new d(str, gradientType, fillType, cVar, dVar, fVar2, fVar3, (b) null, (b) null, z10);
    }
}
