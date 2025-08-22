package com.airbnb.lottie.parser;

import android.graphics.Rect;
import androidx.collection.h;
import androidx.collection.m;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.c;
import com.airbnb.lottie.model.g;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.j;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.tpresourceupdate.b;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class t {

    /* renamed from: a  reason: collision with root package name */
    private static final JsonReader.a f17190a = JsonReader.a.a("w", "h", ModuleType.MODULE_TYPE.IP_LOOK_UP, "op", "fr", "v", RtspHeaders.Values.LAYERS, b.f79978o, "fonts", "chars", "markers");

    /* renamed from: b  reason: collision with root package name */
    static JsonReader.a f17191b = JsonReader.a.a("id", RtspHeaders.Values.LAYERS, "w", "h", "p", "u");

    /* renamed from: c  reason: collision with root package name */
    private static final JsonReader.a f17192c = JsonReader.a.a("list");

    /* renamed from: d  reason: collision with root package name */
    private static final JsonReader.a f17193d = JsonReader.a.a("cm", "tm", "dr");

    public static f a(JsonReader jsonReader) throws IOException {
        ArrayList arrayList;
        HashMap hashMap;
        JsonReader jsonReader2 = jsonReader;
        float e10 = j.e();
        h hVar = new h();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        m mVar = new m();
        f fVar = new f();
        jsonReader.e();
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        while (jsonReader.j()) {
            switch (jsonReader2.B(f17190a)) {
                case 0:
                    HashMap hashMap5 = hashMap4;
                    ArrayList arrayList4 = arrayList3;
                    i10 = jsonReader.q();
                    continue;
                case 1:
                    HashMap hashMap6 = hashMap4;
                    ArrayList arrayList5 = arrayList3;
                    i11 = jsonReader.q();
                    continue;
                case 2:
                    HashMap hashMap7 = hashMap4;
                    ArrayList arrayList6 = arrayList3;
                    f10 = (float) jsonReader.m();
                    continue;
                case 3:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f11 = ((float) jsonReader.m()) - 0.01f;
                    break;
                case 4:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f12 = (float) jsonReader.m();
                    break;
                case 5:
                    String[] split = jsonReader.x().split("\\.");
                    if (!j.j(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        fVar.a("Lottie only supports bodymovin >= 4.4.0");
                        break;
                    }
                    break;
                case 6:
                    e(jsonReader2, fVar, arrayList2, hVar);
                    break;
                case 7:
                    b(jsonReader2, fVar, hashMap2, hashMap3);
                    break;
                case 8:
                    d(jsonReader2, hashMap4);
                    break;
                case 9:
                    c(jsonReader2, fVar, mVar);
                    break;
                case 10:
                    f(jsonReader2, fVar, arrayList3);
                    break;
                default:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    jsonReader.C();
                    jsonReader.D();
                    break;
            }
            hashMap = hashMap4;
            arrayList = arrayList3;
            hashMap4 = hashMap;
            arrayList3 = arrayList;
            jsonReader2 = jsonReader;
        }
        ArrayList arrayList7 = arrayList3;
        fVar.u(new Rect(0, 0, (int) (((float) i10) * e10), (int) (((float) i11) * e10)), f10, f11, f12, arrayList2, hVar, hashMap2, hashMap3, mVar, hashMap4, arrayList3);
        return fVar;
    }

    private static void b(JsonReader jsonReader, f fVar, Map<String, List<Layer>> map, Map<String, com.airbnb.lottie.h> map2) throws IOException {
        jsonReader.c();
        while (jsonReader.j()) {
            ArrayList arrayList = new ArrayList();
            h hVar = new h();
            jsonReader.e();
            int i10 = 0;
            int i11 = 0;
            String str = null;
            String str2 = null;
            String str3 = null;
            while (jsonReader.j()) {
                int B = jsonReader.B(f17191b);
                if (B == 0) {
                    str = jsonReader.x();
                } else if (B == 1) {
                    jsonReader.c();
                    while (jsonReader.j()) {
                        Layer b10 = s.b(jsonReader, fVar);
                        hVar.p(b10.b(), b10);
                        arrayList.add(b10);
                    }
                    jsonReader.g();
                } else if (B == 2) {
                    i10 = jsonReader.q();
                } else if (B == 3) {
                    i11 = jsonReader.q();
                } else if (B == 4) {
                    str2 = jsonReader.x();
                } else if (B != 5) {
                    jsonReader.C();
                    jsonReader.D();
                } else {
                    str3 = jsonReader.x();
                }
            }
            jsonReader.h();
            if (str2 != null) {
                com.airbnb.lottie.h hVar2 = new com.airbnb.lottie.h(i10, i11, str, str2, str3);
                map2.put(hVar2.e(), hVar2);
            } else {
                map.put(str, arrayList);
            }
        }
        jsonReader.g();
    }

    private static void c(JsonReader jsonReader, f fVar, m<c> mVar) throws IOException {
        jsonReader.c();
        while (jsonReader.j()) {
            c a10 = j.a(jsonReader, fVar);
            mVar.p(a10.hashCode(), a10);
        }
        jsonReader.g();
    }

    private static void d(JsonReader jsonReader, Map<String, com.airbnb.lottie.model.b> map) throws IOException {
        jsonReader.e();
        while (jsonReader.j()) {
            if (jsonReader.B(f17192c) != 0) {
                jsonReader.C();
                jsonReader.D();
            } else {
                jsonReader.c();
                while (jsonReader.j()) {
                    com.airbnb.lottie.model.b a10 = k.a(jsonReader);
                    map.put(a10.c(), a10);
                }
                jsonReader.g();
            }
        }
        jsonReader.h();
    }

    private static void e(JsonReader jsonReader, f fVar, List<Layer> list, h<Layer> hVar) throws IOException {
        jsonReader.c();
        int i10 = 0;
        while (jsonReader.j()) {
            Layer b10 = s.b(jsonReader, fVar);
            if (b10.d() == Layer.LayerType.IMAGE) {
                i10++;
            }
            list.add(b10);
            hVar.p(b10.b(), b10);
            if (i10 > 4) {
                com.airbnb.lottie.utils.f.e("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.g();
    }

    private static void f(JsonReader jsonReader, f fVar, List<g> list) throws IOException {
        jsonReader.c();
        while (jsonReader.j()) {
            jsonReader.e();
            float f10 = 0.0f;
            String str = null;
            float f11 = 0.0f;
            while (jsonReader.j()) {
                int B = jsonReader.B(f17193d);
                if (B == 0) {
                    str = jsonReader.x();
                } else if (B == 1) {
                    f10 = (float) jsonReader.m();
                } else if (B != 2) {
                    jsonReader.C();
                    jsonReader.D();
                } else {
                    f11 = (float) jsonReader.m();
                }
            }
            jsonReader.h();
            list.add(new g(str, f10, f11));
        }
        jsonReader.g();
    }
}
