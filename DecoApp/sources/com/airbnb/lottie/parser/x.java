package com.airbnb.lottie.parser;

import com.airbnb.lottie.animation.keyframe.h;
import com.airbnb.lottie.f;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.j;
import java.io.IOException;

class x {
    private x() {
    }

    static h a(JsonReader jsonReader, f fVar) throws IOException {
        return new h(fVar, q.b(jsonReader, fVar, j.e(), y.f17196a, jsonReader.z() == JsonReader.Token.BEGIN_OBJECT));
    }
}
