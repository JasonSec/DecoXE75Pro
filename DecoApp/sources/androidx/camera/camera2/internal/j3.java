package androidx.camera.camera2.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.compat.p0;
import androidx.camera.camera2.internal.compat.workaround.d;
import androidx.camera.camera2.internal.compat.workaround.e;
import androidx.camera.camera2.internal.compat.workaround.o;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.i2;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.utils.a;
import androidx.camera.core.impl.utils.i;
import androidx.camera.core.internal.utils.c;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.net.nntp.h;

@RequiresApi(21)
final class j3 {

    /* renamed from: q  reason: collision with root package name */
    private static final String f3241q = "SupportedSurfaceCombination";

    /* renamed from: a  reason: collision with root package name */
    private final List<h2> f3242a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, Size> f3243b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final String f3244c;

    /* renamed from: d  reason: collision with root package name */
    private final f f3245d;

    /* renamed from: e  reason: collision with root package name */
    private final b0 f3246e;

    /* renamed from: f  reason: collision with root package name */
    private final d f3247f;

    /* renamed from: g  reason: collision with root package name */
    private final e f3248g;

    /* renamed from: h  reason: collision with root package name */
    private final int f3249h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f3250i;

    /* renamed from: j  reason: collision with root package name */
    private final Map<Integer, List<Size>> f3251j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    private boolean f3252k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f3253l;
    @VisibleForTesting

    /* renamed from: m  reason: collision with root package name */
    i2 f3254m;

    /* renamed from: n  reason: collision with root package name */
    private Map<Integer, Size[]> f3255n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    private final h2 f3256o;

    /* renamed from: p  reason: collision with root package name */
    private final o f3257p;

    j3(@NonNull Context context, @NonNull String str, @NonNull p0 p0Var, @NonNull f fVar) throws CameraUnavailableException {
        this.f3252k = false;
        this.f3253l = false;
        this.f3255n = new HashMap();
        this.f3257p = new o();
        String str2 = (String) r.l(str);
        this.f3244c = str2;
        this.f3245d = (f) r.l(fVar);
        this.f3247f = new d(str);
        this.f3248g = new e();
        this.f3256o = h2.b(context);
        try {
            b0 d10 = p0Var.d(str2);
            this.f3246e = d10;
            Integer num = (Integer) d10.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f3249h = num != null ? num.intValue() : 2;
            this.f3250i = A();
            int[] iArr = (int[]) d10.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 3) {
                        this.f3252k = true;
                    } else if (i10 == 6) {
                        this.f3253l = true;
                    }
                }
            }
            h();
            i();
            a();
        } catch (CameraAccessExceptionCompat e10) {
            throw w1.a(e10);
        }
    }

    private boolean A() {
        Size size = (Size) this.f3246e.a(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
        return size == null || size.getWidth() >= size.getHeight();
    }

    private void B() {
        this.f3256o.e();
        if (this.f3254m == null) {
            i();
            return;
        }
        this.f3254m = i2.a(this.f3254m.b(), this.f3256o.d(), this.f3254m.d());
    }

    private void C(List<Size> list, Size size) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int i10 = -1;
            int i11 = 0;
            while (true) {
                int i12 = i11;
                int i13 = i10;
                i10 = i12;
                if (i10 >= list.size()) {
                    break;
                }
                Size size2 = list.get(i10);
                if (size2.getWidth() < size.getWidth() || size2.getHeight() < size.getHeight()) {
                    break;
                }
                if (i13 >= 0) {
                    arrayList.add(list.get(i13));
                }
                i11 = i10 + 1;
            }
            list.removeAll(arrayList);
        }
    }

    private void a() {
    }

    @NonNull
    private Size[] c(int i10) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f3246e.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null) {
            Size[] outputSizes = streamConfigurationMap.getOutputSizes(i10);
            if (outputSizes != null) {
                Size[] d10 = d(outputSizes, i10);
                Arrays.sort(d10, new i(true));
                return d10;
            }
            throw new IllegalArgumentException("Can not get supported output size for the format: " + i10);
        }
        throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
    }

    @NonNull
    private Size[] d(@NonNull Size[] sizeArr, int i10) {
        List<Size> e10 = e(i10);
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        arrayList.removeAll(e10);
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    @NonNull
    private List<Size> e(int i10) {
        List<Size> list = this.f3251j.get(Integer.valueOf(i10));
        if (list != null) {
            return list;
        }
        List<Size> a10 = this.f3247f.a(i10);
        this.f3251j.put(Integer.valueOf(i10), a10);
        return a10;
    }

    private Size f(int i10) {
        Size size = this.f3243b.get(Integer.valueOf(i10));
        if (size != null) {
            return size;
        }
        Size n10 = n(i10);
        this.f3243b.put(Integer.valueOf(i10), n10);
        return n10;
    }

    @Nullable
    private Size g(@Nullable Size size, int i10) {
        return (size == null || !z(i10)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    private void h() {
        this.f3242a.addAll(y2.a(this.f3249h, this.f3252k, this.f3253l));
        this.f3242a.addAll(this.f3248g.a(this.f3244c, this.f3249h));
    }

    private void i() {
        this.f3254m = i2.a(new Size(640, h.G), this.f3256o.d(), o());
    }

    @NonNull
    private Size[] j(int i10) {
        Size[] sizeArr = this.f3255n.get(Integer.valueOf(i10));
        if (sizeArr != null) {
            return sizeArr;
        }
        Size[] c10 = c(i10);
        this.f3255n.put(Integer.valueOf(i10), c10);
        return c10;
    }

    private List<List<Size>> k(List<List<Size>> list) {
        int i10 = 1;
        for (List<Size> size : list) {
            i10 *= size.size();
        }
        if (i10 != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new ArrayList());
            }
            int size2 = i10 / list.get(0).size();
            int i12 = i10;
            for (int i13 = 0; i13 < list.size(); i13++) {
                List list2 = list.get(i13);
                for (int i14 = 0; i14 < i10; i14++) {
                    ((List) arrayList.get(i14)).add((Size) list2.get((i14 % i12) / size2));
                }
                if (i13 < list.size() - 1) {
                    i12 = size2;
                    size2 /= list.get(i13 + 1).size();
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException("Failed to find supported resolutions.");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: android.util.Size[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.util.Size[] m(int r4, @androidx.annotation.NonNull androidx.camera.core.impl.ImageOutputConfig r5) {
        /*
            r3 = this;
            r0 = 0
            java.util.List r5 = r5.m(r0)
            if (r5 == 0) goto L_0x0026
            java.util.Iterator r5 = r5.iterator()
        L_0x000b:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x0026
            java.lang.Object r1 = r5.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r2 = r1.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r2 != r4) goto L_0x000b
            java.lang.Object r5 = r1.second
            r0 = r5
            android.util.Size[] r0 = (android.util.Size[]) r0
        L_0x0026:
            if (r0 == 0) goto L_0x0035
            android.util.Size[] r0 = r3.d(r0, r4)
            androidx.camera.core.impl.utils.i r4 = new androidx.camera.core.impl.utils.i
            r5 = 1
            r4.<init>(r5)
            java.util.Arrays.sort(r0, r4)
        L_0x0035:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.j3.m(int, androidx.camera.core.impl.ImageOutputConfig):android.util.Size[]");
    }

    @NonNull
    private Size o() {
        try {
            int parseInt = Integer.parseInt(this.f3244c);
            CamcorderProfile a10 = this.f3245d.b(parseInt, 1) ? this.f3245d.a(parseInt, 1) : null;
            return a10 != null ? new Size(a10.videoFrameWidth, a10.videoFrameHeight) : p(parseInt);
        } catch (NumberFormatException unused) {
            return q();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.util.Size p(int r4) {
        /*
            r3 = this;
            android.util.Size r0 = androidx.camera.core.internal.utils.c.f4600c
            androidx.camera.camera2.internal.f r1 = r3.f3245d
            r2 = 10
            boolean r1 = r1.b(r4, r2)
            if (r1 == 0) goto L_0x0013
        L_0x000c:
            androidx.camera.camera2.internal.f r1 = r3.f3245d
            android.media.CamcorderProfile r4 = r1.a(r4, r2)
            goto L_0x0048
        L_0x0013:
            androidx.camera.camera2.internal.f r1 = r3.f3245d
            r2 = 8
            boolean r1 = r1.b(r4, r2)
            if (r1 == 0) goto L_0x001e
            goto L_0x000c
        L_0x001e:
            androidx.camera.camera2.internal.f r1 = r3.f3245d
            r2 = 12
            boolean r1 = r1.b(r4, r2)
            if (r1 == 0) goto L_0x0029
            goto L_0x000c
        L_0x0029:
            androidx.camera.camera2.internal.f r1 = r3.f3245d
            r2 = 6
            boolean r1 = r1.b(r4, r2)
            if (r1 == 0) goto L_0x0033
            goto L_0x000c
        L_0x0033:
            androidx.camera.camera2.internal.f r1 = r3.f3245d
            r2 = 5
            boolean r1 = r1.b(r4, r2)
            if (r1 == 0) goto L_0x003d
            goto L_0x000c
        L_0x003d:
            androidx.camera.camera2.internal.f r1 = r3.f3245d
            r2 = 4
            boolean r1 = r1.b(r4, r2)
            if (r1 == 0) goto L_0x0047
            goto L_0x000c
        L_0x0047:
            r4 = 0
        L_0x0048:
            if (r4 == 0) goto L_0x0053
            android.util.Size r0 = new android.util.Size
            int r1 = r4.videoFrameWidth
            int r4 = r4.videoFrameHeight
            r0.<init>(r1, r4)
        L_0x0053:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.j3.p(int):android.util.Size");
    }

    @NonNull
    private Size q() {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f3246e.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null) {
            Size[] outputSizes = streamConfigurationMap.getOutputSizes(MediaRecorder.class);
            if (outputSizes == null) {
                return c.f4600c;
            }
            Arrays.sort(outputSizes, new i(true));
            for (Size size : outputSizes) {
                int width = size.getWidth();
                Size size2 = c.f4601d;
                if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                    return size;
                }
            }
            return c.f4600c;
        }
        throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0046, code lost:
        if (r4.f3250i != false) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004b, code lost:
        if (r4.f3250i != false) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0076, code lost:
        if (r4.f3250i != false) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007b, code lost:
        r5 = androidx.camera.core.impl.utils.a.f4388d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0080, code lost:
        if (r4.f3250i != false) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0082, code lost:
        r5 = androidx.camera.core.impl.utils.a.f4385a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0085, code lost:
        r5 = androidx.camera.core.impl.utils.a.f4386b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.util.Rational t(@androidx.annotation.NonNull androidx.camera.core.impl.ImageOutputConfig r5) {
        /*
            r4 = this;
            androidx.camera.camera2.internal.compat.workaround.TargetAspectRatio r0 = new androidx.camera.camera2.internal.compat.workaround.TargetAspectRatio
            r0.<init>()
            java.lang.String r1 = r4.f3244c
            androidx.camera.camera2.internal.compat.b0 r2 = r4.f3246e
            int r0 = r0.a(r1, r2)
            if (r0 == 0) goto L_0x007e
            r1 = 1
            if (r0 == r1) goto L_0x0074
            r2 = 2
            if (r0 == r2) goto L_0x0060
            r2 = 3
            r3 = 0
            if (r0 == r2) goto L_0x001b
            goto L_0x0088
        L_0x001b:
            android.util.Size r0 = r4.u(r5)
            boolean r2 = r5.D()
            if (r2 == 0) goto L_0x0050
            int r5 = r5.G()
            if (r5 == 0) goto L_0x0049
            if (r5 == r1) goto L_0x0044
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Undefined target aspect ratio: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "SupportedSurfaceCombination"
            androidx.camera.core.y1.c(r0, r5)
            goto L_0x0088
        L_0x0044:
            boolean r5 = r4.f3250i
            if (r5 == 0) goto L_0x007b
            goto L_0x0078
        L_0x0049:
            boolean r5 = r4.f3250i
            if (r5 == 0) goto L_0x0085
            goto L_0x0082
        L_0x004e:
            r3 = r5
            goto L_0x0088
        L_0x0050:
            if (r0 == 0) goto L_0x0088
            android.util.Rational r3 = new android.util.Rational
            int r5 = r0.getWidth()
            int r0 = r0.getHeight()
            r3.<init>(r5, r0)
            goto L_0x0088
        L_0x0060:
            r5 = 256(0x100, float:3.59E-43)
            android.util.Size r5 = r4.f(r5)
            android.util.Rational r3 = new android.util.Rational
            int r0 = r5.getWidth()
            int r5 = r5.getHeight()
            r3.<init>(r0, r5)
            goto L_0x0088
        L_0x0074:
            boolean r5 = r4.f3250i
            if (r5 == 0) goto L_0x007b
        L_0x0078:
            android.util.Rational r5 = androidx.camera.core.impl.utils.a.f4387c
            goto L_0x004e
        L_0x007b:
            android.util.Rational r5 = androidx.camera.core.impl.utils.a.f4388d
            goto L_0x004e
        L_0x007e:
            boolean r5 = r4.f3250i
            if (r5 == 0) goto L_0x0085
        L_0x0082:
            android.util.Rational r5 = androidx.camera.core.impl.utils.a.f4385a
            goto L_0x004e
        L_0x0085:
            android.util.Rational r5 = androidx.camera.core.impl.utils.a.f4386b
            goto L_0x004e
        L_0x0088:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.j3.t(androidx.camera.core.impl.ImageOutputConfig):android.util.Rational");
    }

    @Nullable
    private Size u(@NonNull ImageOutputConfig imageOutputConfig) {
        return g(imageOutputConfig.S((Size) null), imageOutputConfig.I(0));
    }

    private List<Integer> v(List<o2<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        for (o2<?> F : list) {
            int F2 = F.F(0);
            if (!arrayList2.contains(Integer.valueOf(F2))) {
                arrayList2.add(Integer.valueOf(F2));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        for (Integer intValue : arrayList2) {
            int intValue2 = intValue.intValue();
            for (o2 next : list) {
                if (intValue2 == next.F(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(next)));
                }
            }
        }
        return arrayList;
    }

    private Map<Rational, List<Size>> w(List<Size> list) {
        HashMap hashMap = new HashMap();
        hashMap.put(a.f4385a, new ArrayList());
        hashMap.put(a.f4387c, new ArrayList());
        for (Size next : list) {
            Rational rational = null;
            for (Rational rational2 : hashMap.keySet()) {
                if (a.a(next, rational2)) {
                    List list2 = (List) hashMap.get(rational2);
                    if (!list2.contains(next)) {
                        list2.add(next);
                    }
                    rational = rational2;
                }
            }
            if (rational == null) {
                hashMap.put(new Rational(next.getWidth(), next.getHeight()), new ArrayList(Collections.singleton(next)));
            }
        }
        return hashMap;
    }

    private boolean z(int i10) {
        Integer num = (Integer) this.f3246e.a(CameraCharacteristics.SENSOR_ORIENTATION);
        r.m(num, "Camera HAL in bad state, unable to retrieve the SENSOR_ORIENTATION");
        int c10 = androidx.camera.core.impl.utils.d.c(i10);
        Integer num2 = (Integer) this.f3246e.a(CameraCharacteristics.LENS_FACING);
        r.m(num2, "Camera HAL in bad state, unable to retrieve the LENS_FACING");
        int b10 = androidx.camera.core.impl.utils.d.b(c10, num.intValue(), 1 == num2.intValue());
        return b10 == 90 || b10 == 270;
    }

    /* access modifiers changed from: package-private */
    public SurfaceConfig D(int i10, Size size) {
        return SurfaceConfig.f(i10, size, this.f3254m);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0007 A[LOOP:0: B:1:0x0007->B:4:0x0017, LOOP_START, PHI: r1 
      PHI: (r1v1 boolean) = (r1v0 boolean), (r1v5 boolean) binds: [B:0:0x0000, B:4:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(java.util.List<androidx.camera.core.impl.SurfaceConfig> r4) {
        /*
            r3 = this;
            java.util.List<androidx.camera.core.impl.h2> r0 = r3.f3242a
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0007:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0019
            java.lang.Object r1 = r0.next()
            androidx.camera.core.impl.h2 r1 = (androidx.camera.core.impl.h2) r1
            boolean r1 = r1.e(r4)
            if (r1 == 0) goto L_0x0007
        L_0x0019:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.j3.b(java.util.List):boolean");
    }

    /* access modifiers changed from: package-private */
    public String l() {
        return this.f3244c;
    }

    /* access modifiers changed from: package-private */
    public Size n(int i10) {
        return (Size) Collections.max(Arrays.asList(j(i10)), new i());
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Map<o2<?>, Size> r(@NonNull List<androidx.camera.core.impl.a> list, @NonNull List<o2<?>> list2) {
        HashMap hashMap;
        B();
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.a d10 : list) {
            arrayList.add(d10.d());
        }
        for (o2<?> o10 : list2) {
            arrayList.add(SurfaceConfig.f(o10.o(), new Size(640, h.G), this.f3254m));
        }
        if (b(arrayList)) {
            List<Integer> v10 = v(list2);
            ArrayList arrayList2 = new ArrayList();
            for (Integer intValue : v10) {
                arrayList2.add(s(list2.get(intValue.intValue())));
            }
            Iterator<List<Size>> it2 = k(arrayList2).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    hashMap = null;
                    break;
                }
                List next = it2.next();
                ArrayList arrayList3 = new ArrayList();
                for (androidx.camera.core.impl.a d11 : list) {
                    arrayList3.add(d11.d());
                }
                for (int i10 = 0; i10 < next.size(); i10++) {
                    arrayList3.add(SurfaceConfig.f(list2.get(v10.get(i10).intValue()).o(), (Size) next.get(i10), this.f3254m));
                }
                if (b(arrayList3)) {
                    hashMap = new HashMap();
                    for (o2 next2 : list2) {
                        hashMap.put(next2, (Size) next.get(v10.indexOf(Integer.valueOf(list2.indexOf(next2)))));
                    }
                }
            }
            if (hashMap != null) {
                return hashMap;
            }
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f3244c + " and Hardware level: " + this.f3249h + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list2);
        }
        throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f3244c + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + list2);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public List<Size> s(@NonNull o2<?> o2Var) {
        int o10 = o2Var.o();
        ImageOutputConfig imageOutputConfig = (ImageOutputConfig) o2Var;
        Size[] m10 = m(o10, imageOutputConfig);
        if (m10 == null) {
            m10 = j(o10);
        }
        ArrayList arrayList = new ArrayList();
        Size k10 = imageOutputConfig.k((Size) null);
        Size n10 = n(o10);
        if (k10 == null || c.a(n10) < c.a(k10)) {
            k10 = n10;
        }
        Arrays.sort(m10, new i(true));
        Size u10 = u(imageOutputConfig);
        Size size = c.f4599b;
        int a10 = c.a(size);
        if (c.a(k10) < a10) {
            size = c.f4598a;
        } else if (u10 != null && c.a(u10) < a10) {
            size = u10;
        }
        for (Size size2 : m10) {
            if (c.a(size2) <= c.a(k10) && c.a(size2) >= c.a(size) && !arrayList.contains(size2)) {
                arrayList.add(size2);
            }
        }
        if (!arrayList.isEmpty()) {
            Rational t10 = t(imageOutputConfig);
            if (u10 == null) {
                u10 = imageOutputConfig.M((Size) null);
            }
            ArrayList arrayList2 = new ArrayList();
            new HashMap();
            if (t10 == null) {
                arrayList2.addAll(arrayList);
                if (u10 != null) {
                    C(arrayList2, u10);
                }
            } else {
                Map<Rational, List<Size>> w10 = w(arrayList);
                if (u10 != null) {
                    for (Rational rational : w10.keySet()) {
                        C(w10.get(rational), u10);
                    }
                }
                ArrayList<Rational> arrayList3 = new ArrayList<>(w10.keySet());
                Collections.sort(arrayList3, new a.C0034a(t10));
                for (Rational rational2 : arrayList3) {
                    for (Size size3 : w10.get(rational2)) {
                        if (!arrayList2.contains(size3)) {
                            arrayList2.add(size3);
                        }
                    }
                }
            }
            return this.f3257p.a(SurfaceConfig.d(o2Var.o()), arrayList2);
        }
        throw new IllegalArgumentException("Can not get supported output size under supported maximum for the format: " + o10);
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        return this.f3253l;
    }

    /* access modifiers changed from: package-private */
    public boolean y() {
        return this.f3252k;
    }
}
