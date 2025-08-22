package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class i implements k0<Float> {

    /* renamed from: a  reason: collision with root package name */
    public static final i f17106a = new i();

    private i() {
    }

    /* renamed from: b */
    public Float a(JsonReader jsonReader, float f10) throws IOException {
        return Float.valueOf(p.g(jsonReader) * f10);
    }
}
