package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;

class g {

    /* renamed from: a  reason: collision with root package name */
    private static JsonReader.a f17101a = JsonReader.a.a("ty", "d");

    private g() {
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b6, code lost:
        if (r2.equals("gf") == false) goto L_0x0034;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.airbnb.lottie.model.content.b a(com.airbnb.lottie.parser.moshi.JsonReader r7, com.airbnb.lottie.f r8) throws java.io.IOException {
        /*
            r7.e()
            r0 = 2
            r1 = r0
        L_0x0005:
            boolean r2 = r7.j()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0028
            com.airbnb.lottie.parser.moshi.JsonReader$a r2 = f17101a
            int r2 = r7.B(r2)
            if (r2 == 0) goto L_0x0023
            if (r2 == r3) goto L_0x001e
            r7.C()
            r7.D()
            goto L_0x0005
        L_0x001e:
            int r1 = r7.q()
            goto L_0x0005
        L_0x0023:
            java.lang.String r2 = r7.x()
            goto L_0x0029
        L_0x0028:
            r2 = r4
        L_0x0029:
            if (r2 != 0) goto L_0x002c
            return r4
        L_0x002c:
            int r5 = r2.hashCode()
            r6 = -1
            switch(r5) {
                case 3239: goto L_0x00c6;
                case 3270: goto L_0x00ba;
                case 3295: goto L_0x00b0;
                case 3307: goto L_0x00a5;
                case 3308: goto L_0x009a;
                case 3488: goto L_0x008f;
                case 3633: goto L_0x0084;
                case 3646: goto L_0x0079;
                case 3669: goto L_0x006d;
                case 3679: goto L_0x0060;
                case 3681: goto L_0x0053;
                case 3705: goto L_0x0045;
                case 3710: goto L_0x0037;
                default: goto L_0x0034;
            }
        L_0x0034:
            r0 = r6
            goto L_0x00d1
        L_0x0037:
            java.lang.String r0 = "tr"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0041
            goto L_0x0034
        L_0x0041:
            r0 = 12
            goto L_0x00d1
        L_0x0045:
            java.lang.String r0 = "tm"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x004f
            goto L_0x0034
        L_0x004f:
            r0 = 11
            goto L_0x00d1
        L_0x0053:
            java.lang.String r0 = "st"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x005c
            goto L_0x0034
        L_0x005c:
            r0 = 10
            goto L_0x00d1
        L_0x0060:
            java.lang.String r0 = "sr"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0069
            goto L_0x0034
        L_0x0069:
            r0 = 9
            goto L_0x00d1
        L_0x006d:
            java.lang.String r0 = "sh"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0076
            goto L_0x0034
        L_0x0076:
            r0 = 8
            goto L_0x00d1
        L_0x0079:
            java.lang.String r0 = "rp"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0082
            goto L_0x0034
        L_0x0082:
            r0 = 7
            goto L_0x00d1
        L_0x0084:
            java.lang.String r0 = "rc"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x008d
            goto L_0x0034
        L_0x008d:
            r0 = 6
            goto L_0x00d1
        L_0x008f:
            java.lang.String r0 = "mm"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0098
            goto L_0x0034
        L_0x0098:
            r0 = 5
            goto L_0x00d1
        L_0x009a:
            java.lang.String r0 = "gs"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00a3
            goto L_0x0034
        L_0x00a3:
            r0 = 4
            goto L_0x00d1
        L_0x00a5:
            java.lang.String r0 = "gr"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00ae
            goto L_0x0034
        L_0x00ae:
            r0 = 3
            goto L_0x00d1
        L_0x00b0:
            java.lang.String r3 = "gf"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x00d1
            goto L_0x0034
        L_0x00ba:
            java.lang.String r0 = "fl"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00c4
            goto L_0x0034
        L_0x00c4:
            r0 = r3
            goto L_0x00d1
        L_0x00c6:
            java.lang.String r0 = "el"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00d0
            goto L_0x0034
        L_0x00d0:
            r0 = 0
        L_0x00d1:
            switch(r0) {
                case 0: goto L_0x012a;
                case 1: goto L_0x0125;
                case 2: goto L_0x0120;
                case 3: goto L_0x011b;
                case 4: goto L_0x0116;
                case 5: goto L_0x010c;
                case 6: goto L_0x0107;
                case 7: goto L_0x0102;
                case 8: goto L_0x00fd;
                case 9: goto L_0x00f8;
                case 10: goto L_0x00f3;
                case 11: goto L_0x00ee;
                case 12: goto L_0x00e9;
                default: goto L_0x00d4;
            }
        L_0x00d4:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "Unknown shape type "
            r8.append(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            com.airbnb.lottie.utils.f.e(r8)
            goto L_0x012e
        L_0x00e9:
            com.airbnb.lottie.model.animatable.l r4 = com.airbnb.lottie.parser.c.g(r7, r8)
            goto L_0x012e
        L_0x00ee:
            com.airbnb.lottie.model.content.ShapeTrimPath r4 = com.airbnb.lottie.parser.j0.a(r7, r8)
            goto L_0x012e
        L_0x00f3:
            com.airbnb.lottie.model.content.ShapeStroke r4 = com.airbnb.lottie.parser.i0.a(r7, r8)
            goto L_0x012e
        L_0x00f8:
            com.airbnb.lottie.model.content.PolystarShape r4 = com.airbnb.lottie.parser.a0.a(r7, r8)
            goto L_0x012e
        L_0x00fd:
            com.airbnb.lottie.model.content.k r4 = com.airbnb.lottie.parser.h0.a(r7, r8)
            goto L_0x012e
        L_0x0102:
            com.airbnb.lottie.model.content.g r4 = com.airbnb.lottie.parser.c0.a(r7, r8)
            goto L_0x012e
        L_0x0107:
            com.airbnb.lottie.model.content.f r4 = com.airbnb.lottie.parser.b0.a(r7, r8)
            goto L_0x012e
        L_0x010c:
            com.airbnb.lottie.model.content.MergePaths r4 = com.airbnb.lottie.parser.w.a(r7)
            java.lang.String r0 = "Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove()."
            r8.a(r0)
            goto L_0x012e
        L_0x0116:
            com.airbnb.lottie.model.content.e r4 = com.airbnb.lottie.parser.n.a(r7, r8)
            goto L_0x012e
        L_0x011b:
            com.airbnb.lottie.model.content.j r4 = com.airbnb.lottie.parser.g0.a(r7, r8)
            goto L_0x012e
        L_0x0120:
            com.airbnb.lottie.model.content.d r4 = com.airbnb.lottie.parser.m.a(r7, r8)
            goto L_0x012e
        L_0x0125:
            com.airbnb.lottie.model.content.i r4 = com.airbnb.lottie.parser.f0.a(r7, r8)
            goto L_0x012e
        L_0x012a:
            com.airbnb.lottie.model.content.a r4 = com.airbnb.lottie.parser.e.a(r7, r8, r1)
        L_0x012e:
            boolean r8 = r7.j()
            if (r8 == 0) goto L_0x0138
            r7.D()
            goto L_0x012e
        L_0x0138:
            r7.h()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.g.a(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.f):com.airbnb.lottie.model.content.b");
    }
}
