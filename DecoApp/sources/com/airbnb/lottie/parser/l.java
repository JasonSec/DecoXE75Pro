package com.airbnb.lottie.parser;

import android.graphics.Color;
import androidx.annotation.IntRange;
import com.airbnb.lottie.model.content.c;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class l implements k0<c> {

    /* renamed from: a  reason: collision with root package name */
    private int f17113a;

    public l(int i10) {
        this.f17113a = i10;
    }

    private void b(c cVar, List<Float> list) {
        int i10 = this.f17113a * 4;
        if (list.size() > i10) {
            int size = (list.size() - i10) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i11 = 0;
            while (i10 < list.size()) {
                if (i10 % 2 == 0) {
                    dArr[i11] = (double) list.get(i10).floatValue();
                } else {
                    dArr2[i11] = (double) list.get(i10).floatValue();
                    i11++;
                }
                i10++;
            }
            for (int i12 = 0; i12 < cVar.c(); i12++) {
                int i13 = cVar.a()[i12];
                cVar.a()[i12] = Color.argb(c((double) cVar.b()[i12], dArr, dArr2), Color.red(i13), Color.green(i13), Color.blue(i13));
            }
        }
    }

    @IntRange(from = 0, to = 255)
    private int c(double d10, double[] dArr, double[] dArr2) {
        double d11;
        double[] dArr3 = dArr;
        double[] dArr4 = dArr2;
        int i10 = 1;
        while (true) {
            if (i10 >= dArr3.length) {
                d11 = dArr4[dArr4.length - 1];
                break;
            }
            int i11 = i10 - 1;
            double d12 = dArr3[i11];
            double d13 = dArr3[i10];
            if (d13 >= d10) {
                d11 = i.i(dArr4[i11], dArr4[i10], (d10 - d12) / (d13 - d12));
                break;
            }
            i10++;
        }
        return (int) (d11 * 255.0d);
    }

    /* renamed from: d */
    public c a(JsonReader jsonReader, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z10 = jsonReader.z() == JsonReader.Token.BEGIN_ARRAY;
        if (z10) {
            jsonReader.c();
        }
        while (jsonReader.j()) {
            arrayList.add(Float.valueOf((float) jsonReader.m()));
        }
        if (z10) {
            jsonReader.g();
        }
        if (this.f17113a == -1) {
            this.f17113a = arrayList.size() / 4;
        }
        int i10 = this.f17113a;
        float[] fArr = new float[i10];
        int[] iArr = new int[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f17113a * 4; i13++) {
            int i14 = i13 / 4;
            double floatValue = (double) ((Float) arrayList.get(i13)).floatValue();
            int i15 = i13 % 4;
            if (i15 == 0) {
                fArr[i14] = (float) floatValue;
            } else if (i15 == 1) {
                i11 = (int) (floatValue * 255.0d);
            } else if (i15 == 2) {
                i12 = (int) (floatValue * 255.0d);
            } else if (i15 == 3) {
                iArr[i14] = Color.argb(255, i11, i12, (int) (floatValue * 255.0d));
            }
        }
        c cVar = new c(fArr, iArr);
        b(cVar, arrayList);
        return cVar;
    }
}
