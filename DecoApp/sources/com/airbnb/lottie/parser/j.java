package com.airbnb.lottie.parser;

import com.airbnb.lottie.f;
import com.airbnb.lottie.model.c;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

class j {

    /* renamed from: a  reason: collision with root package name */
    private static final JsonReader.a f17109a = JsonReader.a.a("ch", "size", "w", "style", "fFamily", "data");

    /* renamed from: b  reason: collision with root package name */
    private static final JsonReader.a f17110b = JsonReader.a.a("shapes");

    private j() {
    }

    static c a(JsonReader jsonReader, f fVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.e();
        double d10 = 0.0d;
        String str = null;
        String str2 = null;
        char c10 = 0;
        double d11 = 0.0d;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17109a);
            if (B == 0) {
                c10 = jsonReader.x().charAt(0);
            } else if (B == 1) {
                d11 = jsonReader.m();
            } else if (B == 2) {
                d10 = jsonReader.m();
            } else if (B == 3) {
                str = jsonReader.x();
            } else if (B == 4) {
                str2 = jsonReader.x();
            } else if (B != 5) {
                jsonReader.C();
                jsonReader.D();
            } else {
                jsonReader.e();
                while (jsonReader.j()) {
                    if (jsonReader.B(f17110b) != 0) {
                        jsonReader.C();
                        jsonReader.D();
                    } else {
                        jsonReader.c();
                        while (jsonReader.j()) {
                            arrayList.add((com.airbnb.lottie.model.content.j) g.a(jsonReader, fVar));
                        }
                        jsonReader.g();
                    }
                }
                jsonReader.h();
            }
        }
        jsonReader.h();
        return new c(arrayList, c10, d11, d10, str, str2);
    }
}
