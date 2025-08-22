package androidx.camera.core.impl.utils;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.CameraCaptureMetaData;
import androidx.camera.core.q1;
import androidx.camera.core.y1;
import androidx.core.util.r;
import androidx.exifinterface.media.ExifInterface;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

@RequiresApi(21)
public class ExifData {

    /* renamed from: c  reason: collision with root package name */
    private static final String f4350c = "ExifData";

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f4351d = false;

    /* renamed from: e  reason: collision with root package name */
    static final String[] f4352e = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: f  reason: collision with root package name */
    static final String f4353f = "ExifIFDPointer";

    /* renamed from: g  reason: collision with root package name */
    static final String f4354g = "GPSInfoIFDPointer";

    /* renamed from: h  reason: collision with root package name */
    static final String f4355h = "InteroperabilityIFDPointer";

    /* renamed from: i  reason: collision with root package name */
    static final String f4356i = "SubIFDPointer";

    /* renamed from: j  reason: collision with root package name */
    private static final p[] f4357j;

    /* renamed from: k  reason: collision with root package name */
    private static final p[] f4358k;

    /* renamed from: l  reason: collision with root package name */
    private static final p[] f4359l;

    /* renamed from: m  reason: collision with root package name */
    static final p[] f4360m = {new p(f4356i, 330, 4), new p(f4353f, 34665, 4), new p(f4354g, 34853, 4), new p(f4355h, 40965, 4)};

    /* renamed from: n  reason: collision with root package name */
    private static final p[] f4361n;

    /* renamed from: o  reason: collision with root package name */
    static final p[][] f4362o;

    /* renamed from: p  reason: collision with root package name */
    static final int f4363p = 0;

    /* renamed from: q  reason: collision with root package name */
    static final int f4364q = 1;

    /* renamed from: r  reason: collision with root package name */
    static final int f4365r = 2;

    /* renamed from: s  reason: collision with root package name */
    static final int f4366s = 3;

    /* renamed from: t  reason: collision with root package name */
    static final HashSet<String> f4367t = new HashSet<>(Arrays.asList(new String[]{ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_GPS_TIMESTAMP}));

    /* renamed from: u  reason: collision with root package name */
    private static final int f4368u = 1000;

    /* renamed from: a  reason: collision with root package name */
    private final List<Map<String, n>> f4369a;

    /* renamed from: b  reason: collision with root package name */
    private final ByteOrder f4370b;

    public enum WhiteBalanceMode {
        AUTO,
        MANUAL
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4371a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f4372b;

        /* JADX WARNING: Can't wrap try/catch for region: R(10:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        static {
            /*
                androidx.camera.core.impl.utils.ExifData$WhiteBalanceMode[] r0 = androidx.camera.core.impl.utils.ExifData.WhiteBalanceMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f4372b = r0
                r1 = 1
                androidx.camera.core.impl.utils.ExifData$WhiteBalanceMode r2 = androidx.camera.core.impl.utils.ExifData.WhiteBalanceMode.AUTO     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f4372b     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.impl.utils.ExifData$WhiteBalanceMode r3 = androidx.camera.core.impl.utils.ExifData.WhiteBalanceMode.MANUAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                androidx.camera.core.impl.CameraCaptureMetaData$FlashState[] r2 = androidx.camera.core.impl.CameraCaptureMetaData.FlashState.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f4371a = r2
                androidx.camera.core.impl.CameraCaptureMetaData$FlashState r3 = androidx.camera.core.impl.CameraCaptureMetaData.FlashState.READY     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = f4371a     // Catch:{ NoSuchFieldError -> 0x0038 }
                androidx.camera.core.impl.CameraCaptureMetaData$FlashState r2 = androidx.camera.core.impl.CameraCaptureMetaData.FlashState.NONE     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r0 = f4371a     // Catch:{ NoSuchFieldError -> 0x0043 }
                androidx.camera.core.impl.CameraCaptureMetaData$FlashState r1 = androidx.camera.core.impl.CameraCaptureMetaData.FlashState.FIRED     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.ExifData.a.<clinit>():void");
        }
    }

    public static final class b {

        /* renamed from: c  reason: collision with root package name */
        private static final Pattern f4373c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: d  reason: collision with root package name */
        private static final Pattern f4374d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: e  reason: collision with root package name */
        private static final Pattern f4375e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: f  reason: collision with root package name */
        private static final int f4376f = 19;

        /* renamed from: g  reason: collision with root package name */
        static final List<HashMap<String, p>> f4377g = Collections.list(new a());

        /* renamed from: a  reason: collision with root package name */
        final List<Map<String, n>> f4378a = Collections.list(new C0033b());

        /* renamed from: b  reason: collision with root package name */
        private final ByteOrder f4379b;

        class a implements Enumeration<HashMap<String, p>> {

            /* renamed from: j0  reason: collision with root package name */
            int f4380j0 = 0;

            a() {
            }

            /* renamed from: a */
            public HashMap<String, p> nextElement() {
                HashMap<String, p> hashMap = new HashMap<>();
                for (p pVar : ExifData.f4362o[this.f4380j0]) {
                    hashMap.put(pVar.f4529b, pVar);
                }
                this.f4380j0++;
                return hashMap;
            }

            public boolean hasMoreElements() {
                return this.f4380j0 < ExifData.f4362o.length;
            }
        }

        /* renamed from: androidx.camera.core.impl.utils.ExifData$b$b  reason: collision with other inner class name */
        class C0033b implements Enumeration<Map<String, n>> {

            /* renamed from: j0  reason: collision with root package name */
            int f4381j0 = 0;

            C0033b() {
            }

            /* renamed from: a */
            public Map<String, n> nextElement() {
                this.f4381j0++;
                return new HashMap();
            }

            public boolean hasMoreElements() {
                return this.f4381j0 < ExifData.f4362o.length;
            }
        }

        class c implements Enumeration<Map<String, n>> {

            /* renamed from: j0  reason: collision with root package name */
            final Enumeration<Map<String, n>> f4383j0;

            c() {
                this.f4383j0 = Collections.enumeration(b.this.f4378a);
            }

            /* renamed from: a */
            public Map<String, n> nextElement() {
                return new HashMap(this.f4383j0.nextElement());
            }

            public boolean hasMoreElements() {
                return this.f4383j0.hasMoreElements();
            }
        }

        b(@NonNull ByteOrder byteOrder) {
            this.f4379b = byteOrder;
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(3:67|68|69) */
        /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
            java.lang.Double.parseDouble(r10);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:0x014a, code lost:
            return new android.util.Pair<>(12, -1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:72:0x0150, code lost:
            return new android.util.Pair<>(2, -1);
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x013c */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static android.util.Pair<java.lang.Integer, java.lang.Integer> b(java.lang.String r10) {
            /*
                java.lang.String r0 = ","
                boolean r1 = r10.contains(r0)
                r2 = 0
                r3 = 1
                r4 = 2
                java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                r6 = -1
                java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
                if (r1 == 0) goto L_0x00a6
                java.lang.String[] r10 = r10.split(r0, r6)
                r0 = r10[r2]
                android.util.Pair r0 = b(r0)
                java.lang.Object r1 = r0.first
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r1 = r1.intValue()
                if (r1 != r4) goto L_0x0029
                return r0
            L_0x0029:
                int r1 = r10.length
                if (r3 >= r1) goto L_0x00a5
                r1 = r10[r3]
                android.util.Pair r1 = b(r1)
                java.lang.Object r2 = r1.first
                java.lang.Integer r2 = (java.lang.Integer) r2
                java.lang.Object r4 = r0.first
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L_0x004d
                java.lang.Object r2 = r1.second
                java.lang.Integer r2 = (java.lang.Integer) r2
                java.lang.Object r4 = r0.first
                boolean r2 = r2.equals(r4)
                if (r2 == 0) goto L_0x004b
                goto L_0x004d
            L_0x004b:
                r2 = r6
                goto L_0x0055
            L_0x004d:
                java.lang.Object r2 = r0.first
                java.lang.Integer r2 = (java.lang.Integer) r2
                int r2 = r2.intValue()
            L_0x0055:
                java.lang.Object r4 = r0.second
                java.lang.Integer r4 = (java.lang.Integer) r4
                int r4 = r4.intValue()
                if (r4 == r6) goto L_0x0080
                java.lang.Object r4 = r1.first
                java.lang.Integer r4 = (java.lang.Integer) r4
                java.lang.Object r8 = r0.second
                boolean r4 = r4.equals(r8)
                if (r4 != 0) goto L_0x0077
                java.lang.Object r1 = r1.second
                java.lang.Integer r1 = (java.lang.Integer) r1
                java.lang.Object r4 = r0.second
                boolean r1 = r1.equals(r4)
                if (r1 == 0) goto L_0x0080
            L_0x0077:
                java.lang.Object r1 = r0.second
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r1 = r1.intValue()
                goto L_0x0081
            L_0x0080:
                r1 = r6
            L_0x0081:
                if (r2 != r6) goto L_0x008b
                if (r1 != r6) goto L_0x008b
                android.util.Pair r10 = new android.util.Pair
                r10.<init>(r5, r7)
                return r10
            L_0x008b:
                if (r2 != r6) goto L_0x0097
                android.util.Pair r0 = new android.util.Pair
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.<init>(r1, r7)
                goto L_0x00a2
            L_0x0097:
                if (r1 != r6) goto L_0x00a2
                android.util.Pair r0 = new android.util.Pair
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                r0.<init>(r1, r7)
            L_0x00a2:
                int r3 = r3 + 1
                goto L_0x0029
            L_0x00a5:
                return r0
            L_0x00a6:
                java.lang.String r0 = "/"
                boolean r1 = r10.contains(r0)
                r8 = 0
                if (r1 == 0) goto L_0x0105
                java.lang.String[] r10 = r10.split(r0, r6)
                int r0 = r10.length
                if (r0 != r4) goto L_0x00ff
                r0 = r10[r2]     // Catch:{ NumberFormatException -> 0x00ff }
                double r0 = java.lang.Double.parseDouble(r0)     // Catch:{ NumberFormatException -> 0x00ff }
                long r0 = (long) r0     // Catch:{ NumberFormatException -> 0x00ff }
                r10 = r10[r3]     // Catch:{ NumberFormatException -> 0x00ff }
                double r2 = java.lang.Double.parseDouble(r10)     // Catch:{ NumberFormatException -> 0x00ff }
                long r2 = (long) r2     // Catch:{ NumberFormatException -> 0x00ff }
                int r10 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                r4 = 10
                if (r10 < 0) goto L_0x00f5
                int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r10 >= 0) goto L_0x00d0
                goto L_0x00f5
            L_0x00d0:
                r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
                int r10 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                r0 = 5
                if (r10 > 0) goto L_0x00eb
                int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r10 <= 0) goto L_0x00dd
                goto L_0x00eb
            L_0x00dd:
                android.util.Pair r10 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x00ff }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ NumberFormatException -> 0x00ff }
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NumberFormatException -> 0x00ff }
                r10.<init>(r1, r0)     // Catch:{ NumberFormatException -> 0x00ff }
                return r10
            L_0x00eb:
                android.util.Pair r10 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x00ff }
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NumberFormatException -> 0x00ff }
                r10.<init>(r0, r7)     // Catch:{ NumberFormatException -> 0x00ff }
                return r10
            L_0x00f5:
                android.util.Pair r10 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x00ff }
                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch:{ NumberFormatException -> 0x00ff }
                r10.<init>(r0, r7)     // Catch:{ NumberFormatException -> 0x00ff }
                return r10
            L_0x00ff:
                android.util.Pair r10 = new android.util.Pair
                r10.<init>(r5, r7)
                return r10
            L_0x0105:
                long r0 = java.lang.Long.parseLong(r10)     // Catch:{ NumberFormatException -> 0x013c }
                int r2 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                r3 = 4
                if (r2 < 0) goto L_0x0124
                r8 = 65535(0xffff, double:3.23786E-319)
                int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                if (r0 > 0) goto L_0x0124
                android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x013c }
                r1 = 3
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x013c }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x013c }
                r0.<init>(r1, r2)     // Catch:{ NumberFormatException -> 0x013c }
                return r0
            L_0x0124:
                if (r2 >= 0) goto L_0x0132
                android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x013c }
                r1 = 9
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x013c }
                r0.<init>(r1, r7)     // Catch:{ NumberFormatException -> 0x013c }
                return r0
            L_0x0132:
                android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x013c }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x013c }
                r0.<init>(r1, r7)     // Catch:{ NumberFormatException -> 0x013c }
                return r0
            L_0x013c:
                java.lang.Double.parseDouble(r10)     // Catch:{ NumberFormatException -> 0x014b }
                android.util.Pair r10 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x014b }
                r0 = 12
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NumberFormatException -> 0x014b }
                r10.<init>(r0, r7)     // Catch:{ NumberFormatException -> 0x014b }
                return r10
            L_0x014b:
                android.util.Pair r10 = new android.util.Pair
                r10.<init>(r5, r7)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.ExifData.b.b(java.lang.String):android.util.Pair");
        }

        private void e(@NonNull String str, @NonNull String str2, @NonNull List<Map<String, n>> list) {
            for (Map<String, n> containsKey : list) {
                if (containsKey.containsKey(str)) {
                    return;
                }
            }
            f(str, str2, list);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:56:0x018a, code lost:
            if (r7 != r0) goto L_0x02cf;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:75:0x021f, code lost:
            r0.put(r4, r7);
            r5 = r6;
            r15 = 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:93:0x02cb, code lost:
            r0.put(r4, r6);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void f(@androidx.annotation.NonNull java.lang.String r18, @androidx.annotation.Nullable java.lang.String r19, @androidx.annotation.NonNull java.util.List<java.util.Map<java.lang.String, androidx.camera.core.impl.utils.n>> r20) {
            /*
                r17 = this;
                r1 = r17
                r0 = r18
                r2 = r19
                r3 = r20
                java.lang.String r4 = "DateTime"
                boolean r4 = r4.equals(r0)
                java.lang.String r5 = " : "
                java.lang.String r6 = "Invalid value for "
                java.lang.String r7 = "ExifData"
                if (r4 != 0) goto L_0x0026
                java.lang.String r4 = "DateTimeOriginal"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L_0x0026
                java.lang.String r4 = "DateTimeDigitized"
                boolean r4 = r4.equals(r0)
                if (r4 == 0) goto L_0x006d
            L_0x0026:
                if (r2 == 0) goto L_0x006d
                java.util.regex.Pattern r4 = f4374d
                java.util.regex.Matcher r4 = r4.matcher(r2)
                boolean r4 = r4.find()
                java.util.regex.Pattern r8 = f4375e
                java.util.regex.Matcher r8 = r8.matcher(r2)
                boolean r8 = r8.find()
                int r9 = r19.length()
                r10 = 19
                if (r9 != r10) goto L_0x0054
                if (r4 != 0) goto L_0x0049
                if (r8 != 0) goto L_0x0049
                goto L_0x0054
            L_0x0049:
                if (r8 == 0) goto L_0x006d
                java.lang.String r4 = "-"
                java.lang.String r8 = ":"
                java.lang.String r2 = r2.replaceAll(r4, r8)
                goto L_0x006d
            L_0x0054:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r6)
                r3.append(r0)
                r3.append(r5)
                r3.append(r2)
                java.lang.String r0 = r3.toString()
                androidx.camera.core.y1.p(r7, r0)
                return
            L_0x006d:
                java.lang.String r4 = "ISOSpeedRatings"
                boolean r4 = r4.equals(r0)
                if (r4 == 0) goto L_0x0077
                java.lang.String r0 = "PhotographicSensitivity"
            L_0x0077:
                r4 = r0
                r0 = 2
                r8 = 1
                if (r2 == 0) goto L_0x0124
                java.util.HashSet<java.lang.String> r9 = androidx.camera.core.impl.utils.ExifData.f4367t
                boolean r9 = r9.contains(r4)
                if (r9 == 0) goto L_0x0124
                java.lang.String r9 = "GPSTimeStamp"
                boolean r9 = r4.equals(r9)
                if (r9 == 0) goto L_0x00fc
                java.util.regex.Pattern r9 = f4373c
                java.util.regex.Matcher r9 = r9.matcher(r2)
                boolean r10 = r9.find()
                if (r10 != 0) goto L_0x00b1
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r6)
                r0.append(r4)
                r0.append(r5)
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                androidx.camera.core.y1.p(r7, r0)
                return
            L_0x00b1:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r5 = r9.group(r8)
                java.lang.Object r5 = androidx.core.util.r.l(r5)
                java.lang.String r5 = (java.lang.String) r5
                int r5 = java.lang.Integer.parseInt(r5)
                r2.append(r5)
                java.lang.String r5 = "/1,"
                r2.append(r5)
                java.lang.String r6 = r9.group(r0)
                java.lang.Object r6 = androidx.core.util.r.l(r6)
                java.lang.String r6 = (java.lang.String) r6
                int r6 = java.lang.Integer.parseInt(r6)
                r2.append(r6)
                r2.append(r5)
                r5 = 3
                java.lang.String r5 = r9.group(r5)
                java.lang.Object r5 = androidx.core.util.r.l(r5)
                java.lang.String r5 = (java.lang.String) r5
                int r5 = java.lang.Integer.parseInt(r5)
                r2.append(r5)
                java.lang.String r5 = "/1"
                r2.append(r5)
                java.lang.String r2 = r2.toString()
                goto L_0x0124
            L_0x00fc:
                double r9 = java.lang.Double.parseDouble(r2)     // Catch:{ NumberFormatException -> 0x010a }
                androidx.camera.core.impl.utils.q r11 = new androidx.camera.core.impl.utils.q     // Catch:{ NumberFormatException -> 0x010a }
                r11.<init>(r9)     // Catch:{ NumberFormatException -> 0x010a }
                java.lang.String r2 = r11.toString()     // Catch:{ NumberFormatException -> 0x010a }
                goto L_0x0124
            L_0x010a:
                r0 = move-exception
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r6)
                r3.append(r4)
                r3.append(r5)
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                androidx.camera.core.y1.q(r7, r2, r0)
                return
            L_0x0124:
                r5 = 0
                r6 = r5
            L_0x0126:
                androidx.camera.core.impl.utils.p[][] r7 = androidx.camera.core.impl.utils.ExifData.f4362o
                int r7 = r7.length
                if (r6 >= r7) goto L_0x02d8
                java.util.List<java.util.HashMap<java.lang.String, androidx.camera.core.impl.utils.p>> r7 = f4377g
                java.lang.Object r7 = r7.get(r6)
                java.util.HashMap r7 = (java.util.HashMap) r7
                java.lang.Object r7 = r7.get(r4)
                androidx.camera.core.impl.utils.p r7 = (androidx.camera.core.impl.utils.p) r7
                if (r7 == 0) goto L_0x02cf
                if (r2 != 0) goto L_0x0148
                java.lang.Object r7 = r3.get(r6)
                java.util.Map r7 = (java.util.Map) r7
                r7.remove(r4)
                goto L_0x02cf
            L_0x0148:
                android.util.Pair r9 = b(r2)
                int r10 = r7.f4530c
                java.lang.Object r11 = r9.first
                java.lang.Integer r11 = (java.lang.Integer) r11
                int r11 = r11.intValue()
                r12 = -1
                if (r10 == r11) goto L_0x018d
                int r10 = r7.f4530c
                java.lang.Object r11 = r9.second
                java.lang.Integer r11 = (java.lang.Integer) r11
                int r11 = r11.intValue()
                if (r10 != r11) goto L_0x0166
                goto L_0x018d
            L_0x0166:
                int r10 = r7.f4531d
                if (r10 == r12) goto L_0x0183
                java.lang.Object r11 = r9.first
                java.lang.Integer r11 = (java.lang.Integer) r11
                int r11 = r11.intValue()
                if (r10 == r11) goto L_0x0180
                int r10 = r7.f4531d
                java.lang.Object r9 = r9.second
                java.lang.Integer r9 = (java.lang.Integer) r9
                int r9 = r9.intValue()
                if (r10 != r9) goto L_0x0183
            L_0x0180:
                int r7 = r7.f4531d
                goto L_0x018f
            L_0x0183:
                int r7 = r7.f4530c
                if (r7 == r8) goto L_0x018f
                r9 = 7
                if (r7 == r9) goto L_0x018f
                if (r7 != r0) goto L_0x02cf
                goto L_0x018f
            L_0x018d:
                int r7 = r7.f4530c
            L_0x018f:
                java.lang.String r9 = "/"
                java.lang.String r10 = ","
                switch(r7) {
                    case 1: goto L_0x02bf;
                    case 2: goto L_0x02b2;
                    case 3: goto L_0x028d;
                    case 4: goto L_0x0268;
                    case 5: goto L_0x0226;
                    case 6: goto L_0x0196;
                    case 7: goto L_0x02b2;
                    case 8: goto L_0x0196;
                    case 9: goto L_0x01fd;
                    case 10: goto L_0x01bf;
                    case 11: goto L_0x0196;
                    case 12: goto L_0x0198;
                    default: goto L_0x0196;
                }
            L_0x0196:
                goto L_0x02cf
            L_0x0198:
                java.lang.String[] r7 = r2.split(r10, r12)
                int r9 = r7.length
                double[] r9 = new double[r9]
                r10 = r5
            L_0x01a0:
                int r11 = r7.length
                if (r10 >= r11) goto L_0x01ae
                r11 = r7[r10]
                double r11 = java.lang.Double.parseDouble(r11)
                r9[r10] = r11
                int r10 = r10 + 1
                goto L_0x01a0
            L_0x01ae:
                java.lang.Object r7 = r3.get(r6)
                java.util.Map r7 = (java.util.Map) r7
                java.nio.ByteOrder r10 = r1.f4379b
                androidx.camera.core.impl.utils.n r9 = androidx.camera.core.impl.utils.n.c(r9, r10)
                r7.put(r4, r9)
                goto L_0x02cf
            L_0x01bf:
                java.lang.String[] r7 = r2.split(r10, r12)
                int r10 = r7.length
                androidx.camera.core.impl.utils.q[] r10 = new androidx.camera.core.impl.utils.q[r10]
                r11 = r5
            L_0x01c7:
                int r13 = r7.length
                if (r11 >= r13) goto L_0x01ee
                r13 = r7[r11]
                java.lang.String[] r13 = r13.split(r9, r12)
                androidx.camera.core.impl.utils.q r14 = new androidx.camera.core.impl.utils.q
                r15 = r13[r5]
                double r0 = java.lang.Double.parseDouble(r15)
                long r0 = (long) r0
                r13 = r13[r8]
                r15 = r9
                double r8 = java.lang.Double.parseDouble(r13)
                long r8 = (long) r8
                r14.<init>(r0, r8)
                r10[r11] = r14
                int r11 = r11 + 1
                r9 = r15
                r0 = 2
                r8 = 1
                r1 = r17
                goto L_0x01c7
            L_0x01ee:
                java.lang.Object r0 = r3.get(r6)
                java.util.Map r0 = (java.util.Map) r0
                r1 = r17
                java.nio.ByteOrder r7 = r1.f4379b
                androidx.camera.core.impl.utils.n r7 = androidx.camera.core.impl.utils.n.g(r10, r7)
                goto L_0x021f
            L_0x01fd:
                java.lang.String[] r0 = r2.split(r10, r12)
                int r7 = r0.length
                int[] r7 = new int[r7]
                r8 = r5
            L_0x0205:
                int r9 = r0.length
                if (r8 >= r9) goto L_0x0213
                r9 = r0[r8]
                int r9 = java.lang.Integer.parseInt(r9)
                r7[r8] = r9
                int r8 = r8 + 1
                goto L_0x0205
            L_0x0213:
                java.lang.Object r0 = r3.get(r6)
                java.util.Map r0 = (java.util.Map) r0
                java.nio.ByteOrder r8 = r1.f4379b
                androidx.camera.core.impl.utils.n r7 = androidx.camera.core.impl.utils.n.e(r7, r8)
            L_0x021f:
                r0.put(r4, r7)
                r5 = r6
                r15 = 1
                goto L_0x02d1
            L_0x0226:
                r15 = r9
                java.lang.String[] r0 = r2.split(r10, r12)
                int r7 = r0.length
                androidx.camera.core.impl.utils.q[] r7 = new androidx.camera.core.impl.utils.q[r7]
                r8 = r5
            L_0x022f:
                int r9 = r0.length
                if (r8 >= r9) goto L_0x0258
                r9 = r0[r8]
                r10 = r15
                java.lang.String[] r9 = r9.split(r10, r12)
                androidx.camera.core.impl.utils.q r11 = new androidx.camera.core.impl.utils.q
                r13 = r9[r5]
                double r13 = java.lang.Double.parseDouble(r13)
                long r13 = (long) r13
                r15 = 1
                r9 = r9[r15]
                r16 = r6
                double r5 = java.lang.Double.parseDouble(r9)
                long r5 = (long) r5
                r11.<init>(r13, r5)
                r7[r8] = r11
                int r8 = r8 + 1
                r15 = r10
                r6 = r16
                r5 = 0
                goto L_0x022f
            L_0x0258:
                r5 = r6
                r15 = 1
                java.lang.Object r0 = r3.get(r5)
                java.util.Map r0 = (java.util.Map) r0
                java.nio.ByteOrder r6 = r1.f4379b
                androidx.camera.core.impl.utils.n r6 = androidx.camera.core.impl.utils.n.l(r7, r6)
                goto L_0x02cb
            L_0x0268:
                r5 = r6
                r15 = r8
                java.lang.String[] r0 = r2.split(r10, r12)
                int r6 = r0.length
                long[] r6 = new long[r6]
                r7 = 0
            L_0x0272:
                int r8 = r0.length
                if (r7 >= r8) goto L_0x0280
                r8 = r0[r7]
                long r8 = java.lang.Long.parseLong(r8)
                r6[r7] = r8
                int r7 = r7 + 1
                goto L_0x0272
            L_0x0280:
                java.lang.Object r0 = r3.get(r5)
                java.util.Map r0 = (java.util.Map) r0
                java.nio.ByteOrder r7 = r1.f4379b
                androidx.camera.core.impl.utils.n r6 = androidx.camera.core.impl.utils.n.j(r6, r7)
                goto L_0x02cb
            L_0x028d:
                r5 = r6
                r15 = r8
                java.lang.String[] r0 = r2.split(r10, r12)
                int r6 = r0.length
                int[] r6 = new int[r6]
                r7 = 0
            L_0x0297:
                int r8 = r0.length
                if (r7 >= r8) goto L_0x02a5
                r8 = r0[r7]
                int r8 = java.lang.Integer.parseInt(r8)
                r6[r7] = r8
                int r7 = r7 + 1
                goto L_0x0297
            L_0x02a5:
                java.lang.Object r0 = r3.get(r5)
                java.util.Map r0 = (java.util.Map) r0
                java.nio.ByteOrder r7 = r1.f4379b
                androidx.camera.core.impl.utils.n r6 = androidx.camera.core.impl.utils.n.n(r6, r7)
                goto L_0x02cb
            L_0x02b2:
                r5 = r6
                r15 = r8
                java.lang.Object r0 = r3.get(r5)
                java.util.Map r0 = (java.util.Map) r0
                androidx.camera.core.impl.utils.n r6 = androidx.camera.core.impl.utils.n.h(r2)
                goto L_0x02cb
            L_0x02bf:
                r5 = r6
                r15 = r8
                java.lang.Object r0 = r3.get(r5)
                java.util.Map r0 = (java.util.Map) r0
                androidx.camera.core.impl.utils.n r6 = androidx.camera.core.impl.utils.n.a(r2)
            L_0x02cb:
                r0.put(r4, r6)
                goto L_0x02d1
            L_0x02cf:
                r5 = r6
                r15 = r8
            L_0x02d1:
                int r6 = r5 + 1
                r8 = r15
                r0 = 2
                r5 = 0
                goto L_0x0126
            L_0x02d8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.ExifData.b.f(java.lang.String, java.lang.String, java.util.List):void");
        }

        @NonNull
        public ExifData a() {
            ArrayList list = Collections.list(new c());
            if (!((Map) list.get(1)).isEmpty()) {
                e(ExifInterface.TAG_EXPOSURE_PROGRAM, String.valueOf(0), list);
                e(ExifInterface.TAG_EXIF_VERSION, "0230", list);
                e(ExifInterface.TAG_COMPONENTS_CONFIGURATION, "1,2,3,0", list);
                e(ExifInterface.TAG_METERING_MODE, String.valueOf(0), list);
                e(ExifInterface.TAG_LIGHT_SOURCE, String.valueOf(0), list);
                e(ExifInterface.TAG_FLASHPIX_VERSION, "0100", list);
                e(ExifInterface.TAG_FOCAL_PLANE_RESOLUTION_UNIT, String.valueOf(2), list);
                e(ExifInterface.TAG_FILE_SOURCE, String.valueOf(3), list);
                e(ExifInterface.TAG_SCENE_TYPE, String.valueOf(1), list);
                e(ExifInterface.TAG_CUSTOM_RENDERED, String.valueOf(0), list);
                e(ExifInterface.TAG_SCENE_CAPTURE_TYPE, String.valueOf(0), list);
                e(ExifInterface.TAG_CONTRAST, String.valueOf(0), list);
                e(ExifInterface.TAG_SATURATION, String.valueOf(0), list);
                e(ExifInterface.TAG_SHARPNESS, String.valueOf(0), list);
            }
            if (!((Map) list.get(2)).isEmpty()) {
                e(ExifInterface.TAG_GPS_VERSION_ID, "2300", list);
                e(ExifInterface.TAG_GPS_SPEED_REF, "K", list);
                e(ExifInterface.TAG_GPS_TRACK_REF, ExifInterface.GPS_DIRECTION_TRUE, list);
                e(ExifInterface.TAG_GPS_IMG_DIRECTION_REF, ExifInterface.GPS_DIRECTION_TRUE, list);
                e(ExifInterface.TAG_GPS_DEST_BEARING_REF, ExifInterface.GPS_DIRECTION_TRUE, list);
                e(ExifInterface.TAG_GPS_DEST_DISTANCE_REF, "K", list);
            }
            return new ExifData(this.f4379b, list);
        }

        @NonNull
        public b c(@NonNull String str) {
            f(str, (String) null, this.f4378a);
            return this;
        }

        @NonNull
        public b d(@NonNull String str, @NonNull String str2) {
            f(str, str2, this.f4378a);
            return this;
        }

        @NonNull
        public b g(long j10) {
            return d(ExifInterface.TAG_EXPOSURE_TIME, String.valueOf(((double) j10) / ((double) TimeUnit.SECONDS.toNanos(1))));
        }

        @NonNull
        public b h(@NonNull CameraCaptureMetaData.FlashState flashState) {
            int i10;
            if (flashState == CameraCaptureMetaData.FlashState.UNKNOWN) {
                return this;
            }
            int i11 = a.f4371a[flashState.ordinal()];
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 2) {
                i10 = 32;
            } else if (i11 != 3) {
                y1.p(ExifData.f4350c, "Unknown flash state: " + flashState);
                return this;
            } else {
                i10 = 1;
            }
            if ((i10 & 1) == 1) {
                d(ExifInterface.TAG_LIGHT_SOURCE, String.valueOf(4));
            }
            return d(ExifInterface.TAG_FLASH, String.valueOf(i10));
        }

        @NonNull
        public b i(float f10) {
            return d(ExifInterface.TAG_FOCAL_LENGTH, new q((long) (f10 * 1000.0f), 1000).toString());
        }

        @NonNull
        public b j(int i10) {
            return d(ExifInterface.TAG_IMAGE_LENGTH, String.valueOf(i10));
        }

        @NonNull
        public b k(int i10) {
            return d(ExifInterface.TAG_IMAGE_WIDTH, String.valueOf(i10));
        }

        @NonNull
        public b l(int i10) {
            return d(ExifInterface.TAG_SENSITIVITY_TYPE, String.valueOf(3)).d(ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, String.valueOf(Math.min(65535, i10)));
        }

        @NonNull
        public b m(float f10) {
            return d(ExifInterface.TAG_F_NUMBER, String.valueOf(f10));
        }

        @NonNull
        public b n(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                y1.p(ExifData.f4350c, "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            return d(ExifInterface.TAG_ORIENTATION, String.valueOf(i11));
        }

        @NonNull
        public b o(@NonNull WhiteBalanceMode whiteBalanceMode) {
            int i10 = a.f4372b[whiteBalanceMode.ordinal()];
            return d(ExifInterface.TAG_WHITE_BALANCE, i10 != 1 ? i10 != 2 ? null : String.valueOf(1) : String.valueOf(0));
        }
    }

    static {
        p[] pVarArr = {new p(ExifInterface.TAG_IMAGE_WIDTH, 256, 3, 4), new p(ExifInterface.TAG_IMAGE_LENGTH, 257, 3, 4), new p(ExifInterface.TAG_MAKE, 271, 2), new p(ExifInterface.TAG_MODEL, 272, 2), new p(ExifInterface.TAG_ORIENTATION, 274, 3), new p(ExifInterface.TAG_X_RESOLUTION, 282, 5), new p(ExifInterface.TAG_Y_RESOLUTION, 283, 5), new p(ExifInterface.TAG_RESOLUTION_UNIT, 296, 3), new p(ExifInterface.TAG_SOFTWARE, 305, 2), new p(ExifInterface.TAG_DATETIME, 306, 2), new p(ExifInterface.TAG_Y_CB_CR_POSITIONING, 531, 3), new p(f4356i, 330, 4), new p(f4353f, 34665, 4), new p(f4354g, 34853, 4)};
        f4357j = pVarArr;
        p[] pVarArr2 = {new p(ExifInterface.TAG_EXPOSURE_TIME, 33434, 5), new p(ExifInterface.TAG_F_NUMBER, 33437, 5), new p(ExifInterface.TAG_EXPOSURE_PROGRAM, 34850, 3), new p(ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, 34855, 3), new p(ExifInterface.TAG_SENSITIVITY_TYPE, 34864, 3), new p(ExifInterface.TAG_EXIF_VERSION, 36864, 2), new p(ExifInterface.TAG_DATETIME_ORIGINAL, 36867, 2), new p(ExifInterface.TAG_DATETIME_DIGITIZED, 36868, 2), new p(ExifInterface.TAG_COMPONENTS_CONFIGURATION, 37121, 7), new p(ExifInterface.TAG_SHUTTER_SPEED_VALUE, 37377, 10), new p(ExifInterface.TAG_APERTURE_VALUE, 37378, 5), new p(ExifInterface.TAG_BRIGHTNESS_VALUE, 37379, 10), new p(ExifInterface.TAG_EXPOSURE_BIAS_VALUE, 37380, 10), new p(ExifInterface.TAG_MAX_APERTURE_VALUE, 37381, 5), new p(ExifInterface.TAG_METERING_MODE, 37383, 3), new p(ExifInterface.TAG_LIGHT_SOURCE, 37384, 3), new p(ExifInterface.TAG_FLASH, 37385, 3), new p(ExifInterface.TAG_FOCAL_LENGTH, 37386, 5), new p(ExifInterface.TAG_SUBSEC_TIME, 37520, 2), new p(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, 37521, 2), new p(ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, 37522, 2), new p(ExifInterface.TAG_FLASHPIX_VERSION, 40960, 7), new p(ExifInterface.TAG_COLOR_SPACE, 40961, 3), new p(ExifInterface.TAG_PIXEL_X_DIMENSION, 40962, 3, 4), new p(ExifInterface.TAG_PIXEL_Y_DIMENSION, 40963, 3, 4), new p(f4355h, 40965, 4), new p(ExifInterface.TAG_FOCAL_PLANE_RESOLUTION_UNIT, 41488, 3), new p(ExifInterface.TAG_SENSING_METHOD, 41495, 3), new p(ExifInterface.TAG_FILE_SOURCE, 41728, 7), new p(ExifInterface.TAG_SCENE_TYPE, 41729, 7), new p(ExifInterface.TAG_CUSTOM_RENDERED, 41985, 3), new p(ExifInterface.TAG_EXPOSURE_MODE, 41986, 3), new p(ExifInterface.TAG_WHITE_BALANCE, 41987, 3), new p(ExifInterface.TAG_SCENE_CAPTURE_TYPE, 41990, 3), new p(ExifInterface.TAG_CONTRAST, 41992, 3), new p(ExifInterface.TAG_SATURATION, 41993, 3), new p(ExifInterface.TAG_SHARPNESS, 41994, 3)};
        f4358k = pVarArr2;
        p[] pVarArr3 = {new p(ExifInterface.TAG_GPS_VERSION_ID, 0, 1), new p(ExifInterface.TAG_GPS_LATITUDE_REF, 1, 2), new p(ExifInterface.TAG_GPS_LATITUDE, 2, 5, 10), new p(ExifInterface.TAG_GPS_LONGITUDE_REF, 3, 2), new p(ExifInterface.TAG_GPS_LONGITUDE, 4, 5, 10), new p(ExifInterface.TAG_GPS_ALTITUDE_REF, 5, 1), new p(ExifInterface.TAG_GPS_ALTITUDE, 6, 5), new p(ExifInterface.TAG_GPS_TIMESTAMP, 7, 5), new p(ExifInterface.TAG_GPS_SPEED_REF, 12, 2), new p(ExifInterface.TAG_GPS_TRACK_REF, 14, 2), new p(ExifInterface.TAG_GPS_IMG_DIRECTION_REF, 16, 2), new p(ExifInterface.TAG_GPS_DEST_BEARING_REF, 23, 2), new p(ExifInterface.TAG_GPS_DEST_DISTANCE_REF, 25, 2)};
        f4359l = pVarArr3;
        p[] pVarArr4 = {new p(ExifInterface.TAG_INTEROPERABILITY_INDEX, 1, 2)};
        f4361n = pVarArr4;
        f4362o = new p[][]{pVarArr, pVarArr2, pVarArr3, pVarArr4};
    }

    ExifData(ByteOrder byteOrder, List<Map<String, n>> list) {
        r.o(list.size() == f4362o.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f4370b = byteOrder;
        this.f4369a = list;
    }

    @NonNull
    public static b a() {
        return new b(ByteOrder.BIG_ENDIAN).d(ExifInterface.TAG_ORIENTATION, String.valueOf(1)).d(ExifInterface.TAG_X_RESOLUTION, "72/1").d(ExifInterface.TAG_Y_RESOLUTION, "72/1").d(ExifInterface.TAG_RESOLUTION_UNIT, String.valueOf(2)).d(ExifInterface.TAG_Y_CB_CR_POSITIONING, String.valueOf(1)).d(ExifInterface.TAG_MAKE, Build.MANUFACTURER).d(ExifInterface.TAG_MODEL, Build.MODEL);
    }

    @NonNull
    public static ExifData b(@NonNull q1 q1Var, int i10) {
        b a10 = a();
        q1Var.e3().a(a10);
        a10.n(i10);
        return a10.k(q1Var.getWidth()).j(q1Var.getHeight()).a();
    }

    @Nullable
    private n f(@NonNull String str) {
        if (ExifInterface.TAG_ISO_SPEED_RATINGS.equals(str)) {
            str = ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY;
        }
        for (int i10 = 0; i10 < f4362o.length; i10++) {
            n nVar = (n) this.f4369a.get(i10).get(str);
            if (nVar != null) {
                return nVar;
            }
        }
        return null;
    }

    @Nullable
    public String c(@NonNull String str) {
        String str2;
        n f10 = f(str);
        if (f10 != null) {
            if (!f4367t.contains(str)) {
                return f10.q(this.f4370b);
            }
            if (str.equals(ExifInterface.TAG_GPS_TIMESTAMP)) {
                int i10 = f10.f4499a;
                if (i10 == 5 || i10 == 10) {
                    q[] qVarArr = (q[]) f10.r(this.f4370b);
                    if (qVarArr == null || qVarArr.length != 3) {
                        str2 = "Invalid GPS Timestamp array. array=" + Arrays.toString(qVarArr);
                    } else {
                        return String.format(Locale.US, "%02d:%02d:%02d", new Object[]{Integer.valueOf((int) (((float) qVarArr[0].b()) / ((float) qVarArr[0].a()))), Integer.valueOf((int) (((float) qVarArr[1].b()) / ((float) qVarArr[1].a()))), Integer.valueOf((int) (((float) qVarArr[2].b()) / ((float) qVarArr[2].a())))});
                    }
                } else {
                    str2 = "GPS Timestamp format is not rational. format=" + f10.f4499a;
                }
                y1.p(f4350c, str2);
                return null;
            }
            try {
                return Double.toString(f10.o(this.f4370b));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Map<String, n> d(int i10) {
        int length = f4362o.length;
        r.g(i10, 0, length, "Invalid IFD index: " + i10 + ". Index should be between [0, EXIF_TAGS.length] ");
        return this.f4369a.get(i10);
    }

    @NonNull
    public ByteOrder e() {
        return this.f4370b;
    }
}
