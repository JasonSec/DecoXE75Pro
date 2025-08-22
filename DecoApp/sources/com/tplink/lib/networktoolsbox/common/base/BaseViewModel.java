package com.tplink.lib.networktoolsbox.common.base;

import android.app.Application;
import android.content.Context;
import android.location.LocationManager;
import androidx.annotation.ArrayRes;
import androidx.annotation.ColorRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.b;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.base.util.c0;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.c;
import com.tplink.lib.networktoolsbox.common.utils.d;
import com.tplink.libtputility.platform.PlatformUtils;
import gm.l;
import gm.q;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002MNB\u0017\u0012\u0006\u0010J\u001a\u00020$\u0012\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bK\u0010LJV\u0010\r\u001a\u00020\t\"\u0004\b\u0000\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042-\u0010\f\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006¢\u0006\u0002\b\u000bH@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJÕ\u0001\u0010\u0014\u001a\u00020\t\"\u0004\b\u0000\u0010\u00032-\u0010\u0010\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000f¢\u0006\u0002\b\u000b23\u0010\f\u001a/\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006¢\u0006\u0002\b\u000b2-\u0010\u0012\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006¢\u0006\u0002\b\u000b2'\u0010\u0013\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000f¢\u0006\u0002\b\u000bH@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015Jo\u0010\u0017\u001a\u00020\t\"\u0004\b\u0000\u0010\u00032-\u0010\u0010\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000f¢\u0006\u0002\b\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u00162\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0001\u0010\u001c\u001a\u00020\t\"\u0004\b\u0000\u0010\u00032-\u0010\u0010\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000f¢\u0006\u0002\b\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u00162\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u00162\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0001\u0010\u001e\u001a\u00020\t\"\u0004\b\u0000\u0010\u00032-\u0010\u0010\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000f¢\u0006\u0002\b\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\t0\u00162\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u00162\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ\u000e\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fJ\u000e\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0011J\u0006\u0010%\u001a\u00020$J\u0010\u0010)\u001a\u00020(2\b\b\u0001\u0010'\u001a\u00020&J\u0018\u0010)\u001a\u00020(2\b\b\u0001\u0010'\u001a\u00020&2\u0006\u0010*\u001a\u00020(J\u0018\u0010+\u001a\u00020(2\b\b\u0001\u0010'\u001a\u00020&2\u0006\u0010*\u001a\u00020(J\u000e\u0010.\u001a\u00020(2\u0006\u0010-\u001a\u00020,J\u000e\u0010/\u001a\u00020(2\u0006\u0010-\u001a\u00020,J\u0018\u0010)\u001a\u00020(2\b\b\u0001\u0010'\u001a\u00020&2\u0006\u00100\u001a\u00020&J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020(012\b\b\u0001\u0010'\u001a\u00020&¢\u0006\u0004\b2\u00103J\u0010\u00105\u001a\u00020&2\b\b\u0001\u00104\u001a\u00020&J\u000e\u00108\u001a\u00020\u001a2\u0006\u00107\u001a\u000206J\u0010\u00109\u001a\u00020\u001a2\b\u00107\u001a\u0004\u0018\u000106J\u0006\u0010:\u001a\u00020\u001aJ\b\u0010;\u001a\u00020\tH\u0004J\b\u0010<\u001a\u00020\tH\u0004R\"\u0010>\u001a\u00020=8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001f\u0010I\u001a\u00060DR\u00020\u00008FX\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\u0002\u0004\n\u0002\b\u0019¨\u0006O"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Landroidx/lifecycle/b;", "Lorg/koin/core/a;", "T", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "response", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/c;", "Lkotlin/d1;", "", "Lkotlin/ExtensionFunctionType;", "success", "executeResponse", "(Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;Lgm/q;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlin/Function2;", "block", "Lcom/tplink/lib/networktoolsbox/common/utils/TpToolsErrMsg;", "error", "complete", "handleException", "(Lgm/p;Lgm/q;Lgm/q;Lgm/p;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlin/Function1;", "launchBackground", "(Lgm/p;Lgm/l;Lgm/l;)V", "Lkotlin/Function0;", "", "isShowDialog", "launchOnlyResult", "(Lgm/p;Lgm/l;Lgm/l;Lgm/a;Z)V", "launchAnyResult", "", "e", "detachError", "tpToolsErrMsg", "handleSdnControllerError", "Landroid/app/Application;", "getApp", "", "id", "", "getString", "str", "getFormatString", "", "time", "getDataTimeString", "getSimpleDateTimeString", "d", "", "getStringArray", "(I)[Ljava/lang/String;", "color", "getColor", "Landroid/content/Context;", "context", "locationPermissionGranted", "isLocationEnable", "wiFiConnected", "loading", "stopLoading", "Landroidx/lifecycle/m0;", "mStateHandle", "Landroidx/lifecycle/m0;", "getMStateHandle", "()Landroidx/lifecycle/m0;", "setMStateHandle", "(Landroidx/lifecycle/m0;)V", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel$UIChange;", "uiEvent$delegate", "Lkotlin/p;", "getUiEvent", "()Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel$UIChange;", "uiEvent", "application", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "a", "UIChange", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public class BaseViewModel extends b implements org.koin.core.a {
    @NotNull
    private m0 mStateHandle;
    @NotNull
    private final p uiEvent$delegate = r.a(new BaseViewModel$uiEvent$2(this));

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012R'\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028FX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR'\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u00028FX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\bR'\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00028FX\u0002¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\r\u0010\bR'\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00028FX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000f\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel$UIChange;", "", "Landroidx/lifecycle/f0;", "Lcom/tplink/lib/networktoolsbox/common/utils/c;", "Lcom/tplink/lib/networktoolsbox/common/utils/TpToolsErrMsg;", "a", "Lkotlin/p;", "b", "()Landroidx/lifecycle/f0;", "showDialog", "", "loading", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel$a;", "c", "snackBarEvent", "d", "toastEvent", "<init>", "(Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public final class UIChange {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final p f53937a = r.a(BaseViewModel$UIChange$showDialog$2.f53943a);
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final p f53938b = r.a(BaseViewModel$UIChange$loading$2.f53942a);
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final p f53939c = r.a(BaseViewModel$UIChange$snackBarEvent$2.f53944a);
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final p f53940d = r.a(BaseViewModel$UIChange$toastEvent$2.f53945a);

        public UIChange() {
        }

        @NotNull
        public final f0<c<Boolean>> a() {
            return (f0) this.f53938b.getValue();
        }

        @NotNull
        public final f0<c<TpToolsErrMsg>> b() {
            return (f0) this.f53937a.getValue();
        }

        @NotNull
        public final f0<c<a>> c() {
            return (f0) this.f53939c.getValue();
        }

        @NotNull
        public final f0<c<a>> d() {
            return (f0) this.f53940d.getValue();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J3\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel$a;", "", "", "a", "b", "Lkotlin/Function0;", "Lkotlin/d1;", "c", "content", "actionStr", "action", "d", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "g", "Lgm/a;", "f", "()Lgm/a;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lgm/a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final String f53946a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f53947b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final gm.a<d1> f53948c;

        public a() {
            this((String) null, (String) null, (gm.a) null, 7, (u) null);
        }

        public a(@Nullable String str, @Nullable String str2, @Nullable gm.a<d1> aVar) {
            this.f53946a = str;
            this.f53947b = str2;
            this.f53948c = aVar;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(String str, String str2, gm.a aVar, int i10, u uVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : aVar);
        }

        public static /* synthetic */ a e(a aVar, String str, String str2, gm.a<d1> aVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f53946a;
            }
            if ((i10 & 2) != 0) {
                str2 = aVar.f53947b;
            }
            if ((i10 & 4) != 0) {
                aVar2 = aVar.f53948c;
            }
            return aVar.d(str, str2, aVar2);
        }

        @Nullable
        public final String a() {
            return this.f53946a;
        }

        @Nullable
        public final String b() {
            return this.f53947b;
        }

        @Nullable
        public final gm.a<d1> c() {
            return this.f53948c;
        }

        @NotNull
        public final a d(@Nullable String str, @Nullable String str2, @Nullable gm.a<d1> aVar) {
            return new a(str, str2, aVar);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.f0.g(this.f53946a, aVar.f53946a) && kotlin.jvm.internal.f0.g(this.f53947b, aVar.f53947b) && kotlin.jvm.internal.f0.g(this.f53948c, aVar.f53948c);
        }

        @Nullable
        public final gm.a<d1> f() {
            return this.f53948c;
        }

        @Nullable
        public final String g() {
            return this.f53947b;
        }

        @Nullable
        public final String h() {
            return this.f53946a;
        }

        public int hashCode() {
            String str = this.f53946a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f53947b;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            gm.a<d1> aVar = this.f53948c;
            if (aVar != null) {
                i10 = aVar.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "ToastItem(content=" + this.f53946a + ", actionStr=" + this.f53947b + ", action=" + this.f53948c + ')';
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "mStateHandle");
        this.mStateHandle = m0Var;
    }

    /* access modifiers changed from: private */
    public final <T> Object executeResponse(GeneralResponse<T> generalResponse, q<? super CoroutineScope, ? super T, ? super kotlin.coroutines.c<? super d1>, ? extends Object> qVar, kotlin.coroutines.c<? super d1> cVar) {
        return CoroutineScopeKt.coroutineScope(new BaseViewModel$executeResponse$2(generalResponse, this, qVar, (kotlin.coroutines.c<? super BaseViewModel$executeResponse$2>) null), cVar);
    }

    /* access modifiers changed from: private */
    public final <T> Object handleException(gm.p<? super CoroutineScope, ? super kotlin.coroutines.c<? super GeneralResponse<T>>, ? extends Object> pVar, q<? super CoroutineScope, ? super GeneralResponse<T>, ? super kotlin.coroutines.c<? super d1>, ? extends Object> qVar, q<? super CoroutineScope, ? super TpToolsErrMsg, ? super kotlin.coroutines.c<? super d1>, ? extends Object> qVar2, gm.p<? super CoroutineScope, ? super kotlin.coroutines.c<? super d1>, ? extends Object> pVar2, kotlin.coroutines.c<? super d1> cVar) {
        Object coroutineScope = CoroutineScopeKt.coroutineScope(new BaseViewModel$handleException$2(qVar, pVar, qVar2, this, pVar2, (kotlin.coroutines.c<? super BaseViewModel$handleException$2>) null), cVar);
        return coroutineScope == b.h() ? coroutineScope : d1.f92397a;
    }

    public static /* synthetic */ void launchAnyResult$default(BaseViewModel baseViewModel, gm.p pVar, l lVar, l lVar2, gm.a aVar, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                lVar2 = new BaseViewModel$launchAnyResult$1(baseViewModel);
            }
            l lVar3 = lVar2;
            if ((i10 & 8) != 0) {
                aVar = BaseViewModel$launchAnyResult$2.f53949a;
            }
            gm.a aVar2 = aVar;
            if ((i10 & 16) != 0) {
                z10 = true;
            }
            baseViewModel.launchAnyResult(pVar, lVar, lVar3, aVar2, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchAnyResult");
    }

    public static /* synthetic */ void launchBackground$default(BaseViewModel baseViewModel, gm.p pVar, l lVar, l lVar2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                lVar2 = new BaseViewModel$launchBackground$1(baseViewModel);
            }
            baseViewModel.launchBackground(pVar, lVar, lVar2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchBackground");
    }

    public static /* synthetic */ void launchOnlyResult$default(BaseViewModel baseViewModel, gm.p pVar, l lVar, l lVar2, gm.a aVar, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                lVar2 = new BaseViewModel$launchOnlyResult$1(baseViewModel);
            }
            l lVar3 = lVar2;
            if ((i10 & 8) != 0) {
                aVar = BaseViewModel$launchOnlyResult$2.f53951a;
            }
            gm.a aVar2 = aVar;
            if ((i10 & 16) != 0) {
                z10 = true;
            }
            baseViewModel.launchOnlyResult(pVar, lVar, lVar3, aVar2, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchOnlyResult");
    }

    @NotNull
    public final TpToolsErrMsg detachError(@NotNull Throwable th2) {
        kotlin.jvm.internal.f0.p(th2, "e");
        if (th2 instanceof TpToolsErrMsg) {
            return (TpToolsErrMsg) th2;
        }
        td.a.g("hxw", "error " + th2);
        TpToolsErrMsg.a aVar = TpToolsErrMsg.Companion;
        Application application = getApplication();
        kotlin.jvm.internal.f0.o(application, "getApplication()");
        return TpToolsErrMsg.a.b(aVar, application, d.f54053a.a(th2), (gm.a) null, (gm.a) null, 12, (Object) null);
    }

    @NotNull
    public final Application getApp() {
        Application application = getApplication();
        kotlin.jvm.internal.f0.o(application, "getApplication()");
        return application;
    }

    public final int getColor(@ColorRes int i10) {
        return getApp().getResources().getColor(i10);
    }

    @NotNull
    public final String getDataTimeString(long j10) {
        String h10 = c0.h((Context) getKoin().y().t(n0.d(Context.class), (up.a) null, (gm.a<tp.a>) null), Long.valueOf(j10));
        kotlin.jvm.internal.f0.o(h10, "longToDateMs(context,this)");
        return h10;
    }

    @NotNull
    public final String getFormatString(@StringRes int i10, @NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "str");
        String format = String.format(getString(i10), Arrays.copyOf(new Object[]{str}, 1));
        kotlin.jvm.internal.f0.o(format, "format(this, *args)");
        return format;
    }

    @NotNull
    public Koin getKoin() {
        return a.C0728a.a(this);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final m0 getMStateHandle() {
        return this.mStateHandle;
    }

    @NotNull
    public final String getSimpleDateTimeString(long j10) {
        String i10 = c0.i((Context) getKoin().y().t(n0.d(Context.class), (up.a) null, (gm.a<tp.a>) null), Long.valueOf(j10));
        kotlin.jvm.internal.f0.o(i10, "longToSimpleDateMs(context,this)");
        return i10;
    }

    @NotNull
    public final String getString(@StringRes int i10) {
        String string = getApp().getString(i10);
        kotlin.jvm.internal.f0.o(string, "getApp().getString(id)");
        return string;
    }

    @NotNull
    public final String getString(@StringRes int i10, int i11) {
        String string = getApp().getString(i10, new Object[]{Integer.valueOf(i11)});
        kotlin.jvm.internal.f0.o(string, "getApp().getString(id, d)");
        return string;
    }

    @NotNull
    public final String getString(@StringRes int i10, @NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "str");
        String string = getApp().getString(i10, new Object[]{str});
        kotlin.jvm.internal.f0.o(string, "getApp().getString(id, str)");
        return string;
    }

    @NotNull
    public final String[] getStringArray(@ArrayRes int i10) {
        String[] stringArray = getApp().getResources().getStringArray(i10);
        kotlin.jvm.internal.f0.o(stringArray, "getApp().resources.getStringArray(id)");
        return stringArray;
    }

    @NotNull
    public final UIChange getUiEvent() {
        return (UIChange) this.uiEvent$delegate.getValue();
    }

    public final void handleSdnControllerError(@NotNull TpToolsErrMsg tpToolsErrMsg) {
        kotlin.jvm.internal.f0.p(tpToolsErrMsg, "tpToolsErrMsg");
        getUiEvent().b().n(new c(tpToolsErrMsg));
    }

    public final boolean isLocationEnable(@Nullable Context context) {
        if (context == null) {
            return false;
        }
        Object systemService = context.getSystemService("location");
        kotlin.jvm.internal.f0.n(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    public final <T> void launchAnyResult(@NotNull gm.p<? super CoroutineScope, ? super kotlin.coroutines.c<? super GeneralResponse<T>>, ? extends Object> pVar, @NotNull l<? super T, d1> lVar, @NotNull l<? super TpToolsErrMsg, d1> lVar2, @NotNull gm.a<d1> aVar, boolean z10) {
        kotlin.jvm.internal.f0.p(pVar, "block");
        kotlin.jvm.internal.f0.p(lVar, "success");
        kotlin.jvm.internal.f0.p(lVar2, "error");
        kotlin.jvm.internal.f0.p(aVar, "complete");
        if (z10) {
            getUiEvent().a().n(new c(Boolean.TRUE));
        }
        CoroutineLaunchExtensionKt.l(v0.a(this), new BaseViewModel$launchAnyResult$3(this, pVar, lVar, lVar2, aVar, (kotlin.coroutines.c<? super BaseViewModel$launchAnyResult$3>) null), new BaseViewModel$launchAnyResult$4(lVar2, this));
    }

    public final <T> void launchBackground(@NotNull gm.p<? super CoroutineScope, ? super kotlin.coroutines.c<? super GeneralResponse<T>>, ? extends Object> pVar, @NotNull l<? super T, d1> lVar, @NotNull l<? super TpToolsErrMsg, d1> lVar2) {
        kotlin.jvm.internal.f0.p(pVar, "block");
        kotlin.jvm.internal.f0.p(lVar, "success");
        kotlin.jvm.internal.f0.p(lVar2, "error");
        launchOnlyResult(pVar, lVar, lVar2, BaseViewModel$launchBackground$2.f53950a, false);
    }

    public final <T> void launchOnlyResult(@NotNull gm.p<? super CoroutineScope, ? super kotlin.coroutines.c<? super GeneralResponse<T>>, ? extends Object> pVar, @NotNull l<? super T, d1> lVar, @NotNull l<? super TpToolsErrMsg, d1> lVar2, @NotNull gm.a<d1> aVar, boolean z10) {
        kotlin.jvm.internal.f0.p(pVar, "block");
        kotlin.jvm.internal.f0.p(lVar, "success");
        kotlin.jvm.internal.f0.p(lVar2, "error");
        kotlin.jvm.internal.f0.p(aVar, "complete");
        if (z10) {
            getUiEvent().a().n(new c(Boolean.TRUE));
        }
        CoroutineLaunchExtensionKt.l(v0.a(this), new BaseViewModel$launchOnlyResult$3(this, pVar, lVar, lVar2, aVar, (kotlin.coroutines.c<? super BaseViewModel$launchOnlyResult$3>) null), new BaseViewModel$launchOnlyResult$4(lVar2, this));
    }

    /* access modifiers changed from: protected */
    public final void loading() {
        getUiEvent().a().n(new c(Boolean.TRUE));
    }

    public final boolean locationPermissionGranted(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        return isLocationEnable(context) && (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0);
    }

    /* access modifiers changed from: protected */
    public final void setMStateHandle(@NotNull m0 m0Var) {
        kotlin.jvm.internal.f0.p(m0Var, "<set-?>");
        this.mStateHandle = m0Var;
    }

    /* access modifiers changed from: protected */
    public final void stopLoading() {
        getUiEvent().a().n(new c(Boolean.FALSE));
    }

    public final boolean wiFiConnected() {
        return PlatformUtils.x(getApplication()) && PlatformUtils.v(getApplication());
    }
}
