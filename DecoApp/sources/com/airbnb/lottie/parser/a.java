package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.e;
import com.airbnb.lottie.model.animatable.i;
import com.airbnb.lottie.model.animatable.m;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.j;
import java.io.IOException;
import java.util.ArrayList;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17087a = JsonReader.a.a("k", "x", "y");

    private a() {
    }

    public static e a(JsonReader jsonReader, f fVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.z() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.c();
            while (jsonReader.j()) {
                arrayList.add(x.a(jsonReader, fVar));
            }
            jsonReader.g();
            r.b(arrayList);
        } else {
            arrayList.add(new com.airbnb.lottie.value.a(p.e(jsonReader, j.e())));
        }
        return new e(arrayList);
    }

    static m<PointF, PointF> b(JsonReader jsonReader, f fVar) throws IOException {
        jsonReader.e();
        e eVar = null;
        b bVar = null;
        boolean z10 = false;
        b bVar2 = null;
        while (jsonReader.z() != JsonReader.Token.END_OBJECT) {
            int B = jsonReader.B(f17087a);
            if (B != 0) {
                if (B != 1) {
                    if (B != 2) {
                        jsonReader.C();
                        jsonReader.D();
                    } else if (jsonReader.z() != JsonReader.Token.STRING) {
                        bVar = d.e(jsonReader, fVar);
                    }
                } else if (jsonReader.z() != JsonReader.Token.STRING) {
                    bVar2 = d.e(jsonReader, fVar);
                }
                jsonReader.D();
                z10 = true;
            } else {
                eVar = a(jsonReader, fVar);
            }
        }
        jsonReader.h();
        if (z10) {
            fVar.a("Lottie doesn't support expressions.");
        }
        return eVar != null ? eVar : new i(bVar2, bVar);
    }
}
