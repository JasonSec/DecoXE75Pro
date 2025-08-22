package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.j;
import com.airbnb.lottie.model.animatable.k;
import com.airbnb.lottie.model.animatable.l;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.a;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class s {

    /* renamed from: a  reason: collision with root package name */
    private static final JsonReader.a f17187a = JsonReader.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", ModuleType.MODULE_TYPE.IP_LOOK_UP, "op", "tm", "cl", "hd");

    /* renamed from: b  reason: collision with root package name */
    private static final JsonReader.a f17188b = JsonReader.a.a("d", "a");

    /* renamed from: c  reason: collision with root package name */
    private static final JsonReader.a f17189c = JsonReader.a.a("nm");

    private s() {
    }

    public static Layer a(f fVar) {
        Rect b10 = fVar.b();
        List emptyList = Collections.emptyList();
        Layer.LayerType layerType = Layer.LayerType.PRE_COMP;
        List emptyList2 = Collections.emptyList();
        l lVar = r12;
        l lVar2 = new l();
        return new Layer(emptyList, fVar, "__container", -1, layerType, -1, (String) null, emptyList2, lVar, 0, 0, 0, 0.0f, 0.0f, b10.width(), b10.height(), (j) null, (k) null, Collections.emptyList(), Layer.MatteType.NONE, (b) null, false);
    }

    public static Layer b(JsonReader jsonReader, f fVar) throws IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        float f10;
        JsonReader jsonReader2 = jsonReader;
        f fVar2 = fVar;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        jsonReader.e();
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        Layer.MatteType matteType2 = matteType;
        String str = null;
        l lVar = null;
        j jVar = null;
        k kVar = null;
        b bVar = null;
        long j10 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z10 = false;
        float f11 = 1.0f;
        long j11 = -1;
        float f12 = 0.0f;
        float f13 = 0.0f;
        String str2 = "UNSET";
        String str3 = null;
        Layer.LayerType layerType = null;
        float f14 = 0.0f;
        while (jsonReader.j()) {
            switch (jsonReader2.B(f17187a)) {
                case 0:
                    str2 = jsonReader.x();
                    continue;
                case 1:
                    j10 = (long) jsonReader.q();
                    continue;
                case 2:
                    str = jsonReader.x();
                    continue;
                case 3:
                    int q10 = jsonReader.q();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (q10 < layerType.ordinal()) {
                        layerType = Layer.LayerType.values()[q10];
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    j11 = (long) jsonReader.q();
                    continue;
                case 5:
                    i10 = (int) (((float) jsonReader.q()) * com.airbnb.lottie.utils.j.e());
                    continue;
                case 6:
                    i11 = (int) (((float) jsonReader.q()) * com.airbnb.lottie.utils.j.e());
                    continue;
                case 7:
                    i12 = Color.parseColor(jsonReader.x());
                    continue;
                case 8:
                    lVar = c.g(jsonReader, fVar);
                    continue;
                case 9:
                    matteType2 = Layer.MatteType.values()[jsonReader.q()];
                    fVar2.t(1);
                    continue;
                case 10:
                    jsonReader.c();
                    while (jsonReader.j()) {
                        arrayList3.add(v.a(jsonReader, fVar));
                    }
                    fVar2.t(arrayList3.size());
                    break;
                case 11:
                    jsonReader.c();
                    while (jsonReader.j()) {
                        com.airbnb.lottie.model.content.b a10 = g.a(jsonReader, fVar);
                        if (a10 != null) {
                            arrayList4.add(a10);
                        }
                    }
                    break;
                case 12:
                    jsonReader.e();
                    while (jsonReader.j()) {
                        int B = jsonReader2.B(f17188b);
                        if (B == 0) {
                            jVar = d.d(jsonReader, fVar);
                        } else if (B != 1) {
                            jsonReader.C();
                            jsonReader.D();
                        } else {
                            jsonReader.c();
                            if (jsonReader.j()) {
                                kVar = b.a(jsonReader, fVar);
                            }
                            while (jsonReader.j()) {
                                jsonReader.D();
                            }
                            jsonReader.g();
                        }
                    }
                    jsonReader.h();
                    continue;
                case 13:
                    jsonReader.c();
                    ArrayList arrayList5 = new ArrayList();
                    while (jsonReader.j()) {
                        jsonReader.e();
                        while (jsonReader.j()) {
                            if (jsonReader2.B(f17189c) != 0) {
                                jsonReader.C();
                                jsonReader.D();
                            } else {
                                arrayList5.add(jsonReader.x());
                            }
                        }
                        jsonReader.h();
                    }
                    jsonReader.g();
                    fVar2.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    continue;
                case 14:
                    f11 = (float) jsonReader.m();
                    continue;
                case 15:
                    f13 = (float) jsonReader.m();
                    continue;
                case 16:
                    i13 = (int) (((float) jsonReader.q()) * com.airbnb.lottie.utils.j.e());
                    continue;
                case 17:
                    i14 = (int) (((float) jsonReader.q()) * com.airbnb.lottie.utils.j.e());
                    continue;
                case 18:
                    f12 = (float) jsonReader.m();
                    continue;
                case 19:
                    f14 = (float) jsonReader.m();
                    continue;
                case 20:
                    bVar = d.f(jsonReader2, fVar2, false);
                    continue;
                case 21:
                    str3 = jsonReader.x();
                    continue;
                case 22:
                    z10 = jsonReader.l();
                    continue;
                default:
                    jsonReader.C();
                    jsonReader.D();
                    continue;
            }
            jsonReader.g();
        }
        jsonReader.h();
        float f15 = f12 / f11;
        float f16 = f14 / f11;
        ArrayList arrayList6 = new ArrayList();
        if (f15 > 0.0f) {
            a aVar = r0;
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            a aVar2 = new a(fVar, valueOf2, valueOf2, (Interpolator) null, 0.0f, Float.valueOf(f15));
            arrayList2.add(aVar);
            f10 = 0.0f;
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            f10 = 0.0f;
        }
        if (f16 <= f10) {
            f16 = fVar.f();
        }
        f fVar3 = fVar;
        arrayList2.add(new a(fVar3, valueOf, valueOf, (Interpolator) null, f15, Float.valueOf(f16)));
        arrayList2.add(new a(fVar3, valueOf2, valueOf2, (Interpolator) null, f16, Float.valueOf(Float.MAX_VALUE)));
        if (str2.endsWith(".ai") || "ai".equals(str3)) {
            fVar2.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList4, fVar, str2, j10, layerType, j11, str, arrayList, lVar, i10, i11, i12, f11, f13, i13, i14, jVar, kVar, arrayList2, matteType2, bVar, z10);
    }
}
