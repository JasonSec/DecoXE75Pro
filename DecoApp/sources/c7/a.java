package c7;

import android.content.Context;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import com.tplink.tpm5.component.more.wan.b;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b4\u00105J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\t\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J\u001c\u0010\n\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J\u001c\u0010\u000b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J\u001c\u0010\f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J\u001c\u0010\r\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J\u001c\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\"\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005R\u001c\u0010!\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u001c\u0010\"\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0014\u0010$\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 R\u0014\u0010'\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0014\u0010(\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010&R\u0014\u0010*\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b)\u0010&R\u0014\u0010+\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0014\u0010,\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0014\u0010-\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0014\u0010.\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010&R\u0014\u00100\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b/\u0010&R\u0014\u00101\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010&R\u0014\u00103\u001a\u00020%8\u0002XT¢\u0006\u0006\n\u0004\b2\u0010&¨\u00066"}, d2 = {"Lc7/a;", "", "Landroid/content/Context;", "context", "", "", "a", "", "needSpace", "v", "r", "t", "n", "l", "p", "originalString", "e", "addMacAddressPrefix", "g", "email", "d", "phone", "i", "b", "c", "f", "showTime", "is24Hours", "j", "k", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "ISO_DATE_PATTERN", "TIME_12_HOUR_PATTERN", "TIME_24_HOUR_PATTERN", "TIMEZONE_PATTERN", "", "I", "ISO_YEAR_MATCHER_INDEX", "ISO_MONTH_MATCHER_INDEX", "h", "ISO_DAY_MATCHER_INDEX", "TIME_HOUR_MATCHER_INDEX", "TIME_MINUTE_MATCHER_INDEX", "TIME_SECOND_MATCHER_INDEX", "TIME_PERIOD_MATCHER_INDEX", "m", "TIMEZONE_SIGN_MATCHER_INDEX", "TIMEZONE_HOUR_MATCHER_INDEX", "o", "TIMEZONE_MINUTE_MATCHER_INDEX", "<init>", "()V", "design_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f22462a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final Pattern f22463b = Pattern.compile("(\\d{4})-(\\d{2})-(\\d{2})");

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f22464c = Pattern.compile("(?i)(\\d{1,2}):(\\d{2})(?::(\\d{2}))?\\s*(AM|PM)");
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f22465d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Pattern f22466e;

    /* renamed from: f  reason: collision with root package name */
    private static final int f22467f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final int f22468g = 2;

    /* renamed from: h  reason: collision with root package name */
    private static final int f22469h = 3;

    /* renamed from: i  reason: collision with root package name */
    private static final int f22470i = 1;

    /* renamed from: j  reason: collision with root package name */
    private static final int f22471j = 2;

    /* renamed from: k  reason: collision with root package name */
    private static final int f22472k = 3;

    /* renamed from: l  reason: collision with root package name */
    private static final int f22473l = 4;

    /* renamed from: m  reason: collision with root package name */
    private static final int f22474m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f22475n = 2;

    /* renamed from: o  reason: collision with root package name */
    private static final int f22476o = 3;

    static {
        Pattern compile = Pattern.compile("(\\d{2}):(\\d{2}):(\\d{2})");
        f0.o(compile, "compile(\"(\\\\d{2}):(\\\\d{2}):(\\\\d{2})\")");
        f22465d = compile;
        Pattern compile2 = Pattern.compile("([+-])(\\d{1,2}):(\\d{2})");
        f0.o(compile2, "compile(\"([+-])(\\\\d{1,2}):(\\\\d{2})\")");
        f22466e = compile2;
    }

    private a() {
    }

    private final List<String> a(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(context.getString(c.k.m6_monthly_report_january));
        arrayList.add(context.getString(c.k.m6_monthly_report_february));
        arrayList.add(context.getString(c.k.m6_monthly_report_march));
        arrayList.add(context.getString(c.k.m6_monthly_report_april));
        arrayList.add(context.getString(c.k.m6_monthly_report_may));
        arrayList.add(context.getString(c.k.m6_monthly_report_june));
        arrayList.add(context.getString(c.k.m6_monthly_report_july));
        arrayList.add(context.getString(c.k.m6_monthly_report_august));
        arrayList.add(context.getString(c.k.m6_monthly_report_september));
        arrayList.add(context.getString(c.k.m6_monthly_report_october));
        arrayList.add(context.getString(c.k.m6_monthly_report_november));
        arrayList.add(context.getString(c.k.m6_monthly_report_december));
        return arrayList;
    }

    public static /* synthetic */ String h(a aVar, Context context, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return aVar.g(context, str, z10);
    }

    public static /* synthetic */ String m(a aVar, String str, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return aVar.l(str, context, z10);
    }

    public static /* synthetic */ String o(a aVar, String str, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return aVar.n(str, context, z10);
    }

    public static /* synthetic */ String q(a aVar, String str, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return aVar.p(str, context, z10);
    }

    public static /* synthetic */ String s(a aVar, String str, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return aVar.r(str, context, z10);
    }

    public static /* synthetic */ String u(a aVar, String str, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return aVar.t(str, context, z10);
    }

    public static /* synthetic */ String w(a aVar, String str, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return aVar.v(str, context, z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x007f, code lost:
        if (r8 == null) goto L_0x0081;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(@org.jetbrains.annotations.NotNull android.content.Context r13, @org.jetbrains.annotations.Nullable java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r13, r0)
            r0 = 0
            r1 = 1
            if (r14 == 0) goto L_0x0012
            int r2 = r14.length()
            if (r2 != 0) goto L_0x0010
            goto L_0x0012
        L_0x0010:
            r2 = r0
            goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x0018
            return r3
        L_0x0018:
            java.util.regex.Pattern r2 = f22464c
            java.util.regex.Matcher r14 = r2.matcher(r14)
            java.lang.String r2 = "TIME_12_HOUR_PATTERN.matcher(originalString)"
            kotlin.jvm.internal.f0.o(r14, r2)
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
        L_0x0028:
            boolean r4 = r14.find()
            if (r4 == 0) goto L_0x0131
            java.lang.String r4 = r14.group(r1)
            if (r4 == 0) goto L_0x003f
            java.lang.Integer r4 = kotlin.text.t.X0(r4)
            if (r4 == 0) goto L_0x003f
            int r4 = r4.intValue()
            goto L_0x0040
        L_0x003f:
            r4 = r0
        L_0x0040:
            r5 = 2
            java.lang.String r6 = r14.group(r5)
            if (r6 == 0) goto L_0x0052
            java.lang.Integer r6 = kotlin.text.t.X0(r6)
            if (r6 == 0) goto L_0x0052
            int r6 = r6.intValue()
            goto L_0x0053
        L_0x0052:
            r6 = r0
        L_0x0053:
            r7 = 3
            java.lang.String r7 = r14.group(r7)
            if (r7 == 0) goto L_0x0065
            java.lang.Integer r7 = kotlin.text.t.X0(r7)
            if (r7 == 0) goto L_0x0065
            int r7 = r7.intValue()
            goto L_0x0066
        L_0x0065:
            r7 = r0
        L_0x0066:
            r8 = 4
            java.lang.String r8 = r14.group(r8)
            if (r8 == 0) goto L_0x0081
            java.util.Locale r9 = java.util.Locale.getDefault()
            java.lang.String r10 = "getDefault()"
            kotlin.jvm.internal.f0.o(r9, r10)
            java.lang.String r8 = r8.toUpperCase(r9)
            java.lang.String r9 = "this as java.lang.String).toUpperCase(locale)"
            kotlin.jvm.internal.f0.o(r8, r9)
            if (r8 != 0) goto L_0x0082
        L_0x0081:
            r8 = r3
        L_0x0082:
            r9 = 12
            if (r4 != r9) goto L_0x00bb
            if (r6 != 0) goto L_0x00bb
            if (r7 != 0) goto L_0x00bb
            int r14 = com.tplink.apps.design.c.k.family_care_time_limit_am
            java.lang.String r0 = r13.getString(r14)
            java.lang.String r14 = "context.getString(R.stri…amily_care_time_limit_am)"
            kotlin.jvm.internal.f0.o(r0, r14)
            java.lang.String r1 = "%s "
            java.lang.String r2 = ""
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r14 = kotlin.text.u.k2(r0, r1, r2, r3, r4, r5)
            boolean r14 = kotlin.jvm.internal.f0.g(r8, r14)
            if (r14 == 0) goto L_0x00af
            int r14 = com.tplink.apps.design.c.k.mp_accessibility_midnight
            java.lang.String r13 = r13.getString(r14)
            java.lang.String r14 = "{\n                    co…dnight)\n                }"
            goto L_0x00b7
        L_0x00af:
            int r14 = com.tplink.apps.design.c.k.mp_accessibility_noon
            java.lang.String r13 = r13.getString(r14)
            java.lang.String r14 = "{\n                    co…y_noon)\n                }"
        L_0x00b7:
            kotlin.jvm.internal.f0.o(r13, r14)
            return r13
        L_0x00bb:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            if (r1 > r6) goto L_0x00c8
            r10 = 10
            if (r6 >= r10) goto L_0x00c8
            r10 = r1
            goto L_0x00c9
        L_0x00c8:
            r10 = r0
        L_0x00c9:
            if (r10 == 0) goto L_0x00dd
            int r10 = com.tplink.apps.design.c.k.mp_accessibility_time_oh
            java.lang.Object[] r11 = new java.lang.Object[r1]
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r11[r0] = r4
            java.lang.String r4 = r13.getString(r10, r11)
            r9.append(r4)
            goto L_0x00e0
        L_0x00dd:
            r9.append(r4)
        L_0x00e0:
            java.lang.String r4 = " "
            if (r7 <= 0) goto L_0x011a
            r9.append(r4)
            int r10 = com.tplink.apps.design.c.k.parent_control_time_control_and
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r5[r0] = r6
            if (r7 != r1) goto L_0x0102
            int r6 = com.tplink.apps.design.c.k.mp_accessibility_time_second
            java.lang.Object[] r7 = new java.lang.Object[r1]
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)
            r7[r0] = r11
            java.lang.String r6 = r13.getString(r6, r7)
            goto L_0x0110
        L_0x0102:
            int r6 = com.tplink.apps.design.c.k.mp_accessibility_time_seconds
            java.lang.Object[] r11 = new java.lang.Object[r1]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r11[r0] = r7
            java.lang.String r6 = r13.getString(r6, r11)
        L_0x0110:
            r5[r1] = r6
            java.lang.String r5 = r13.getString(r10, r5)
            r9.append(r5)
            goto L_0x0122
        L_0x011a:
            if (r6 <= 0) goto L_0x0122
            r9.append(r4)
            r9.append(r6)
        L_0x0122:
            r9.append(r4)
            r9.append(r8)
            java.lang.String r4 = r9.toString()
            r14.appendReplacement(r2, r4)
            goto L_0x0028
        L_0x0131:
            r14.appendTail(r2)
            java.lang.String r13 = r2.toString()
            java.lang.String r14 = "result.toString()"
            kotlin.jvm.internal.f0.o(r13, r14)
            java.lang.CharSequence r13 = kotlin.text.StringsKt__StringsKt.E5(r13)
            java.lang.String r13 = r13.toString()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: c7.a.b(android.content.Context, java.lang.String):java.lang.String");
    }

    @NotNull
    public final String c(@NotNull Context context, @Nullable String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String string;
        Integer X0;
        Integer X02;
        Integer X03;
        f0.p(context, "context");
        if (str == null || str.length() == 0) {
            return "";
        }
        Matcher matcher = f22465d.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            int intValue = (group == null || (X03 = t.X0(group)) == null) ? 0 : X03.intValue();
            String group2 = matcher.group(2);
            int intValue2 = (group2 == null || (X02 = t.X0(group2)) == null) ? 0 : X02.intValue();
            String group3 = matcher.group(3);
            int intValue3 = (group3 == null || (X0 = t.X0(group3)) == null) ? 0 : X0.intValue();
            if (intValue < 10) {
                str2 = "0 " + intValue;
            } else {
                str2 = String.valueOf(intValue);
            }
            if (intValue2 < 10) {
                str3 = "0 " + intValue2;
            } else {
                str3 = String.valueOf(intValue2);
            }
            if (intValue3 < 10) {
                str4 = "0 " + intValue3;
            } else {
                str4 = String.valueOf(intValue3);
            }
            if (intValue2 != 0 || intValue3 != 0) {
                String str8 = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
                if (intValue == 0) {
                    StringBuilder sb2 = new StringBuilder();
                    if (intValue2 <= 0 || intValue3 <= 0) {
                        if (intValue2 > 0) {
                            sb2.append(context.getString(intValue2 == 1 ? c.k.eco_mode_minute : c.k.family_care_min_plural, new Object[]{String.valueOf(intValue2)}));
                        }
                        if (intValue3 > 0) {
                            if (!(sb2.length() > 0)) {
                                str8 = "";
                            }
                            sb2.append(str8);
                            string = intValue3 == 1 ? context.getString(c.k.mp_accessibility_time_second, new Object[]{1}) : context.getString(c.k.mp_accessibility_time_seconds, new Object[]{Integer.valueOf(intValue3)});
                        }
                        str6 = context.getString(c.k.mp_accessibility_past_midnight, new Object[]{sb2.toString()});
                        str5 = "context.getString(R.stri…dnight, parts.toString())";
                    } else {
                        int i10 = c.k.parent_control_time_control_and;
                        Object[] objArr = new Object[2];
                        objArr[0] = context.getString(intValue2 == 1 ? c.k.eco_mode_minute : c.k.family_care_min_plural, new Object[]{String.valueOf(intValue2)});
                        objArr[1] = intValue3 == 1 ? context.getString(c.k.mp_accessibility_time_second, new Object[]{1}) : context.getString(c.k.mp_accessibility_time_seconds, new Object[]{Integer.valueOf(intValue3)});
                        string = context.getString(i10, objArr);
                    }
                    sb2.append(string);
                    str6 = context.getString(c.k.mp_accessibility_past_midnight, new Object[]{sb2.toString()});
                    str5 = "context.getString(R.stri…dnight, parts.toString())";
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    if (intValue2 == 0 || intValue3 == 0) {
                        String string2 = context.getString(c.k.mp_accessibility_hundred_hours, new Object[]{str2});
                        f0.o(string2, "context.getString(R.stri…y_hundred_hours, hourStr)");
                        if (intValue2 == 0) {
                            str7 = intValue3 == 1 ? context.getString(c.k.mp_accessibility_time_second, new Object[]{1}) : context.getString(c.k.mp_accessibility_time_seconds, new Object[]{Integer.valueOf(intValue3)});
                        } else {
                            str7 = context.getString(intValue2 == 1 ? c.k.eco_mode_minute : c.k.family_care_min_plural, new Object[]{String.valueOf(intValue2)});
                        }
                        f0.o(str7, "if (minute == 0) {\n     …  )\n                    }");
                        sb3.append(context.getString(c.k.parent_control_time_control_and, new Object[]{string2, str7}));
                    } else {
                        sb3.append(str2);
                        if (intValue2 > 0 || intValue3 > 0) {
                            sb3.append(str8);
                            sb3.append(str3);
                        }
                        if (intValue3 > 0) {
                            sb3.append(str8);
                            sb3.append(str4);
                        }
                    }
                    str6 = sb3.toString();
                    str5 = "parts.toString()";
                }
            } else if (intValue == 0) {
                str6 = context.getString(c.k.mp_accessibility_midnight);
                str5 = "{\n                    co…dnight)\n                }";
            } else {
                str6 = context.getString(c.k.mp_accessibility_hundred_hours, new Object[]{str2});
                str5 = "{\n                    co…ourStr)\n                }";
            }
            f0.o(str6, str5);
            matcher.appendReplacement(stringBuffer, str6);
        }
        matcher.appendTail(stringBuffer);
        String stringBuffer2 = stringBuffer.toString();
        f0.o(stringBuffer2, "result.toString()");
        return StringsKt__StringsKt.E5(stringBuffer2).toString();
    }

    @NotNull
    public final String d(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        char[] charArray = str.toCharArray();
        f0.o(charArray, "this as java.lang.String).toCharArray()");
        return ArraysKt___ArraysKt.Hh(charArray, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null);
    }

    @NotNull
    public final String e(@NotNull Context context, @Nullable String str) {
        f0.p(context, "context");
        int i10 = 0;
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int r32 = StringsKt__StringsKt.r3(str, b.K, 0, false, 6, (Object) null);
        if (r32 == -1) {
            char[] charArray = str.toCharArray();
            f0.o(charArray, "this as java.lang.String).toCharArray()");
            int length = charArray.length;
            while (i10 < length) {
                sb2.append(charArray[i10]);
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                i10++;
            }
        } else {
            while (i10 < r32) {
                sb2.append(str.charAt(i10));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                i10++;
            }
            sb2.append(b.K);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            String substring = str.substring(r32 + 1);
            f0.o(substring, "this as java.lang.String).substring(startIndex)");
            sb2.append(substring);
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "result.toString()");
        String obj = StringsKt__StringsKt.E5(sb3).toString();
        String string = context.getString(c.k.talkback_slash);
        f0.o(string, "context.getString(R.string.talkback_slash)");
        String k22 = u.k2(obj, b.K, string, false, 4, (Object) null);
        String string2 = context.getString(c.k.talkback_dot);
        f0.o(string2, "context.getString(R.string.talkback_dot)");
        String k23 = u.k2(k22, com.alibaba.android.arouter.utils.b.f17338h, string2, false, 4, (Object) null);
        String string3 = context.getString(c.k.talkback_colon);
        f0.o(string3, "context.getString(R.string.talkback_colon)");
        return u.k2(k23, ":", string3, false, 4, (Object) null);
    }

    @NotNull
    public final String f(@NotNull Context context, @Nullable String str) {
        Integer X0;
        Integer X02;
        f0.p(context, "context");
        if (str == null || str.length() == 0) {
            return "";
        }
        Matcher matcher = f22463b.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            int intValue = (group2 == null || (X02 = t.X0(group2)) == null) ? 0 : X02.intValue();
            String group3 = matcher.group(3);
            String num = (group3 == null || (X0 = t.X0(group3)) == null) ? null : X0.toString();
            String str2 = (String) CollectionsKt___CollectionsKt.R2(a(context), intValue - 1);
            if (str2 == null) {
                str2 = "";
            }
            matcher.appendReplacement(stringBuffer, group + ' ' + str2 + ' ' + num);
        }
        matcher.appendTail(stringBuffer);
        String stringBuffer2 = stringBuffer.toString();
        f0.o(stringBuffer2, "result.toString()");
        return stringBuffer2;
    }

    @NotNull
    public final String g(@NotNull Context context, @Nullable String str, boolean z10) {
        f0.p(context, "context");
        if (str == null || str.length() == 0) {
            return "";
        }
        char[] charArray = u.k2(u.k2(str, "-", "", false, 4, (Object) null), ":", "", false, 4, (Object) null).toCharArray();
        f0.o(charArray, "this as java.lang.String).toCharArray()");
        String Hh = ArraysKt___ArraysKt.Hh(charArray, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null);
        if (!z10) {
            return Hh;
        }
        return context.getString(c.k.common_mac_address) + ' ' + Hh;
    }

    @NotNull
    public final String i(@NotNull Context context, @Nullable String str) {
        f0.p(context, "context");
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (i10 == 0 && charAt == '+') {
                sb2.append(context.getString(c.k.talkback_plus));
            } else if (Character.isDigit(charAt)) {
                sb2.append(charAt);
                sb2.append(' ');
            }
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "result.toString()");
        return StringsKt__StringsKt.E5(sb3).toString();
    }

    @NotNull
    public final String j(@NotNull Context context, @NotNull String str, boolean z10) {
        f0.p(context, "context");
        f0.p(str, "showTime");
        int q32 = StringsKt__StringsKt.q3(str, ' ', 0, false, 6, (Object) null);
        String substring = str.substring(0, q32);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring2 = str.substring(q32 + 1);
        f0.o(substring2, "this as java.lang.String).substring(startIndex)");
        int i10 = c.k.two_placeholder_format;
        Object[] objArr = new Object[2];
        objArr[0] = f(context, substring);
        objArr[1] = z10 ? c(context, substring2) : b(context, substring2);
        String string = context.getString(i10, objArr);
        f0.o(string, "context.getString(R.stri…)\n            }\n        )");
        return string;
    }

    @NotNull
    public final String k(@NotNull Context context, @Nullable String str) {
        String str2;
        String str3;
        Integer X0;
        Integer X02;
        f0.p(context, "context");
        if (str == null || str.length() == 0) {
            return "";
        }
        Matcher matcher = f22466e.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            int intValue = (group2 == null || (X02 = t.X0(group2)) == null) ? 0 : X02.intValue();
            String group3 = matcher.group(3);
            int intValue2 = (group3 == null || (X0 = t.X0(group3)) == null) ? 0 : X0.intValue();
            if (intValue > 0) {
                str2 = context.getString(intValue == 1 ? c.k.mp_accessibility_common_hour : c.k.thermostat_fan_time_hours, new Object[]{Integer.valueOf(intValue)});
                f0.o(str2, "context.getString(\n     …   hour\n                )");
            } else {
                str2 = "";
            }
            if (intValue2 > 0) {
                str3 = context.getString(intValue2 == 1 ? c.k.eco_mode_minute : c.k.family_care_min_plural, new Object[]{String.valueOf(intValue2)});
                f0.o(str3, "context.getString(\n     …tring()\n                )");
            } else {
                str3 = "";
            }
            if (intValue > 0 && intValue2 > 0) {
                str2 = context.getString(c.k.parent_control_time_control_and, new Object[]{str2, str3});
            } else if (intValue <= 0) {
                str2 = intValue2 > 0 ? str3 : context.getString(c.k.thermostat_fan_time_hours, new Object[]{0});
            }
            f0.o(str2, "when {\n                h…          }\n            }");
            matcher.appendReplacement(stringBuffer, ' ' + group + ' ' + str2 + ' ');
        }
        matcher.appendTail(stringBuffer);
        String stringBuffer2 = stringBuffer.toString();
        f0.o(stringBuffer2, "result.toString()");
        return StringsKt__StringsKt.E5(stringBuffer2).toString();
    }

    @NotNull
    public final String l(@NotNull String str, @NotNull Context context, boolean z10) {
        f0.p(str, "<this>");
        f0.p(context, "context");
        if (z10) {
            return u.k2(str, "-", ' ' + context.getString(c.k.talkback_minus) + ' ', false, 4, (Object) null);
        }
        String string = context.getString(c.k.talkback_minus);
        f0.o(string, "context.getString(R.string.talkback_minus)");
        return u.k2(str, "-", string, false, 4, (Object) null);
    }

    @NotNull
    public final String n(@NotNull String str, @NotNull Context context, boolean z10) {
        f0.p(str, "<this>");
        f0.p(context, "context");
        if (z10) {
            return u.k2(str, "-", ' ' + context.getString(c.k.led_off_time_to) + ' ', false, 4, (Object) null);
        }
        String string = context.getString(c.k.led_off_time_to);
        f0.o(string, "context.getString(R.string.led_off_time_to)");
        return u.k2(str, "-", string, false, 4, (Object) null);
    }

    @NotNull
    public final String p(@NotNull String str, @NotNull Context context, boolean z10) {
        f0.p(str, "<this>");
        f0.p(context, "context");
        if (z10) {
            return u.k2(str, Marker.ANY_NON_NULL_MARKER, ' ' + context.getString(c.k.talkback_and) + ' ', false, 4, (Object) null);
        }
        String string = context.getString(c.k.talkback_and);
        f0.o(string, "context.getString(R.string.talkback_and)");
        return u.k2(str, Marker.ANY_NON_NULL_MARKER, string, false, 4, (Object) null);
    }

    @NotNull
    public final String r(@NotNull String str, @NotNull Context context, boolean z10) {
        f0.p(str, "<this>");
        f0.p(context, "context");
        if (z10) {
            return u.k2(str, b.K, ' ' + context.getString(c.k.talkback_and) + ' ', false, 4, (Object) null);
        }
        String string = context.getString(c.k.talkback_and);
        f0.o(string, "context.getString(R.string.talkback_and)");
        return u.k2(str, b.K, string, false, 4, (Object) null);
    }

    @NotNull
    public final String t(@NotNull String str, @NotNull Context context, boolean z10) {
        f0.p(str, "<this>");
        f0.p(context, "context");
        if (z10) {
            return u.k2(str, b.K, ' ' + context.getString(c.k.talkback_of) + ' ', false, 4, (Object) null);
        }
        String string = context.getString(c.k.talkback_of);
        f0.o(string, "context.getString(R.string.talkback_of)");
        return u.k2(str, b.K, string, false, 4, (Object) null);
    }

    @NotNull
    public final String v(@NotNull String str, @NotNull Context context, boolean z10) {
        f0.p(str, "<this>");
        f0.p(context, "context");
        if (z10) {
            return u.k2(str, b.K, ' ' + context.getString(c.k.talkback_or) + ' ', false, 4, (Object) null);
        }
        String string = context.getString(c.k.talkback_or);
        f0.o(string, "context.getString(R.string.talkback_or)");
        return u.k2(str, b.K, string, false, 4, (Object) null);
    }
}
