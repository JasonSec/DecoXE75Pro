package com.tplink.tpresourceupdate.resourceload;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import com.tplink.tpresourceupdate.enums.Qualifier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import kotlin.text.Regex;
import kotlin.text.k;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010(\u001a\u00020$\u0012\u0006\u0010*\u001a\u00020\u0012¢\u0006\u0004\bU\u0010VJB\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\tH\u0002JB\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\tH\u0002JJ\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\tH\u0002JV\u0010\u0019\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00152\u0006\u0010\u0018\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\tH\u0002J\u001c\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015JD\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\"0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015R\u0017\u0010(\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0014\u0010*\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010/R\u0014\u00102\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u00101R\u0014\u00103\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u00101R\u0014\u00104\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u00101R\u0014\u00105\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u00101R\u0014\u00107\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00101R\u0014\u00109\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00101R\u0014\u0010;\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u00101R\u0014\u0010=\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u00101R\u0014\u0010?\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u00101R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u00101R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010,R\u0014\u0010D\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u00101R\u0014\u0010F\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u00101R\u0014\u0010H\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u00101R\u0014\u0010J\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u00101R\u0014\u0010L\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u00101R\u0014\u0010N\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010)R\u0014\u0010P\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010)R\u0014\u0010R\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010)R\u0014\u0010T\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bS\u00101¨\u0006W"}, d2 = {"Lcom/tplink/tpresourceupdate/resourceload/f;", "", "Lkotlin/text/Regex;", "regex", "", "key", "", "remainingFolders", "", "", "folderScores", "currentBitPosition", "Lkotlin/d1;", "g", "systemNumber", "f", "keywordFirst", "keywordLast", "", "isMatchFirst", "h", "", "keywordList", "valueRangeList", "systemValue", "e", "dpi", "b", "filePathDefault", "localeList", "c", "folders", "isRTL", "isNightMode", "Lkotlin/Pair;", "d", "Landroid/content/Context;", "a", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "Z", "mResIsFromCloud", "Lcom/tplink/tpresourceupdate/enums/Qualifier;", "Ljava/util/List;", "qualifierPriority", "Landroid/content/res/Configuration;", "Landroid/content/res/Configuration;", "configuration", "I", "mcc", "mnc", "smallestWidth", "availableWidth", "i", "availableHeight", "j", "screenSize", "k", "screenAspect", "l", "uiMode", "m", "screenOrientation", "n", "o", "dpiFallback", "p", "touchScreen", "q", "keyboardAvailability", "r", "textInputMethod", "s", "navigationKey", "t", "navigation", "u", "roundScreen", "v", "wideColorGamut", "w", "hdr", "x", "platformVersion", "<init>", "(Landroid/content/Context;Z)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f80096a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f80097b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<Qualifier> f80098c = CollectionsKt__CollectionsKt.M(Qualifier.MCC, Qualifier.MNC, Qualifier.LANGUAGE, Qualifier.REGION, Qualifier.LAYOUT_DIRECTION, Qualifier.SMALLEST_WIDTH, Qualifier.AVAILABLE_WIDTH, Qualifier.AVAILABLE_HEIGHT, Qualifier.SCREEN_SIZE, Qualifier.SCREEN_ASPECT, Qualifier.ROUND_SCREEN, Qualifier.WIDE_COLOR_GAMUT, Qualifier.HDR, Qualifier.SCREEN_ORIENTATION, Qualifier.UI_MODE, Qualifier.NIGHT_MODE, Qualifier.DPI, Qualifier.TOUCHSCREEN_TYPE, Qualifier.KEYBOARD_AVAILABILITY, Qualifier.TEXT_INPUT_METHOD, Qualifier.NAVIGATION_KEY, Qualifier.NONTOUCH_NAVIGATION, Qualifier.PLATFORM_VERSION);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Configuration f80099d;

    /* renamed from: e  reason: collision with root package name */
    private final int f80100e;

    /* renamed from: f  reason: collision with root package name */
    private final int f80101f;

    /* renamed from: g  reason: collision with root package name */
    private final int f80102g;

    /* renamed from: h  reason: collision with root package name */
    private final int f80103h;

    /* renamed from: i  reason: collision with root package name */
    private final int f80104i;

    /* renamed from: j  reason: collision with root package name */
    private final int f80105j;

    /* renamed from: k  reason: collision with root package name */
    private final int f80106k;

    /* renamed from: l  reason: collision with root package name */
    private final int f80107l;

    /* renamed from: m  reason: collision with root package name */
    private final int f80108m;

    /* renamed from: n  reason: collision with root package name */
    private final int f80109n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final List<String> f80110o;

    /* renamed from: p  reason: collision with root package name */
    private final int f80111p;

    /* renamed from: q  reason: collision with root package name */
    private final int f80112q;

    /* renamed from: r  reason: collision with root package name */
    private final int f80113r;

    /* renamed from: s  reason: collision with root package name */
    private final int f80114s;

    /* renamed from: t  reason: collision with root package name */
    private final int f80115t;

    /* renamed from: u  reason: collision with root package name */
    private final boolean f80116u;

    /* renamed from: v  reason: collision with root package name */
    private final boolean f80117v;

    /* renamed from: w  reason: collision with root package name */
    private final boolean f80118w;
    @SuppressLint({"AnnotateVersionCheck"})

    /* renamed from: x  reason: collision with root package name */
    private final int f80119x;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f80120a;

        static {
            int[] iArr = new int[Qualifier.values().length];
            iArr[Qualifier.DPI.ordinal()] = 1;
            iArr[Qualifier.LANGUAGE.ordinal()] = 2;
            iArr[Qualifier.REGION.ordinal()] = 3;
            iArr[Qualifier.MCC.ordinal()] = 4;
            iArr[Qualifier.MNC.ordinal()] = 5;
            iArr[Qualifier.SMALLEST_WIDTH.ordinal()] = 6;
            iArr[Qualifier.AVAILABLE_WIDTH.ordinal()] = 7;
            iArr[Qualifier.AVAILABLE_HEIGHT.ordinal()] = 8;
            iArr[Qualifier.PLATFORM_VERSION.ordinal()] = 9;
            iArr[Qualifier.LAYOUT_DIRECTION.ordinal()] = 10;
            iArr[Qualifier.ROUND_SCREEN.ordinal()] = 11;
            iArr[Qualifier.WIDE_COLOR_GAMUT.ordinal()] = 12;
            iArr[Qualifier.HDR.ordinal()] = 13;
            iArr[Qualifier.NIGHT_MODE.ordinal()] = 14;
            iArr[Qualifier.SCREEN_SIZE.ordinal()] = 15;
            iArr[Qualifier.SCREEN_ASPECT.ordinal()] = 16;
            iArr[Qualifier.UI_MODE.ordinal()] = 17;
            iArr[Qualifier.SCREEN_ORIENTATION.ordinal()] = 18;
            iArr[Qualifier.TOUCHSCREEN_TYPE.ordinal()] = 19;
            iArr[Qualifier.KEYBOARD_AVAILABILITY.ordinal()] = 20;
            iArr[Qualifier.TEXT_INPUT_METHOD.ordinal()] = 21;
            iArr[Qualifier.NAVIGATION_KEY.ordinal()] = 22;
            iArr[Qualifier.NONTOUCH_NAVIGATION.ordinal()] = 23;
            f80120a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$d", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class b<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g((Integer) ((Pair) t11).getSecond(), (Integer) ((Pair) t10).getSecond());
        }
    }

    public f(@NotNull Context context, boolean z10) {
        f0.p(context, "context");
        this.f80096a = context;
        this.f80097b = z10;
        boolean z11 = false;
        Configuration configuration = context.getResources().getConfiguration();
        f0.o(configuration, "context.resources.configuration");
        this.f80099d = configuration;
        this.f80100e = configuration.mcc;
        this.f80101f = configuration.mnc;
        this.f80102g = configuration.smallestScreenWidthDp;
        this.f80103h = configuration.screenWidthDp;
        this.f80104i = configuration.screenHeightDp;
        int i10 = configuration.screenLayout;
        this.f80105j = i10 & 15;
        this.f80106k = i10 & 48;
        this.f80107l = configuration.uiMode & 15;
        this.f80108m = configuration.orientation;
        int i11 = configuration.densityDpi;
        this.f80109n = i11;
        this.f80110o = new ArrayList();
        this.f80111p = configuration.touchscreen;
        this.f80112q = configuration.keyboardHidden;
        this.f80113r = configuration.keyboard;
        this.f80114s = configuration.navigationHidden;
        this.f80115t = configuration.navigation;
        int i12 = Build.VERSION.SDK_INT;
        this.f80116u = configuration.isScreenRound();
        this.f80117v = i12 >= 26 ? configuration.isScreenWideColorGamut() : false;
        this.f80118w = i12 >= 26 ? configuration.isScreenHdr() : z11;
        this.f80119x = i12;
        b(i11);
    }

    private final void b(int i10) {
        List<String> list;
        List M;
        if (i10 > 400) {
            list = this.f80110o;
            M = CollectionsKt__CollectionsKt.M("-xxhdpi", "-xhdpi", "-mdpi");
        } else if (i10 > 320) {
            list = this.f80110o;
            M = CollectionsKt__CollectionsKt.M("-xhdpi", "-xxhdpi", "-mdpi");
        } else if (i10 > 240) {
            list = this.f80110o;
            M = CollectionsKt__CollectionsKt.M("-xhdpi", "-mdpi", "-xxhdpi");
        } else {
            list = this.f80110o;
            M = CollectionsKt__CollectionsKt.M("-mdpi", "-xhdpi", "-xxhdpi");
        }
        list.addAll(M);
    }

    private final void e(List<String> list, List<Integer> list2, int i10, List<String> list3, Map<String, Integer> map, int i11) {
        List<String> list4 = list;
        List<String> list5 = list3;
        Map<String, Integer> map2 = map;
        List<String> T5 = CollectionsKt___CollectionsKt.T5(list4);
        int size = list2.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (i10 == list2.get(i12).intValue()) {
                for (String str : list5) {
                    if (StringsKt__StringsKt.V2(str, list4.get(i12), false, 2, (Object) null)) {
                        Integer num = map2.get(str);
                        map2.put(str, Integer.valueOf((num != null ? num.intValue() : 0) | (1 << i11)));
                    }
                }
                T5.remove(list4.get(i12));
            }
        }
        for (String str2 : T5) {
            ArrayList arrayList = new ArrayList();
            for (String str3 : list5) {
                if (StringsKt__StringsKt.V2(str3, str2, false, 2, (Object) null)) {
                    arrayList.add(str3);
                }
            }
            if (!arrayList.isEmpty()) {
                list5.removeAll(arrayList);
            }
        }
    }

    private final void f(Regex regex, int i10, List<String> list, Map<String, Integer> map, int i11) {
        List<String> b10;
        List<String> list2 = list;
        Map<String, Integer> map2 = map;
        ArrayList arrayList = new ArrayList();
        Iterable<String> iterable = list2;
        Iterator it2 = iterable.iterator();
        int i12 = 0;
        while (true) {
            String str = null;
            if (!it2.hasNext()) {
                break;
            }
            String str2 = (String) it2.next();
            k find$default = Regex.find$default(regex, str2, 0, 2, (Object) null);
            if (!(find$default == null || (b10 = find$default.b()) == null)) {
                str = b10.get(1);
            }
            if (str == null) {
                int i13 = i10;
            } else if (Integer.parseInt(str) > i10) {
                arrayList.add(str2);
            }
            if (str != null && Integer.parseInt(str) > i12) {
                i12 = Integer.parseInt(str);
            }
        }
        Regex regex2 = regex;
        if (!arrayList.isEmpty()) {
            list2.removeAll(arrayList);
        }
        String k22 = u.k2(regex.toString(), "(\\d+)", String.valueOf(i12), false, 4, (Object) null);
        for (String str3 : iterable) {
            if (StringsKt__StringsKt.V2(str3, k22, false, 2, (Object) null)) {
                Integer num = map2.get(str3);
                map2.put(str3, Integer.valueOf((num != null ? num.intValue() : 0) | (1 << i11)));
            }
        }
    }

    private final void g(Regex regex, String str, List<String> list, Map<String, Integer> map, int i10) {
        List<String> b10;
        ArrayList arrayList = new ArrayList();
        for (String str2 : list) {
            int i11 = 0;
            String str3 = null;
            k find$default = Regex.find$default(regex, str2, 0, 2, (Object) null);
            if (!(find$default == null || (b10 = find$default.b()) == null)) {
                str3 = b10.get(1);
            }
            if (str3 != null && !f0.g(str3, str)) {
                arrayList.add(str2);
            } else if (f0.g(str3, str)) {
                Integer num = map.get(str2);
                if (num != null) {
                    i11 = num.intValue();
                }
                map.put(str2, Integer.valueOf((1 << i10) | i11));
            }
        }
        if (!arrayList.isEmpty()) {
            list.removeAll(arrayList);
        }
    }

    private final void h(String str, String str2, boolean z10, List<String> list, Map<String, Integer> map, int i10) {
        String str3 = z10 ? str : str2;
        if (z10) {
            str = str2;
        }
        ArrayList arrayList = new ArrayList();
        for (String str4 : list) {
            int i11 = 0;
            if (StringsKt__StringsKt.V2(str4, str, false, 2, (Object) null)) {
                arrayList.add(str4);
            } else if (StringsKt__StringsKt.V2(str4, str3, false, 2, (Object) null)) {
                Integer num = map.get(str4);
                if (num != null) {
                    i11 = num.intValue();
                }
                map.put(str4, Integer.valueOf((1 << i10) | i11));
            }
        }
        if (!arrayList.isEmpty()) {
            list.removeAll(arrayList);
        }
    }

    @NotNull
    public final Context a() {
        return this.f80096a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0029, code lost:
        r1 = r0.b();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String c(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "filePathDefault"
            kotlin.jvm.internal.f0.p(r7, r0)
            java.lang.String r0 = "localeList"
            kotlin.jvm.internal.f0.p(r8, r0)
            java.util.Iterator r8 = r8.iterator()
        L_0x000e:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x00be
            java.lang.Object r0 = r8.next()
            java.lang.String r0 = (java.lang.String) r0
            com.tplink.tpresourceupdate.resourceload.c$a r1 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r1 = r1.d()
            r2 = 0
            r3 = 2
            r4 = 0
            kotlin.text.k r0 = kotlin.text.Regex.find$default(r1, r0, r2, r3, r4)
            if (r0 == 0) goto L_0x0037
            java.util.List r1 = r0.b()
            if (r1 == 0) goto L_0x0037
            r2 = 1
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x0038
        L_0x0037:
            r1 = r4
        L_0x0038:
            if (r0 == 0) goto L_0x0047
            java.util.List r2 = r0.b()
            if (r2 == 0) goto L_0x0047
            java.lang.Object r2 = r2.get(r3)
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
        L_0x0047:
            if (r0 == 0) goto L_0x0056
            java.util.List r0 = r0.b()
            if (r0 == 0) goto L_0x0056
            r2 = 3
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
        L_0x0056:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            r2 = 45
            r0.append(r2)
            r0.append(r1)
            java.lang.String r3 = "-r"
            r0.append(r3)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            if (r4 == 0) goto L_0x0080
            boolean r3 = r6.f80097b
            if (r3 == 0) goto L_0x0080
            com.tplink.tpresourceupdate.utils.d r3 = com.tplink.tpresourceupdate.utils.d.f80153a
            boolean r3 = r3.h(r0)
            if (r3 != 0) goto L_0x0090
        L_0x0080:
            boolean r3 = r6.f80097b
            java.lang.String r4 = "resource"
            if (r3 != 0) goto L_0x0091
            com.tplink.tpresourceupdate.utils.d r3 = com.tplink.tpresourceupdate.utils.d.f80153a
            android.content.Context r5 = r6.f80096a
            boolean r3 = r3.z(r5, r4, r0)
            if (r3 == 0) goto L_0x0091
        L_0x0090:
            return r0
        L_0x0091:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            boolean r1 = r6.f80097b
            if (r1 == 0) goto L_0x00af
            com.tplink.tpresourceupdate.utils.d r1 = com.tplink.tpresourceupdate.utils.d.f80153a
            boolean r1 = r1.h(r0)
            if (r1 != 0) goto L_0x00bd
        L_0x00af:
            boolean r1 = r6.f80097b
            if (r1 != 0) goto L_0x000e
            com.tplink.tpresourceupdate.utils.d r1 = com.tplink.tpresourceupdate.utils.d.f80153a
            android.content.Context r2 = r6.f80096a
            boolean r1 = r1.z(r2, r4, r0)
            if (r1 == 0) goto L_0x000e
        L_0x00bd:
            return r0
        L_0x00be:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.resourceload.f.c(java.lang.String, java.util.List):java.lang.String");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x004d, code lost:
        r2 = r1.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0245, code lost:
        r0 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0247, code lost:
        r4 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0248, code lost:
        r0.e(r1, r2, r3, r4, r9, r19);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0279, code lost:
        r0 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0285, code lost:
        r0.h(r1, r2, r3, r8, r9, r19);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x02b5, code lost:
        f(r1, r2, r8, r9, r19);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x02d3, code lost:
        r2 = java.lang.String.valueOf(r0);
        r0 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x02d9, code lost:
        r0.g(r1, r2, r8, r9, r19);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x034b, code lost:
        r4 = 2;
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x034d, code lost:
        r19 = r19 - 1;
        r6 = r5;
        r5 = r14;
        r14 = r4;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<kotlin.Pair<java.lang.String, java.lang.Integer>> d(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r28, boolean r29, boolean r30, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r31) {
        /*
            r27 = this;
            r7 = r27
            r0 = r28
            r1 = r31
            java.lang.String r2 = "folders"
            kotlin.jvm.internal.f0.p(r0, r2)
            java.lang.String r2 = "localeList"
            kotlin.jvm.internal.f0.p(r1, r2)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.T5(r0)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            java.util.List<com.tplink.tpresourceupdate.enums.Qualifier> r0 = r7.f80098c
            int r0 = r0.size()
            r11 = 1
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            int r0 = r0 - r11
            java.util.List<java.lang.String> r2 = r7.f80110o
            int r2 = r2.size()
            int r0 = r0 + r2
            int r0 = r0 - r11
            r13 = 0
            java.lang.Object r1 = r1.get(r13)
            java.lang.String r1 = (java.lang.String) r1
            com.tplink.tpresourceupdate.resourceload.c$a r2 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r2 = r2.d()
            r14 = 2
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            r6 = 0
            kotlin.text.k r1 = kotlin.text.Regex.find$default(r2, r1, r13, r14, r6)
            if (r1 == 0) goto L_0x005c
            java.util.List r2 = r1.b()
            if (r2 == 0) goto L_0x005c
            java.lang.Object r2 = r2.get(r11)
            java.lang.String r2 = (java.lang.String) r2
            r16 = r2
            goto L_0x005e
        L_0x005c:
            r16 = r6
        L_0x005e:
            if (r1 == 0) goto L_0x006f
            java.util.List r2 = r1.b()
            if (r2 == 0) goto L_0x006f
            java.lang.Object r2 = r2.get(r14)
            java.lang.String r2 = (java.lang.String) r2
            r17 = r2
            goto L_0x0071
        L_0x006f:
            r17 = r6
        L_0x0071:
            r5 = 3
            if (r1 == 0) goto L_0x0080
            java.util.List r1 = r1.b()
            if (r1 == 0) goto L_0x0080
            java.lang.Object r1 = r1.get(r5)
            java.lang.String r1 = (java.lang.String) r1
        L_0x0080:
            java.util.List<com.tplink.tpresourceupdate.enums.Qualifier> r1 = r7.f80098c
            java.util.Iterator r18 = r1.iterator()
            r19 = r0
        L_0x0088:
            boolean r0 = r18.hasNext()
            if (r0 == 0) goto L_0x0354
            java.lang.Object r0 = r18.next()
            com.tplink.tpresourceupdate.enums.Qualifier r0 = (com.tplink.tpresourceupdate.enums.Qualifier) r0
            int[] r1 = com.tplink.tpresourceupdate.resourceload.f.a.f80120a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 26
            r2 = 4
            switch(r0) {
                case 1: goto L_0x02fe;
                case 2: goto L_0x02f0;
                case 3: goto L_0x02e2;
                case 4: goto L_0x02ca;
                case 5: goto L_0x02c0;
                case 6: goto L_0x02ac;
                case 7: goto L_0x02a2;
                case 8: goto L_0x0298;
                case 9: goto L_0x028e;
                case 10: goto L_0x027c;
                case 11: goto L_0x0272;
                case 12: goto L_0x0266;
                case 13: goto L_0x025a;
                case 14: goto L_0x0250;
                case 15: goto L_0x021a;
                case 16: goto L_0x01f3;
                case 17: goto L_0x016d;
                case 18: goto L_0x0151;
                case 19: goto L_0x0131;
                case 20: goto L_0x0115;
                case 21: goto L_0x00f9;
                case 22: goto L_0x00d5;
                case 23: goto L_0x00a7;
                default: goto L_0x00a2;
            }
        L_0x00a2:
            r4 = r14
            r14 = r5
            r5 = r6
            goto L_0x034d
        L_0x00a7:
            java.lang.String r0 = "trackball"
            java.lang.String r1 = "wheel"
            java.lang.String r3 = "nonav"
            java.lang.String r4 = "dpad"
            java.lang.String[] r0 = new java.lang.String[]{r3, r4, r0, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            java.lang.Integer[] r0 = new java.lang.Integer[r2]
            r0[r13] = r12
            r0[r11] = r15
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r0[r14] = r3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0[r5] = r2
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            int r3 = r7.f80115t
            r0 = r27
            r4 = r8
            r14 = r5
            goto L_0x0248
        L_0x00d5:
            r14 = r5
            java.lang.String r0 = "qwerty"
            java.lang.String r1 = "12key"
            java.lang.String r2 = "nokeys"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            java.lang.Integer[] r0 = new java.lang.Integer[r14]
            r0[r13] = r12
            r0[r11] = r15
            java.lang.Integer r2 = java.lang.Integer.valueOf(r14)
            r3 = 2
            r0[r3] = r2
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            int r3 = r7.f80114s
            goto L_0x0245
        L_0x00f9:
            r14 = r5
            java.lang.String r0 = "navexposed"
            java.lang.String r1 = "navhidden"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            r0 = 2
            java.lang.Integer[] r2 = new java.lang.Integer[r0]
            r2[r13] = r15
            r2[r11] = r12
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.M(r2)
            int r3 = r7.f80113r
            goto L_0x0245
        L_0x0115:
            r14 = r5
            java.lang.String r0 = "keysexposed"
            java.lang.String r1 = "keyshidden"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            r0 = 2
            java.lang.Integer[] r2 = new java.lang.Integer[r0]
            r2[r13] = r15
            r2[r11] = r12
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.M(r2)
            int r3 = r7.f80112q
            goto L_0x0245
        L_0x0131:
            r14 = r5
            java.lang.String r0 = "finger"
            java.lang.String r1 = "notouch"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            r0 = 2
            java.lang.Integer[] r2 = new java.lang.Integer[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            r2[r13] = r0
            r2[r11] = r12
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.M(r2)
            int r3 = r7.f80111p
            goto L_0x0245
        L_0x0151:
            r14 = r5
            java.lang.String r0 = "land"
            java.lang.String r1 = "port"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            r0 = 2
            java.lang.Integer[] r2 = new java.lang.Integer[r0]
            r2[r13] = r15
            r2[r11] = r12
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.M(r2)
            int r3 = r7.f80108m
            goto L_0x0245
        L_0x016d:
            r14 = r5
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L_0x0188
            java.lang.String r21 = "car"
            java.lang.String r22 = "desk"
            java.lang.String r23 = "television"
            java.lang.String r24 = "appliance"
            java.lang.String r25 = "watch"
            java.lang.String r26 = "vrheadset"
            java.lang.String[] r3 = new java.lang.String[]{r21, r22, r23, r24, r25, r26}
            java.util.List r3 = kotlin.collections.CollectionsKt__CollectionsKt.M(r3)
            r2 = r3
            goto L_0x019a
        L_0x0188:
            java.lang.String r3 = "appliance"
            java.lang.String r4 = "watch"
            java.lang.String r5 = "car"
            java.lang.String r6 = "desk"
            java.lang.String r2 = "television"
            java.lang.String[] r2 = new java.lang.String[]{r5, r6, r2, r3, r4}
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.M(r2)
        L_0x019a:
            r3 = 6
            r4 = 5
            if (r0 < r1) goto L_0x01c8
            java.lang.Integer[] r0 = new java.lang.Integer[r3]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            r0[r13] = r1
            r0[r11] = r15
            r1 = 4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r6 = 2
            r0[r6] = r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r0[r14] = r5
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0[r1] = r3
            r1 = 7
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r4] = r1
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            goto L_0x01ea
        L_0x01c8:
            r1 = 4
            java.lang.Integer[] r0 = new java.lang.Integer[r4]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r14)
            r0[r13] = r5
            r0[r11] = r15
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r6 = 2
            r0[r6] = r5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0[r14] = r4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0[r1] = r3
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
        L_0x01ea:
            r3 = r0
            int r4 = r7.f80107l
            r0 = r27
            r1 = r2
            r2 = r3
            r3 = r4
            goto L_0x0247
        L_0x01f3:
            r14 = r5
            java.lang.String r0 = "long"
            java.lang.String r1 = "notlong"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            r0 = 2
            java.lang.Integer[] r2 = new java.lang.Integer[r0]
            r0 = 32
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2[r13] = r0
            r0 = 16
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2[r11] = r0
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.M(r2)
            int r3 = r7.f80106k
            goto L_0x0245
        L_0x021a:
            r14 = r5
            java.lang.String r0 = "large"
            java.lang.String r1 = "xlarge"
            java.lang.String r2 = "small"
            java.lang.String r3 = "normal"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            r0 = 4
            java.lang.Integer[] r2 = new java.lang.Integer[r0]
            r2[r13] = r12
            r2[r11] = r15
            java.lang.Integer r3 = java.lang.Integer.valueOf(r14)
            r4 = 2
            r2[r4] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2[r14] = r0
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.M(r2)
            int r3 = r7.f80105j
        L_0x0245:
            r0 = r27
        L_0x0247:
            r4 = r8
        L_0x0248:
            r5 = r9
            r6 = r19
            r0.e(r1, r2, r3, r4, r5, r6)
            goto L_0x034b
        L_0x0250:
            r14 = r5
            java.lang.String r1 = "night"
            java.lang.String r2 = "notnight"
            r0 = r27
            r3 = r30
            goto L_0x0285
        L_0x025a:
            r14 = r5
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L_0x034b
            java.lang.String r1 = "highdr"
            java.lang.String r2 = "lowdr"
            boolean r3 = r7.f80118w
            goto L_0x0279
        L_0x0266:
            r14 = r5
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L_0x034b
            java.lang.String r1 = "widecg"
            java.lang.String r2 = "nowidecg"
            boolean r3 = r7.f80117v
            goto L_0x0279
        L_0x0272:
            r14 = r5
            java.lang.String r1 = "round"
            java.lang.String r2 = "notround"
            boolean r3 = r7.f80116u
        L_0x0279:
            r0 = r27
            goto L_0x0285
        L_0x027c:
            r14 = r5
            java.lang.String r1 = "rtl"
            java.lang.String r2 = "ltr"
            r0 = r27
            r3 = r29
        L_0x0285:
            r4 = r8
            r5 = r9
            r6 = r19
            r0.h(r1, r2, r3, r4, r5, r6)
            goto L_0x034b
        L_0x028e:
            r14 = r5
            com.tplink.tpresourceupdate.resourceload.c$a r0 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r1 = r0.g()
            int r2 = r7.f80119x
            goto L_0x02b5
        L_0x0298:
            r14 = r5
            com.tplink.tpresourceupdate.resourceload.c$a r0 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r1 = r0.a()
            int r2 = r7.f80104i
            goto L_0x02b5
        L_0x02a2:
            r14 = r5
            com.tplink.tpresourceupdate.resourceload.c$a r0 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r1 = r0.b()
            int r2 = r7.f80103h
            goto L_0x02b5
        L_0x02ac:
            r14 = r5
            com.tplink.tpresourceupdate.resourceload.c$a r0 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r1 = r0.i()
            int r2 = r7.f80102g
        L_0x02b5:
            r0 = r27
            r3 = r8
            r4 = r9
            r5 = r19
            r0.f(r1, r2, r3, r4, r5)
            goto L_0x034b
        L_0x02c0:
            r14 = r5
            com.tplink.tpresourceupdate.resourceload.c$a r0 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r1 = r0.f()
            int r0 = r7.f80101f
            goto L_0x02d3
        L_0x02ca:
            r14 = r5
            com.tplink.tpresourceupdate.resourceload.c$a r0 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r1 = r0.e()
            int r0 = r7.f80100e
        L_0x02d3:
            java.lang.String r2 = java.lang.String.valueOf(r0)
            r0 = r27
        L_0x02d9:
            r3 = r8
            r4 = r9
            r5 = r19
            r0.g(r1, r2, r3, r4, r5)
            goto L_0x034b
        L_0x02e2:
            r14 = r5
            if (r17 == 0) goto L_0x034b
            com.tplink.tpresourceupdate.resourceload.c$a r0 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r1 = r0.h()
            r0 = r27
            r2 = r17
            goto L_0x02d9
        L_0x02f0:
            r14 = r5
            if (r16 == 0) goto L_0x034b
            com.tplink.tpresourceupdate.resourceload.c$a r0 = com.tplink.tpresourceupdate.resourceload.c.f80086a
            kotlin.text.Regex r1 = r0.c()
            r0 = r27
            r2 = r16
            goto L_0x02d9
        L_0x02fe:
            r14 = r5
            java.util.List<java.lang.String> r0 = r7.f80110o
            java.util.Iterator r0 = r0.iterator()
        L_0x0305:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x034b
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r2 = r8
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0318:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0346
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            r4 = 2
            r5 = 0
            boolean r6 = kotlin.text.StringsKt__StringsKt.V2(r3, r1, r13, r4, r5)
            if (r6 == 0) goto L_0x0318
            java.lang.Object r6 = r9.get(r3)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L_0x0339
            int r6 = r6.intValue()
            goto L_0x033a
        L_0x0339:
            r6 = r13
        L_0x033a:
            int r20 = r11 << r19
            r6 = r6 | r20
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r9.put(r3, r6)
            goto L_0x0318
        L_0x0346:
            r4 = 2
            r5 = 0
            int r19 = r19 + -1
            goto L_0x0305
        L_0x034b:
            r4 = 2
            r5 = 0
        L_0x034d:
            int r19 = r19 + -1
            r6 = r5
            r5 = r14
            r14 = r4
            goto L_0x0088
        L_0x0354:
            java.util.Iterator r0 = r8.iterator()
        L_0x0358:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x037a
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r9.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L_0x0371
            int r2 = r2.intValue()
            goto L_0x0372
        L_0x0371:
            r2 = r13
        L_0x0372:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r10.put(r1, r2)
            goto L_0x0358
        L_0x037a:
            java.util.Set r0 = r10.entrySet()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.v.Z(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x038d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x03aa
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Object r4 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            r3.<init>(r4, r2)
            r1.add(r3)
            goto L_0x038d
        L_0x03aa:
            com.tplink.tpresourceupdate.resourceload.f$b r0 = new com.tplink.tpresourceupdate.resourceload.f$b
            r0.<init>()
            java.util.List r0 = kotlin.collections.CollectionsKt___CollectionsKt.p5(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.resourceload.f.d(java.util.List, boolean, boolean, java.util.List):java.util.List");
    }
}
