package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class w {

    /* renamed from: a  reason: collision with root package name */
    private static final JsonReader.a f17195a = JsonReader.a.a("nm", "mm", "hd");

    private w() {
    }

    static MergePaths a(JsonReader jsonReader) throws IOException {
        String str = null;
        boolean z10 = false;
        MergePaths.MergePathsMode mergePathsMode = null;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17195a);
            if (B == 0) {
                str = jsonReader.x();
            } else if (B == 1) {
                mergePathsMode = MergePaths.MergePathsMode.forId(jsonReader.q());
            } else if (B != 2) {
                jsonReader.C();
                jsonReader.D();
            } else {
                z10 = jsonReader.l();
            }
        }
        return new MergePaths(str, mergePathsMode, z10);
    }
}
