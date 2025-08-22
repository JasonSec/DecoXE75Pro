package androidx.constraintlayout.core.motion.utils;

public interface v {

    /* renamed from: a  reason: collision with root package name */
    public static final String f6116a = "CUSTOM";

    /* renamed from: b  reason: collision with root package name */
    public static final int f6117b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f6118c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f6119d = 4;

    /* renamed from: e  reason: collision with root package name */
    public static final int f6120e = 8;

    /* renamed from: f  reason: collision with root package name */
    public static final int f6121f = 100;

    /* renamed from: g  reason: collision with root package name */
    public static final int f6122g = 101;

    public interface a {
        public static final String A = "rotationX";
        public static final String B = "rotationY";
        public static final String C = "rotationZ";
        public static final String D = "scaleX";
        public static final String E = "scaleY";
        public static final String F = "pivotX";
        public static final String G = "pivotY";
        public static final String H = "progress";
        public static final String I = "pathRotate";
        public static final String J = "easing";
        public static final String K = "CUSTOM";
        public static final String L = "frame";
        public static final String M = "target";
        public static final String N = "pivotTarget";
        public static final String[] O = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "CUSTOM", L, M, N};

        /* renamed from: a  reason: collision with root package name */
        public static final String f6123a = "KeyAttributes";

        /* renamed from: b  reason: collision with root package name */
        public static final int f6124b = 301;

        /* renamed from: c  reason: collision with root package name */
        public static final int f6125c = 302;

        /* renamed from: d  reason: collision with root package name */
        public static final int f6126d = 303;

        /* renamed from: e  reason: collision with root package name */
        public static final int f6127e = 304;

        /* renamed from: f  reason: collision with root package name */
        public static final int f6128f = 305;

        /* renamed from: g  reason: collision with root package name */
        public static final int f6129g = 306;

        /* renamed from: h  reason: collision with root package name */
        public static final int f6130h = 307;

        /* renamed from: i  reason: collision with root package name */
        public static final int f6131i = 308;

        /* renamed from: j  reason: collision with root package name */
        public static final int f6132j = 309;

        /* renamed from: k  reason: collision with root package name */
        public static final int f6133k = 310;

        /* renamed from: l  reason: collision with root package name */
        public static final int f6134l = 311;

        /* renamed from: m  reason: collision with root package name */
        public static final int f6135m = 312;

        /* renamed from: n  reason: collision with root package name */
        public static final int f6136n = 313;

        /* renamed from: o  reason: collision with root package name */
        public static final int f6137o = 314;

        /* renamed from: p  reason: collision with root package name */
        public static final int f6138p = 315;

        /* renamed from: q  reason: collision with root package name */
        public static final int f6139q = 316;

        /* renamed from: r  reason: collision with root package name */
        public static final int f6140r = 317;

        /* renamed from: s  reason: collision with root package name */
        public static final int f6141s = 318;

        /* renamed from: t  reason: collision with root package name */
        public static final String f6142t = "curveFit";

        /* renamed from: u  reason: collision with root package name */
        public static final String f6143u = "visibility";

        /* renamed from: v  reason: collision with root package name */
        public static final String f6144v = "alpha";

        /* renamed from: w  reason: collision with root package name */
        public static final String f6145w = "translationX";

        /* renamed from: x  reason: collision with root package name */
        public static final String f6146x = "translationY";

        /* renamed from: y  reason: collision with root package name */
        public static final String f6147y = "translationZ";

        /* renamed from: z  reason: collision with root package name */
        public static final String f6148z = "elevation";

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static int a(java.lang.String r2) {
            /*
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -1310311125: goto L_0x0101;
                    case -1249320806: goto L_0x00f5;
                    case -1249320805: goto L_0x00e9;
                    case -1249320804: goto L_0x00dd;
                    case -1225497657: goto L_0x00d1;
                    case -1225497656: goto L_0x00c5;
                    case -1225497655: goto L_0x00b9;
                    case -1001078227: goto L_0x00ad;
                    case -987906986: goto L_0x009f;
                    case -987906985: goto L_0x0091;
                    case -908189618: goto L_0x0083;
                    case -908189617: goto L_0x0076;
                    case -880905839: goto L_0x0069;
                    case -4379043: goto L_0x005c;
                    case 92909918: goto L_0x004f;
                    case 97692013: goto L_0x0042;
                    case 579057826: goto L_0x0035;
                    case 803192288: goto L_0x0028;
                    case 1167159411: goto L_0x001b;
                    case 1941332754: goto L_0x000e;
                    default: goto L_0x000b;
                }
            L_0x000b:
                r2 = r1
                goto L_0x010c
            L_0x000e:
                java.lang.String r0 = "visibility"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0017
                goto L_0x000b
            L_0x0017:
                r2 = 19
                goto L_0x010c
            L_0x001b:
                java.lang.String r0 = "pivotTarget"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0024
                goto L_0x000b
            L_0x0024:
                r2 = 18
                goto L_0x010c
            L_0x0028:
                java.lang.String r0 = "pathRotate"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0031
                goto L_0x000b
            L_0x0031:
                r2 = 17
                goto L_0x010c
            L_0x0035:
                java.lang.String r0 = "curveFit"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x003e
                goto L_0x000b
            L_0x003e:
                r2 = 16
                goto L_0x010c
            L_0x0042:
                java.lang.String r0 = "frame"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x004b
                goto L_0x000b
            L_0x004b:
                r2 = 15
                goto L_0x010c
            L_0x004f:
                java.lang.String r0 = "alpha"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0058
                goto L_0x000b
            L_0x0058:
                r2 = 14
                goto L_0x010c
            L_0x005c:
                java.lang.String r0 = "elevation"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0065
                goto L_0x000b
            L_0x0065:
                r2 = 13
                goto L_0x010c
            L_0x0069:
                java.lang.String r0 = "target"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0072
                goto L_0x000b
            L_0x0072:
                r2 = 12
                goto L_0x010c
            L_0x0076:
                java.lang.String r0 = "scaleY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x007f
                goto L_0x000b
            L_0x007f:
                r2 = 11
                goto L_0x010c
            L_0x0083:
                java.lang.String r0 = "scaleX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x008d
                goto L_0x000b
            L_0x008d:
                r2 = 10
                goto L_0x010c
            L_0x0091:
                java.lang.String r0 = "pivotY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x009b
                goto L_0x000b
            L_0x009b:
                r2 = 9
                goto L_0x010c
            L_0x009f:
                java.lang.String r0 = "pivotX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00a9
                goto L_0x000b
            L_0x00a9:
                r2 = 8
                goto L_0x010c
            L_0x00ad:
                java.lang.String r0 = "progress"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00b7
                goto L_0x000b
            L_0x00b7:
                r2 = 7
                goto L_0x010c
            L_0x00b9:
                java.lang.String r0 = "translationZ"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00c3
                goto L_0x000b
            L_0x00c3:
                r2 = 6
                goto L_0x010c
            L_0x00c5:
                java.lang.String r0 = "translationY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00cf
                goto L_0x000b
            L_0x00cf:
                r2 = 5
                goto L_0x010c
            L_0x00d1:
                java.lang.String r0 = "translationX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00db
                goto L_0x000b
            L_0x00db:
                r2 = 4
                goto L_0x010c
            L_0x00dd:
                java.lang.String r0 = "rotationZ"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00e7
                goto L_0x000b
            L_0x00e7:
                r2 = 3
                goto L_0x010c
            L_0x00e9:
                java.lang.String r0 = "rotationY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00f3
                goto L_0x000b
            L_0x00f3:
                r2 = 2
                goto L_0x010c
            L_0x00f5:
                java.lang.String r0 = "rotationX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00ff
                goto L_0x000b
            L_0x00ff:
                r2 = 1
                goto L_0x010c
            L_0x0101:
                java.lang.String r0 = "easing"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x010b
                goto L_0x000b
            L_0x010b:
                r2 = 0
            L_0x010c:
                switch(r2) {
                    case 0: goto L_0x0149;
                    case 1: goto L_0x0146;
                    case 2: goto L_0x0143;
                    case 3: goto L_0x0140;
                    case 4: goto L_0x013d;
                    case 5: goto L_0x013a;
                    case 6: goto L_0x0137;
                    case 7: goto L_0x0134;
                    case 8: goto L_0x0131;
                    case 9: goto L_0x012e;
                    case 10: goto L_0x012b;
                    case 11: goto L_0x0128;
                    case 12: goto L_0x0125;
                    case 13: goto L_0x0122;
                    case 14: goto L_0x011f;
                    case 15: goto L_0x011c;
                    case 16: goto L_0x0119;
                    case 17: goto L_0x0116;
                    case 18: goto L_0x0113;
                    case 19: goto L_0x0110;
                    default: goto L_0x010f;
                }
            L_0x010f:
                return r1
            L_0x0110:
                r2 = 302(0x12e, float:4.23E-43)
                return r2
            L_0x0113:
                r2 = 318(0x13e, float:4.46E-43)
                return r2
            L_0x0116:
                r2 = 316(0x13c, float:4.43E-43)
                return r2
            L_0x0119:
                r2 = 301(0x12d, float:4.22E-43)
                return r2
            L_0x011c:
                r2 = 100
                return r2
            L_0x011f:
                r2 = 303(0x12f, float:4.25E-43)
                return r2
            L_0x0122:
                r2 = 307(0x133, float:4.3E-43)
                return r2
            L_0x0125:
                r2 = 101(0x65, float:1.42E-43)
                return r2
            L_0x0128:
                r2 = 312(0x138, float:4.37E-43)
                return r2
            L_0x012b:
                r2 = 311(0x137, float:4.36E-43)
                return r2
            L_0x012e:
                r2 = 314(0x13a, float:4.4E-43)
                return r2
            L_0x0131:
                r2 = 313(0x139, float:4.39E-43)
                return r2
            L_0x0134:
                r2 = 315(0x13b, float:4.41E-43)
                return r2
            L_0x0137:
                r2 = 306(0x132, float:4.29E-43)
                return r2
            L_0x013a:
                r2 = 305(0x131, float:4.27E-43)
                return r2
            L_0x013d:
                r2 = 304(0x130, float:4.26E-43)
                return r2
            L_0x0140:
                r2 = 310(0x136, float:4.34E-43)
                return r2
            L_0x0143:
                r2 = 309(0x135, float:4.33E-43)
                return r2
            L_0x0146:
                r2 = 308(0x134, float:4.32E-43)
                return r2
            L_0x0149:
                r2 = 317(0x13d, float:4.44E-43)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.v.a.a(java.lang.String):int");
        }

        static int getType(int i10) {
            if (i10 == 100) {
                return 2;
            }
            if (i10 == 101) {
                return 8;
            }
            switch (i10) {
                case 301:
                case 302:
                    return 2;
                case 303:
                case 304:
                case 305:
                case 306:
                case 307:
                case 308:
                case 309:
                case 310:
                case 311:
                case 312:
                case 313:
                case 314:
                case 315:
                case f6139q /*316*/:
                    return 4;
                case f6140r /*317*/:
                case f6141s /*318*/:
                    return 8;
                default:
                    return -1;
            }
        }
    }

    public interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final String f6149a = "Custom";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6150b = "integer";

        /* renamed from: c  reason: collision with root package name */
        public static final String f6151c = "float";

        /* renamed from: d  reason: collision with root package name */
        public static final String f6152d = "color";

        /* renamed from: e  reason: collision with root package name */
        public static final String f6153e = "string";

        /* renamed from: f  reason: collision with root package name */
        public static final String f6154f = "boolean";

        /* renamed from: g  reason: collision with root package name */
        public static final String f6155g = "dimension";

        /* renamed from: h  reason: collision with root package name */
        public static final String f6156h = "refrence";

        /* renamed from: i  reason: collision with root package name */
        public static final String[] f6157i = {f6151c, "color", f6153e, f6154f, f6155g, f6156h};

        /* renamed from: j  reason: collision with root package name */
        public static final int f6158j = 900;

        /* renamed from: k  reason: collision with root package name */
        public static final int f6159k = 901;

        /* renamed from: l  reason: collision with root package name */
        public static final int f6160l = 902;

        /* renamed from: m  reason: collision with root package name */
        public static final int f6161m = 903;

        /* renamed from: n  reason: collision with root package name */
        public static final int f6162n = 904;

        /* renamed from: o  reason: collision with root package name */
        public static final int f6163o = 905;

        /* renamed from: p  reason: collision with root package name */
        public static final int f6164p = 906;

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static int a(java.lang.String r2) {
            /*
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -1095013018: goto L_0x004f;
                    case -891985903: goto L_0x0044;
                    case -710953590: goto L_0x0039;
                    case 64711720: goto L_0x002e;
                    case 94842723: goto L_0x0023;
                    case 97526364: goto L_0x0018;
                    case 1958052158: goto L_0x000d;
                    default: goto L_0x000b;
                }
            L_0x000b:
                r2 = r1
                goto L_0x0059
            L_0x000d:
                java.lang.String r0 = "integer"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0016
                goto L_0x000b
            L_0x0016:
                r2 = 6
                goto L_0x0059
            L_0x0018:
                java.lang.String r0 = "float"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0021
                goto L_0x000b
            L_0x0021:
                r2 = 5
                goto L_0x0059
            L_0x0023:
                java.lang.String r0 = "color"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x002c
                goto L_0x000b
            L_0x002c:
                r2 = 4
                goto L_0x0059
            L_0x002e:
                java.lang.String r0 = "boolean"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0037
                goto L_0x000b
            L_0x0037:
                r2 = 3
                goto L_0x0059
            L_0x0039:
                java.lang.String r0 = "refrence"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0042
                goto L_0x000b
            L_0x0042:
                r2 = 2
                goto L_0x0059
            L_0x0044:
                java.lang.String r0 = "string"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x004d
                goto L_0x000b
            L_0x004d:
                r2 = 1
                goto L_0x0059
            L_0x004f:
                java.lang.String r0 = "dimension"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0058
                goto L_0x000b
            L_0x0058:
                r2 = 0
            L_0x0059:
                switch(r2) {
                    case 0: goto L_0x006f;
                    case 1: goto L_0x006c;
                    case 2: goto L_0x0069;
                    case 3: goto L_0x0066;
                    case 4: goto L_0x0063;
                    case 5: goto L_0x0060;
                    case 6: goto L_0x005d;
                    default: goto L_0x005c;
                }
            L_0x005c:
                return r1
            L_0x005d:
                r2 = 900(0x384, float:1.261E-42)
                return r2
            L_0x0060:
                r2 = 901(0x385, float:1.263E-42)
                return r2
            L_0x0063:
                r2 = 902(0x386, float:1.264E-42)
                return r2
            L_0x0066:
                r2 = 904(0x388, float:1.267E-42)
                return r2
            L_0x0069:
                r2 = 906(0x38a, float:1.27E-42)
                return r2
            L_0x006c:
                r2 = 903(0x387, float:1.265E-42)
                return r2
            L_0x006f:
                r2 = 905(0x389, float:1.268E-42)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.v.b.a(java.lang.String):int");
        }
    }

    public interface c {
        public static final String A = "translationX";
        public static final String B = "translationY";
        public static final String C = "translationZ";
        public static final String D = "elevation";
        public static final String E = "rotationX";
        public static final String F = "rotationY";
        public static final String G = "rotationZ";
        public static final String H = "scaleX";
        public static final String I = "scaleY";
        public static final String J = "pivotX";
        public static final String K = "pivotY";
        public static final String L = "progress";
        public static final String M = "pathRotate";
        public static final String N = "easing";
        public static final String O = "waveShape";
        public static final String P = "customWave";
        public static final String Q = "period";
        public static final String R = "offset";
        public static final String S = "phase";
        public static final String[] T = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "waveShape", P, "period", "offset", S};

        /* renamed from: a  reason: collision with root package name */
        public static final String f6165a = "KeyCycle";

        /* renamed from: b  reason: collision with root package name */
        public static final int f6166b = 401;

        /* renamed from: c  reason: collision with root package name */
        public static final int f6167c = 402;

        /* renamed from: d  reason: collision with root package name */
        public static final int f6168d = 403;

        /* renamed from: e  reason: collision with root package name */
        public static final int f6169e = 304;

        /* renamed from: f  reason: collision with root package name */
        public static final int f6170f = 305;

        /* renamed from: g  reason: collision with root package name */
        public static final int f6171g = 306;

        /* renamed from: h  reason: collision with root package name */
        public static final int f6172h = 307;

        /* renamed from: i  reason: collision with root package name */
        public static final int f6173i = 308;

        /* renamed from: j  reason: collision with root package name */
        public static final int f6174j = 309;

        /* renamed from: k  reason: collision with root package name */
        public static final int f6175k = 310;

        /* renamed from: l  reason: collision with root package name */
        public static final int f6176l = 311;

        /* renamed from: m  reason: collision with root package name */
        public static final int f6177m = 312;

        /* renamed from: n  reason: collision with root package name */
        public static final int f6178n = 313;

        /* renamed from: o  reason: collision with root package name */
        public static final int f6179o = 314;

        /* renamed from: p  reason: collision with root package name */
        public static final int f6180p = 315;

        /* renamed from: q  reason: collision with root package name */
        public static final int f6181q = 416;

        /* renamed from: r  reason: collision with root package name */
        public static final int f6182r = 420;

        /* renamed from: s  reason: collision with root package name */
        public static final int f6183s = 421;

        /* renamed from: t  reason: collision with root package name */
        public static final int f6184t = 422;

        /* renamed from: u  reason: collision with root package name */
        public static final int f6185u = 423;

        /* renamed from: v  reason: collision with root package name */
        public static final int f6186v = 424;

        /* renamed from: w  reason: collision with root package name */
        public static final int f6187w = 425;

        /* renamed from: x  reason: collision with root package name */
        public static final String f6188x = "curveFit";

        /* renamed from: y  reason: collision with root package name */
        public static final String f6189y = "visibility";

        /* renamed from: z  reason: collision with root package name */
        public static final String f6190z = "alpha";

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static int a(java.lang.String r2) {
            /*
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -1310311125: goto L_0x00c8;
                    case -1249320806: goto L_0x00bc;
                    case -1249320805: goto L_0x00b0;
                    case -1249320804: goto L_0x00a4;
                    case -1225497657: goto L_0x0098;
                    case -1225497656: goto L_0x008c;
                    case -1225497655: goto L_0x0081;
                    case -1001078227: goto L_0x0076;
                    case -987906986: goto L_0x0069;
                    case -987906985: goto L_0x005c;
                    case -908189618: goto L_0x004f;
                    case -908189617: goto L_0x0042;
                    case 92909918: goto L_0x0035;
                    case 579057826: goto L_0x0028;
                    case 803192288: goto L_0x001b;
                    case 1941332754: goto L_0x000e;
                    default: goto L_0x000b;
                }
            L_0x000b:
                r2 = r1
                goto L_0x00d3
            L_0x000e:
                java.lang.String r0 = "visibility"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0017
                goto L_0x000b
            L_0x0017:
                r2 = 15
                goto L_0x00d3
            L_0x001b:
                java.lang.String r0 = "pathRotate"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0024
                goto L_0x000b
            L_0x0024:
                r2 = 14
                goto L_0x00d3
            L_0x0028:
                java.lang.String r0 = "curveFit"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0031
                goto L_0x000b
            L_0x0031:
                r2 = 13
                goto L_0x00d3
            L_0x0035:
                java.lang.String r0 = "alpha"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x003e
                goto L_0x000b
            L_0x003e:
                r2 = 12
                goto L_0x00d3
            L_0x0042:
                java.lang.String r0 = "scaleY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x004b
                goto L_0x000b
            L_0x004b:
                r2 = 11
                goto L_0x00d3
            L_0x004f:
                java.lang.String r0 = "scaleX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0058
                goto L_0x000b
            L_0x0058:
                r2 = 10
                goto L_0x00d3
            L_0x005c:
                java.lang.String r0 = "pivotY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0065
                goto L_0x000b
            L_0x0065:
                r2 = 9
                goto L_0x00d3
            L_0x0069:
                java.lang.String r0 = "pivotX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0072
                goto L_0x000b
            L_0x0072:
                r2 = 8
                goto L_0x00d3
            L_0x0076:
                java.lang.String r0 = "progress"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x007f
                goto L_0x000b
            L_0x007f:
                r2 = 7
                goto L_0x00d3
            L_0x0081:
                java.lang.String r0 = "translationZ"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x008a
                goto L_0x000b
            L_0x008a:
                r2 = 6
                goto L_0x00d3
            L_0x008c:
                java.lang.String r0 = "translationY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0096
                goto L_0x000b
            L_0x0096:
                r2 = 5
                goto L_0x00d3
            L_0x0098:
                java.lang.String r0 = "translationX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00a2
                goto L_0x000b
            L_0x00a2:
                r2 = 4
                goto L_0x00d3
            L_0x00a4:
                java.lang.String r0 = "rotationZ"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00ae
                goto L_0x000b
            L_0x00ae:
                r2 = 3
                goto L_0x00d3
            L_0x00b0:
                java.lang.String r0 = "rotationY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00ba
                goto L_0x000b
            L_0x00ba:
                r2 = 2
                goto L_0x00d3
            L_0x00bc:
                java.lang.String r0 = "rotationX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00c6
                goto L_0x000b
            L_0x00c6:
                r2 = 1
                goto L_0x00d3
            L_0x00c8:
                java.lang.String r0 = "easing"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00d2
                goto L_0x000b
            L_0x00d2:
                r2 = 0
            L_0x00d3:
                switch(r2) {
                    case 0: goto L_0x0104;
                    case 1: goto L_0x0101;
                    case 2: goto L_0x00fe;
                    case 3: goto L_0x00fb;
                    case 4: goto L_0x00f8;
                    case 5: goto L_0x00f5;
                    case 6: goto L_0x00f2;
                    case 7: goto L_0x00ef;
                    case 8: goto L_0x00ec;
                    case 9: goto L_0x00e9;
                    case 10: goto L_0x00e6;
                    case 11: goto L_0x00e3;
                    case 12: goto L_0x00e0;
                    case 13: goto L_0x00dd;
                    case 14: goto L_0x00da;
                    case 15: goto L_0x00d7;
                    default: goto L_0x00d6;
                }
            L_0x00d6:
                return r1
            L_0x00d7:
                r2 = 402(0x192, float:5.63E-43)
                return r2
            L_0x00da:
                r2 = 416(0x1a0, float:5.83E-43)
                return r2
            L_0x00dd:
                r2 = 401(0x191, float:5.62E-43)
                return r2
            L_0x00e0:
                r2 = 403(0x193, float:5.65E-43)
                return r2
            L_0x00e3:
                r2 = 312(0x138, float:4.37E-43)
                return r2
            L_0x00e6:
                r2 = 311(0x137, float:4.36E-43)
                return r2
            L_0x00e9:
                r2 = 314(0x13a, float:4.4E-43)
                return r2
            L_0x00ec:
                r2 = 313(0x139, float:4.39E-43)
                return r2
            L_0x00ef:
                r2 = 315(0x13b, float:4.41E-43)
                return r2
            L_0x00f2:
                r2 = 306(0x132, float:4.29E-43)
                return r2
            L_0x00f5:
                r2 = 305(0x131, float:4.27E-43)
                return r2
            L_0x00f8:
                r2 = 304(0x130, float:4.26E-43)
                return r2
            L_0x00fb:
                r2 = 310(0x136, float:4.34E-43)
                return r2
            L_0x00fe:
                r2 = 309(0x135, float:4.33E-43)
                return r2
            L_0x0101:
                r2 = 308(0x134, float:4.32E-43)
                return r2
            L_0x0104:
                r2 = 420(0x1a4, float:5.89E-43)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.v.c.a(java.lang.String):int");
        }

        static int getType(int i10) {
            if (i10 == 100) {
                return 2;
            }
            if (i10 == 101) {
                return 8;
            }
            if (i10 == 416) {
                return 4;
            }
            if (i10 == 420 || i10 == 421) {
                return 8;
            }
            switch (i10) {
                case 304:
                case 305:
                case 306:
                case 307:
                case 308:
                case 309:
                case 310:
                case 311:
                case 312:
                case 313:
                case 314:
                case 315:
                    return 4;
                default:
                    switch (i10) {
                        case 401:
                        case f6167c /*402*/:
                            return 2;
                        case 403:
                            return 4;
                        default:
                            switch (i10) {
                                case 423:
                                case f6186v /*424*/:
                                case 425:
                                    return 4;
                                default:
                                    return -1;
                            }
                    }
            }
        }
    }

    public interface d {

        /* renamed from: a  reason: collision with root package name */
        public static final String f6191a = "MotionScene";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6192b = "defaultDuration";

        /* renamed from: c  reason: collision with root package name */
        public static final String f6193c = "layoutDuringTransition";

        /* renamed from: d  reason: collision with root package name */
        public static final int f6194d = 600;

        /* renamed from: e  reason: collision with root package name */
        public static final int f6195e = 601;

        /* renamed from: f  reason: collision with root package name */
        public static final String[] f6196f = {f6192b, f6193c};

        static int a(String str) {
            str.hashCode();
            if (!str.equals(f6192b)) {
                return !str.equals(f6193c) ? -1 : 601;
            }
            return 600;
        }

        static int getType(int i10) {
            if (i10 != 600) {
                return i10 != 601 ? -1 : 1;
            }
            return 2;
        }
    }

    public interface e {
        public static final int A = 611;
        public static final int B = 612;

        /* renamed from: a  reason: collision with root package name */
        public static final String f6197a = "Motion";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6198b = "Stagger";

        /* renamed from: c  reason: collision with root package name */
        public static final String f6199c = "PathRotate";

        /* renamed from: d  reason: collision with root package name */
        public static final String f6200d = "QuantizeMotionPhase";

        /* renamed from: e  reason: collision with root package name */
        public static final String f6201e = "TransitionEasing";

        /* renamed from: f  reason: collision with root package name */
        public static final String f6202f = "QuantizeInterpolator";

        /* renamed from: g  reason: collision with root package name */
        public static final String f6203g = "AnimateRelativeTo";

        /* renamed from: h  reason: collision with root package name */
        public static final String f6204h = "AnimateCircleAngleTo";

        /* renamed from: i  reason: collision with root package name */
        public static final String f6205i = "PathMotionArc";

        /* renamed from: j  reason: collision with root package name */
        public static final String f6206j = "DrawPath";

        /* renamed from: k  reason: collision with root package name */
        public static final String f6207k = "PolarRelativeTo";

        /* renamed from: l  reason: collision with root package name */
        public static final String f6208l = "QuantizeMotionSteps";

        /* renamed from: m  reason: collision with root package name */
        public static final String f6209m = "QuantizeInterpolatorType";

        /* renamed from: n  reason: collision with root package name */
        public static final String f6210n = "QuantizeInterpolatorID";

        /* renamed from: o  reason: collision with root package name */
        public static final String[] f6211o = {f6198b, f6199c, f6200d, f6201e, f6202f, f6203g, f6204h, f6205i, f6206j, f6207k, f6208l, f6209m, f6210n};

        /* renamed from: p  reason: collision with root package name */
        public static final int f6212p = 600;

        /* renamed from: q  reason: collision with root package name */
        public static final int f6213q = 601;

        /* renamed from: r  reason: collision with root package name */
        public static final int f6214r = 602;

        /* renamed from: s  reason: collision with root package name */
        public static final int f6215s = 603;

        /* renamed from: t  reason: collision with root package name */
        public static final int f6216t = 604;

        /* renamed from: u  reason: collision with root package name */
        public static final int f6217u = 605;

        /* renamed from: v  reason: collision with root package name */
        public static final int f6218v = 606;

        /* renamed from: w  reason: collision with root package name */
        public static final int f6219w = 607;

        /* renamed from: x  reason: collision with root package name */
        public static final int f6220x = 608;

        /* renamed from: y  reason: collision with root package name */
        public static final int f6221y = 609;

        /* renamed from: z  reason: collision with root package name */
        public static final int f6222z = 610;

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static int a(java.lang.String r2) {
            /*
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -2033446275: goto L_0x009e;
                    case -1532277420: goto L_0x0092;
                    case -1529145600: goto L_0x0086;
                    case -1498310144: goto L_0x007b;
                    case -1030753096: goto L_0x0070;
                    case -762370135: goto L_0x0065;
                    case -232872051: goto L_0x005a;
                    case 1138491429: goto L_0x004f;
                    case 1539234834: goto L_0x0042;
                    case 1583722451: goto L_0x0035;
                    case 1639368448: goto L_0x0028;
                    case 1900899336: goto L_0x001b;
                    case 2109694967: goto L_0x000e;
                    default: goto L_0x000b;
                }
            L_0x000b:
                r2 = r1
                goto L_0x00a9
            L_0x000e:
                java.lang.String r0 = "PathMotionArc"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0017
                goto L_0x000b
            L_0x0017:
                r2 = 12
                goto L_0x00a9
            L_0x001b:
                java.lang.String r0 = "AnimateRelativeTo"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0024
                goto L_0x000b
            L_0x0024:
                r2 = 11
                goto L_0x00a9
            L_0x0028:
                java.lang.String r0 = "TransitionEasing"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0031
                goto L_0x000b
            L_0x0031:
                r2 = 10
                goto L_0x00a9
            L_0x0035:
                java.lang.String r0 = "QuantizeInterpolatorID"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x003e
                goto L_0x000b
            L_0x003e:
                r2 = 9
                goto L_0x00a9
            L_0x0042:
                java.lang.String r0 = "QuantizeInterpolatorType"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x004b
                goto L_0x000b
            L_0x004b:
                r2 = 8
                goto L_0x00a9
            L_0x004f:
                java.lang.String r0 = "PolarRelativeTo"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0058
                goto L_0x000b
            L_0x0058:
                r2 = 7
                goto L_0x00a9
            L_0x005a:
                java.lang.String r0 = "Stagger"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0063
                goto L_0x000b
            L_0x0063:
                r2 = 6
                goto L_0x00a9
            L_0x0065:
                java.lang.String r0 = "DrawPath"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x006e
                goto L_0x000b
            L_0x006e:
                r2 = 5
                goto L_0x00a9
            L_0x0070:
                java.lang.String r0 = "QuantizeInterpolator"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0079
                goto L_0x000b
            L_0x0079:
                r2 = 4
                goto L_0x00a9
            L_0x007b:
                java.lang.String r0 = "PathRotate"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0084
                goto L_0x000b
            L_0x0084:
                r2 = 3
                goto L_0x00a9
            L_0x0086:
                java.lang.String r0 = "QuantizeMotionSteps"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0090
                goto L_0x000b
            L_0x0090:
                r2 = 2
                goto L_0x00a9
            L_0x0092:
                java.lang.String r0 = "QuantizeMotionPhase"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x009c
                goto L_0x000b
            L_0x009c:
                r2 = 1
                goto L_0x00a9
            L_0x009e:
                java.lang.String r0 = "AnimateCircleAngleTo"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x00a8
                goto L_0x000b
            L_0x00a8:
                r2 = 0
            L_0x00a9:
                switch(r2) {
                    case 0: goto L_0x00d1;
                    case 1: goto L_0x00ce;
                    case 2: goto L_0x00cb;
                    case 3: goto L_0x00c8;
                    case 4: goto L_0x00c5;
                    case 5: goto L_0x00c2;
                    case 6: goto L_0x00bf;
                    case 7: goto L_0x00bc;
                    case 8: goto L_0x00b9;
                    case 9: goto L_0x00b6;
                    case 10: goto L_0x00b3;
                    case 11: goto L_0x00b0;
                    case 12: goto L_0x00ad;
                    default: goto L_0x00ac;
                }
            L_0x00ac:
                return r1
            L_0x00ad:
                r2 = 607(0x25f, float:8.5E-43)
                return r2
            L_0x00b0:
                r2 = 605(0x25d, float:8.48E-43)
                return r2
            L_0x00b3:
                r2 = 603(0x25b, float:8.45E-43)
                return r2
            L_0x00b6:
                r2 = 612(0x264, float:8.58E-43)
                return r2
            L_0x00b9:
                r2 = 611(0x263, float:8.56E-43)
                return r2
            L_0x00bc:
                r2 = 609(0x261, float:8.53E-43)
                return r2
            L_0x00bf:
                r2 = 600(0x258, float:8.41E-43)
                return r2
            L_0x00c2:
                r2 = 608(0x260, float:8.52E-43)
                return r2
            L_0x00c5:
                r2 = 604(0x25c, float:8.46E-43)
                return r2
            L_0x00c8:
                r2 = 601(0x259, float:8.42E-43)
                return r2
            L_0x00cb:
                r2 = 610(0x262, float:8.55E-43)
                return r2
            L_0x00ce:
                r2 = 602(0x25a, float:8.44E-43)
                return r2
            L_0x00d1:
                r2 = 606(0x25e, float:8.49E-43)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.v.e.a(java.lang.String):int");
        }
    }

    public interface f {

        /* renamed from: a  reason: collision with root package name */
        public static final String f6223a = "dragscale";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6224b = "dragthreshold";

        /* renamed from: c  reason: collision with root package name */
        public static final String f6225c = "maxvelocity";

        /* renamed from: d  reason: collision with root package name */
        public static final String f6226d = "maxacceleration";

        /* renamed from: e  reason: collision with root package name */
        public static final String f6227e = "springmass";

        /* renamed from: f  reason: collision with root package name */
        public static final String f6228f = "springstiffness";

        /* renamed from: g  reason: collision with root package name */
        public static final String f6229g = "springdamping";

        /* renamed from: h  reason: collision with root package name */
        public static final String f6230h = "springstopthreshold";

        /* renamed from: i  reason: collision with root package name */
        public static final String f6231i = "dragdirection";

        /* renamed from: j  reason: collision with root package name */
        public static final String f6232j = "touchanchorid";

        /* renamed from: k  reason: collision with root package name */
        public static final String f6233k = "touchanchorside";

        /* renamed from: l  reason: collision with root package name */
        public static final String f6234l = "rotationcenterid";

        /* renamed from: m  reason: collision with root package name */
        public static final String f6235m = "touchregionid";

        /* renamed from: n  reason: collision with root package name */
        public static final String f6236n = "limitboundsto";

        /* renamed from: o  reason: collision with root package name */
        public static final String f6237o = "movewhenscrollattop";

        /* renamed from: p  reason: collision with root package name */
        public static final String f6238p = "ontouchup";

        /* renamed from: q  reason: collision with root package name */
        public static final String[] f6239q = {"autoComplete", "autoCompleteToStart", "autoCompleteToEnd", "stop", "decelerate", "decelerateAndComplete", "neverCompleteToStart", "neverCompleteToEnd"};

        /* renamed from: r  reason: collision with root package name */
        public static final String f6240r = "springboundary";

        /* renamed from: s  reason: collision with root package name */
        public static final String[] f6241s = {"overshoot", "bounceStart", "bounceEnd", "bounceBoth"};

        /* renamed from: t  reason: collision with root package name */
        public static final String f6242t = "autocompletemode";

        /* renamed from: u  reason: collision with root package name */
        public static final String[] f6243u = {"continuousVelocity", "spring"};

        /* renamed from: v  reason: collision with root package name */
        public static final String f6244v = "nestedscrollflags";

        /* renamed from: w  reason: collision with root package name */
        public static final String[] f6245w = {"none", "disablePostScroll", "disableScroll", "supportScrollUp"};
    }

    public interface g {

        /* renamed from: a  reason: collision with root package name */
        public static final String f6246a = "KeyPosition";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6247b = "transitionEasing";

        /* renamed from: c  reason: collision with root package name */
        public static final String f6248c = "drawPath";

        /* renamed from: d  reason: collision with root package name */
        public static final String f6249d = "percentWidth";

        /* renamed from: e  reason: collision with root package name */
        public static final String f6250e = "percentHeight";

        /* renamed from: f  reason: collision with root package name */
        public static final String f6251f = "sizePercent";

        /* renamed from: g  reason: collision with root package name */
        public static final String f6252g = "percentX";

        /* renamed from: h  reason: collision with root package name */
        public static final String f6253h = "percentY";

        /* renamed from: i  reason: collision with root package name */
        public static final int f6254i = 501;

        /* renamed from: j  reason: collision with root package name */
        public static final int f6255j = 502;

        /* renamed from: k  reason: collision with root package name */
        public static final int f6256k = 503;

        /* renamed from: l  reason: collision with root package name */
        public static final int f6257l = 504;

        /* renamed from: m  reason: collision with root package name */
        public static final int f6258m = 505;

        /* renamed from: n  reason: collision with root package name */
        public static final int f6259n = 506;

        /* renamed from: o  reason: collision with root package name */
        public static final int f6260o = 507;

        /* renamed from: p  reason: collision with root package name */
        public static final int f6261p = 508;

        /* renamed from: q  reason: collision with root package name */
        public static final int f6262q = 509;

        /* renamed from: r  reason: collision with root package name */
        public static final int f6263r = 510;

        /* renamed from: s  reason: collision with root package name */
        public static final String[] f6264s = {"transitionEasing", "drawPath", "percentWidth", "percentHeight", "sizePercent", "percentX", "percentY"};

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static int a(java.lang.String r2) {
            /*
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -1812823328: goto L_0x004f;
                    case -1127236479: goto L_0x0044;
                    case -1017587252: goto L_0x0039;
                    case -827014263: goto L_0x002e;
                    case -200259324: goto L_0x0023;
                    case 428090547: goto L_0x0018;
                    case 428090548: goto L_0x000d;
                    default: goto L_0x000b;
                }
            L_0x000b:
                r2 = r1
                goto L_0x0059
            L_0x000d:
                java.lang.String r0 = "percentY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0016
                goto L_0x000b
            L_0x0016:
                r2 = 6
                goto L_0x0059
            L_0x0018:
                java.lang.String r0 = "percentX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0021
                goto L_0x000b
            L_0x0021:
                r2 = 5
                goto L_0x0059
            L_0x0023:
                java.lang.String r0 = "sizePercent"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x002c
                goto L_0x000b
            L_0x002c:
                r2 = 4
                goto L_0x0059
            L_0x002e:
                java.lang.String r0 = "drawPath"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0037
                goto L_0x000b
            L_0x0037:
                r2 = 3
                goto L_0x0059
            L_0x0039:
                java.lang.String r0 = "percentHeight"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0042
                goto L_0x000b
            L_0x0042:
                r2 = 2
                goto L_0x0059
            L_0x0044:
                java.lang.String r0 = "percentWidth"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x004d
                goto L_0x000b
            L_0x004d:
                r2 = 1
                goto L_0x0059
            L_0x004f:
                java.lang.String r0 = "transitionEasing"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0058
                goto L_0x000b
            L_0x0058:
                r2 = 0
            L_0x0059:
                switch(r2) {
                    case 0: goto L_0x006f;
                    case 1: goto L_0x006c;
                    case 2: goto L_0x0069;
                    case 3: goto L_0x0066;
                    case 4: goto L_0x0063;
                    case 5: goto L_0x0060;
                    case 6: goto L_0x005d;
                    default: goto L_0x005c;
                }
            L_0x005c:
                return r1
            L_0x005d:
                r2 = 507(0x1fb, float:7.1E-43)
                return r2
            L_0x0060:
                r2 = 506(0x1fa, float:7.09E-43)
                return r2
            L_0x0063:
                r2 = 505(0x1f9, float:7.08E-43)
                return r2
            L_0x0066:
                r2 = 502(0x1f6, float:7.03E-43)
                return r2
            L_0x0069:
                r2 = 504(0x1f8, float:7.06E-43)
                return r2
            L_0x006c:
                r2 = 503(0x1f7, float:7.05E-43)
                return r2
            L_0x006f:
                r2 = 501(0x1f5, float:7.02E-43)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.v.g.a(java.lang.String):int");
        }

        static int getType(int i10) {
            if (i10 == 100) {
                return 2;
            }
            if (i10 == 101) {
                return 8;
            }
            switch (i10) {
                case 501:
                case 502:
                    return 8;
                case 503:
                case 504:
                case f6258m /*505*/:
                case f6259n /*506*/:
                case f6260o /*507*/:
                    return 4;
                case f6261p /*508*/:
                    return 2;
                default:
                    return -1;
            }
        }
    }

    public interface h {

        /* renamed from: a  reason: collision with root package name */
        public static final String f6265a = "Transitions";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6266b = "duration";

        /* renamed from: c  reason: collision with root package name */
        public static final String f6267c = "from";

        /* renamed from: d  reason: collision with root package name */
        public static final String f6268d = "to";

        /* renamed from: e  reason: collision with root package name */
        public static final String f6269e = "pathMotionArc";

        /* renamed from: f  reason: collision with root package name */
        public static final String f6270f = "autoTransition";

        /* renamed from: g  reason: collision with root package name */
        public static final String f6271g = "motionInterpolator";

        /* renamed from: h  reason: collision with root package name */
        public static final String f6272h = "staggered";

        /* renamed from: i  reason: collision with root package name */
        public static final String f6273i = "transitionFlags";

        /* renamed from: j  reason: collision with root package name */
        public static final int f6274j = 700;

        /* renamed from: k  reason: collision with root package name */
        public static final int f6275k = 701;

        /* renamed from: l  reason: collision with root package name */
        public static final int f6276l = 702;

        /* renamed from: m  reason: collision with root package name */
        public static final int f6277m = 509;

        /* renamed from: n  reason: collision with root package name */
        public static final int f6278n = 704;

        /* renamed from: o  reason: collision with root package name */
        public static final int f6279o = 705;

        /* renamed from: p  reason: collision with root package name */
        public static final int f6280p = 706;

        /* renamed from: q  reason: collision with root package name */
        public static final int f6281q = 707;

        /* renamed from: r  reason: collision with root package name */
        public static final String[] f6282r = {f6266b, "from", f6268d, f6269e, f6270f, f6271g, f6272h, "from", f6273i};

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static int a(java.lang.String r2) {
            /*
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -1996906958: goto L_0x005b;
                    case -1992012396: goto L_0x0050;
                    case -1357874275: goto L_0x0045;
                    case -1298065308: goto L_0x003a;
                    case 3707: goto L_0x002f;
                    case 3151786: goto L_0x0024;
                    case 1310733335: goto L_0x0019;
                    case 1839260940: goto L_0x000e;
                    default: goto L_0x000b;
                }
            L_0x000b:
                r2 = r1
                goto L_0x0065
            L_0x000e:
                java.lang.String r0 = "staggered"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0017
                goto L_0x000b
            L_0x0017:
                r2 = 7
                goto L_0x0065
            L_0x0019:
                java.lang.String r0 = "pathMotionArc"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0022
                goto L_0x000b
            L_0x0022:
                r2 = 6
                goto L_0x0065
            L_0x0024:
                java.lang.String r0 = "from"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x002d
                goto L_0x000b
            L_0x002d:
                r2 = 5
                goto L_0x0065
            L_0x002f:
                java.lang.String r0 = "to"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0038
                goto L_0x000b
            L_0x0038:
                r2 = 4
                goto L_0x0065
            L_0x003a:
                java.lang.String r0 = "autoTransition"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0043
                goto L_0x000b
            L_0x0043:
                r2 = 3
                goto L_0x0065
            L_0x0045:
                java.lang.String r0 = "motionInterpolator"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x004e
                goto L_0x000b
            L_0x004e:
                r2 = 2
                goto L_0x0065
            L_0x0050:
                java.lang.String r0 = "duration"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0059
                goto L_0x000b
            L_0x0059:
                r2 = 1
                goto L_0x0065
            L_0x005b:
                java.lang.String r0 = "transitionFlags"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0064
                goto L_0x000b
            L_0x0064:
                r2 = 0
            L_0x0065:
                switch(r2) {
                    case 0: goto L_0x007e;
                    case 1: goto L_0x007b;
                    case 2: goto L_0x0078;
                    case 3: goto L_0x0075;
                    case 4: goto L_0x0072;
                    case 5: goto L_0x006f;
                    case 6: goto L_0x006c;
                    case 7: goto L_0x0069;
                    default: goto L_0x0068;
                }
            L_0x0068:
                return r1
            L_0x0069:
                r2 = 706(0x2c2, float:9.9E-43)
                return r2
            L_0x006c:
                r2 = 509(0x1fd, float:7.13E-43)
                return r2
            L_0x006f:
                r2 = 701(0x2bd, float:9.82E-43)
                return r2
            L_0x0072:
                r2 = 702(0x2be, float:9.84E-43)
                return r2
            L_0x0075:
                r2 = 704(0x2c0, float:9.87E-43)
                return r2
            L_0x0078:
                r2 = 705(0x2c1, float:9.88E-43)
                return r2
            L_0x007b:
                r2 = 700(0x2bc, float:9.81E-43)
                return r2
            L_0x007e:
                r2 = 707(0x2c3, float:9.91E-43)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.v.h.a(java.lang.String):int");
        }

        static int getType(int i10) {
            if (i10 == 509) {
                return 2;
            }
            switch (i10) {
                case f6274j /*700*/:
                    return 2;
                case f6275k /*701*/:
                case f6276l /*702*/:
                    return 8;
                default:
                    switch (i10) {
                        case f6279o /*705*/:
                        case f6281q /*707*/:
                            return 8;
                        case f6280p /*706*/:
                            return 4;
                        default:
                            return -1;
                    }
            }
        }
    }

    public interface i {

        /* renamed from: a  reason: collision with root package name */
        public static final String f6283a = "KeyTrigger";

        /* renamed from: b  reason: collision with root package name */
        public static final String f6284b = "viewTransitionOnCross";

        /* renamed from: c  reason: collision with root package name */
        public static final String f6285c = "viewTransitionOnPositiveCross";

        /* renamed from: d  reason: collision with root package name */
        public static final String f6286d = "viewTransitionOnNegativeCross";

        /* renamed from: e  reason: collision with root package name */
        public static final String f6287e = "postLayout";

        /* renamed from: f  reason: collision with root package name */
        public static final String f6288f = "triggerSlack";

        /* renamed from: g  reason: collision with root package name */
        public static final String f6289g = "triggerCollisionView";

        /* renamed from: h  reason: collision with root package name */
        public static final String f6290h = "triggerCollisionId";

        /* renamed from: i  reason: collision with root package name */
        public static final String f6291i = "triggerID";

        /* renamed from: j  reason: collision with root package name */
        public static final String f6292j = "positiveCross";

        /* renamed from: k  reason: collision with root package name */
        public static final String f6293k = "negativeCross";

        /* renamed from: l  reason: collision with root package name */
        public static final String f6294l = "triggerReceiver";

        /* renamed from: m  reason: collision with root package name */
        public static final String f6295m = "CROSS";

        /* renamed from: n  reason: collision with root package name */
        public static final String[] f6296n = {"viewTransitionOnCross", "viewTransitionOnPositiveCross", "viewTransitionOnNegativeCross", "postLayout", "triggerSlack", "triggerCollisionView", "triggerCollisionId", "triggerID", "positiveCross", "negativeCross", "triggerReceiver", "CROSS"};

        /* renamed from: o  reason: collision with root package name */
        public static final int f6297o = 301;

        /* renamed from: p  reason: collision with root package name */
        public static final int f6298p = 302;

        /* renamed from: q  reason: collision with root package name */
        public static final int f6299q = 303;

        /* renamed from: r  reason: collision with root package name */
        public static final int f6300r = 304;

        /* renamed from: s  reason: collision with root package name */
        public static final int f6301s = 305;

        /* renamed from: t  reason: collision with root package name */
        public static final int f6302t = 306;

        /* renamed from: u  reason: collision with root package name */
        public static final int f6303u = 307;

        /* renamed from: v  reason: collision with root package name */
        public static final int f6304v = 308;

        /* renamed from: w  reason: collision with root package name */
        public static final int f6305w = 309;

        /* renamed from: x  reason: collision with root package name */
        public static final int f6306x = 310;

        /* renamed from: y  reason: collision with root package name */
        public static final int f6307y = 311;

        /* renamed from: z  reason: collision with root package name */
        public static final int f6308z = 312;

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static int a(java.lang.String r2) {
            /*
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -1594793529: goto L_0x0090;
                    case -966421266: goto L_0x0084;
                    case -786670827: goto L_0x0079;
                    case -648752941: goto L_0x006e;
                    case -638126837: goto L_0x0063;
                    case -76025313: goto L_0x0058;
                    case -9754574: goto L_0x004d;
                    case 64397344: goto L_0x0042;
                    case 364489912: goto L_0x0035;
                    case 1301930599: goto L_0x0028;
                    case 1401391082: goto L_0x001b;
                    case 1535404999: goto L_0x000e;
                    default: goto L_0x000b;
                }
            L_0x000b:
                r2 = r1
                goto L_0x009b
            L_0x000e:
                java.lang.String r0 = "triggerReceiver"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0017
                goto L_0x000b
            L_0x0017:
                r2 = 11
                goto L_0x009b
            L_0x001b:
                java.lang.String r0 = "postLayout"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0024
                goto L_0x000b
            L_0x0024:
                r2 = 10
                goto L_0x009b
            L_0x0028:
                java.lang.String r0 = "viewTransitionOnCross"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0031
                goto L_0x000b
            L_0x0031:
                r2 = 9
                goto L_0x009b
            L_0x0035:
                java.lang.String r0 = "triggerSlack"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x003e
                goto L_0x000b
            L_0x003e:
                r2 = 8
                goto L_0x009b
            L_0x0042:
                java.lang.String r0 = "CROSS"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x004b
                goto L_0x000b
            L_0x004b:
                r2 = 7
                goto L_0x009b
            L_0x004d:
                java.lang.String r0 = "viewTransitionOnNegativeCross"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0056
                goto L_0x000b
            L_0x0056:
                r2 = 6
                goto L_0x009b
            L_0x0058:
                java.lang.String r0 = "triggerCollisionView"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0061
                goto L_0x000b
            L_0x0061:
                r2 = 5
                goto L_0x009b
            L_0x0063:
                java.lang.String r0 = "negativeCross"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x006c
                goto L_0x000b
            L_0x006c:
                r2 = 4
                goto L_0x009b
            L_0x006e:
                java.lang.String r0 = "triggerID"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0077
                goto L_0x000b
            L_0x0077:
                r2 = 3
                goto L_0x009b
            L_0x0079:
                java.lang.String r0 = "triggerCollisionId"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x0082
                goto L_0x000b
            L_0x0082:
                r2 = 2
                goto L_0x009b
            L_0x0084:
                java.lang.String r0 = "viewTransitionOnPositiveCross"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x008e
                goto L_0x000b
            L_0x008e:
                r2 = 1
                goto L_0x009b
            L_0x0090:
                java.lang.String r0 = "positiveCross"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L_0x009a
                goto L_0x000b
            L_0x009a:
                r2 = 0
            L_0x009b:
                switch(r2) {
                    case 0: goto L_0x00c0;
                    case 1: goto L_0x00bd;
                    case 2: goto L_0x00ba;
                    case 3: goto L_0x00b7;
                    case 4: goto L_0x00b4;
                    case 5: goto L_0x00b1;
                    case 6: goto L_0x00ae;
                    case 7: goto L_0x00ab;
                    case 8: goto L_0x00a8;
                    case 9: goto L_0x00a5;
                    case 10: goto L_0x00a2;
                    case 11: goto L_0x009f;
                    default: goto L_0x009e;
                }
            L_0x009e:
                return r1
            L_0x009f:
                r2 = 311(0x137, float:4.36E-43)
                return r2
            L_0x00a2:
                r2 = 304(0x130, float:4.26E-43)
                return r2
            L_0x00a5:
                r2 = 301(0x12d, float:4.22E-43)
                return r2
            L_0x00a8:
                r2 = 305(0x131, float:4.27E-43)
                return r2
            L_0x00ab:
                r2 = 312(0x138, float:4.37E-43)
                return r2
            L_0x00ae:
                r2 = 303(0x12f, float:4.25E-43)
                return r2
            L_0x00b1:
                r2 = 306(0x132, float:4.29E-43)
                return r2
            L_0x00b4:
                r2 = 310(0x136, float:4.34E-43)
                return r2
            L_0x00b7:
                r2 = 308(0x134, float:4.32E-43)
                return r2
            L_0x00ba:
                r2 = 307(0x133, float:4.3E-43)
                return r2
            L_0x00bd:
                r2 = 302(0x12e, float:4.23E-43)
                return r2
            L_0x00c0:
                r2 = 309(0x135, float:4.33E-43)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.v.i.a(java.lang.String):int");
        }
    }

    int a(String str);

    boolean b(int i10, float f10);

    boolean c(int i10, boolean z10);

    boolean d(int i10, String str);

    boolean setValue(int i10, int i11);
}
