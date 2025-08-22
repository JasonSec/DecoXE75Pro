package com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import androidx.lifecycle.f0;
import com.tplink.base.entity.wireless.wirelessdata.SafeData;
import com.tplink.base.lib.b;
import com.tplink.base.module.w;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.monitor.model.AllSafeData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001FB\u001f\u0012\u0006\u0010B\u001a\u00020\u0019\u0012\u0006\u0010C\u001a\u00020\u001d\u0012\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\bD\u0010EJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\f\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\bJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\bJ\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u0018\u0010&\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0018\u0010(\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010\u0016R\u0018\u0010*\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0016R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010,R*\u00104\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+01j\n\u0012\u0006\u0012\u0004\u0018\u00010+`28\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u00103R\u001c\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u00106R\u0018\u00109\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u0010,R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00110\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010A\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006G"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/a;", "Lcom/tplink/base/entity/wireless/wirelessdata/SafeData;", "safeData", "Landroid/text/SpannableString;", "q", "Lkotlin/d1;", "n", "Landroidx/lifecycle/f0;", "d", "", "data", "f", "info", "e", "o", "b", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d$a;", "r", "p", "s", "", "Ljava/lang/String;", "url", "Ljava/lang/ref/WeakReference;", "Lcom/tplink/base/module/w;", "g", "Ljava/lang/ref/WeakReference;", "mWirelessModule", "Landroid/content/Context;", "h", "mContext", "i", "Landroid/text/SpannableString;", "safeContent", "j", "safeContentSub1", "k", "safeContentSub2", "l", "safeContentSub3", "m", "safeContentSub4", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "safeContent1Img", "safeContent2Img", "safeContent3Img", "safeContent4Img", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "safeImgArray", "", "[Landroid/graphics/drawable/Drawable;", "safeDrawableList", "t", "safeDrawable", "u", "Landroidx/lifecycle/f0;", "safeTestViewData", "v", "safeHistoryViewData", "w", "Lcom/tplink/base/entity/wireless/wirelessdata/SafeData;", "mData", "module", "context", "<init>", "(Lcom/tplink/base/module/w;Landroid/content/Context;Ljava/lang/String;)V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class d extends a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f54979f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final WeakReference<w> f54980g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final WeakReference<Context> f54981h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private SpannableString f54982i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f54983j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private String f54984k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private String f54985l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f54986m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private Drawable f54987n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Drawable f54988o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private Drawable f54989p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private Drawable f54990q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private ArrayList<Drawable> f54991r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final Drawable[] f54992s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private Drawable f54993t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final f0<a> f54994u = new f0<>();
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final f0<a> f54995v = new f0<>();
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private SafeData f54996w = new SafeData();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b,\u0010-R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR$\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR$\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u001a\u0004\b\n\u0010\u001f\"\u0004\b \u0010!R$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u0011\u0010\u001f\"\u0004\b#\u0010!R$\u0010&\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f\"\u0004\b%\u0010!R$\u0010(\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0019\u0010\u001f\"\u0004\b'\u0010!R$\u0010+\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001e\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!¨\u0006."}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d$a;", "", "Landroid/text/SpannableString;", "a", "Landroid/text/SpannableString;", "()Landroid/text/SpannableString;", "k", "(Landroid/text/SpannableString;)V", "safeContent", "", "b", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "safeContentSub1", "c", "g", "q", "safeContentSub2", "d", "h", "r", "safeContentSub3", "e", "i", "s", "safeContentSub4", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "l", "(Landroid/graphics/drawable/Drawable;)V", "safeContent1Img", "m", "safeContent2Img", "n", "safeContent3Img", "o", "safeContent4Img", "j", "t", "safeDrawable", "<init>", "(Landroid/text/SpannableString;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private SpannableString f54997a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private String f54998b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private String f54999c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private String f55000d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private String f55001e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private Drawable f55002f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private Drawable f55003g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private Drawable f55004h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        private Drawable f55005i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private Drawable f55006j;

        public a() {
            this((SpannableString) null, (String) null, (String) null, (String) null, (String) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, org.apache.commons.net.bsd.a.A, (u) null);
        }

        public a(@Nullable SpannableString spannableString, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4, @Nullable Drawable drawable5) {
            this.f54997a = spannableString;
            this.f54998b = str;
            this.f54999c = str2;
            this.f55000d = str3;
            this.f55001e = str4;
            this.f55002f = drawable;
            this.f55003g = drawable2;
            this.f55004h = drawable3;
            this.f55005i = drawable4;
            this.f55006j = drawable5;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ a(android.text.SpannableString r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, android.graphics.drawable.Drawable r17, android.graphics.drawable.Drawable r18, android.graphics.drawable.Drawable r19, android.graphics.drawable.Drawable r20, android.graphics.drawable.Drawable r21, int r22, kotlin.jvm.internal.u r23) {
            /*
                r11 = this;
                r0 = r22
                r1 = r0 & 1
                r2 = 0
                if (r1 == 0) goto L_0x0009
                r1 = r2
                goto L_0x000a
            L_0x0009:
                r1 = r12
            L_0x000a:
                r3 = r0 & 2
                if (r3 == 0) goto L_0x0010
                r3 = r2
                goto L_0x0011
            L_0x0010:
                r3 = r13
            L_0x0011:
                r4 = r0 & 4
                if (r4 == 0) goto L_0x0017
                r4 = r2
                goto L_0x0018
            L_0x0017:
                r4 = r14
            L_0x0018:
                r5 = r0 & 8
                if (r5 == 0) goto L_0x001e
                r5 = r2
                goto L_0x001f
            L_0x001e:
                r5 = r15
            L_0x001f:
                r6 = r0 & 16
                if (r6 == 0) goto L_0x0025
                r6 = r2
                goto L_0x0027
            L_0x0025:
                r6 = r16
            L_0x0027:
                r7 = r0 & 32
                if (r7 == 0) goto L_0x002d
                r7 = r2
                goto L_0x002f
            L_0x002d:
                r7 = r17
            L_0x002f:
                r8 = r0 & 64
                if (r8 == 0) goto L_0x0035
                r8 = r2
                goto L_0x0037
            L_0x0035:
                r8 = r18
            L_0x0037:
                r9 = r0 & 128(0x80, float:1.794E-43)
                if (r9 == 0) goto L_0x003d
                r9 = r2
                goto L_0x003f
            L_0x003d:
                r9 = r19
            L_0x003f:
                r10 = r0 & 256(0x100, float:3.59E-43)
                if (r10 == 0) goto L_0x0045
                r10 = r2
                goto L_0x0047
            L_0x0045:
                r10 = r20
            L_0x0047:
                r0 = r0 & 512(0x200, float:7.175E-43)
                if (r0 == 0) goto L_0x004c
                goto L_0x004e
            L_0x004c:
                r2 = r21
            L_0x004e:
                r12 = r11
                r13 = r1
                r14 = r3
                r15 = r4
                r16 = r5
                r17 = r6
                r18 = r7
                r19 = r8
                r20 = r9
                r21 = r10
                r22 = r2
                r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.d.a.<init>(android.text.SpannableString, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.graphics.drawable.Drawable, android.graphics.drawable.Drawable, android.graphics.drawable.Drawable, android.graphics.drawable.Drawable, android.graphics.drawable.Drawable, int, kotlin.jvm.internal.u):void");
        }

        @Nullable
        public final SpannableString a() {
            return this.f54997a;
        }

        @Nullable
        public final Drawable b() {
            return this.f55002f;
        }

        @Nullable
        public final Drawable c() {
            return this.f55003g;
        }

        @Nullable
        public final Drawable d() {
            return this.f55004h;
        }

        @Nullable
        public final Drawable e() {
            return this.f55005i;
        }

        @Nullable
        public final String f() {
            return this.f54998b;
        }

        @Nullable
        public final String g() {
            return this.f54999c;
        }

        @Nullable
        public final String h() {
            return this.f55000d;
        }

        @Nullable
        public final String i() {
            return this.f55001e;
        }

        @Nullable
        public final Drawable j() {
            return this.f55006j;
        }

        public final void k(@Nullable SpannableString spannableString) {
            this.f54997a = spannableString;
        }

        public final void l(@Nullable Drawable drawable) {
            this.f55002f = drawable;
        }

        public final void m(@Nullable Drawable drawable) {
            this.f55003g = drawable;
        }

        public final void n(@Nullable Drawable drawable) {
            this.f55004h = drawable;
        }

        public final void o(@Nullable Drawable drawable) {
            this.f55005i = drawable;
        }

        public final void p(@Nullable String str) {
            this.f54998b = str;
        }

        public final void q(@Nullable String str) {
            this.f54999c = str;
        }

        public final void r(@Nullable String str) {
            this.f55000d = str;
        }

        public final void s(@Nullable String str) {
            this.f55001e = str;
        }

        public final void t(@Nullable Drawable drawable) {
            this.f55006j = drawable;
        }
    }

    public d(@NotNull w wVar, @NotNull Context context, @NotNull String str) {
        kotlin.jvm.internal.f0.p(wVar, "module");
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(str, "url");
        this.f54979f = str;
        this.f54980g = new WeakReference<>(wVar);
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f54981h = weakReference;
        l(TestControlEnum.SAFE_TEST);
        Context context2 = weakReference.get();
        kotlin.jvm.internal.f0.m(context2);
        Context context3 = weakReference.get();
        kotlin.jvm.internal.f0.m(context3);
        this.f54991r = CollectionsKt__CollectionsKt.s(e.a.b(context2, c.h.tools_security), e.a.b(context3, c.h.tools_no_security));
        Context context4 = weakReference.get();
        kotlin.jvm.internal.f0.m(context4);
        Context context5 = weakReference.get();
        kotlin.jvm.internal.f0.m(context5);
        this.f54992s = new Drawable[]{e.a.b(context4, c.h.tools_exam_safe), e.a.b(context5, c.h.tools_exam_safe_not)};
    }

    private final SpannableString q(SafeData safeData) {
        Drawable drawable;
        SpannableString spannableString;
        Context context = this.f54981h.get();
        kotlin.jvm.internal.f0.m(context);
        ImageSpan imageSpan = new ImageSpan(context, c.h.tools_emoji_secure);
        if (!safeData.isEncrypted || safeData.isFishing || safeData.isDNSHijack || safeData.isArpAttack) {
            Context context2 = this.f54981h.get();
            kotlin.jvm.internal.f0.m(context2);
            ImageSpan imageSpan2 = new ImageSpan(context2, c.h.tools_emoji_not_secure);
            Context context3 = this.f54981h.get();
            kotlin.jvm.internal.f0.m(context3);
            String string = context3.getString(c.r.tools_safe_content_not_secure);
            kotlin.jvm.internal.f0.o(string, "mContext.get()!!.getStri…_safe_content_not_secure)");
            spannableString = new SpannableString(string + "icon");
            spannableString.setSpan(imageSpan2, string.length(), spannableString.length(), 17);
            drawable = this.f54992s[1];
        } else {
            Context context4 = this.f54981h.get();
            kotlin.jvm.internal.f0.m(context4);
            String string2 = context4.getString(c.r.tools_safe_content_mian);
            kotlin.jvm.internal.f0.o(string2, "mContext.get()!!.getStri….tools_safe_content_mian)");
            spannableString = new SpannableString(string2 + "icon");
            spannableString.setSpan(imageSpan, string2.length(), spannableString.length(), 17);
            drawable = this.f54992s[0];
        }
        this.f54993t = drawable;
        return spannableString;
    }

    @NotNull
    public Object b() {
        return this.f54996w;
    }

    @NotNull
    public f0<?> d() {
        w wVar = this.f54980g.get();
        kotlin.jvm.internal.f0.m(wVar);
        b<SafeData> B = wVar.B();
        kotlin.jvm.internal.f0.o(B, "mWirelessModule.get()!!.safeTestLiveData");
        return B;
    }

    public void e(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "info");
        AllSafeData allSafeData = (AllSafeData) obj;
        s(new SafeData(Boolean.valueOf(allSafeData.isFishing()), Boolean.valueOf(allSafeData.isEncrypted()), Boolean.valueOf(allSafeData.isArpAttack()), Boolean.valueOf(allSafeData.isDNSHijack()), Boolean.valueOf(allSafeData.isConfigurationEmpty())));
        this.f54995v.n(new a(this.f54982i, this.f54983j, this.f54984k, this.f54985l, this.f54986m, this.f54987n, this.f54988o, this.f54989p, this.f54990q, this.f54993t));
    }

    public void f(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "data");
        SafeData safeData = (SafeData) obj;
        this.f54996w = safeData;
        s(safeData);
        this.f54994u.n(new a(this.f54982i, this.f54983j, this.f54984k, this.f54985l, this.f54986m, this.f54987n, this.f54988o, this.f54989p, this.f54990q, this.f54993t));
        m(false);
        k();
    }

    public void n() {
        m(true);
        w wVar = this.f54980g.get();
        if (wVar != null) {
            wVar.A(this.f54979f);
        }
    }

    public void o() {
        if (i()) {
            w wVar = this.f54980g.get();
            if (wVar != null) {
                wVar.Y();
            }
            m(false);
        }
    }

    @NotNull
    public final f0<a> p() {
        return this.f54995v;
    }

    @NotNull
    public final f0<a> r() {
        return this.f54994u;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00dc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(@org.jetbrains.annotations.NotNull com.tplink.base.entity.wireless.wirelessdata.SafeData r6) {
        /*
            r5 = this;
            java.lang.String r0 = "safeData"
            kotlin.jvm.internal.f0.p(r6, r0)
            android.text.SpannableString r0 = r5.q(r6)
            r5.f54982i = r0
            boolean r0 = r6.isEncrypted
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x0031
            java.util.ArrayList<android.graphics.drawable.Drawable> r0 = r5.f54991r
            java.lang.Object r0 = r0.get(r2)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r5.f54987n = r0
            java.lang.ref.WeakReference<android.content.Context> r0 = r5.f54981h
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x002d
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_safe_content_sub_1
            java.lang.String r0 = r0.getString(r4)
            goto L_0x002e
        L_0x002d:
            r0 = r3
        L_0x002e:
            r5.f54983j = r0
            goto L_0x004f
        L_0x0031:
            java.lang.ref.WeakReference<android.content.Context> r0 = r5.f54981h
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x0042
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_safe_content_sub_1_not
            java.lang.String r0 = r0.getString(r4)
            goto L_0x0043
        L_0x0042:
            r0 = r3
        L_0x0043:
            r5.f54983j = r0
            java.util.ArrayList<android.graphics.drawable.Drawable> r0 = r5.f54991r
            java.lang.Object r0 = r0.get(r1)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r5.f54987n = r0
        L_0x004f:
            boolean r0 = r6.isFishing
            if (r0 != 0) goto L_0x006a
            java.util.ArrayList<android.graphics.drawable.Drawable> r0 = r5.f54991r
            java.lang.Object r0 = r0.get(r2)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r5.f54988o = r0
            java.lang.ref.WeakReference<android.content.Context> r0 = r5.f54981h
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x0085
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_safe_content_sub_2
            goto L_0x0080
        L_0x006a:
            java.util.ArrayList<android.graphics.drawable.Drawable> r0 = r5.f54991r
            java.lang.Object r0 = r0.get(r1)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r5.f54988o = r0
            java.lang.ref.WeakReference<android.content.Context> r0 = r5.f54981h
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x0085
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_safe_content_sub_2_not
        L_0x0080:
            java.lang.String r0 = r0.getString(r4)
            goto L_0x0086
        L_0x0085:
            r0 = r3
        L_0x0086:
            r5.f54984k = r0
            boolean r0 = r6.isArpAttack
            if (r0 != 0) goto L_0x00a3
            java.util.ArrayList<android.graphics.drawable.Drawable> r0 = r5.f54991r
            java.lang.Object r0 = r0.get(r2)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r5.f54989p = r0
            java.lang.ref.WeakReference<android.content.Context> r0 = r5.f54981h
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x00be
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_safe_content_sub_3_not
            goto L_0x00b9
        L_0x00a3:
            java.util.ArrayList<android.graphics.drawable.Drawable> r0 = r5.f54991r
            java.lang.Object r0 = r0.get(r1)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r5.f54989p = r0
            java.lang.ref.WeakReference<android.content.Context> r0 = r5.f54981h
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x00be
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_safe_content_sub_3
        L_0x00b9:
            java.lang.String r0 = r0.getString(r4)
            goto L_0x00bf
        L_0x00be:
            r0 = r3
        L_0x00bf:
            r5.f54985l = r0
            boolean r6 = r6.isDNSHijack
            if (r6 != 0) goto L_0x00dc
            java.util.ArrayList<android.graphics.drawable.Drawable> r6 = r5.f54991r
            java.lang.Object r6 = r6.get(r2)
            android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6
            r5.f54990q = r6
            java.lang.ref.WeakReference<android.content.Context> r6 = r5.f54981h
            java.lang.Object r6 = r6.get()
            android.content.Context r6 = (android.content.Context) r6
            if (r6 == 0) goto L_0x00f6
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_safe_content_sub_4_not
            goto L_0x00f2
        L_0x00dc:
            java.util.ArrayList<android.graphics.drawable.Drawable> r6 = r5.f54991r
            java.lang.Object r6 = r6.get(r1)
            android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6
            r5.f54990q = r6
            java.lang.ref.WeakReference<android.content.Context> r6 = r5.f54981h
            java.lang.Object r6 = r6.get()
            android.content.Context r6 = (android.content.Context) r6
            if (r6 == 0) goto L_0x00f6
            int r0 = com.tplink.lib.networktoolsbox.c.r.tools_safe_content_sub_4
        L_0x00f2:
            java.lang.String r3 = r6.getString(r0)
        L_0x00f6:
            r5.f54986m = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.d.s(com.tplink.base.entity.wireless.wirelessdata.SafeData):void");
    }
}
