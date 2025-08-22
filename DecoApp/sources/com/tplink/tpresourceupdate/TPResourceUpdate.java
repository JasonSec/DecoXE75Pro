package com.tplink.tpresourceupdate;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.k;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.tpresourceupdate.enums.ImageFolderType;
import com.tplink.tpresourceupdate.enums.ResourceType;
import com.tplink.tpresourceupdate.resourceload.h;
import com.tplink.tpresourceupdate.utils.e;
import gm.l;
import java.security.InvalidParameterException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pk.c;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001DB\t\b\u0002¢\u0006\u0004\bY\u0010ZJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011H\u0016J\u0019\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u001e\u0010\u001a\u001a\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u001b\u001a\u00020\u0002H\u0016J\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rH\u0016J \u0010\u001f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rH\u0016J,\u0010\"\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020 H\u0016J4\u0010#\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020 H\u0016J*\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\rH\u0016J \u0010*\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016J.\u0010,\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r2\u0006\u0010)\u001a\u00020(2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0016J\"\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016J0\u0010/\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r2\u0006\u0010)\u001a\u00020(2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0+H\u0016J\"\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016J0\u00102\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r2\u0006\u0010)\u001a\u00020(2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000+H\u0016J \u00109\u001a\u00020\u00022\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0016J\u0018\u0010;\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010:\u001a\u00020\rH\u0016J,\u0010<\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020 H\u0016J\u0018\u0010>\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010=\u001a\u00020\rH\u0016J,\u0010?\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010=\u001a\u00020\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020 H\u0016J\u0018\u0010A\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010@\u001a\u00020\rH\u0016J,\u0010B\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010@\u001a\u00020\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020 H\u0016J\u0012\u0010D\u001a\u00020\u00022\b\u0010C\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010F\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010\rH\u0016R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X.¢\u0006\u0006\n\u0004\bD\u0010GR\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010HR\u0016\u0010L\u001a\u00020J8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b?\u0010KR\u0016\u0010O\u001a\u00020M8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\b\u0010NR\u0016\u0010R\u001a\u00020P8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010QR\u0016\u0010U\u001a\u00020S8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001f\u0010TR\u0016\u0010X\u001a\u00020V8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000f\u0010W¨\u0006["}, d2 = {"Lcom/tplink/tpresourceupdate/TPResourceUpdate;", "Lcom/tplink/tpresourceupdate/l;", "Lkotlin/d1;", "I", "Lcom/tplink/tpresourceupdate/e;", "ruContext", "", "resourceIsLoadFromCloud", "d", "Lpk/c;", "listener", "j", "h", "", "resourcePackageName", "g", "w", "", "localeList", "r", "isNightMode", "n", "(Ljava/lang/Boolean;)V", "isRTL", "D", "packageNameList", "q", "e", "stringKey", "C", "stringFileName", "f", "Lkotlin/Function1;", "callback", "o", "u", "Landroid/widget/TextView;", "textView", "s", "imageName", "Lcom/tplink/tpresourceupdate/enums/ImageFolderType;", "imageFolderType", "A", "Lcom/tplink/tpresourceupdate/resourceload/a;", "y", "Landroid/graphics/Bitmap;", "i", "t", "Landroid/graphics/drawable/Drawable;", "k", "z", "Landroid/content/Context;", "context", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/tpresourceupdate/d;", "options", "x", "svgName", "B", "m", "animName", "p", "c", "assetName", "v", "l", "accountId", "a", "countryCode", "b", "Lcom/tplink/tpresourceupdate/e;", "Z", "mResourceIsLoadFromCloud", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "mResourceConfigManager", "Lcom/tplink/tpresourceupdate/p;", "Lcom/tplink/tpresourceupdate/p;", "mUpdateManager", "Lcom/tplink/tpresourceupdate/packageinstall/c;", "Lcom/tplink/tpresourceupdate/packageinstall/c;", "mInstallManager", "Lcom/tplink/tpresourceupdate/resourceload/h;", "Lcom/tplink/tpresourceupdate/resourceload/h;", "mLoaderManager", "Lcom/tplink/tpresourceupdate/eventreport/a;", "Lcom/tplink/tpresourceupdate/eventreport/a;", "mEventReporter", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class TPResourceUpdate implements l {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f79940h = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final p<TPResourceUpdate> f79941i = r.a(TPResourceUpdate$Companion$resourceInstance$2.f79949a);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public e f79942a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f79943b;

    /* renamed from: c  reason: collision with root package name */
    private com.tplink.tpresourceupdate.resourceconfig.a f79944c;

    /* renamed from: d  reason: collision with root package name */
    private p f79945d;

    /* renamed from: e  reason: collision with root package name */
    private com.tplink.tpresourceupdate.packageinstall.c f79946e;

    /* renamed from: f  reason: collision with root package name */
    private h f79947f;

    /* renamed from: g  reason: collision with root package name */
    private com.tplink.tpresourceupdate.eventreport.a f79948g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u001b\u0010\b\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpresourceupdate/TPResourceUpdate$a;", "", "Lcom/tplink/tpresourceupdate/TPResourceUpdate;", "a", "resourceInstance$delegate", "Lkotlin/p;", "b", "()Lcom/tplink/tpresourceupdate/TPResourceUpdate;", "resourceInstance", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        private final TPResourceUpdate b() {
            return (TPResourceUpdate) TPResourceUpdate.f79941i.getValue();
        }

        @JvmStatic
        @NotNull
        public final TPResourceUpdate a() {
            return b();
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001c\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/tpresourceupdate/TPResourceUpdate$b", "Lpk/c;", "", "errorMsg", "Lkotlin/d1;", "c", "", "Lpk/d;", "updateResultMap", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements pk.c {
        b() {
        }

        public void a(@NotNull Map<String, qk.b> map) {
            c.a.a(this, map);
        }

        public void b(@NotNull Map<String, pk.d> map) {
            f0.p(map, "updateResultMap");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("resource package update result: " + map);
        }

        public void c(@NotNull String str) {
            f0.p(str, "errorMsg");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("resource package check error: " + str);
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/tpresourceupdate/TPResourceUpdate$c", "Lcom/tplink/tpresourceupdate/resourceload/a;", "", "Lkotlin/d1;", "d", "a", "c", "imagePath", "e", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements com.tplink.tpresourceupdate.resourceload.a<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.tplink.tpresourceupdate.resourceload.a<Bitmap> f79950a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPResourceUpdate f79951b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f79952c;

        c(com.tplink.tpresourceupdate.resourceload.a<Bitmap> aVar, TPResourceUpdate tPResourceUpdate, String str) {
            this.f79950a = aVar;
            this.f79951b = tPResourceUpdate;
            this.f79952c = str;
        }

        public void a() {
            this.f79950a.a();
        }

        public void c() {
            this.f79950a.c();
        }

        public void d() {
            this.f79950a.d();
        }

        /* renamed from: e */
        public void b(@NotNull String str) {
            Bitmap B;
            com.tplink.tpresourceupdate.resourceload.a<Bitmap> aVar;
            f0.p(str, "imagePath");
            e eVar = null;
            if (this.f79951b.f79943b) {
                if (u.J1(this.f79952c, b.f79981r, false, 2, (Object) null)) {
                    aVar = this.f79950a;
                    com.tplink.tpresourceupdate.utils.d dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
                    e H = this.f79951b.f79942a;
                    if (H == null) {
                        f0.S("ruContext");
                    } else {
                        eVar = H;
                    }
                    B = dVar.u(eVar.x(), str);
                } else {
                    aVar = this.f79950a;
                    B = BitmapFactory.decodeFile(str);
                }
            } else if (u.J1(this.f79952c, b.f79981r, false, 2, (Object) null)) {
                aVar = this.f79950a;
                com.tplink.tpresourceupdate.utils.d dVar2 = com.tplink.tpresourceupdate.utils.d.f80153a;
                e H2 = this.f79951b.f79942a;
                if (H2 == null) {
                    f0.S("ruContext");
                } else {
                    eVar = H2;
                }
                B = dVar2.t(eVar.x(), str);
            } else {
                com.tplink.tpresourceupdate.utils.d dVar3 = com.tplink.tpresourceupdate.utils.d.f80153a;
                e H3 = this.f79951b.f79942a;
                if (H3 == null) {
                    f0.S("ruContext");
                } else {
                    eVar = H3;
                }
                B = dVar3.B(eVar.x(), str);
                if (B != null) {
                    aVar = this.f79950a;
                } else {
                    return;
                }
            }
            aVar.b(B);
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/tpresourceupdate/TPResourceUpdate$d", "Lcom/tplink/tpresourceupdate/resourceload/a;", "", "Lkotlin/d1;", "d", "a", "c", "imagePath", "e", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class d implements com.tplink.tpresourceupdate.resourceload.a<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.tplink.tpresourceupdate.resourceload.a<Drawable> f79953a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f79954b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TPResourceUpdate f79955c;

        d(com.tplink.tpresourceupdate.resourceload.a<Drawable> aVar, String str, TPResourceUpdate tPResourceUpdate) {
            this.f79953a = aVar;
            this.f79954b = str;
            this.f79955c = tPResourceUpdate;
        }

        public void a() {
            this.f79953a.a();
        }

        public void c() {
            this.f79953a.c();
        }

        public void d() {
            this.f79953a.d();
        }

        /* renamed from: e */
        public void b(@NotNull String str) {
            com.tplink.tpresourceupdate.resourceload.a<Drawable> aVar;
            Object v10;
            f0.p(str, "imagePath");
            e eVar = null;
            if (u.J1(this.f79954b, b.f79981r, false, 2, (Object) null)) {
                if (this.f79955c.f79943b) {
                    aVar = this.f79953a;
                    v10 = com.tplink.tpresourceupdate.utils.d.f80153a.w(str);
                } else {
                    aVar = this.f79953a;
                    com.tplink.tpresourceupdate.utils.d dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
                    e H = this.f79955c.f79942a;
                    if (H == null) {
                        f0.S("ruContext");
                    } else {
                        eVar = H;
                    }
                    v10 = dVar.v(eVar.x(), str);
                }
                aVar.b(v10);
            } else if (this.f79955c.f79943b) {
                com.tplink.tpresourceupdate.resourceload.a<Drawable> aVar2 = this.f79953a;
                e H2 = this.f79955c.f79942a;
                if (H2 == null) {
                    f0.S("ruContext");
                } else {
                    eVar = H2;
                }
                aVar2.b(new BitmapDrawable(eVar.x().getResources(), BitmapFactory.decodeFile(str)));
            } else {
                com.tplink.tpresourceupdate.utils.d dVar2 = com.tplink.tpresourceupdate.utils.d.f80153a;
                e H3 = this.f79955c.f79942a;
                if (H3 == null) {
                    f0.S("ruContext");
                    H3 = null;
                }
                Bitmap B = dVar2.B(H3.x(), str);
                if (B != null) {
                    com.tplink.tpresourceupdate.resourceload.a<Drawable> aVar3 = this.f79953a;
                    e H4 = this.f79955c.f79942a;
                    if (H4 == null) {
                        f0.S("ruContext");
                    } else {
                        eVar = H4;
                    }
                    aVar3.b(new BitmapDrawable(eVar.x().getResources(), B));
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/tpresourceupdate/TPResourceUpdate$e", "Lcom/tplink/tpresourceupdate/resourceload/a;", "", "Lkotlin/d1;", "d", "a", "c", "imagePath", "e", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class e implements com.tplink.tpresourceupdate.resourceload.a<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.tplink.tpresourceupdate.resourceload.a<String> f79956a;

        e(com.tplink.tpresourceupdate.resourceload.a<String> aVar) {
            this.f79956a = aVar;
        }

        public void a() {
            this.f79956a.a();
        }

        public void c() {
            this.f79956a.c();
        }

        public void d() {
            this.f79956a.d();
        }

        /* renamed from: e */
        public void b(@NotNull String str) {
            f0.p(str, "imagePath");
            this.f79956a.b(str);
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/tpresourceupdate/TPResourceUpdate$f", "Lcom/tplink/tpresourceupdate/resourceload/a;", "", "Lkotlin/d1;", "d", "a", "c", "imagePath", "k", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class f implements com.tplink.tpresourceupdate.resourceload.a<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImageView f79957a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f79958b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f79959c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TPResourceUpdate f79960d;

        f(ImageView imageView, d dVar, Context context, TPResourceUpdate tPResourceUpdate) {
            this.f79957a = imageView;
            this.f79958b = dVar;
            this.f79959c = context;
            this.f79960d = tPResourceUpdate;
        }

        /* access modifiers changed from: private */
        public static final void i(d dVar, Context context, ImageView imageView) {
            f0.p(dVar, "$options");
            f0.p(context, "$context");
            f0.p(imageView, "$imageView");
            Integer j10 = dVar.j();
            if (j10 != null) {
                j10.intValue();
                com.bumptech.glide.c.E(context).p(dVar.j()).u1(imageView);
            }
        }

        /* access modifiers changed from: private */
        public static final void j(d dVar, Context context, ImageView imageView) {
            f0.p(dVar, "$options");
            f0.p(context, "$context");
            f0.p(imageView, "$imageView");
            Integer i10 = dVar.i();
            if (i10 != null) {
                i10.intValue();
                com.bumptech.glide.c.E(context).p(dVar.i()).u1(imageView);
            }
        }

        /* access modifiers changed from: private */
        public static final void l(TPResourceUpdate tPResourceUpdate, d dVar, Context context, String str, ImageView imageView) {
            f0.p(tPResourceUpdate, "this$0");
            f0.p(dVar, "$options");
            f0.p(context, "$context");
            f0.p(str, "$imagePath");
            f0.p(imageView, "$imageView");
            e eVar = null;
            if (tPResourceUpdate.f79943b) {
                try {
                    k<Drawable> G = u.J1(dVar.l(), b.f79981r, false, 2, (Object) null) ? com.bumptech.glide.c.E(context).l(com.tplink.tpresourceupdate.utils.d.f80153a.u(context, str)) : com.bumptech.glide.c.E(context).r(str);
                    f0.o(G, "if (options.imageName.en…                        }");
                    Integer m10 = dVar.m();
                    if (m10 != null) {
                        k kVar = (k) G.B0(m10.intValue());
                    }
                    G.k1(dVar.j()).u1(imageView);
                } catch (Exception e10) {
                    td.a.f("Error Glide loading image : " + e10.getMessage());
                }
            } else if (u.J1(dVar.l(), b.f79981r, false, 2, (Object) null)) {
                com.tplink.tpresourceupdate.utils.d dVar2 = com.tplink.tpresourceupdate.utils.d.f80153a;
                e H = tPResourceUpdate.f79942a;
                if (H == null) {
                    f0.S("ruContext");
                } else {
                    eVar = H;
                }
                imageView.setImageDrawable(dVar2.v(eVar.x(), str));
            } else {
                com.tplink.tpresourceupdate.utils.d dVar3 = com.tplink.tpresourceupdate.utils.d.f80153a;
                e H2 = tPResourceUpdate.f79942a;
                if (H2 == null) {
                    f0.S("ruContext");
                } else {
                    eVar = H2;
                }
                imageView.setImageBitmap(dVar3.B(eVar.x(), str));
            }
        }

        /* access modifiers changed from: private */
        public static final void m(d dVar, Context context, ImageView imageView) {
            f0.p(dVar, "$options");
            f0.p(context, "$context");
            f0.p(imageView, "$imageView");
            Integer m10 = dVar.m();
            if (m10 != null) {
                m10.intValue();
                com.bumptech.glide.c.E(context).p(dVar.m()).u1(imageView);
            }
        }

        public void a() {
            ImageView imageView = this.f79957a;
            imageView.post(new k(this.f79958b, this.f79959c, imageView));
        }

        public void c() {
            ImageView imageView = this.f79957a;
            imageView.post(new j(this.f79958b, this.f79959c, imageView));
        }

        public void d() {
            ImageView imageView = this.f79957a;
            imageView.post(new h(this.f79958b, this.f79959c, imageView));
        }

        /* renamed from: k */
        public void b(@NotNull String str) {
            f0.p(str, "imagePath");
            if (!TextUtils.isEmpty(str)) {
                ImageView imageView = this.f79957a;
                imageView.post(new i(this.f79960d, this.f79958b, this.f79959c, str, imageView));
            }
        }
    }

    private TPResourceUpdate() {
        this.f79943b = true;
    }

    public /* synthetic */ TPResourceUpdate(u uVar) {
        this();
    }

    private final void I() {
        if (this.f79942a == null) {
            com.tplink.tpresourceupdate.utils.e.f80154a.a("error TPResourceUpdate is not initialized");
        }
    }

    @JvmStatic
    @NotNull
    public static final TPResourceUpdate J() {
        return f79940h.a();
    }

    /* access modifiers changed from: private */
    public static final void K(Throwable th2) {
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    @NotNull
    public String A(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType) {
        h hVar;
        f0.p(str, b.F);
        f0.p(str2, "imageName");
        f0.p(imageFolderType, "imageFolderType");
        I();
        e eVar = null;
        if (u.J1(str2, b.f79981r, false, 2, (Object) null)) {
            return B(str, str2);
        }
        h hVar2 = this.f79947f;
        if (hVar2 == null) {
            f0.S("mLoaderManager");
            hVar = null;
        } else {
            hVar = hVar2;
        }
        e eVar2 = this.f79942a;
        if (eVar2 == null) {
            f0.S("ruContext");
            eVar2 = null;
        }
        boolean F = eVar2.F();
        e eVar3 = this.f79942a;
        if (eVar3 == null) {
            f0.S("ruContext");
            eVar3 = null;
        }
        boolean E = eVar3.E();
        e eVar4 = this.f79942a;
        if (eVar4 == null) {
            f0.S("ruContext");
        } else {
            eVar = eVar4;
        }
        return hVar.i(str, str2, imageFolderType, F, E, eVar.z());
    }

    @NotNull
    public String B(@NotNull String str, @NotNull String str2) {
        f0.p(str, b.F);
        f0.p(str2, "svgName");
        I();
        h hVar = this.f79947f;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        return hVar.n(str, str2, ResourceType.SVG);
    }

    @NotNull
    public String C(@NotNull String str, @NotNull String str2) {
        f0.p(str, b.F);
        f0.p(str2, "stringKey");
        I();
        h hVar = this.f79947f;
        e eVar = null;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        e eVar2 = this.f79942a;
        if (eVar2 == null) {
            f0.S("ruContext");
        } else {
            eVar = eVar2;
        }
        return hVar.p(str, str2, "strings.xml", eVar.z());
    }

    public void D(@Nullable Boolean bool) {
        I();
        if (bool == null) {
            com.tplink.tpresourceupdate.utils.e.f80154a.a("set RTL fail, parameter is null");
            return;
        }
        e eVar = this.f79942a;
        if (eVar == null) {
            f0.S("ruContext");
            eVar = null;
        }
        eVar.K(bool.booleanValue());
    }

    public void a(@Nullable String str) {
        I();
        if (str == null || str.length() == 0) {
            com.tplink.tpresourceupdate.utils.e.f80154a.a("set account id fail, parameter is null");
            return;
        }
        e eVar = this.f79942a;
        if (eVar == null) {
            f0.S("ruContext");
            eVar = null;
        }
        eVar.G(str);
    }

    public void b(@Nullable String str) {
        I();
        if (str == null || str.length() == 0) {
            com.tplink.tpresourceupdate.utils.e.f80154a.a("set country code fail, parameter is null");
            return;
        }
        e eVar = this.f79942a;
        if (eVar == null) {
            f0.S("ruContext");
            eVar = null;
        }
        eVar.H(str);
    }

    public void c(@NotNull String str, @NotNull String str2, @NotNull l<? super String, d1> lVar) {
        f0.p(str, b.F);
        f0.p(str2, "animName");
        f0.p(lVar, "callback");
        I();
        h hVar = this.f79947f;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        hVar.f(str, str2, ResourceType.ANIM, new TPResourceUpdate$fetchAnimPath$1(lVar));
    }

    public void d(@NotNull e eVar, boolean z10) {
        p pVar;
        com.tplink.tpresourceupdate.resourceconfig.a aVar;
        com.tplink.tpresourceupdate.eventreport.a aVar2;
        f0.p(eVar, "ruContext");
        if (eVar.x() instanceof Application) {
            this.f79942a = eVar;
            this.f79943b = z10;
            com.tplink.tpresourceupdate.resourceconfig.a aVar3 = new com.tplink.tpresourceupdate.resourceconfig.a(eVar.x());
            this.f79944c = aVar3;
            this.f79948g = new com.tplink.tpresourceupdate.eventreport.a(aVar3);
            com.tplink.tpresourceupdate.resourceconfig.a aVar4 = this.f79944c;
            if (aVar4 == null) {
                f0.S("mResourceConfigManager");
                aVar4 = null;
            }
            com.tplink.tpresourceupdate.eventreport.a aVar5 = this.f79948g;
            if (aVar5 == null) {
                f0.S("mEventReporter");
                aVar5 = null;
            }
            this.f79945d = new p(eVar, aVar4, aVar5);
            com.tplink.tpresourceupdate.resourceconfig.a aVar6 = this.f79944c;
            if (aVar6 == null) {
                f0.S("mResourceConfigManager");
                aVar6 = null;
            }
            com.tplink.tpresourceupdate.eventreport.a aVar7 = this.f79948g;
            if (aVar7 == null) {
                f0.S("mEventReporter");
                aVar7 = null;
            }
            this.f79946e = new com.tplink.tpresourceupdate.packageinstall.c(aVar6, aVar7);
            Context x10 = eVar.x();
            p pVar2 = this.f79945d;
            if (pVar2 == null) {
                f0.S("mUpdateManager");
                pVar = null;
            } else {
                pVar = pVar2;
            }
            com.tplink.tpresourceupdate.resourceconfig.a aVar8 = this.f79944c;
            if (aVar8 == null) {
                f0.S("mResourceConfigManager");
                aVar = null;
            } else {
                aVar = aVar8;
            }
            com.tplink.tpresourceupdate.eventreport.a aVar9 = this.f79948g;
            if (aVar9 == null) {
                f0.S("mEventReporter");
                aVar2 = null;
            } else {
                aVar2 = aVar9;
            }
            this.f79947f = new h(x10, z10, pVar, aVar, aVar2);
            io.reactivex.plugins.a.k0(new g());
            return;
        }
        td.a.f("The provided context is not application context");
        throw new IllegalArgumentException();
    }

    public void e() {
        I();
        try {
            com.tplink.tpresourceupdate.resourceconfig.a aVar = this.f79944c;
            if (aVar == null) {
                f0.S("mResourceConfigManager");
                aVar = null;
            }
            List<String> a10 = aVar.a();
            if (!a10.isEmpty()) {
                q(a10, new b());
            }
        } catch (Exception e10) {
            e.a aVar2 = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar2.a("Update current resource fail: " + e10.getMessage());
        }
    }

    @NotNull
    public String f(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, b.F);
        f0.p(str2, "stringKey");
        f0.p(str3, "stringFileName");
        I();
        h hVar = this.f79947f;
        e eVar = null;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        e eVar2 = this.f79942a;
        if (eVar2 == null) {
            f0.S("ruContext");
        } else {
            eVar = eVar2;
        }
        return hVar.p(str, str2, str3, eVar.z());
    }

    public boolean g(@NotNull String str) {
        f0.p(str, b.F);
        com.tplink.tpresourceupdate.utils.d dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
        e eVar = this.f79942a;
        com.tplink.tpresourceupdate.resourceconfig.a aVar = null;
        if (eVar == null) {
            f0.S("ruContext");
            eVar = null;
        }
        String d10 = dVar.d(dVar.x(eVar.x()), str);
        I();
        com.tplink.tpresourceupdate.resourceconfig.a aVar2 = this.f79944c;
        if (aVar2 == null) {
            f0.S("mResourceConfigManager");
        } else {
            aVar = aVar2;
        }
        aVar.y(str);
        return dVar.g(d10);
    }

    public void h(@NotNull pk.c cVar) {
        f0.p(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        I();
        p pVar = this.f79945d;
        if (pVar == null) {
            f0.S("mUpdateManager");
            pVar = null;
        }
        pVar.z(cVar);
    }

    @Nullable
    public Bitmap i(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType) {
        f0.p(str, b.F);
        f0.p(str2, "imageName");
        f0.p(imageFolderType, "imageFolderType");
        I();
        boolean z10 = false;
        e eVar = null;
        if (u.J1(str2, b.f79981r, false, 2, (Object) null)) {
            String B = B(str, str2);
            if (B.length() > 0) {
                z10 = true;
            }
            if (z10) {
                if (this.f79943b) {
                    com.tplink.tpresourceupdate.utils.d dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
                    e eVar2 = this.f79942a;
                    if (eVar2 == null) {
                        f0.S("ruContext");
                    } else {
                        eVar = eVar2;
                    }
                    return dVar.u(eVar.x(), B);
                }
                com.tplink.tpresourceupdate.utils.d dVar2 = com.tplink.tpresourceupdate.utils.d.f80153a;
                e eVar3 = this.f79942a;
                if (eVar3 == null) {
                    f0.S("ruContext");
                } else {
                    eVar = eVar3;
                }
                return dVar2.t(eVar.x(), B);
            }
        } else {
            String A = A(str, str2, imageFolderType);
            if (A.length() > 0) {
                z10 = true;
            }
            if (z10) {
                if (this.f79943b) {
                    return BitmapFactory.decodeFile(A);
                }
                com.tplink.tpresourceupdate.utils.d dVar3 = com.tplink.tpresourceupdate.utils.d.f80153a;
                e eVar4 = this.f79942a;
                if (eVar4 == null) {
                    f0.S("ruContext");
                } else {
                    eVar = eVar4;
                }
                return dVar3.B(eVar.x(), A);
            }
        }
        return null;
    }

    public void j(@NotNull pk.c cVar) {
        f0.p(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        I();
        p pVar = this.f79945d;
        if (pVar == null) {
            f0.S("mUpdateManager");
            pVar = null;
        }
        pVar.q(cVar);
    }

    @Nullable
    public Drawable k(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType) {
        BitmapDrawable bitmapDrawable;
        f0.p(str, b.F);
        f0.p(str2, "imageName");
        f0.p(imageFolderType, "imageFolderType");
        I();
        boolean z10 = false;
        e eVar = null;
        if (u.J1(str2, b.f79981r, false, 2, (Object) null)) {
            String B = B(str, str2);
            if (B.length() > 0) {
                z10 = true;
            }
            if (z10) {
                if (this.f79943b) {
                    return com.tplink.tpresourceupdate.utils.d.f80153a.w(B);
                }
                com.tplink.tpresourceupdate.utils.d dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
                e eVar2 = this.f79942a;
                if (eVar2 == null) {
                    f0.S("ruContext");
                } else {
                    eVar = eVar2;
                }
                return dVar.v(eVar.x(), B);
            }
        } else {
            String A = A(str, str2, imageFolderType);
            if (A.length() > 0) {
                z10 = true;
            }
            if (z10) {
                if (this.f79943b) {
                    e eVar3 = this.f79942a;
                    if (eVar3 == null) {
                        f0.S("ruContext");
                    } else {
                        eVar = eVar3;
                    }
                    bitmapDrawable = new BitmapDrawable(eVar.x().getResources(), BitmapFactory.decodeFile(A));
                } else {
                    e eVar4 = this.f79942a;
                    if (eVar4 == null) {
                        f0.S("ruContext");
                        eVar4 = null;
                    }
                    Resources resources = eVar4.x().getResources();
                    com.tplink.tpresourceupdate.utils.d dVar2 = com.tplink.tpresourceupdate.utils.d.f80153a;
                    e eVar5 = this.f79942a;
                    if (eVar5 == null) {
                        f0.S("ruContext");
                    } else {
                        eVar = eVar5;
                    }
                    bitmapDrawable = new BitmapDrawable(resources, dVar2.B(eVar.x(), A));
                }
                return bitmapDrawable;
            }
        }
        return null;
    }

    public void l(@NotNull String str, @NotNull String str2, @NotNull l<? super String, d1> lVar) {
        f0.p(str, b.F);
        f0.p(str2, "assetName");
        f0.p(lVar, "callback");
        I();
        h hVar = this.f79947f;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        hVar.f(str, str2, ResourceType.ASSET, new TPResourceUpdate$fetchAssetPath$1(lVar));
    }

    public void m(@NotNull String str, @NotNull String str2, @NotNull l<? super String, d1> lVar) {
        f0.p(str, b.F);
        f0.p(str2, "svgName");
        f0.p(lVar, "callback");
        I();
        h hVar = this.f79947f;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        hVar.f(str, str2, ResourceType.SVG, new TPResourceUpdate$fetchSvgPath$1(lVar));
    }

    public void n(@Nullable Boolean bool) {
        I();
        if (bool == null) {
            com.tplink.tpresourceupdate.utils.e.f80154a.a("set night mode fail, parameter is null");
            return;
        }
        e eVar = this.f79942a;
        if (eVar == null) {
            f0.S("ruContext");
            eVar = null;
        }
        eVar.J(bool.booleanValue());
    }

    public void o(@NotNull String str, @NotNull String str2, @NotNull l<? super String, d1> lVar) {
        h hVar;
        f0.p(str, b.F);
        f0.p(str2, "stringKey");
        f0.p(lVar, "callback");
        I();
        h hVar2 = this.f79947f;
        e eVar = null;
        if (hVar2 == null) {
            f0.S("mLoaderManager");
            hVar = null;
        } else {
            hVar = hVar2;
        }
        e eVar2 = this.f79942a;
        if (eVar2 == null) {
            f0.S("ruContext");
        } else {
            eVar = eVar2;
        }
        hVar.g(str, str2, "strings.xml", eVar.z(), new TPResourceUpdate$fetchString$1(lVar));
    }

    @NotNull
    public String p(@NotNull String str, @NotNull String str2) {
        f0.p(str, b.F);
        f0.p(str2, "animName");
        I();
        h hVar = this.f79947f;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        return hVar.n(str, str2, ResourceType.ANIM);
    }

    public void q(@NotNull List<String> list, @NotNull pk.c cVar) {
        f0.p(list, "packageNameList");
        f0.p(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        I();
        if (!list.isEmpty()) {
            p pVar = this.f79945d;
            if (pVar == null) {
                f0.S("mUpdateManager");
                pVar = null;
            }
            pVar.r(list, cVar);
            return;
        }
        throw new InvalidParameterException("packageNameList must not null or empty");
    }

    public void r(@Nullable List<String> list) {
        I();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            com.tplink.tpresourceupdate.utils.e.f80154a.a("set locale list fail, parameter is null");
            return;
        }
        e eVar = this.f79942a;
        if (eVar == null) {
            f0.S("ruContext");
            eVar = null;
        }
        eVar.I(list);
    }

    public void s(@NotNull TextView textView, @NotNull String str, @NotNull String str2, @Nullable String str3) {
        h hVar;
        f0.p(textView, "textView");
        f0.p(str, b.F);
        f0.p(str2, "stringKey");
        if (this.f79942a != null) {
            h hVar2 = this.f79947f;
            e eVar = null;
            if (hVar2 == null) {
                f0.S("mLoaderManager");
                hVar = null;
            } else {
                hVar = hVar2;
            }
            e eVar2 = this.f79942a;
            if (eVar2 == null) {
                f0.S("ruContext");
            } else {
                eVar = eVar2;
            }
            hVar.g(str, str2, str3, eVar.z(), new TPResourceUpdate$loadTextResIntoView$2(textView));
            return;
        }
        throw new IllegalStateException();
    }

    public void t(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType, @NotNull com.tplink.tpresourceupdate.resourceload.a<Bitmap> aVar) {
        f0.p(str, b.F);
        f0.p(str2, "imageName");
        f0.p(imageFolderType, "imageFolderType");
        f0.p(aVar, "callback");
        I();
        e eVar = null;
        ImageFolderType imageFolderType2 = u.J1(str2, b.f79981r, false, 2, (Object) null) ? ImageFolderType.DRAWABLE : imageFolderType;
        h hVar = this.f79947f;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        e eVar2 = this.f79942a;
        if (eVar2 == null) {
            f0.S("ruContext");
            eVar2 = null;
        }
        boolean F = eVar2.F();
        e eVar3 = this.f79942a;
        if (eVar3 == null) {
            f0.S("ruContext");
            eVar3 = null;
        }
        boolean E = eVar3.E();
        e eVar4 = this.f79942a;
        if (eVar4 == null) {
            f0.S("ruContext");
        } else {
            eVar = eVar4;
        }
        hVar.d(str, str2, imageFolderType2, F, E, eVar.z(), new c(aVar, this, str2));
    }

    public void u(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull l<? super String, d1> lVar) {
        h hVar;
        f0.p(str, b.F);
        f0.p(str2, "stringKey");
        f0.p(str3, "stringFileName");
        f0.p(lVar, "callback");
        I();
        h hVar2 = this.f79947f;
        e eVar = null;
        if (hVar2 == null) {
            f0.S("mLoaderManager");
            hVar = null;
        } else {
            hVar = hVar2;
        }
        e eVar2 = this.f79942a;
        if (eVar2 == null) {
            f0.S("ruContext");
        } else {
            eVar = eVar2;
        }
        hVar.g(str, str2, str3, eVar.z(), new TPResourceUpdate$fetchString$2(lVar));
    }

    @NotNull
    public String v(@NotNull String str, @NotNull String str2) {
        f0.p(str, b.F);
        f0.p(str2, "assetName");
        I();
        h hVar = this.f79947f;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        return hVar.n(str, str2, ResourceType.ASSET);
    }

    public boolean w() {
        I();
        com.tplink.tpresourceupdate.utils.d dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
        e eVar = this.f79942a;
        e eVar2 = null;
        if (eVar == null) {
            f0.S("ruContext");
            eVar = null;
        }
        if (dVar.e(dVar.y(eVar.x()))) {
            e eVar3 = this.f79942a;
            if (eVar3 == null) {
                f0.S("ruContext");
            } else {
                eVar2 = eVar3;
            }
            if (dVar.g(dVar.x(eVar2.x()))) {
                return true;
            }
        }
        return false;
    }

    public void x(@NotNull Context context, @NotNull ImageView imageView, @NotNull d dVar) {
        h hVar;
        Context context2 = context;
        ImageView imageView2 = imageView;
        d dVar2 = dVar;
        f0.p(context2, "context");
        f0.p(imageView2, "imageView");
        f0.p(dVar2, "options");
        I();
        e eVar = null;
        ImageFolderType k10 = u.J1(dVar.l(), b.f79981r, false, 2, (Object) null) ? ImageFolderType.DRAWABLE : dVar.k();
        h hVar2 = this.f79947f;
        if (hVar2 == null) {
            f0.S("mLoaderManager");
            hVar = null;
        } else {
            hVar = hVar2;
        }
        String n10 = dVar.n();
        String l10 = dVar.l();
        e eVar2 = this.f79942a;
        if (eVar2 == null) {
            f0.S("ruContext");
            eVar2 = null;
        }
        boolean F = eVar2.F();
        e eVar3 = this.f79942a;
        if (eVar3 == null) {
            f0.S("ruContext");
            eVar3 = null;
        }
        boolean E = eVar3.E();
        e eVar4 = this.f79942a;
        if (eVar4 == null) {
            f0.S("ruContext");
        } else {
            eVar = eVar4;
        }
        hVar.d(n10, l10, k10, F, E, eVar.z(), new f(imageView2, dVar2, context2, this));
    }

    public void y(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType, @NotNull com.tplink.tpresourceupdate.resourceload.a<String> aVar) {
        f0.p(str, b.F);
        f0.p(str2, "imageName");
        f0.p(imageFolderType, "imageFolderType");
        f0.p(aVar, "callback");
        I();
        e eVar = null;
        ImageFolderType imageFolderType2 = u.J1(str2, b.f79981r, false, 2, (Object) null) ? ImageFolderType.DRAWABLE : imageFolderType;
        h hVar = this.f79947f;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        e eVar2 = this.f79942a;
        if (eVar2 == null) {
            f0.S("ruContext");
            eVar2 = null;
        }
        boolean F = eVar2.F();
        e eVar3 = this.f79942a;
        if (eVar3 == null) {
            f0.S("ruContext");
            eVar3 = null;
        }
        boolean E = eVar3.E();
        e eVar4 = this.f79942a;
        if (eVar4 == null) {
            f0.S("ruContext");
        } else {
            eVar = eVar4;
        }
        hVar.d(str, str2, imageFolderType2, F, E, eVar.z(), new e(aVar));
    }

    public void z(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType, @NotNull com.tplink.tpresourceupdate.resourceload.a<Drawable> aVar) {
        f0.p(str, b.F);
        f0.p(str2, "imageName");
        f0.p(imageFolderType, "imageFolderType");
        f0.p(aVar, "callback");
        I();
        e eVar = null;
        ImageFolderType imageFolderType2 = u.J1(str2, b.f79981r, false, 2, (Object) null) ? ImageFolderType.DRAWABLE : imageFolderType;
        h hVar = this.f79947f;
        if (hVar == null) {
            f0.S("mLoaderManager");
            hVar = null;
        }
        e eVar2 = this.f79942a;
        if (eVar2 == null) {
            f0.S("ruContext");
            eVar2 = null;
        }
        boolean F = eVar2.F();
        e eVar3 = this.f79942a;
        if (eVar3 == null) {
            f0.S("ruContext");
            eVar3 = null;
        }
        boolean E = eVar3.E();
        e eVar4 = this.f79942a;
        if (eVar4 == null) {
            f0.S("ruContext");
        } else {
            eVar = eVar4;
        }
        hVar.d(str, str2, imageFolderType2, F, E, eVar.z(), new d(aVar, str2, this));
    }
}
