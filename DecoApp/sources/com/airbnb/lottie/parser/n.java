package com.airbnb.lottie.parser;

import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.c;
import com.airbnb.lottie.model.animatable.d;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.content.e;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

class n {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17176a = JsonReader.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b  reason: collision with root package name */
    private static final JsonReader.a f17177b = JsonReader.a.a("p", "k");

    /* renamed from: c  reason: collision with root package name */
    private static final JsonReader.a f17178c = JsonReader.a.a("n", "v");

    private n() {
    }

    static e a(JsonReader jsonReader, f fVar) throws IOException {
        String str;
        JsonReader jsonReader2 = jsonReader;
        f fVar2 = fVar;
        ArrayList arrayList = new ArrayList();
        float f10 = 0.0f;
        String str2 = null;
        GradientType gradientType = null;
        c cVar = null;
        d dVar = null;
        com.airbnb.lottie.model.animatable.f fVar3 = null;
        com.airbnb.lottie.model.animatable.f fVar4 = null;
        b bVar = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        b bVar2 = null;
        boolean z10 = false;
        while (jsonReader.j()) {
            switch (jsonReader2.B(f17176a)) {
                case 0:
                    str2 = jsonReader.x();
                    continue;
                case 1:
                    str = str2;
                    jsonReader.e();
                    int i10 = -1;
                    while (jsonReader.j()) {
                        int B = jsonReader2.B(f17177b);
                        c cVar2 = cVar;
                        if (B == 0) {
                            i10 = jsonReader.q();
                        } else if (B != 1) {
                            jsonReader.C();
                            jsonReader.D();
                        } else {
                            cVar = d.g(jsonReader2, fVar2, i10);
                        }
                        cVar = cVar2;
                    }
                    c cVar3 = cVar;
                    jsonReader.h();
                    break;
                case 2:
                    String str3 = str2;
                    dVar = d.h(jsonReader, fVar);
                    continue;
                case 3:
                    str = str2;
                    gradientType = jsonReader.q() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    String str4 = str2;
                    fVar3 = d.i(jsonReader, fVar);
                    continue;
                case 5:
                    String str5 = str2;
                    fVar4 = d.i(jsonReader, fVar);
                    continue;
                case 6:
                    String str6 = str2;
                    bVar = d.e(jsonReader, fVar);
                    continue;
                case 7:
                    str = str2;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.q() - 1];
                    break;
                case 8:
                    str = str2;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.q() - 1];
                    break;
                case 9:
                    str = str2;
                    f10 = (float) jsonReader.m();
                    break;
                case 10:
                    z10 = jsonReader.l();
                    continue;
                case 11:
                    jsonReader.c();
                    while (jsonReader.j()) {
                        jsonReader.e();
                        String str7 = null;
                        b bVar3 = null;
                        while (jsonReader.j()) {
                            int B2 = jsonReader2.B(f17178c);
                            b bVar4 = bVar2;
                            if (B2 != 0) {
                                if (B2 != 1) {
                                    jsonReader.C();
                                    jsonReader.D();
                                } else {
                                    bVar3 = d.e(jsonReader, fVar);
                                }
                                bVar2 = bVar4;
                            } else {
                                str7 = jsonReader.x();
                            }
                        }
                        b bVar5 = bVar2;
                        jsonReader.h();
                        if (str7.equals("o")) {
                            bVar2 = bVar3;
                        } else {
                            if (str7.equals("d") || str7.equals("g")) {
                                fVar2.w(true);
                                arrayList.add(bVar3);
                            }
                            bVar2 = bVar5;
                        }
                    }
                    b bVar6 = bVar2;
                    jsonReader.g();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    bVar2 = bVar6;
                    continue;
                default:
                    String str8 = str2;
                    jsonReader.C();
                    jsonReader.D();
                    continue;
            }
            str2 = str;
        }
        return new e(str2, gradientType, cVar, dVar, fVar3, fVar4, bVar, lineCapType, lineJoinType, f10, arrayList, bVar2, z10);
    }
}
