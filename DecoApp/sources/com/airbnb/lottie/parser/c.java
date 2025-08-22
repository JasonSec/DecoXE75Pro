package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.d;
import com.airbnb.lottie.model.animatable.e;
import com.airbnb.lottie.model.animatable.g;
import com.airbnb.lottie.model.animatable.i;
import com.airbnb.lottie.model.animatable.l;
import com.airbnb.lottie.model.animatable.m;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.a;
import com.airbnb.lottie.value.k;
import java.io.IOException;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17092a = JsonReader.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* renamed from: b  reason: collision with root package name */
    private static JsonReader.a f17093b = JsonReader.a.a("k");

    private c() {
    }

    private static boolean a(e eVar) {
        return eVar == null || (eVar.c() && ((PointF) eVar.b().get(0).f17229b).equals(0.0f, 0.0f));
    }

    private static boolean b(m<PointF, PointF> mVar) {
        return mVar == null || (!(mVar instanceof i) && mVar.c() && ((PointF) mVar.b().get(0).f17229b).equals(0.0f, 0.0f));
    }

    private static boolean c(b bVar) {
        return bVar == null || (bVar.c() && ((Float) ((a) bVar.b().get(0)).f17229b).floatValue() == 0.0f);
    }

    private static boolean d(g gVar) {
        return gVar == null || (gVar.c() && ((k) ((a) gVar.b().get(0)).f17229b).a(1.0f, 1.0f));
    }

    private static boolean e(b bVar) {
        return bVar == null || (bVar.c() && ((Float) ((a) bVar.b().get(0)).f17229b).floatValue() == 0.0f);
    }

    private static boolean f(b bVar) {
        return bVar == null || (bVar.c() && ((Float) ((a) bVar.b().get(0)).f17229b).floatValue() == 0.0f);
    }

    public static l g(JsonReader jsonReader, f fVar) throws IOException {
        boolean z10;
        JsonReader jsonReader2 = jsonReader;
        f fVar2 = fVar;
        boolean z11 = false;
        boolean z12 = jsonReader.z() == JsonReader.Token.BEGIN_OBJECT;
        if (z12) {
            jsonReader.e();
        }
        b bVar = null;
        e eVar = null;
        m<PointF, PointF> mVar = null;
        g gVar = null;
        b bVar2 = null;
        b bVar3 = null;
        d dVar = null;
        b bVar4 = null;
        b bVar5 = null;
        while (jsonReader.j()) {
            switch (jsonReader2.B(f17092a)) {
                case 0:
                    boolean z13 = z11;
                    jsonReader.e();
                    while (jsonReader.j()) {
                        if (jsonReader2.B(f17093b) != 0) {
                            jsonReader.C();
                            jsonReader.D();
                        } else {
                            eVar = a.a(jsonReader, fVar);
                        }
                    }
                    jsonReader.h();
                    z11 = z13;
                    continue;
                case 1:
                    boolean z14 = z11;
                    mVar = a.b(jsonReader, fVar);
                    continue;
                case 2:
                    boolean z15 = z11;
                    gVar = d.j(jsonReader, fVar);
                    continue;
                case 3:
                    fVar2.a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    dVar = d.h(jsonReader, fVar);
                    continue;
                case 6:
                    bVar4 = d.f(jsonReader2, fVar2, z11);
                    continue;
                case 7:
                    bVar5 = d.f(jsonReader2, fVar2, z11);
                    continue;
                case 8:
                    bVar2 = d.f(jsonReader2, fVar2, z11);
                    continue;
                case 9:
                    bVar3 = d.f(jsonReader2, fVar2, z11);
                    continue;
                default:
                    boolean z16 = z11;
                    jsonReader.C();
                    jsonReader.D();
                    continue;
            }
            b f10 = d.f(jsonReader2, fVar2, z11);
            if (f10.b().isEmpty()) {
                a aVar = r1;
                a aVar2 = new a(fVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(fVar.f()));
                f10.b().add(aVar);
            } else if (((a) f10.b().get(0)).f17229b == null) {
                z10 = false;
                f10.b().set(0, new a(fVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(fVar.f())));
                z11 = z10;
                bVar = f10;
            }
            z10 = false;
            z11 = z10;
            bVar = f10;
        }
        if (z12) {
            jsonReader.h();
        }
        e eVar2 = a(eVar) ? null : eVar;
        m<PointF, PointF> mVar2 = b(mVar) ? null : mVar;
        b bVar6 = c(bVar) ? null : bVar;
        if (d(gVar)) {
            gVar = null;
        }
        return new l(eVar2, mVar2, gVar, bVar6, dVar, bVar4, bVar5, f(bVar2) ? null : bVar2, e(bVar3) ? null : bVar3);
    }
}
