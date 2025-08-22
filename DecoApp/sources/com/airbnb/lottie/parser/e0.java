package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.a;
import com.airbnb.lottie.model.content.h;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class e0 implements k0<h> {

    /* renamed from: a  reason: collision with root package name */
    public static final e0 f17097a = new e0();

    /* renamed from: b  reason: collision with root package name */
    private static final JsonReader.a f17098b = JsonReader.a.a("c", "v", "i", "o");

    private e0() {
    }

    /* renamed from: b */
    public h a(JsonReader jsonReader, float f10) throws IOException {
        if (jsonReader.z() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.c();
        }
        jsonReader.e();
        List<PointF> list = null;
        List<PointF> list2 = null;
        List<PointF> list3 = null;
        boolean z10 = false;
        while (jsonReader.j()) {
            int B = jsonReader.B(f17098b);
            if (B == 0) {
                z10 = jsonReader.l();
            } else if (B == 1) {
                list = p.f(jsonReader, f10);
            } else if (B == 2) {
                list2 = p.f(jsonReader, f10);
            } else if (B != 3) {
                jsonReader.C();
                jsonReader.D();
            } else {
                list3 = p.f(jsonReader, f10);
            }
        }
        jsonReader.h();
        if (jsonReader.z() == JsonReader.Token.END_ARRAY) {
            jsonReader.g();
        }
        if (list == null || list2 == null || list3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        } else if (list.isEmpty()) {
            return new h(new PointF(), false, Collections.emptyList());
        } else {
            int size = list.size();
            PointF pointF = list.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 1; i10 < size; i10++) {
                PointF pointF2 = list.get(i10);
                int i11 = i10 - 1;
                arrayList.add(new a(i.a(list.get(i11), list3.get(i11)), i.a(pointF2, list2.get(i10)), pointF2));
            }
            if (z10) {
                PointF pointF3 = list.get(0);
                int i12 = size - 1;
                arrayList.add(new a(i.a(list.get(i12), list3.get(i12)), i.a(pointF3, list2.get(0)), pointF3));
            }
            return new h(pointF, z10, arrayList);
        }
    }
}
