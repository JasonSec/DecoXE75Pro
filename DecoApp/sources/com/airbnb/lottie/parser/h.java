package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import java.io.IOException;

public class h implements k0<DocumentData> {

    /* renamed from: a  reason: collision with root package name */
    public static final h f17103a = new h();

    /* renamed from: b  reason: collision with root package name */
    private static final JsonReader.a f17104b = JsonReader.a.a("t", "f", "s", j.f75279a, "tr", "lh", "ls", "fc", "sc", "sw", "of");

    private h() {
    }

    /* renamed from: b */
    public DocumentData a(JsonReader jsonReader, float f10) throws IOException {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.e();
        DocumentData.Justification justification2 = justification;
        String str = null;
        String str2 = null;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z10 = true;
        while (jsonReader.j()) {
            switch (jsonReader.B(f17104b)) {
                case 0:
                    str = jsonReader.x();
                    break;
                case 1:
                    str2 = jsonReader.x();
                    break;
                case 2:
                    f11 = (float) jsonReader.m();
                    break;
                case 3:
                    int q10 = jsonReader.q();
                    justification2 = DocumentData.Justification.CENTER;
                    if (q10 <= justification2.ordinal() && q10 >= 0) {
                        justification2 = DocumentData.Justification.values()[q10];
                        break;
                    }
                case 4:
                    i10 = jsonReader.q();
                    break;
                case 5:
                    f12 = (float) jsonReader.m();
                    break;
                case 6:
                    f13 = (float) jsonReader.m();
                    break;
                case 7:
                    i11 = p.d(jsonReader);
                    break;
                case 8:
                    i12 = p.d(jsonReader);
                    break;
                case 9:
                    f14 = (float) jsonReader.m();
                    break;
                case 10:
                    z10 = jsonReader.l();
                    break;
                default:
                    jsonReader.C();
                    jsonReader.D();
                    break;
            }
        }
        JsonReader jsonReader2 = jsonReader;
        jsonReader.h();
        return new DocumentData(str, str2, f11, justification2, i10, f12, f13, i11, i12, f14, z10);
    }
}
