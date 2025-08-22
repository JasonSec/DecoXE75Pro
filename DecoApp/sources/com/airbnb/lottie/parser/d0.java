package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.k;
import java.io.IOException;

public class d0 implements k0<k> {

    /* renamed from: a  reason: collision with root package name */
    public static final d0 f17095a = new d0();

    private d0() {
    }

    /* renamed from: b */
    public k a(JsonReader jsonReader, float f10) throws IOException {
        boolean z10 = jsonReader.z() == JsonReader.Token.BEGIN_ARRAY;
        if (z10) {
            jsonReader.c();
        }
        float m10 = (float) jsonReader.m();
        float m11 = (float) jsonReader.m();
        while (jsonReader.j()) {
            jsonReader.D();
        }
        if (z10) {
            jsonReader.g();
        }
        return new k((m10 / 100.0f) * f10, (m11 / 100.0f) * f10);
    }
}
