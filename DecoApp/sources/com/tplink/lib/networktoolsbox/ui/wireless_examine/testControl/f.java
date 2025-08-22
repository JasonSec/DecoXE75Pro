package com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import androidx.annotation.DrawableRes;
import androidx.lifecycle.f0;
import com.tplink.base.entity.wireless.wirelessdata.SpeedData;
import com.tplink.base.entity.wireless.wirelessdata.SpeedRealtimeData;
import com.tplink.base.module.w;
import com.tplink.base.ndt7.NDTTest;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.monitor.model.AllSpeedData;
import gb.d;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002d\"B\u0017\u0012\u0006\u0010`\u001a\u00020+\u0012\u0006\u0010a\u001a\u00020.¢\u0006\u0004\bb\u0010cJ\u0018\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\bH\u0016J\f\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#J\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001aJ\f\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u001aR\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020.0*8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u001c\u00104\u001a\b\u0018\u000101R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0003058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0003058\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010@R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020'0\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020'0\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u0010ER\u0018\u0010K\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010MR\u0018\u0010T\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010MR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u001c\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010U0\\8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006e"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/a;", "", "", "speedArray", "A", "Lcom/tplink/base/entity/wireless/wirelessdata/SpeedData;", "speedData", "Lkotlin/d1;", "G", "", "content", "", "drawable", "Landroid/text/SpannableString;", "D", "downloadSpeed", "B", "E", "speed", "H", "C", "originSpeed", "y", "K", "n", "Landroidx/lifecycle/f0;", "d", "", "data", "f", "info", "e", "o", "b", "Lcom/tplink/base/lib/b;", "Lcom/tplink/base/entity/wireless/wirelessdata/SpeedRealtimeData;", "z", "J", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f$b;", "I", "F", "Ljava/lang/ref/WeakReference;", "Lcom/tplink/base/module/w;", "Ljava/lang/ref/WeakReference;", "mWirelessModule", "Landroid/content/Context;", "g", "mContext", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f$a;", "h", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f$a;", "ndtTestImpl", "", "i", "Ljava/util/List;", "mUpSpeed", "j", "mDownSpeed", "", "k", "Z", "errorHandled", "l", "Lcom/tplink/base/lib/b;", "speedDownloadLivedata", "m", "speedUploadLivedata", "speedLivedata", "Landroidx/lifecycle/f0;", "speedTestViewData", "p", "speedHistoryViewData", "q", "Landroid/text/SpannableString;", "speedTestContent", "r", "Ljava/lang/String;", "speedTestContentTip", "s", "speedTestBandwidth", "t", "speedTestDownload", "u", "speedTestUpload", "Landroid/graphics/drawable/Drawable;", "v", "Landroid/graphics/drawable/Drawable;", "speedDrawable", "w", "Lcom/tplink/base/entity/wireless/wirelessdata/SpeedData;", "mData", "", "x", "[Landroid/graphics/drawable/Drawable;", "speedDrawableList", "module", "context", "<init>", "(Lcom/tplink/base/module/w;Landroid/content/Context;)V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class f extends a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final WeakReference<w> f55015f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final WeakReference<Context> f55016g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private a f55017h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final List<Float> f55018i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final List<Float> f55019j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f55020k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final com.tplink.base.lib.b<SpeedRealtimeData> f55021l = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final com.tplink.base.lib.b<SpeedRealtimeData> f55022m = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final com.tplink.base.lib.b<SpeedData> f55023n = new com.tplink.base.lib.b<>();
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final f0<b> f55024o = new f0<>();
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final f0<b> f55025p = new f0<>();
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private SpannableString f55026q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private String f55027r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private String f55028s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private String f55029t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private String f55030u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private Drawable f55031v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private SpeedData f55032w = new SpeedData();
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final Drawable[] f55033x;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J&\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f$a;", "Lcom/tplink/base/ndt7/NDTTest;", "Lgb/d;", "clientResponse", "Lkotlin/d1;", "onDownloadProgress", "onUploadProgress", "", "error", "Lcom/tplink/base/ndt7/NDTTest$TestType;", "testType", "onFinished", "onServerGetFinish", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    private final class a extends NDTTest {
        public a() {
        }

        public void onDownloadProgress(@NotNull d dVar) {
            kotlin.jvm.internal.f0.p(dVar, "clientResponse");
            super.onDownloadProgress(dVar);
            float b10 = (float) hb.a.b(dVar);
            f.this.f55019j.add(Float.valueOf(b10));
            f.this.f55021l.n(new SpeedRealtimeData(b10, false));
        }

        public void onFinished(@Nullable d dVar, @Nullable Throwable th2, @Nullable NDTTest.TestType testType) {
            w wVar;
            com.tplink.base.lib.b<Integer> o10;
            com.tplink.base.lib.b<Integer> o11;
            super.onFinished(dVar, th2, testType);
            boolean z10 = true;
            if (testType == NDTTest.TestType.DOWNLOAD) {
                if (th2 != null && !f.this.f55020k) {
                    w wVar2 = (w) f.this.f55015f.get();
                    if (!(wVar2 == null || (o11 = wVar2.o()) == null)) {
                        o11.n(-1000);
                    }
                    f.this.f55023n.n(new SpeedData());
                    f.this.f55020k = true;
                }
            } else if (th2 == null) {
                SpeedRealtimeData speedRealtimeData = null;
                Double valueOf = dVar != null ? Double.valueOf(hb.a.b(dVar)) : null;
                if (valueOf != null) {
                    speedRealtimeData = new SpeedRealtimeData((float) valueOf.doubleValue(), true);
                }
                com.tplink.base.lib.b w10 = f.this.f55022m;
                kotlin.jvm.internal.f0.m(speedRealtimeData);
                w10.n(speedRealtimeData);
                SpeedData speedData = new SpeedData();
                f fVar = f.this;
                speedData.downSpeed = fVar.A(fVar.f55019j);
                f fVar2 = f.this;
                float t10 = fVar2.A(fVar2.f55018i);
                speedData.upSpeed = t10;
                speedData.downloadComplete = Boolean.TRUE;
                if (speedData.downSpeed == 0.0f) {
                    if (t10 != 0.0f) {
                        z10 = false;
                    }
                    if (!(!z10 || (wVar = (w) f.this.f55015f.get()) == null || (o10 = wVar.o()) == null)) {
                        o10.n(-1000);
                    }
                }
                f.this.f55023n.n(speedData);
            }
        }

        public void onServerGetFinish(@Nullable Throwable th2) {
            com.tplink.base.lib.b<Integer> o10;
            super.onServerGetFinish(th2);
            if (!f.this.f55020k) {
                w wVar = (w) f.this.f55015f.get();
                if (!(wVar == null || (o10 = wVar.o()) == null)) {
                    o10.n(-1000);
                }
                f.this.f55023n.n(new SpeedData());
                f.this.f55020k = true;
            }
            System.out.println(th2);
            if (th2 != null) {
                th2.printStackTrace();
            }
        }

        public void onUploadProgress(@NotNull d dVar) {
            kotlin.jvm.internal.f0.p(dVar, "clientResponse");
            super.onUploadProgress(dVar);
            float b10 = (float) hb.a.b(dVar);
            f.this.f55018i.add(Float.valueOf(b10));
            f.this.f55022m.n(new SpeedRealtimeData(b10, false));
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b \u0010!R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000b\u0010\u000e\"\u0004\b\u0012\u0010\u0010R$\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\f\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R$\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0003\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/f$b;", "", "Landroid/text/SpannableString;", "a", "Landroid/text/SpannableString;", "c", "()Landroid/text/SpannableString;", "i", "(Landroid/text/SpannableString;)V", "speedTestContent", "", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "speedTestContentTip", "h", "speedTestBandwidth", "e", "k", "speedTestDownload", "f", "l", "speedTestUpload", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "g", "(Landroid/graphics/drawable/Drawable;)V", "speedDrawable", "<init>", "(Landroid/text/SpannableString;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private SpannableString f55035a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private String f55036b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private String f55037c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private String f55038d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private String f55039e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private Drawable f55040f;

        public b() {
            this((SpannableString) null, (String) null, (String) null, (String) null, (String) null, (Drawable) null, 63, (u) null);
        }

        public b(@Nullable SpannableString spannableString, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Drawable drawable) {
            this.f55035a = spannableString;
            this.f55036b = str;
            this.f55037c = str2;
            this.f55038d = str3;
            this.f55039e = str4;
            this.f55040f = drawable;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ b(android.text.SpannableString r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, android.graphics.drawable.Drawable r11, int r12, kotlin.jvm.internal.u r13) {
            /*
                r5 = this;
                r13 = r12 & 1
                r0 = 0
                if (r13 == 0) goto L_0x0007
                r13 = r0
                goto L_0x0008
            L_0x0007:
                r13 = r6
            L_0x0008:
                r6 = r12 & 2
                if (r6 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r7
            L_0x000f:
                r6 = r12 & 4
                if (r6 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r8
            L_0x0016:
                r6 = r12 & 8
                if (r6 == 0) goto L_0x001c
                r3 = r0
                goto L_0x001d
            L_0x001c:
                r3 = r9
            L_0x001d:
                r6 = r12 & 16
                if (r6 == 0) goto L_0x0023
                r4 = r0
                goto L_0x0024
            L_0x0023:
                r4 = r10
            L_0x0024:
                r6 = r12 & 32
                if (r6 == 0) goto L_0x002a
                r12 = r0
                goto L_0x002b
            L_0x002a:
                r12 = r11
            L_0x002b:
                r6 = r5
                r7 = r13
                r8 = r1
                r9 = r2
                r10 = r3
                r11 = r4
                r6.<init>(r7, r8, r9, r10, r11, r12)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.f.b.<init>(android.text.SpannableString, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.graphics.drawable.Drawable, int, kotlin.jvm.internal.u):void");
        }

        @Nullable
        public final Drawable a() {
            return this.f55040f;
        }

        @Nullable
        public final String b() {
            return this.f55037c;
        }

        @Nullable
        public final SpannableString c() {
            return this.f55035a;
        }

        @Nullable
        public final String d() {
            return this.f55036b;
        }

        @Nullable
        public final String e() {
            return this.f55038d;
        }

        @Nullable
        public final String f() {
            return this.f55039e;
        }

        public final void g(@Nullable Drawable drawable) {
            this.f55040f = drawable;
        }

        public final void h(@Nullable String str) {
            this.f55037c = str;
        }

        public final void i(@Nullable SpannableString spannableString) {
            this.f55035a = spannableString;
        }

        public final void j(@Nullable String str) {
            this.f55036b = str;
        }

        public final void k(@Nullable String str) {
            this.f55038d = str;
        }

        public final void l(@Nullable String str) {
            this.f55039e = str;
        }
    }

    public f(@NotNull w wVar, @NotNull Context context) {
        kotlin.jvm.internal.f0.p(wVar, "module");
        kotlin.jvm.internal.f0.p(context, "context");
        List<Float> synchronizedList = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.f0.o(synchronizedList, "synchronizedList(ArrayList())");
        this.f55018i = synchronizedList;
        List<Float> synchronizedList2 = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.f0.o(synchronizedList2, "synchronizedList(ArrayList())");
        this.f55019j = synchronizedList2;
        this.f55015f = new WeakReference<>(wVar);
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f55016g = weakReference;
        l(TestControlEnum.SPEED_TEST);
        Context context2 = weakReference.get();
        kotlin.jvm.internal.f0.m(context2);
        Context context3 = weakReference.get();
        kotlin.jvm.internal.f0.m(context3);
        Context context4 = weakReference.get();
        kotlin.jvm.internal.f0.m(context4);
        Context context5 = weakReference.get();
        kotlin.jvm.internal.f0.m(context5);
        Context context6 = weakReference.get();
        kotlin.jvm.internal.f0.m(context6);
        Context context7 = weakReference.get();
        kotlin.jvm.internal.f0.m(context7);
        this.f55033x = new Drawable[]{e.a.b(context2, c.h.tools_safe_speed_blazing_fast), e.a.b(context3, c.h.tools_safe_speed_super_fast), e.a.b(context4, c.h.tools_safe_speed_great), e.a.b(context5, c.h.tools_safe_speed_good), e.a.b(context6, c.h.tools_safe_speed_accept), e.a.b(context7, c.h.tools_safe_speed_offline)};
    }

    /* access modifiers changed from: private */
    public final float A(List<Float> list) {
        float f10;
        Collection collection = list;
        int i10 = 0;
        if (collection == null || collection.isEmpty()) {
            return 0.0f;
        }
        synchronized (list) {
            int size = list.size() - 1;
            f10 = 0.0f;
            if (size >= 0) {
                while (true) {
                    int i11 = size - 1;
                    f10 += list.get(size).floatValue();
                    i10++;
                    if (i10 >= 5) {
                        break;
                    } else if (i11 < 0) {
                        break;
                    } else {
                        size = i11;
                    }
                }
            }
            d1 d1Var = d1.f92397a;
        }
        if (i10 == 0) {
            return 0.0f;
        }
        return f10 / ((float) i10);
    }

    private final void B(float f10) {
        int y10 = y(f10);
        s0 s0Var = s0.f92571a;
        Context context = this.f55016g.get();
        kotlin.jvm.internal.f0.m(context);
        String string = context.getString(c.r.tools_band_unit_m_num);
        kotlin.jvm.internal.f0.o(string, "mContext.get()!!.getStri…ng.tools_band_unit_m_num)");
        String format = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(y10)}, 1));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        this.f55028s = format;
    }

    private final void C(SpeedData speedData) {
        G(speedData);
        B(speedData.downSpeed);
        H(speedData.upSpeed);
        E(speedData.downSpeed);
    }

    private final SpannableString D(String str, @DrawableRes int i10) {
        Context context = this.f55016g.get();
        kotlin.jvm.internal.f0.m(context);
        ImageSpan imageSpan = new ImageSpan(context, i10);
        SpannableString spannableString = new SpannableString(str + "icon");
        spannableString.setSpan(imageSpan, str.length(), spannableString.length(), 17);
        return spannableString;
    }

    private final void E(float f10) {
        s0 s0Var = s0.f92571a;
        Context context = this.f55016g.get();
        kotlin.jvm.internal.f0.m(context);
        String string = context.getString(c.r.tools_Mbps_num);
        kotlin.jvm.internal.f0.o(string, "mContext.get()!!.getStri…(R.string.tools_Mbps_num)");
        String format = String.format(string, Arrays.copyOf(new Object[]{K(f10)}, 1));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        this.f55029t = format;
    }

    private final void G(SpeedData speedData) {
        Drawable drawable;
        speedData.bandwidth = y(u.t(speedData.downSpeed, speedData.upSpeed));
        float f10 = speedData.downSpeed;
        boolean z10 = false;
        if (f10 >= 50.0f) {
            Context context = this.f55016g.get();
            kotlin.jvm.internal.f0.m(context);
            String string = context.getString(c.r.tools_speed_content_fast);
            kotlin.jvm.internal.f0.o(string, "mContext.get()!!.getStri…tools_speed_content_fast)");
            this.f55026q = D(string, c.h.tools_emoji_blazing_fast);
            Context context2 = this.f55016g.get();
            kotlin.jvm.internal.f0.m(context2);
            this.f55027r = context2.getString(c.r.tools_speed_content_fast_tip);
            drawable = this.f55033x[0];
        } else {
            if (30.0f <= f10 && f10 <= 50.0f) {
                Context context3 = this.f55016g.get();
                kotlin.jvm.internal.f0.m(context3);
                String string2 = context3.getString(c.r.tools_speed_content_lighting_fast);
                kotlin.jvm.internal.f0.o(string2, "mContext.get()!!.getStri…ed_content_lighting_fast)");
                this.f55026q = D(string2, c.h.tools_emoji_super_fast);
                Context context4 = this.f55016g.get();
                kotlin.jvm.internal.f0.m(context4);
                this.f55027r = context4.getString(c.r.tools_speed_content_lighting_fast_tip);
                drawable = this.f55033x[1];
            } else {
                if (15.0f <= f10 && f10 <= 30.0f) {
                    Context context5 = this.f55016g.get();
                    kotlin.jvm.internal.f0.m(context5);
                    String string3 = context5.getString(c.r.tools_speed_content_great);
                    kotlin.jvm.internal.f0.o(string3, "mContext.get()!!.getStri…ools_speed_content_great)");
                    this.f55026q = D(string3, c.h.tools_emoji_great);
                    Context context6 = this.f55016g.get();
                    kotlin.jvm.internal.f0.m(context6);
                    this.f55027r = context6.getString(c.r.tools_speed_content_great_tip);
                    drawable = this.f55033x[2];
                } else {
                    if (8.0f <= f10 && f10 <= 15.0f) {
                        Context context7 = this.f55016g.get();
                        kotlin.jvm.internal.f0.m(context7);
                        String string4 = context7.getString(c.r.tools_speed_content_pretty_snappy);
                        kotlin.jvm.internal.f0.o(string4, "mContext.get()!!.getStri…ed_content_pretty_snappy)");
                        this.f55026q = D(string4, c.h.tools_emoji_good);
                        Context context8 = this.f55016g.get();
                        kotlin.jvm.internal.f0.m(context8);
                        this.f55027r = context8.getString(c.r.tools_speed_content_pretty_snappy_tip);
                        drawable = this.f55033x[3];
                    } else {
                        if (f10 == 0.0f) {
                            Context context9 = this.f55016g.get();
                            kotlin.jvm.internal.f0.m(context9);
                            String string5 = context9.getString(c.r.tools_speed_content_no_online);
                            kotlin.jvm.internal.f0.o(string5, "mContext.get()!!.getStri…_speed_content_no_online)");
                            this.f55026q = D(string5, c.h.tools_emoji_offline);
                            Context context10 = this.f55016g.get();
                            kotlin.jvm.internal.f0.m(context10);
                            this.f55027r = context10.getString(c.r.tools_speed_content_no_online_tip);
                            drawable = this.f55033x[5];
                        } else {
                            if (0.0f <= f10 && f10 <= 8.0f) {
                                z10 = true;
                            }
                            if (z10) {
                                Context context11 = this.f55016g.get();
                                kotlin.jvm.internal.f0.m(context11);
                                String string6 = context11.getString(c.r.tools_speed_content_slow);
                                kotlin.jvm.internal.f0.o(string6, "mContext.get()!!.getStri…tools_speed_content_slow)");
                                this.f55026q = D(string6, c.h.tools_emoji_acceptable);
                                Context context12 = this.f55016g.get();
                                kotlin.jvm.internal.f0.m(context12);
                                this.f55027r = context12.getString(c.r.tools_speed_content_slow_tip);
                                drawable = this.f55033x[4];
                            } else {
                                return;
                            }
                        }
                    }
                }
            }
        }
        this.f55031v = drawable;
    }

    private final void H(float f10) {
        s0 s0Var = s0.f92571a;
        Context context = this.f55016g.get();
        kotlin.jvm.internal.f0.m(context);
        String string = context.getString(c.r.tools_Mbps_num);
        kotlin.jvm.internal.f0.o(string, "mContext.get()!!.getStri…(R.string.tools_Mbps_num)");
        String format = String.format(string, Arrays.copyOf(new Object[]{K(f10)}, 1));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        this.f55030u = format;
    }

    private final String K(float f10) {
        return String.valueOf(new BigDecimal((double) f10).setScale(1, 4).floatValue());
    }

    private final int y(float f10) {
        float f11 = f10 / ((float) 8);
        if (f11 <= 0.0f) {
            return 0;
        }
        double d10 = (double) f11;
        if (d10 <= 1.28d) {
            return 10;
        }
        if (d10 <= 2.56d) {
            return 20;
        }
        if (d10 <= 6.4d) {
            return 50;
        }
        if (d10 <= 12.8d) {
            return 100;
        }
        if (f11 <= 25.0f) {
            return 200;
        }
        int i10 = (d10 > 62.5d ? 1 : (d10 == 62.5d ? 0 : -1));
        return 1000;
    }

    @NotNull
    public final f0<b> F() {
        return this.f55025p;
    }

    @NotNull
    public final f0<b> I() {
        return this.f55024o;
    }

    @NotNull
    public final com.tplink.base.lib.b<SpeedRealtimeData> J() {
        return this.f55022m;
    }

    @NotNull
    public Object b() {
        return this.f55032w;
    }

    @NotNull
    public f0<?> d() {
        return this.f55023n;
    }

    public void e(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "info");
        AllSpeedData allSpeedData = (AllSpeedData) obj;
        C(new SpeedData(allSpeedData.getNetworkBandwidth(), allSpeedData.getUpstreamSpeed(), allSpeedData.getDownstreamSpeed()));
        this.f55025p.n(new b(this.f55026q, this.f55027r, this.f55028s, this.f55029t, this.f55030u, this.f55031v));
    }

    public void f(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "data");
        SpeedData speedData = (SpeedData) obj;
        C(speedData);
        this.f55024o.n(new b(this.f55026q, this.f55027r, this.f55028s, this.f55029t, this.f55030u, this.f55031v));
        this.f55032w = speedData;
        m(false);
        k();
    }

    public void n() {
        a aVar = new a();
        this.f55017h = aVar;
        kotlin.jvm.internal.f0.m(aVar);
        aVar.getSpeedTestServerAndStart();
        this.f55019j.clear();
        this.f55018i.clear();
        m(true);
        this.f55020k = false;
    }

    public void o() {
        if (i()) {
            w wVar = this.f55015f.get();
            if (wVar != null) {
                wVar.Y();
            }
            a aVar = this.f55017h;
            if (aVar != null) {
                aVar.stopTest();
            }
        }
    }

    @NotNull
    public final com.tplink.base.lib.b<SpeedRealtimeData> z() {
        return this.f55021l;
    }
}
