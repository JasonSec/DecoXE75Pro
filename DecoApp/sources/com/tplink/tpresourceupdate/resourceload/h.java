package com.tplink.tpresourceupdate.resourceload;

import android.content.Context;
import com.tplink.tpresourceupdate.enums.ImageFolderType;
import com.tplink.tpresourceupdate.enums.ResourceType;
import com.tplink.tpresourceupdate.p;
import com.tplink.tpresourceupdate.utils.e;
import gm.l;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010%\u001a\u00020\t\u0012\u0006\u0010)\u001a\u00020&\u0012\u0006\u0010,\u001a\u00020*\u0012\u0006\u00100\u001a\u00020-¢\u0006\u0004\b4\u00105J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002JB\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0002J \u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002JD\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0017JN\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aJ2\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0017J0\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fJ@\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fJ\u001e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010R\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u00102¨\u00066"}, d2 = {"Lcom/tplink/tpresourceupdate/resourceload/h;", "", "", "resourcePackageName", "Lkotlin/d1;", "b", "imageName", "Lcom/tplink/tpresourceupdate/enums/ImageFolderType;", "imageFolder", "", "isRTL", "isNightMode", "", "localeList", "k", "resourceFileName", "Lcom/tplink/tpresourceupdate/enums/ResourceType;", "resourceType", "o", "currentMd5", "m", "stringKey", "stringFileName", "Lkotlin/Function1;", "fetchCallback", "g", "Lcom/tplink/tpresourceupdate/resourceload/a;", "d", "f", "p", "i", "n", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Z", "mResourceIsLoadFromCloud", "Lcom/tplink/tpresourceupdate/p;", "c", "Lcom/tplink/tpresourceupdate/p;", "mResourceUpdateManager", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "mResourceConfigManager", "Lcom/tplink/tpresourceupdate/eventreport/a;", "e", "Lcom/tplink/tpresourceupdate/eventreport/a;", "mResourceEventReporter", "Lcom/tplink/tpresourceupdate/resourceload/f;", "Lcom/tplink/tpresourceupdate/resourceload/f;", "mResourceMatcher", "<init>", "(Landroid/content/Context;ZLcom/tplink/tpresourceupdate/p;Lcom/tplink/tpresourceupdate/resourceconfig/a;Lcom/tplink/tpresourceupdate/eventreport/a;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f80123a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f80124b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f80125c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final com.tplink.tpresourceupdate.resourceconfig.a f80126d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.tpresourceupdate.eventreport.a f80127e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final f f80128f;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f80129a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f80130b;

        static {
            int[] iArr = new int[ImageFolderType.values().length];
            iArr[ImageFolderType.MIPMAP.ordinal()] = 1;
            iArr[ImageFolderType.DRAWABLE.ordinal()] = 2;
            f80129a = iArr;
            int[] iArr2 = new int[ResourceType.values().length];
            iArr2[ResourceType.SVG.ordinal()] = 1;
            iArr2[ResourceType.ANIM.ordinal()] = 2;
            iArr2[ResourceType.ASSET.ordinal()] = 3;
            f80130b = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001c\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0006H\u0016¨\u0006\r"}, d2 = {"com/tplink/tpresourceupdate/resourceload/h$b", "Lpk/c;", "", "errorMsg", "Lkotlin/d1;", "c", "", "Lqk/b;", "downloadProgressMap", "a", "Lpk/d;", "updateResultMap", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements pk.c {
        b() {
        }

        public void a(@NotNull Map<String, qk.b> map) {
            f0.p(map, "downloadProgressMap");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("downloadProgressMap " + map);
        }

        public void b(@NotNull Map<String, pk.d> map) {
            f0.p(map, "updateResultMap");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("updateResultMap " + map);
        }

        public void c(@NotNull String str) {
            f0.p(str, "errorMsg");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("errorMsg " + str);
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001c\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0006H\u0016¨\u0006\r"}, d2 = {"com/tplink/tpresourceupdate/resourceload/h$c", "Lpk/c;", "", "errorMsg", "Lkotlin/d1;", "c", "", "Lqk/b;", "downloadProgressMap", "a", "Lpk/d;", "updateResultMap", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements pk.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a<String> f80131a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f80132b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h f80133c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f80134d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ImageFolderType f80135e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f80136f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ boolean f80137g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ List<String> f80138h;

        c(a<String> aVar, String str, h hVar, String str2, ImageFolderType imageFolderType, boolean z10, boolean z11, List<String> list) {
            this.f80131a = aVar;
            this.f80132b = str;
            this.f80133c = hVar;
            this.f80134d = str2;
            this.f80135e = imageFolderType;
            this.f80136f = z10;
            this.f80137g = z11;
            this.f80138h = list;
        }

        public void a(@NotNull Map<String, qk.b> map) {
            f0.p(map, "downloadProgressMap");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("downloadProgressMap " + map);
            this.f80131a.d();
        }

        public void b(@NotNull Map<String, pk.d> map) {
            f0.p(map, "updateResultMap");
            com.tplink.tpresourceupdate.utils.e.f80154a.a("updateResultMap " + map);
            if (map.containsKey(this.f80132b)) {
                pk.d dVar = map.get(this.f80132b);
                boolean z10 = true;
                if (dVar != null && dVar.h()) {
                    String i10 = this.f80133c.i(this.f80132b, this.f80134d, this.f80135e, this.f80136f, this.f80137g, this.f80138h);
                    if (i10.length() <= 0) {
                        z10 = false;
                    }
                    if (z10) {
                        this.f80131a.b(i10);
                        return;
                    }
                }
                this.f80131a.c();
            }
        }

        public void c(@NotNull String str) {
            f0.p(str, "errorMsg");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("errorMsg " + str);
            this.f80131a.c();
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001c\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0006H\u0016¨\u0006\r"}, d2 = {"com/tplink/tpresourceupdate/resourceload/h$d", "Lpk/c;", "", "errorMsg", "Lkotlin/d1;", "c", "", "Lqk/b;", "downloadProgressMap", "a", "Lpk/d;", "updateResultMap", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class d implements pk.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<String, d1> f80139a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f80140b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h f80141c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f80142d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ResourceType f80143e;

        d(l<? super String, d1> lVar, String str, h hVar, String str2, ResourceType resourceType) {
            this.f80139a = lVar;
            this.f80140b = str;
            this.f80141c = hVar;
            this.f80142d = str2;
            this.f80143e = resourceType;
        }

        public void a(@NotNull Map<String, qk.b> map) {
            f0.p(map, "downloadProgressMap");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("downloadProgressMap " + map);
        }

        public void b(@NotNull Map<String, pk.d> map) {
            f0.p(map, "updateResultMap");
            com.tplink.tpresourceupdate.utils.e.f80154a.a("updateResultMap " + map);
            if (map.containsKey(this.f80140b)) {
                pk.d dVar = map.get(this.f80140b);
                boolean z10 = false;
                if (dVar != null && dVar.h()) {
                    z10 = true;
                }
                this.f80139a.invoke(z10 ? this.f80141c.n(this.f80140b, this.f80142d, this.f80143e) : "");
            }
        }

        public void c(@NotNull String str) {
            f0.p(str, "errorMsg");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("errorMsg " + str);
            this.f80139a.invoke("");
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001c\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0006H\u0016¨\u0006\r"}, d2 = {"com/tplink/tpresourceupdate/resourceload/h$e", "Lpk/c;", "", "errorMsg", "Lkotlin/d1;", "c", "", "Lqk/b;", "downloadProgressMap", "a", "Lpk/d;", "updateResultMap", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class e implements pk.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<String, d1> f80144a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f80145b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h f80146c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f80147d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f80148e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ List<String> f80149f;

        e(l<? super String, d1> lVar, String str, h hVar, String str2, String str3, List<String> list) {
            this.f80144a = lVar;
            this.f80145b = str;
            this.f80146c = hVar;
            this.f80147d = str2;
            this.f80148e = str3;
            this.f80149f = list;
        }

        public void a(@NotNull Map<String, qk.b> map) {
            f0.p(map, "downloadProgressMap");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("downloadProgressMap " + map);
        }

        public void b(@NotNull Map<String, pk.d> map) {
            f0.p(map, "updateResultMap");
            com.tplink.tpresourceupdate.utils.e.f80154a.a("updateResultMap " + map);
            if (map.containsKey(this.f80145b)) {
                pk.d dVar = map.get(this.f80145b);
                boolean z10 = false;
                if (dVar != null && dVar.h()) {
                    z10 = true;
                }
                this.f80144a.invoke(z10 ? this.f80146c.p(this.f80145b, this.f80147d, this.f80148e, this.f80149f) : "");
            }
        }

        public void c(@NotNull String str) {
            f0.p(str, "errorMsg");
            e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
            aVar.a("errorMsg " + str);
            this.f80144a.invoke("");
        }
    }

    public h(@NotNull Context context, boolean z10, @NotNull p pVar, @NotNull com.tplink.tpresourceupdate.resourceconfig.a aVar, @NotNull com.tplink.tpresourceupdate.eventreport.a aVar2) {
        f0.p(context, "context");
        f0.p(pVar, "mResourceUpdateManager");
        f0.p(aVar, "mResourceConfigManager");
        f0.p(aVar2, "mResourceEventReporter");
        this.f80123a = context;
        this.f80124b = z10;
        this.f80125c = pVar;
        this.f80126d = aVar;
        this.f80127e = aVar2;
        this.f80128f = new f(context, z10);
    }

    private final void b(String str) {
        new Thread(new g(this, str)).start();
    }

    /* access modifiers changed from: private */
    public static final void c(h hVar, String str) {
        f0.p(hVar, "this$0");
        f0.p(str, "$resourcePackageName");
        hVar.f80125c.r(u.l(str), new b());
    }

    public static /* synthetic */ void e(h hVar, String str, String str2, ImageFolderType imageFolderType, boolean z10, boolean z11, List list, a aVar, int i10, Object obj) {
        hVar.d(str, str2, imageFolderType, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11, list, aVar);
    }

    public static /* synthetic */ void h(h hVar, String str, String str2, String str3, List list, l lVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        hVar.g(str, str2, str3, list, lVar);
    }

    public static /* synthetic */ String j(h hVar, String str, String str2, ImageFolderType imageFolderType, boolean z10, boolean z11, List list, int i10, Object obj) {
        return hVar.i(str, str2, imageFolderType, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11, list);
    }

    private final String k(String str, String str2, ImageFolderType imageFolderType, boolean z10, boolean z11, List<String> list) {
        String str3 = str + "/resource";
        int i10 = a.f80129a[imageFolderType.ordinal()];
        List list2 = null;
        if (i10 == 1) {
            String[] list3 = this.f80123a.getAssets().list(str3);
            if (list3 != null) {
                list2 = ArraysKt___ArraysKt.uz(list3);
            }
        } else if (i10 == 2) {
            String[] list4 = this.f80123a.getAssets().list(str3);
            if (list4 != null) {
                list2 = ArraysKt___ArraysKt.uz(list4);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (list2 == null) {
            return "";
        }
        return com.tplink.tpresourceupdate.utils.d.f80153a.m(this.f80123a, str3, this.f80128f.d(list2, z10, z11, list), str2);
    }

    static /* synthetic */ String l(h hVar, String str, String str2, ImageFolderType imageFolderType, boolean z10, boolean z11, List list, int i10, Object obj) {
        return hVar.k(str, str2, imageFolderType, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11, list);
    }

    private final String m(String str, String str2) {
        return this.f80126d.i() + i.c.f16177b + str + i.c.f16177b + str2 + "/resource";
    }

    private final String o(String str, String str2, ResourceType resourceType) {
        String str3 = str + "/resource";
        int i10 = a.f80130b[resourceType.ordinal()];
        if (i10 == 1) {
            if (!com.tplink.tpresourceupdate.utils.d.f80153a.z(this.f80123a, str3 + "/drawable", str2)) {
                return "";
            }
            return str3 + "/drawable/" + str2;
        } else if (i10 == 2) {
            if (!com.tplink.tpresourceupdate.utils.d.f80153a.z(this.f80123a, str3 + "/anim", str2)) {
                return "";
            }
            return str3 + "/anim/" + str2;
        } else if (i10 != 3) {
            return "";
        } else {
            return com.tplink.tpresourceupdate.utils.d.f80153a.l(this.f80123a, str3 + "/assets", str2);
        }
    }

    public static /* synthetic */ String q(h hVar, String str, String str2, String str3, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return hVar.p(str, str2, str3, list);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0045, code lost:
        if (r3 != false) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0074, code lost:
        if (r3 != false) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x007a, code lost:
        r20.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(@org.jetbrains.annotations.NotNull java.lang.String r14, @org.jetbrains.annotations.NotNull java.lang.String r15, @org.jetbrains.annotations.NotNull com.tplink.tpresourceupdate.enums.ImageFolderType r16, boolean r17, boolean r18, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r19, @org.jetbrains.annotations.NotNull com.tplink.tpresourceupdate.resourceload.a<java.lang.String> r20) {
        /*
            r13 = this;
            r9 = r13
            r2 = r14
            r1 = r20
            java.lang.String r0 = "resourcePackageName"
            kotlin.jvm.internal.f0.p(r14, r0)
            java.lang.String r0 = "imageName"
            r4 = r15
            kotlin.jvm.internal.f0.p(r15, r0)
            java.lang.String r0 = "imageFolder"
            r5 = r16
            kotlin.jvm.internal.f0.p(r5, r0)
            java.lang.String r0 = "localeList"
            r8 = r19
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.String r0 = "fetchCallback"
            kotlin.jvm.internal.f0.p(r1, r0)
            boolean r0 = r9.f80124b
            r3 = 1
            r6 = 0
            if (r0 == 0) goto L_0x0068
            com.tplink.tpresourceupdate.resourceconfig.a r0 = r9.f80126d
            java.lang.String r0 = r0.e(r14)
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0036
            r0 = r3
            goto L_0x0037
        L_0x0036:
            r0 = r6
        L_0x0037:
            if (r0 == 0) goto L_0x0048
            java.lang.String r0 = r13.i(r14, r15, r16, r17, r18, r19)
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r3 = r6
        L_0x0045:
            if (r3 == 0) goto L_0x007a
            goto L_0x0076
        L_0x0048:
            r20.a()
            com.tplink.tpresourceupdate.p r10 = r9.f80125c
            java.util.List r11 = kotlin.collections.u.l(r14)
            com.tplink.tpresourceupdate.resourceload.h$c r12 = new com.tplink.tpresourceupdate.resourceload.h$c
            r0 = r12
            r1 = r20
            r2 = r14
            r3 = r13
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.r(r11, r12)
            goto L_0x007d
        L_0x0068:
            java.lang.String r0 = r13.k(r14, r15, r16, r17, r18, r19)
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x0073
            goto L_0x0074
        L_0x0073:
            r3 = r6
        L_0x0074:
            if (r3 == 0) goto L_0x007a
        L_0x0076:
            r1.b(r0)
            goto L_0x007d
        L_0x007a:
            r20.c()
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.resourceload.h.d(java.lang.String, java.lang.String, com.tplink.tpresourceupdate.enums.ImageFolderType, boolean, boolean, java.util.List, com.tplink.tpresourceupdate.resourceload.a):void");
    }

    public final void f(@NotNull String str, @NotNull String str2, @NotNull ResourceType resourceType, @NotNull l<? super String, d1> lVar) {
        f0.p(str, com.tplink.tpresourceupdate.b.F);
        f0.p(str2, "resourceFileName");
        f0.p(resourceType, "resourceType");
        f0.p(lVar, "fetchCallback");
        if (!f0.g(this.f80126d.e(str), "") || !this.f80124b) {
            lVar.invoke(n(str, str2, resourceType));
            return;
        }
        lVar.invoke("");
        this.f80125c.r(u.l(str), new d(lVar, str, this, str2, resourceType));
    }

    public final void g(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull List<String> list, @NotNull l<? super String, d1> lVar) {
        f0.p(str, com.tplink.tpresourceupdate.b.F);
        f0.p(str2, "stringKey");
        f0.p(list, "localeList");
        f0.p(lVar, "fetchCallback");
        if (!f0.g(this.f80126d.e(str), "") || !this.f80124b) {
            lVar.invoke(p(str, str2, str3, list));
            return;
        }
        lVar.invoke("");
        this.f80125c.r(u.l(str), new e(lVar, str, this, str2, str3, list));
    }

    @NotNull
    public final String i(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType, boolean z10, boolean z11, @NotNull List<String> list) {
        com.tplink.tpresourceupdate.utils.d dVar;
        String str3;
        f0.p(str, com.tplink.tpresourceupdate.b.F);
        f0.p(str2, "imageName");
        f0.p(imageFolderType, "imageFolder");
        f0.p(list, "localeList");
        String e10 = this.f80126d.e(str);
        if (!f0.g(e10, "")) {
            String m10 = m(str, e10);
            int i10 = a.f80129a[imageFolderType.ordinal()];
            if (i10 == 1) {
                dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
                str3 = com.tplink.tpresourceupdate.b.f79977n;
            } else if (i10 == 2) {
                dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
                str3 = "drawable";
            } else {
                throw new NoWhenBranchMatchedException();
            }
            String n10 = com.tplink.tpresourceupdate.utils.d.f80153a.n(m10, this.f80128f.d(dVar.j(m10, str3), z10, z11, list), str2);
            this.f80127e.i(str, n10);
            return n10;
        }
        b(str);
        return "";
    }

    @NotNull
    public final String n(@NotNull String str, @NotNull String str2, @NotNull ResourceType resourceType) {
        StringBuilder sb2;
        String str3;
        f0.p(str, com.tplink.tpresourceupdate.b.F);
        f0.p(str2, "resourceFileName");
        f0.p(resourceType, "resourceType");
        if (!this.f80124b) {
            return o(str, str2, resourceType);
        }
        String e10 = this.f80126d.e(str);
        if (!f0.g(e10, "")) {
            int i10 = a.f80130b[resourceType.ordinal()];
            if (i10 == 1) {
                sb2 = new StringBuilder();
                sb2.append(m(str, e10));
                str3 = "/drawable";
            } else if (i10 == 2) {
                sb2 = new StringBuilder();
                sb2.append(m(str, e10));
                str3 = "/anim";
            } else if (i10 == 3) {
                sb2 = new StringBuilder();
                sb2.append(m(str, e10));
                str3 = "/assets";
            } else {
                throw new NoWhenBranchMatchedException();
            }
            sb2.append(str3);
            String sb3 = sb2.toString();
            File file = new File(sb3);
            if (!file.exists() || !file.isDirectory()) {
                this.f80127e.i(str, "");
                e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
                aVar.a(sb3 + " folder path is not exists");
                return "";
            } else if (resourceType == ResourceType.ASSET) {
                String o10 = com.tplink.tpresourceupdate.utils.d.f80153a.o(file, str2);
                this.f80127e.i(str, o10);
                return o10;
            } else {
                if (new File(sb3 + i.c.f16177b + str2).exists()) {
                    com.tplink.tpresourceupdate.eventreport.a aVar2 = this.f80127e;
                    aVar2.i(str, sb3 + i.c.f16177b + str2);
                    return sb3 + i.c.f16177b + str2;
                }
                this.f80127e.i(str, "");
                return "";
            }
        } else {
            b(str);
            return "";
        }
    }

    @NotNull
    public final String p(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull List<String> list) {
        String str4;
        String str5 = str;
        List<String> list2 = list;
        f0.p(str, com.tplink.tpresourceupdate.b.F);
        String str6 = str2;
        f0.p(str2, "stringKey");
        f0.p(list2, "localeList");
        String str7 = "";
        if (this.f80124b) {
            String e10 = this.f80126d.e(str);
            if (!f0.g(e10, str7)) {
                String str8 = m(str, e10) + "/values";
                try {
                    String c10 = this.f80128f.c(str8, list2);
                    com.tplink.tpresourceupdate.utils.d dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
                    String r10 = dVar.r(true, this.f80123a, c10, str2, str3);
                    try {
                        if (!f0.g(r10, str7)) {
                            return r10;
                        }
                        str4 = dVar.r(true, this.f80123a, str8, str2, str3);
                        this.f80127e.i(str, str4);
                        return str4;
                    } catch (Exception e11) {
                        e = e11;
                        str7 = r10;
                        com.tplink.tpresourceupdate.utils.e.f80154a.b(e);
                        str4 = str7;
                        this.f80127e.i(str, str4);
                        return str4;
                    }
                } catch (Exception e12) {
                    e = e12;
                    com.tplink.tpresourceupdate.utils.e.f80154a.b(e);
                    str4 = str7;
                    this.f80127e.i(str, str4);
                    return str4;
                }
            } else {
                b(str);
                return str7;
            }
        } else {
            String str9 = str + "/resource/values";
            String c11 = this.f80128f.c(str9, list2);
            com.tplink.tpresourceupdate.utils.d dVar2 = com.tplink.tpresourceupdate.utils.d.f80153a;
            String r11 = dVar2.r(false, this.f80123a, c11, str2, str3);
            if (!f0.g(r11, str7)) {
                return r11;
            }
            return dVar2.r(false, this.f80123a, str9, str2, str3);
        }
    }
}
