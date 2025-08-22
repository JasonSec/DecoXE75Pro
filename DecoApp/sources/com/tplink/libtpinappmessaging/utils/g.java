package com.tplink.libtpinappmessaging.utils;

import android.text.TextUtils;
import java.util.Locale;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b)\u0010*J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0016\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\tR\u0014\u0010\u0018\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\tR\u0014\u0010\u001a\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\tR\u0014\u0010\u001c\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\tR\u0014\u0010\u001e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010\tR\u0014\u0010 \u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\tR\u0014\u0010\"\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b!\u0010\tR\u0014\u0010$\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b#\u0010\tR\u0014\u0010&\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b%\u0010\tR\u0014\u0010(\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b'\u0010\t¨\u0006+"}, d2 = {"Lcom/tplink/libtpinappmessaging/utils/g;", "", "", "locate", "b", "Lcom/tplink/libtpinappmessaging/model/d;", "iamContext", "token", "a", "Ljava/lang/String;", "HEADER_AUTHORIZATION", "c", "HEADER_APP_NAME", "d", "HEADER_APP_VER", "e", "HEADER_TERM_ID", "f", "HEADER_OSPF", "g", "HEADER_NET_TYPE", "h", "HEADER_LOCALE", "i", "HEADER_APP_TYPE", "j", "HEADER_OS", "k", "HEADER_ACCOUNT_ID", "l", "HEADER_COUNTRY_CODE", "m", "HEADER_INTERFACE_STYLE", "n", "HEADER_IS_HIGH_CONTRAST_MODE", "o", "HEADER_SCALE_PERCENT", "p", "DISABLE_DATA_ANALYSIS_REPORT", "q", "HEADER_AUTHORIZATION_VERSION", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g f55641a = new g();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f55642b = "Authorization";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f55643c = "x-app-name";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f55644d = "x-app-version";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f55645e = "x-term-id";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f55646f = "x-ospf";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f55647g = "x-net-type";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final String f55648h = "x-locale";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final String f55649i = "appType";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final String f55650j = "os";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final String f55651k = "accountId";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final String f55652l = "x-country-code";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final String f55653m = "interfaceStyle";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private static final String f55654n = "isHighContrastMode";
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final String f55655o = "scalePercent";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final String f55656p = "disableDataAnalysisReport";
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final String f55657q = "Authorization-version";

    private g() {
    }

    private final String b(String str) {
        CharSequence subSequence;
        if (TextUtils.isEmpty(str)) {
            str = Locale.getDefault().toString();
        }
        int r32 = str != null ? StringsKt__StringsKt.r3(str, "_#", 0, false, 6, (Object) null) : -1;
        if (r32 == -1) {
            return str;
        }
        if (str == null || (subSequence = str.subSequence(0, r32)) == null) {
            return null;
        }
        return subSequence.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0030, code lost:
        r2 = r2.i();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(@org.jetbrains.annotations.NotNull com.tplink.libtpinappmessaging.model.d r6, @org.jetbrains.annotations.Nullable java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "iamContext"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 63
            r0.append(r1)
            java.lang.String r1 = "Authorization"
            r0.append(r1)
            r1 = 61
            r0.append(r1)
            r0.append(r7)
            r7 = 38
            r0.append(r7)
            java.lang.String r2 = "x-app-name"
            r0.append(r2)
            r0.append(r1)
            mb.d r2 = r6.j()
            r3 = 0
            if (r2 == 0) goto L_0x003b
            mb.c r2 = r2.i()
            if (r2 == 0) goto L_0x003b
            java.lang.String r2 = r2.d()
            goto L_0x003c
        L_0x003b:
            r2 = r3
        L_0x003c:
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "x-app-version"
            r0.append(r2)
            r0.append(r1)
            mb.d r2 = r6.j()
            if (r2 == 0) goto L_0x005b
            mb.c r2 = r2.i()
            if (r2 == 0) goto L_0x005b
            java.lang.String r2 = r2.f()
            goto L_0x005c
        L_0x005b:
            r2 = r3
        L_0x005c:
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "x-term-id"
            r0.append(r2)
            r0.append(r1)
            mb.d r2 = r6.j()
            if (r2 == 0) goto L_0x007b
            mb.c r2 = r2.i()
            if (r2 == 0) goto L_0x007b
            java.lang.String r2 = r2.v()
            goto L_0x007c
        L_0x007b:
            r2 = r3
        L_0x007c:
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "x-ospf"
            r0.append(r2)
            r0.append(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Android "
            r2.append(r4)
            java.lang.String r4 = android.os.Build.VERSION.RELEASE
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "x-net-type"
            r0.append(r2)
            r0.append(r1)
            mb.d r2 = r6.j()
            if (r2 == 0) goto L_0x00bc
            mb.c r2 = r2.i()
            if (r2 == 0) goto L_0x00bc
            java.lang.String r2 = r2.q()
            goto L_0x00bd
        L_0x00bc:
            r2 = r3
        L_0x00bd:
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "x-locale"
            r0.append(r2)
            r0.append(r1)
            com.tplink.libtpinappmessaging.utils.g r2 = f55641a
            java.util.Locale r4 = java.util.Locale.getDefault()
            java.lang.String r4 = r4.toString()
            java.lang.String r2 = r2.b(r4)
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "appType"
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r6.b()
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "os"
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = "Android"
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "accountId"
            r0.append(r2)
            r0.append(r1)
            mb.d r2 = r6.j()
            if (r2 == 0) goto L_0x011a
            com.tplink.cloud.context.TCAccountBean r2 = r2.d()
            if (r2 == 0) goto L_0x011a
            java.lang.String r2 = r2.getAccountId()
            goto L_0x011b
        L_0x011a:
            r2 = r3
        L_0x011b:
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "x-country-code"
            r0.append(r2)
            r0.append(r1)
            mb.d r2 = r6.j()
            if (r2 == 0) goto L_0x0139
            com.tplink.cloud.context.TCAccountBean r2 = r2.d()
            if (r2 == 0) goto L_0x0139
            java.lang.String r3 = r2.getCountryCode()
        L_0x0139:
            r0.append(r3)
            r0.append(r7)
            java.lang.String r2 = "interfaceStyle"
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r6.f()
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "isHighContrastMode"
            r0.append(r2)
            r0.append(r1)
            boolean r2 = r6.m()
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "scalePercent"
            r0.append(r2)
            r0.append(r1)
            int r2 = r6.h()
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = "disableDataAnalysisReport"
            r0.append(r2)
            r0.append(r1)
            int r6 = r6.d()
            r0.append(r6)
            r0.append(r7)
            java.lang.String r6 = "Authorization-version"
            r0.append(r6)
            r0.append(r1)
            r6 = 3
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r7 = "sb.toString()"
            kotlin.jvm.internal.f0.o(r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.utils.g.a(com.tplink.libtpinappmessaging.model.d, java.lang.String):java.lang.String");
    }
}
