package com.airbnb.lottie.parser;

import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.a;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.d;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

class i0 {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17107a = JsonReader.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b  reason: collision with root package name */
    private static final JsonReader.a f17108b = JsonReader.a.a("n", "v");

    private i0() {
    }

    static ShapeStroke a(JsonReader jsonReader, f fVar) throws IOException {
        JsonReader jsonReader2 = jsonReader;
        ArrayList arrayList = new ArrayList();
        float f10 = 0.0f;
        boolean z10 = false;
        String str = null;
        b bVar = null;
        a aVar = null;
        d dVar = null;
        b bVar2 = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        while (jsonReader.j()) {
            switch (jsonReader2.B(f17107a)) {
                case 0:
                    f fVar2 = fVar;
                    str = jsonReader.x();
                    break;
                case 1:
                    f fVar3 = fVar;
                    aVar = d.c(jsonReader, fVar);
                    break;
                case 2:
                    f fVar4 = fVar;
                    bVar2 = d.e(jsonReader, fVar);
                    break;
                case 3:
                    f fVar5 = fVar;
                    dVar = d.h(jsonReader, fVar);
                    break;
                case 4:
                    f fVar6 = fVar;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.q() - 1];
                    break;
                case 5:
                    f fVar7 = fVar;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.q() - 1];
                    break;
                case 6:
                    f fVar8 = fVar;
                    f10 = (float) jsonReader.m();
                    break;
                case 7:
                    f fVar9 = fVar;
                    z10 = jsonReader.l();
                    break;
                case 8:
                    jsonReader.c();
                    while (jsonReader.j()) {
                        jsonReader.e();
                        String str2 = null;
                        b bVar3 = null;
                        while (jsonReader.j()) {
                            int B = jsonReader2.B(f17108b);
                            if (B == 0) {
                                str2 = jsonReader.x();
                            } else if (B != 1) {
                                jsonReader.C();
                                jsonReader.D();
                            } else {
                                bVar3 = d.e(jsonReader, fVar);
                            }
                        }
                        jsonReader.h();
                        str2.hashCode();
                        char c10 = 65535;
                        switch (str2.hashCode()) {
                            case 100:
                                if (str2.equals("d")) {
                                    c10 = 0;
                                    break;
                                }
                                break;
                            case 103:
                                if (str2.equals("g")) {
                                    c10 = 1;
                                    break;
                                }
                                break;
                            case 111:
                                if (str2.equals("o")) {
                                    c10 = 2;
                                    break;
                                }
                                break;
                        }
                        f fVar10 = fVar;
                        switch (c10) {
                            case 0:
                            case 1:
                                fVar10.w(true);
                                arrayList.add(bVar3);
                                break;
                            case 2:
                                bVar = bVar3;
                                break;
                        }
                    }
                    f fVar11 = fVar;
                    jsonReader.g();
                    if (arrayList.size() != 1) {
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    f fVar12 = fVar;
                    jsonReader.D();
                    break;
            }
        }
        return new ShapeStroke(str, bVar, arrayList, aVar, dVar, bVar2, lineCapType, lineJoinType, f10, z10);
    }
}
