package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.b;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class k {

    /* renamed from: a  reason: collision with root package name */
    private static final JsonReader.a f17112a = JsonReader.a.a("fFamily", "fName", "fStyle", "ascent");

    private k() {
    }

    static b a(JsonReader jsonReader) throws IOException {
        jsonReader.e();
        String str = null;
        String str2 = null;
        float f10 = 0.0f;
        String str3 = null;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17112a);
            if (B == 0) {
                str = jsonReader.x();
            } else if (B == 1) {
                str3 = jsonReader.x();
            } else if (B == 2) {
                str2 = jsonReader.x();
            } else if (B != 3) {
                jsonReader.C();
                jsonReader.D();
            } else {
                f10 = (float) jsonReader.m();
            }
        }
        jsonReader.h();
        return new b(str, str3, str2, f10);
    }
}
