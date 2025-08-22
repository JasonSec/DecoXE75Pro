package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class z implements k0<PointF> {

    /* renamed from: a  reason: collision with root package name */
    public static final z f17197a = new z();

    private z() {
    }

    /* renamed from: b */
    public PointF a(JsonReader jsonReader, float f10) throws IOException {
        JsonReader.Token z10 = jsonReader.z();
        if (z10 == JsonReader.Token.BEGIN_ARRAY) {
            return p.e(jsonReader, f10);
        }
        if (z10 == JsonReader.Token.BEGIN_OBJECT) {
            return p.e(jsonReader, f10);
        }
        if (z10 == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.m()) * f10, ((float) jsonReader.m()) * f10);
            while (jsonReader.j()) {
                jsonReader.D();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + z10);
    }
}
