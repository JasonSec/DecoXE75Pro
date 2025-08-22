package com.airbnb.lottie.parser;

import android.graphics.Rect;
import androidx.collection.h;
import androidx.collection.m;
import com.airbnb.lottie.f;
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

public class u {

    /* renamed from: a  reason: collision with root package name */
    static JsonReader.a f17194a = JsonReader.a.a("w", "h", ModuleType.MODULE_TYPE.IP_LOOK_UP, "op", "fr", "v", RtspHeaders.Values.LAYERS, b.f79978o, "fonts", "chars", "markers");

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
            switch (jsonReader2.B(f17194a)) {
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
                    }
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    break;
                case 6:
                    b(jsonReader2, fVar, arrayList2, hVar);
                    break;
            }
            hashMap = hashMap4;
            arrayList = arrayList3;
            jsonReader.D();
            hashMap4 = hashMap;
            arrayList3 = arrayList;
            jsonReader2 = jsonReader;
        }
        ArrayList arrayList7 = arrayList3;
        fVar.u(new Rect(0, 0, (int) (((float) i10) * e10), (int) (((float) i11) * e10)), f10, f11, f12, arrayList2, hVar, hashMap2, hashMap3, mVar, hashMap4, arrayList3);
        return fVar;
    }

    private static void b(JsonReader jsonReader, f fVar, List<Layer> list, h<Layer> hVar) throws IOException {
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
}
