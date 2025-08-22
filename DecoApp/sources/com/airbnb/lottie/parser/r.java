package com.airbnb.lottie.parser;

import com.airbnb.lottie.animation.keyframe.h;
import com.airbnb.lottie.f;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class r {

    /* renamed from: a  reason: collision with root package name */
    static JsonReader.a f17186a = JsonReader.a.a("k");

    private r() {
    }

    static <T> List<a<T>> a(JsonReader jsonReader, f fVar, float f10, k0<T> k0Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.z() == JsonReader.Token.STRING) {
            fVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.e();
        while (jsonReader.j()) {
            if (jsonReader.B(f17186a) != 0) {
                jsonReader.D();
            } else if (jsonReader.z() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.c();
                if (jsonReader.z() == JsonReader.Token.NUMBER) {
                    arrayList.add(q.b(jsonReader, fVar, f10, k0Var, false));
                } else {
                    while (jsonReader.j()) {
                        arrayList.add(q.b(jsonReader, fVar, f10, k0Var, true));
                    }
                }
                jsonReader.g();
            } else {
                arrayList.add(q.b(jsonReader, fVar, f10, k0Var, false));
            }
        }
        jsonReader.h();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends a<T>> list) {
        int i10;
        T t10;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            a aVar = (a) list.get(i11);
            i11++;
            a aVar2 = (a) list.get(i11);
            aVar.f17233f = Float.valueOf(aVar2.f17232e);
            if (aVar.f17230c == null && (t10 = aVar2.f17229b) != null) {
                aVar.f17230c = t10;
                if (aVar instanceof h) {
                    ((h) aVar).i();
                }
            }
        }
        a aVar3 = (a) list.get(i10);
        if ((aVar3.f17229b == null || aVar3.f17230c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
