package com.tplink.apps.feature.qos.dpi.viewmodel;

import android.content.Context;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.lifecycle.f0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.qos.dpi.model.c;
import com.tplink.apps.data.qos.dpi.model.d;
import com.tplink.apps.data.qos.dpi.model.e;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q4.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001B'\b\u0007\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u0010>\u001a\u00020;¢\u0006\u0006\b\u0001\u0010\u0001J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H\u0002J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0002H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002J\u0019\u0010\u0015\u001a\u00020\u00142\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019J\u0010\u0010\u001c\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\tJ\u0016\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dJ\u0014\u0010\"\u001a\u00020\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0014\u0010#\u001a\u00020\u00142\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002JZ\u0010+\u001a\u00020\u00142\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\t2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00022\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u00122\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0002J\u0006\u0010,\u001a\u00020\u0014J\u0006\u0010-\u001a\u00020\u0019J\u0006\u0010.\u001a\u00020\u0012J\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u00100\u001a\u00020/J\u0014\u00104\u001a\u00020\u00142\f\u00103\u001a\b\u0012\u0004\u0012\u0002020\u0002J\u000e\u00106\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0003J\u000e\u00107\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0003J\u000e\u0010:\u001a\u00020\u00142\u0006\u00109\u001a\u000208R\u0014\u0010>\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R'\u0010C\u001a\u0012\u0012\u0004\u0012\u00020\u00030\bj\b\u0012\u0004\u0012\u00020\u0003`\n8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001f\u0010H\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR'\u0010K\u001a\u0012\u0012\u0004\u0012\u00020\u00030\bj\b\u0012\u0004\u0012\u00020\u0003`\n8\u0006¢\u0006\f\n\u0004\bI\u0010@\u001a\u0004\bJ\u0010BR\u0017\u0010Q\u001a\u00020L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR'\u0010T\u001a\u0012\u0012\u0004\u0012\u0002020\bj\b\u0012\u0004\u0012\u000202`\n8\u0006¢\u0006\f\n\u0004\bR\u0010@\u001a\u0004\bS\u0010BR\"\u0010[\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010_\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\\\u0010V\u001a\u0004\b]\u0010X\"\u0004\b^\u0010ZR#\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120`8FX\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001c\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120`8\u0002X\u0004¢\u0006\u0006\n\u0004\bf\u0010gR#\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0`8FX\u0002¢\u0006\f\n\u0004\bi\u0010b\u001a\u0004\bj\u0010dR\u001c\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0`8\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010gR#\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190n8FX\u0002¢\u0006\f\n\u0004\bo\u0010b\u001a\u0004\bp\u0010qR\u001c\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190n8\u0002X\u0004¢\u0006\u0006\n\u0004\bs\u0010tR!\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00190n8FX\u0002¢\u0006\f\n\u0004\bv\u0010b\u001a\u0004\bw\u0010qR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00190n8\u0002X\u0004¢\u0006\u0006\n\u0004\by\u0010tR#\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0`8FX\u0002¢\u0006\f\n\u0004\b{\u0010b\u001a\u0004\b|\u0010dR\u001c\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0`8\u0002X\u0004¢\u0006\u0006\n\u0004\b~\u0010gR$\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190n8FX\u0002¢\u0006\u000e\n\u0005\b\u0001\u0010b\u001a\u0005\b\u0001\u0010qR\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190n8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010tR&\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190n8FX\u0002¢\u0006\u000e\n\u0005\b\u0001\u0010b\u001a\u0005\b\u0001\u0010qR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190n8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010tR#\u0010\u0001\u001a\b\u0012\u0004\u0012\u0002080n8FX\u0002¢\u0006\r\n\u0005\b\u0001\u0010b\u001a\u0004\bV\u0010qR\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u0002080n8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010t¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosBaseViewModel;", "", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "sceneSelectedSortedList", "Lio/reactivex/z;", "Lcom/tplink/apps/data/qos/dpi/model/a;", "j0", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "selectedCustomScenes", "Lcom/tplink/apps/data/qos/dpi/model/c;", "l0", "n0", "m0", "mode", "S", "", "id", "Lkotlin/d1;", "z0", "(Ljava/lang/Integer;)V", "str", "y0", "", "enable", "x0", "A0", "", "download", "upload", "D0", "sceneSelectedList", "I0", "E0", "name", "icon", "categories", "appList", "appCount", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "appMetadataList", "N", "w0", "v0", "R", "Landroid/content/Context;", "context", "i0", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "addedClients", "p0", "scene", "P", "Q", "Landroid/view/View;", "currentView", "o0", "Lq4/b;", "f", "Lq4/b;", "mDpiQosClientRepository", "g", "Ljava/util/ArrayList;", "g0", "()Ljava/util/ArrayList;", "mQosSceneList", "h", "Ljava/util/List;", "T", "()Ljava/util/List;", "editDpiQosModeInfoList", "i", "h0", "mQosSceneSelectedList", "Lcom/tplink/apps/data/qos/dpi/model/d;", "j", "Lcom/tplink/apps/data/qos/dpi/model/d;", "X", "()Lcom/tplink/apps/data/qos/dpi/model/d;", "mDpiQosModifyParams", "k", "U", "mAddPriorityLevelClient", "l", "Z", "Y", "()Z", "C0", "(Z)V", "mDpiQosSceneAccelerationEnable", "m", "V", "B0", "mDpiQosClientAccelerationEnable", "Landroidx/lifecycle/f0;", "n", "Lkotlin/p;", "e0", "()Landroidx/lifecycle/f0;", "mInitModalStartIconData", "o", "Landroidx/lifecycle/f0;", "_mInitModalStartIconData", "p", "d0", "mInitModalEndTextData", "q", "_mInitModalEndTextData", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "r", "c0", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "mInitModalEndActionEnableData", "s", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "_mInitModalEndActionEnableData", "t", "b0", "mInitModalEndActionData", "u", "_mInitModalEndActionData", "v", "f0", "mInitModalTitleData", "w", "_mInitModalTitleData", "x", "a0", "mInitModalDismissEvent", "y", "_mInitModalDismissEvent", "z", "W", "mDpiQosInitEvent", "A", "_mDpiQosInitEvent", "B", "mHideDialogImeEvent", "C", "_mHideDialogImeEvent", "Landroidx/lifecycle/m0;", "stateHandle", "Lk6/a;", "mDpiQosRepository", "<init>", "(Landroidx/lifecycle/m0;Lk6/a;Lq4/b;)V", "D", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class DpiQosCreateViewModel extends DpiQosBaseViewModel {
    @NotNull
    public static final a D = new a((u) null);
    private static final int E = 5;
    /* access modifiers changed from: private */
    @NotNull
    public final SingleLiveEvent<Boolean> A;
    @NotNull
    private final p B;
    /* access modifiers changed from: private */
    @NotNull
    public final SingleLiveEvent<View> C;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final b f38694f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ArrayList<SceneModeAdapterInfo> f38695g = new ArrayList<>();
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final List<c> f38696h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final ArrayList<SceneModeAdapterInfo> f38697i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final d f38698j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final ArrayList<ClientSampleModel> f38699k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f38700l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f38701m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final p f38702n;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final f0<Integer> f38703o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f38704p;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public final f0<String> f38705q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final p f38706r;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f38707s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final p f38708t;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f38709u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final p f38710v;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public final f0<String> f38711w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final p f38712x;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f38713y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final p f38714z;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel$a;", "", "", "PRESET_SCENE_COUNT", "I", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0021, code lost:
        r8 = r8.a();
     */
    @javax.inject.Inject
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DpiQosCreateViewModel(@org.jetbrains.annotations.NotNull androidx.lifecycle.m0 r8, @org.jetbrains.annotations.NotNull k6.a r9, @org.jetbrains.annotations.NotNull q4.b r10) {
        /*
            r7 = this;
            java.lang.String r0 = "stateHandle"
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.String r0 = "mDpiQosRepository"
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "mDpiQosClientRepository"
            kotlin.jvm.internal.f0.p(r10, r0)
            r7.<init>(r8, r9)
            r7.f38694f = r10
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7.f38695g = r8
            com.tplink.apps.data.qos.dpi.model.b r8 = r9.g()
            if (r8 == 0) goto L_0x002e
            java.util.List r8 = r8.a()
            if (r8 == 0) goto L_0x002e
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.Q5(r8)
            goto L_0x002f
        L_0x002e:
            r8 = 0
        L_0x002f:
            r7.f38696h = r8
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7.f38697i = r8
            com.tplink.apps.data.qos.dpi.model.d r8 = new com.tplink.apps.data.qos.dpi.model.d
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 15
            r6 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f38698j = r8
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7.f38699k = r8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalStartIconData$2 r8 = new com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalStartIconData$2
            r8.<init>(r7)
            kotlin.p r8 = kotlin.r.a(r8)
            r7.f38702n = r8
            androidx.lifecycle.f0 r8 = new androidx.lifecycle.f0
            r8.<init>()
            r7.f38703o = r8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalEndTextData$2 r8 = new com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalEndTextData$2
            r8.<init>(r7)
            kotlin.p r8 = kotlin.r.a(r8)
            r7.f38704p = r8
            androidx.lifecycle.f0 r8 = new androidx.lifecycle.f0
            r8.<init>()
            r7.f38705q = r8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalEndActionEnableData$2 r8 = new com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalEndActionEnableData$2
            r8.<init>(r7)
            kotlin.p r8 = kotlin.r.a(r8)
            r7.f38706r = r8
            com.tplink.apps.extensions.livedata.SingleLiveEvent r8 = new com.tplink.apps.extensions.livedata.SingleLiveEvent
            r8.<init>()
            r7.f38707s = r8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalEndActionData$2 r8 = new com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalEndActionData$2
            r8.<init>(r7)
            kotlin.p r8 = kotlin.r.a(r8)
            r7.f38708t = r8
            com.tplink.apps.extensions.livedata.SingleLiveEvent r8 = new com.tplink.apps.extensions.livedata.SingleLiveEvent
            r8.<init>()
            r7.f38709u = r8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalTitleData$2 r8 = new com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalTitleData$2
            r8.<init>(r7)
            kotlin.p r8 = kotlin.r.a(r8)
            r7.f38710v = r8
            androidx.lifecycle.f0 r8 = new androidx.lifecycle.f0
            r8.<init>()
            r7.f38711w = r8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalDismissEvent$2 r8 = new com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mInitModalDismissEvent$2
            r8.<init>(r7)
            kotlin.p r8 = kotlin.r.a(r8)
            r7.f38712x = r8
            com.tplink.apps.extensions.livedata.SingleLiveEvent r8 = new com.tplink.apps.extensions.livedata.SingleLiveEvent
            r8.<init>()
            r7.f38713y = r8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mDpiQosInitEvent$2 r8 = new com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mDpiQosInitEvent$2
            r8.<init>(r7)
            kotlin.p r8 = kotlin.r.a(r8)
            r7.f38714z = r8
            com.tplink.apps.extensions.livedata.SingleLiveEvent r8 = new com.tplink.apps.extensions.livedata.SingleLiveEvent
            r8.<init>()
            r7.A = r8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mHideDialogImeEvent$2 r8 = new com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel$mHideDialogImeEvent$2
            r8.<init>(r7)
            kotlin.p r8 = kotlin.r.a(r8)
            r7.B = r8
            com.tplink.apps.extensions.livedata.SingleLiveEvent r8 = new com.tplink.apps.extensions.livedata.SingleLiveEvent
            r8.<init>()
            r7.C = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel.<init>(androidx.lifecycle.m0, k6.a, q4.b):void");
    }

    /* access modifiers changed from: private */
    public static final void F0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void G0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ void O(DpiQosCreateViewModel dpiQosCreateViewModel, String str, String str2, String str3, List list, List list2, int i10, List list3, int i11, Object obj) {
        dpiQosCreateViewModel.N((i11 & 1) != 0 ? null : str, str2, str3, list, list2, i10, list3);
    }

    private final String S(String str) {
        List<c> list;
        com.tplink.apps.data.qos.dpi.model.b j10 = j();
        if (j10 == null || (list = j10.a()) == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        for (c next : list) {
            if (kotlin.jvm.internal.f0.g(next.y(), str)) {
                return next.x();
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final z<com.tplink.apps.data.qos.dpi.model.a> j0(List<SceneModeAdapterInfo> list) {
        this.f38697i.clear();
        this.f38697i.addAll(list);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(l0(arrayList));
        arrayList2.addAll(n0());
        arrayList2.addAll(m0(arrayList));
        this.f38698j.b(arrayList2);
        if (!this.f38698j.d()) {
            this.f38698j.g(true);
        }
        z<com.tplink.apps.data.qos.dpi.model.a> filter = r(this.f38698j).filter(new n(new DpiQosCreateViewModel$handleScenePriorityModify$1(this)));
        kotlin.jvm.internal.f0.o(filter, "private fun handleSceneP… true\n            }\n    }");
        return filter;
    }

    /* access modifiers changed from: private */
    public static final boolean k0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<com.tplink.apps.data.qos.dpi.model.c> l0(java.util.ArrayList<java.lang.String> r24) {
        /*
            r23 = this;
            r0 = r23
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r2 = r0.f38697i
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
        L_0x000e:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00cc
            int r3 = r3 + 1
            java.lang.Object r4 = r2.next()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r4
            java.lang.String r5 = r4.getSceneMode()
            java.lang.String r6 = "custom"
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 == 0) goto L_0x0061
            java.lang.String r5 = r4.getCustomSceneTag()
            r6 = r24
            if (r5 == 0) goto L_0x0033
            r6.add(r5)
        L_0x0033:
            java.lang.String r8 = r4.getId()
            java.lang.String r10 = r4.getSceneName()
            java.lang.String r14 = r4.getSceneIconTag()
            java.util.List r16 = r4.getCategoryList()
            java.util.List r17 = r4.getAppList()
            com.tplink.apps.data.qos.dpi.model.c r4 = new com.tplink.apps.data.qos.dpi.model.c
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            java.lang.String r11 = "custom"
            r12 = 0
            java.lang.Integer r13 = java.lang.Integer.valueOf(r3)
            r15 = 0
            r18 = 0
            r19 = 1168(0x490, float:1.637E-42)
            r20 = 0
            r7 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r1.add(r4)
            goto L_0x000e
        L_0x0061:
            r6 = r24
            java.lang.String r5 = r4.getSceneMode()
            com.tplink.apps.feature.qos.dpi.bean.b r5 = com.tplink.apps.feature.qos.dpi.bean.a.a(r5)
            java.lang.String r7 = r4.getSceneMode()
            java.lang.String r8 = ""
            if (r7 != 0) goto L_0x0074
            r7 = r8
        L_0x0074:
            java.lang.String r10 = r0.S(r7)
            if (r10 != 0) goto L_0x007b
            goto L_0x007c
        L_0x007b:
            r8 = r10
        L_0x007c:
            com.tplink.apps.data.qos.dpi.model.c r7 = r0.k(r8)
            com.tplink.apps.data.qos.dpi.model.c r8 = new com.tplink.apps.data.qos.dpi.model.c
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r12 = 0
            java.lang.String r13 = r4.getSceneMode()
            r14 = 0
            java.lang.Integer r15 = java.lang.Integer.valueOf(r3)
            r16 = 0
            if (r7 != 0) goto L_0x0095
            r17 = r11
            goto L_0x009b
        L_0x0095:
            java.lang.Boolean r4 = r7.C()
            r17 = r4
        L_0x009b:
            r4 = 0
            if (r7 != 0) goto L_0x00a8
            if (r5 == 0) goto L_0x00a5
            java.util.List r9 = r5.f()
            goto L_0x00ac
        L_0x00a5:
            r18 = r4
            goto L_0x00ae
        L_0x00a8:
            java.util.List r9 = r7.v()
        L_0x00ac:
            r18 = r9
        L_0x00ae:
            if (r7 != 0) goto L_0x00b7
            if (r5 == 0) goto L_0x00bb
            java.util.List r4 = r5.e()
            goto L_0x00bb
        L_0x00b7:
            java.util.List r4 = r7.u()
        L_0x00bb:
            r19 = r4
            r20 = 0
            r21 = 1108(0x454, float:1.553E-42)
            r22 = 0
            r9 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r1.add(r8)
            goto L_0x000e
        L_0x00cc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel.l0(java.util.ArrayList):java.util.List");
    }

    private final List<c> m0(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<SceneModeAdapterInfo> it2 = this.f38695g.iterator();
        while (it2.hasNext()) {
            SceneModeAdapterInfo next = it2.next();
            if ((next.getId().length() == 0) && kotlin.jvm.internal.f0.g(next.getSceneMode(), "custom") && !CollectionsKt___CollectionsKt.R1(list, next.getCustomSceneTag())) {
                arrayList.add(new c((String) null, Boolean.FALSE, next.getSceneName(), "custom", (Boolean) null, (Integer) null, next.getSceneIconTag(), (Boolean) null, next.getCategoryList(), next.getAppList(), (e) null, 1201, (u) null));
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005d, code lost:
        if ((r5 == null || r5.length() == 0) == false) goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005f, code lost:
        r7 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0060, code lost:
        if (r7 != false) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0062, code lost:
        r3.add(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0044, code lost:
        if ((r5.getId().length() > 0) == false) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<com.tplink.apps.data.qos.dpi.model.c> n0() {
        /*
            r19 = this;
            r0 = r19
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r2 = r0.f38695g
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r3 = r0.f38697i
            java.util.Set r3 = kotlin.collections.CollectionsKt___CollectionsKt.V5(r3)
            java.util.Set r2 = kotlin.collections.CollectionsKt___CollectionsKt.q5(r2, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x001c:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0066
            java.lang.Object r4 = r2.next()
            r5 = r4
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r5 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r5
            java.lang.String r6 = r5.getSceneMode()
            java.lang.String r7 = "custom"
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r7)
            r7 = 0
            r8 = 1
            if (r6 == 0) goto L_0x0046
            java.lang.String r6 = r5.getId()
            int r6 = r6.length()
            if (r6 <= 0) goto L_0x0043
            r6 = r8
            goto L_0x0044
        L_0x0043:
            r6 = r7
        L_0x0044:
            if (r6 != 0) goto L_0x005f
        L_0x0046:
            java.lang.String r5 = r5.getSceneMode()
            kotlin.jvm.internal.f0.m(r5)
            java.lang.String r5 = r0.S(r5)
            if (r5 == 0) goto L_0x005c
            int r5 = r5.length()
            if (r5 != 0) goto L_0x005a
            goto L_0x005c
        L_0x005a:
            r5 = r7
            goto L_0x005d
        L_0x005c:
            r5 = r8
        L_0x005d:
            if (r5 != 0) goto L_0x0060
        L_0x005f:
            r7 = r8
        L_0x0060:
            if (r7 != 0) goto L_0x001c
            r3.add(r4)
            goto L_0x001c
        L_0x0066:
            java.util.Iterator r2 = r3.iterator()
        L_0x006a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00ad
            java.lang.Object r3 = r2.next()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r3 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r3
            java.lang.String r4 = r3.getSceneMode()
            com.tplink.apps.feature.qos.dpi.bean.b r4 = com.tplink.apps.feature.qos.dpi.bean.a.a(r4)
            com.tplink.apps.data.qos.dpi.model.c r15 = new com.tplink.apps.data.qos.dpi.model.c
            r6 = 0
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r8 = 0
            java.lang.String r9 = r3.getSceneMode()
            r10 = 0
            r11 = 0
            r12 = 0
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r3 = 0
            if (r4 == 0) goto L_0x0096
            java.util.List r5 = r4.f()
            r14 = r5
            goto L_0x0097
        L_0x0096:
            r14 = r3
        L_0x0097:
            if (r4 == 0) goto L_0x009d
            java.util.List r3 = r4.e()
        L_0x009d:
            r16 = 0
            r17 = 1141(0x475, float:1.599E-42)
            r18 = 0
            r5 = r15
            r4 = r15
            r15 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r1.add(r4)
            goto L_0x006a
        L_0x00ad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel.n0():java.util.List");
    }

    /* access modifiers changed from: private */
    public static final void q0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r0(DpiQosCreateViewModel dpiQosCreateViewModel) {
        kotlin.jvm.internal.f0.p(dpiQosCreateViewModel, "this$0");
        dpiQosCreateViewModel.A.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void s0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean t0(DpiQosCreateViewModel dpiQosCreateViewModel) {
        kotlin.jvm.internal.f0.p(dpiQosCreateViewModel, "this$0");
        return Boolean.valueOf(dpiQosCreateViewModel.f38700l);
    }

    /* access modifiers changed from: private */
    public static final g u0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    public final void A0(@Nullable String str) {
        this.f38711w.n(str);
    }

    public final void B0(boolean z10) {
        this.f38701m = z10;
    }

    public final void C0(boolean z10) {
        this.f38700l = z10;
    }

    public final void D0(double d10, double d11) {
        double d12 = (double) 1024;
        this.f38698j.f(Integer.valueOf((int) (d10 * d12)));
        this.f38698j.h(Integer.valueOf((int) (d11 * d12)));
    }

    public final void E0(@NotNull List<SceneModeAdapterInfo> list) {
        kotlin.jvm.internal.f0.p(list, "sceneSelectedSortedList");
        j0(list).doOnSubscribe(new o(new DpiQosCreateViewModel$setScenePriority$1(this))).doOnNext(new p(new DpiQosCreateViewModel$setScenePriority$2(this))).doOnError(new q(new DpiQosCreateViewModel$setScenePriority$3(this))).subscribe();
    }

    public final void I0(@NotNull List<SceneModeAdapterInfo> list) {
        kotlin.jvm.internal.f0.p(list, "sceneSelectedList");
        this.f38697i.clear();
        this.f38697i.addAll(list);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0087  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void N(@org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, @org.jetbrains.annotations.Nullable java.lang.String r21, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r22, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r23, int r24, @org.jetbrains.annotations.NotNull java.util.List<com.tplink.apps.data.qos.dpi.model.SceneAppMetadata> r25) {
        /*
            r18 = this;
            r0 = r18
            r1 = r25
            java.lang.String r2 = "name"
            r7 = r20
            kotlin.jvm.internal.f0.p(r7, r2)
            java.lang.String r2 = "appMetadataList"
            kotlin.jvm.internal.f0.p(r1, r2)
            java.util.List<com.tplink.apps.data.qos.dpi.model.c> r2 = r0.f38696h
            if (r2 != 0) goto L_0x0018
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0018:
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
            r4 = r3
        L_0x001e:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0039
            java.lang.Object r5 = r2.next()
            com.tplink.apps.data.qos.dpi.model.c r5 = (com.tplink.apps.data.qos.dpi.model.c) r5
            java.lang.Boolean r5 = r5.A()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 == 0) goto L_0x001e
            int r4 = r4 + 1
            goto L_0x001e
        L_0x0039:
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r2 = r0.f38695g
            java.util.Iterator r2 = r2.iterator()
        L_0x003f:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0054
            java.lang.Object r5 = r2.next()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r5 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r5
            boolean r5 = r5.isSelected()
            if (r5 == 0) goto L_0x003f
            int r4 = r4 + 1
            goto L_0x003f
        L_0x0054:
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r2 = r0.f38695g
            if (r19 != 0) goto L_0x005b
            java.lang.String r5 = ""
            goto L_0x005d
        L_0x005b:
            r5 = r19
        L_0x005d:
            java.lang.String r6 = "custom"
            r8 = 4
            if (r4 >= r8) goto L_0x0073
            r4 = 1
            if (r19 == 0) goto L_0x006e
            int r8 = r19.length()
            if (r8 != 0) goto L_0x006c
            goto L_0x006e
        L_0x006c:
            r8 = r3
            goto L_0x006f
        L_0x006e:
            r8 = r4
        L_0x006f:
            if (r8 == 0) goto L_0x0073
            r8 = r4
            goto L_0x0074
        L_0x0073:
            r8 = r3
        L_0x0074:
            r9 = 0
            r10 = 0
            r3 = 0
            if (r22 == 0) goto L_0x0084
            java.util.ArrayList r4 = new java.util.ArrayList
            r11 = r22
            java.util.Collection r11 = (java.util.Collection) r11
            r4.<init>(r11)
            r12 = r4
            goto L_0x0085
        L_0x0084:
            r12 = r3
        L_0x0085:
            if (r23 == 0) goto L_0x0090
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = r23
            java.util.Collection r4 = (java.util.Collection) r4
            r3.<init>(r4)
        L_0x0090:
            r13 = r3
            java.util.ArrayList r14 = new java.util.ArrayList
            java.util.Collection r1 = (java.util.Collection) r1
            r14.<init>(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "CUSTOM_"
            r1.append(r3)
            long r3 = java.lang.System.currentTimeMillis()
            r1.append(r3)
            java.lang.String r15 = r1.toString()
            r16 = 96
            r17 = 0
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r1 = new com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo
            r3 = r1
            r4 = r5
            r5 = r6
            r6 = r21
            r7 = r20
            r11 = r24
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r2.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel.N(java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.List, int, java.util.List):void");
    }

    public final void P(@NotNull SceneModeAdapterInfo sceneModeAdapterInfo) {
        Object obj;
        kotlin.jvm.internal.f0.p(sceneModeAdapterInfo, "scene");
        List<c> list = this.f38696h;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                String x10 = ((c) next).x();
                if (true ^ (x10 == null || x10.length() == 0)) {
                    arrayList.add(next);
                }
            }
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (kotlin.jvm.internal.f0.g(((c) obj).x(), sceneModeAdapterInfo.getId())) {
                    break;
                }
            }
            c cVar = (c) obj;
            if (cVar != null) {
                cVar.K(Boolean.TRUE);
                sceneModeAdapterInfo.setSelected(true);
            }
        }
    }

    public final void Q(@NotNull SceneModeAdapterInfo sceneModeAdapterInfo) {
        Object obj;
        kotlin.jvm.internal.f0.p(sceneModeAdapterInfo, "scene");
        List<c> list = this.f38696h;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (true) {
                boolean z10 = false;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                String x10 = ((c) next).x();
                if (x10 == null || x10.length() == 0) {
                    z10 = true;
                }
                if (!z10) {
                    arrayList.add(next);
                }
            }
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (kotlin.jvm.internal.f0.g(((c) obj).x(), sceneModeAdapterInfo.getId())) {
                    break;
                }
            }
            c cVar = (c) obj;
            if (cVar != null) {
                cVar.K(Boolean.FALSE);
                sceneModeAdapterInfo.setSelected(false);
            }
        }
    }

    public final int R() {
        return p().t();
    }

    @Nullable
    public final List<c> T() {
        return this.f38696h;
    }

    @NotNull
    public final ArrayList<ClientSampleModel> U() {
        return this.f38699k;
    }

    public final boolean V() {
        return this.f38701m;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> W() {
        return (SingleLiveEvent) this.f38714z.getValue();
    }

    @NotNull
    public final d X() {
        return this.f38698j;
    }

    public final boolean Y() {
        return this.f38700l;
    }

    @NotNull
    public final SingleLiveEvent<View> Z() {
        return (SingleLiveEvent) this.B.getValue();
    }

    @NotNull
    public final SingleLiveEvent<Boolean> a0() {
        return (SingleLiveEvent) this.f38712x.getValue();
    }

    @NotNull
    public final SingleLiveEvent<Boolean> b0() {
        return (SingleLiveEvent) this.f38708t.getValue();
    }

    @NotNull
    public final SingleLiveEvent<Boolean> c0() {
        return (SingleLiveEvent) this.f38706r.getValue();
    }

    @NotNull
    public final f0<String> d0() {
        return (f0) this.f38704p.getValue();
    }

    @NotNull
    public final f0<Integer> e0() {
        return (f0) this.f38702n.getValue();
    }

    @NotNull
    public final f0<String> f0() {
        return (f0) this.f38710v.getValue();
    }

    @NotNull
    public final ArrayList<SceneModeAdapterInfo> g0() {
        return this.f38695g;
    }

    @NotNull
    public final ArrayList<SceneModeAdapterInfo> h0() {
        return this.f38697i;
    }

    @NotNull
    public final List<SceneModeAdapterInfo> i0(@NotNull Context context) {
        Context context2 = context;
        kotlin.jvm.internal.f0.p(context2, "context");
        if (!this.f38695g.isEmpty()) {
            return this.f38695g;
        }
        ArrayList<SceneModeAdapterInfo> arrayList = this.f38695g;
        String S = S("game");
        String str = S == null ? "" : S;
        String string = context2.getString(c.g.qos_scene_name_game);
        kotlin.jvm.internal.f0.o(string, "context.getString(R.string.qos_scene_name_game)");
        SceneModeAdapterInfo sceneModeAdapterInfo = r3;
        SceneModeAdapterInfo sceneModeAdapterInfo2 = new SceneModeAdapterInfo(str, "game", "game", string, false, false, false, 0, (List) null, (List) null, (List) null, (String) null, 4064, (u) null);
        arrayList.add(sceneModeAdapterInfo);
        ArrayList<SceneModeAdapterInfo> arrayList2 = this.f38695g;
        String S2 = S("streaming_media");
        String str2 = S2 == null ? "" : S2;
        String string2 = context2.getString(c.g.qos_scene_name_streaming_media);
        kotlin.jvm.internal.f0.o(string2, "context.getString(R.stri…ene_name_streaming_media)");
        SceneModeAdapterInfo sceneModeAdapterInfo3 = r3;
        SceneModeAdapterInfo sceneModeAdapterInfo4 = new SceneModeAdapterInfo(str2, "streaming_media", "media", string2, false, false, false, 0, (List) null, (List) null, (List) null, (String) null, 4064, (u) null);
        arrayList2.add(sceneModeAdapterInfo3);
        ArrayList<SceneModeAdapterInfo> arrayList3 = this.f38695g;
        String S3 = S("online_conference");
        String str3 = S3 == null ? "" : S3;
        String string3 = context2.getString(c.g.qos_scene_name_online_conference);
        kotlin.jvm.internal.f0.o(string3, "context.getString(R.stri…e_name_online_conference)");
        SceneModeAdapterInfo sceneModeAdapterInfo5 = r3;
        SceneModeAdapterInfo sceneModeAdapterInfo6 = new SceneModeAdapterInfo(str3, "online_conference", "meeting", string3, false, false, false, 0, (List) null, (List) null, (List) null, (String) null, 4064, (u) null);
        arrayList3.add(sceneModeAdapterInfo5);
        ArrayList<SceneModeAdapterInfo> arrayList4 = this.f38695g;
        String S4 = S("social");
        String str4 = S4 == null ? "" : S4;
        String string4 = context2.getString(c.g.qos_scene_name_social);
        kotlin.jvm.internal.f0.o(string4, "context.getString(R.string.qos_scene_name_social)");
        SceneModeAdapterInfo sceneModeAdapterInfo7 = r3;
        SceneModeAdapterInfo sceneModeAdapterInfo8 = new SceneModeAdapterInfo(str4, "social", "social", string4, false, false, false, 0, (List) null, (List) null, (List) null, (String) null, 4064, (u) null);
        arrayList4.add(sceneModeAdapterInfo7);
        ArrayList<SceneModeAdapterInfo> arrayList5 = this.f38695g;
        String S5 = S("file_transfer");
        String str5 = S5 == null ? "" : S5;
        String string5 = context2.getString(c.g.qos_scene_name_file_transfer);
        kotlin.jvm.internal.f0.o(string5, "context.getString(R.stri…scene_name_file_transfer)");
        SceneModeAdapterInfo sceneModeAdapterInfo9 = r3;
        SceneModeAdapterInfo sceneModeAdapterInfo10 = new SceneModeAdapterInfo(str5, "file_transfer", "file", string5, false, false, false, 0, (List) null, (List) null, (List) null, (String) null, 4064, (u) null);
        arrayList5.add(sceneModeAdapterInfo9);
        return this.f38695g;
    }

    public final void o0(@NotNull View view) {
        kotlin.jvm.internal.f0.p(view, "currentView");
        Z().n(view);
    }

    public final void p0(@NotNull List<ClientSampleModel> list) {
        io.reactivex.a aVar;
        kotlin.jvm.internal.f0.p(list, "addedClients");
        Iterable<ClientSampleModel> iterable = list;
        for (ClientSampleModel d02 : iterable) {
            d02.d0(true);
        }
        io.reactivex.a flatMapCompletable = z.fromCallable(new i(this)).flatMapCompletable(new j(new DpiQosCreateViewModel$initClientsPriority$3(this)));
        if (p().E()) {
            aVar = this.f38694f.i(this.f38699k);
        } else {
            b bVar = this.f38694f;
            LinkedHashMap linkedHashMap = new LinkedHashMap(u.u(t0.j(v.Z(iterable, 10)), 16));
            for (ClientSampleModel T : iterable) {
                Pair pair = new Pair(T.T(), -1);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            aVar = bVar.f(linkedHashMap, CollectionsKt__CollectionsKt.F());
        }
        flatMapCompletable.l(aVar).R(new k(new DpiQosCreateViewModel$initClientsPriority$5(this))).M(new l(this)).O(new m(new DpiQosCreateViewModel$initClientsPriority$7(this))).J0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
        if ((r6.getId().length() == 0) != false) goto L_0x0037;
     */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x005c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean v0() {
        /*
            r9 = this;
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r0 = r9.f38695g
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x000b:
            boolean r2 = r0.hasNext()
            java.lang.String r3 = "custom"
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x003d
            java.lang.Object r2 = r0.next()
            r6 = r2
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r6 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r6
            java.lang.String r7 = r6.getSceneMode()
            boolean r3 = kotlin.jvm.internal.f0.g(r7, r3)
            if (r3 == 0) goto L_0x0036
            java.lang.String r3 = r6.getId()
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0032
            r3 = r4
            goto L_0x0033
        L_0x0032:
            r3 = r5
        L_0x0033:
            if (r3 == 0) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            r4 = r5
        L_0x0037:
            if (r4 == 0) goto L_0x000b
            r1.add(r2)
            goto L_0x000b
        L_0x003d:
            int r0 = r1.size()
            k6.a r1 = r9.p()
            com.tplink.apps.data.qos.dpi.model.b r1 = r1.g()
            if (r1 == 0) goto L_0x0093
            java.util.List r1 = r1.a()
            if (r1 == 0) goto L_0x0093
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x005c:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x008e
            java.lang.Object r6 = r1.next()
            r7 = r6
            com.tplink.apps.data.qos.dpi.model.c r7 = (com.tplink.apps.data.qos.dpi.model.c) r7
            java.lang.String r8 = r7.y()
            boolean r8 = kotlin.jvm.internal.f0.g(r8, r3)
            if (r8 == 0) goto L_0x0087
            java.lang.String r7 = r7.x()
            if (r7 == 0) goto L_0x0082
            int r7 = r7.length()
            if (r7 != 0) goto L_0x0080
            goto L_0x0082
        L_0x0080:
            r7 = r5
            goto L_0x0083
        L_0x0082:
            r7 = r4
        L_0x0083:
            if (r7 != 0) goto L_0x0087
            r7 = r4
            goto L_0x0088
        L_0x0087:
            r7 = r5
        L_0x0088:
            if (r7 == 0) goto L_0x005c
            r2.add(r6)
            goto L_0x005c
        L_0x008e:
            int r1 = r2.size()
            goto L_0x0094
        L_0x0093:
            r1 = r5
        L_0x0094:
            int r0 = r0 + r1
            k6.a r1 = r9.p()
            int r1 = r1.t()
            if (r0 < r1) goto L_0x00a0
            goto L_0x00a1
        L_0x00a0:
            r4 = r5
        L_0x00a1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel.v0():boolean");
    }

    public final void w0() {
        if (kotlin.jvm.internal.f0.g(((SceneModeAdapterInfo) CollectionsKt___CollectionsKt.k3(this.f38695g)).getSceneMode(), "custom")) {
            Object unused = z.L0(this.f38695g);
        }
    }

    public final void x0(boolean z10) {
        this.f38707s.n(Boolean.valueOf(z10));
    }

    public final void y0(@Nullable String str) {
        this.f38705q.n(str);
    }

    public final void z0(@Nullable @DrawableRes Integer num) {
        this.f38703o.q(num);
    }
}
