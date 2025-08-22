package com.tplink.apps.feature.security.norton.viewmodel;

import android.content.Context;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.security.norton.model.k;
import com.tplink.apps.data.security.norton.model.l;
import com.tplink.apps.data.security.norton.repository.g;
import com.tplink.apps.feature.security.norton.bean.ListType;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.schedulers.b;
import java.util.ArrayList;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p8.f;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001KB\u0019\b\u0007\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u00101\u001a\u00020.¢\u0006\u0004\bH\u0010IJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u001f\u0010\u0012\u001a\u0004\u0018\u00010\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u0004\u0018\u00010\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0014\u0010\u001d\u001a\u00020\u001c*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001fJ\u0006\u0010!\u001a\u00020\u0004J\u0006\u0010\"\u001a\u00020\rJ\u0016\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010'\u001a\u00020&J\u000e\u0010(\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\rJ\u0006\u0010)\u001a\u00020\u0004J\u000e\u0010*\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\rJ.\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u001c0+j\b\u0012\u0004\u0012\u00020\u001c`,2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00020+j\b\u0012\u0004\u0012\u00020\u0002`,R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\r0\u001f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R$\u0010=\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f8\u0006¢\u0006\f\n\u0004\b>\u00103\u001a\u0004\b?\u00105R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0\u001f8\u0006¢\u0006\f\n\u0004\bA\u00103\u001a\u0004\bB\u00105R\u001c\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u00103¨\u0006L"}, d2 = {"Lcom/tplink/apps/feature/security/norton/viewmodel/PublicIpLookupViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lcom/tplink/apps/data/security/norton/model/l;", "publicIpLookupResults", "Lkotlin/d1;", "q", "Lcom/tplink/apps/data/security/norton/model/k;", "history", "R", "", "addr", "", "P", "", "text", "V", "", "elements", "s", "([Ljava/lang/String;)[B", "u", "t", "r", "Landroid/content/Context;", "context", "Q", "Lcom/tplink/apps/feature/security/norton/bean/ListType;", "positon", "Lp8/f;", "w", "K", "Landroidx/lifecycle/f0;", "G", "B", "E", "ip", "H", "z", "", "N", "y", "v", "O", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "x", "Lcom/tplink/apps/data/security/norton/repository/g;", "c", "Lcom/tplink/apps/data/security/norton/repository/g;", "publicIpLookupRepository", "d", "Landroidx/lifecycle/f0;", "getEditTextIp", "()Landroidx/lifecycle/f0;", "editTextIp", "e", "Ljava/lang/String;", "A", "()Ljava/lang/String;", "U", "(Ljava/lang/String;)V", "currentIp", "f", "getResult", "result", "g", "F", "errorCode", "h", "historyData", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/security/norton/repository/g;)V", "i", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class PublicIpLookupViewModel extends BaseSavedStateViewModel {
    private static final int A = 31;
    private static final int B = 192;
    private static final int C = 168;
    private static final long D = 16777215;
    private static final long E = 65535;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f39950i = new a((u) null);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final String f39951j = "00:00:00:00:00:00";

    /* renamed from: k  reason: collision with root package name */
    public static final int f39952k = 255;

    /* renamed from: l  reason: collision with root package name */
    public static final int f39953l = -23103;

    /* renamed from: m  reason: collision with root package name */
    private static final long f39954m = 4294967295L;

    /* renamed from: n  reason: collision with root package name */
    private static final long f39955n = 255;

    /* renamed from: o  reason: collision with root package name */
    private static final long f39956o = 65535;

    /* renamed from: p  reason: collision with root package name */
    private static final long f39957p = 16777215;

    /* renamed from: q  reason: collision with root package name */
    private static final int f39958q = 1;

    /* renamed from: r  reason: collision with root package name */
    private static final int f39959r = 2;

    /* renamed from: s  reason: collision with root package name */
    private static final int f39960s = 3;

    /* renamed from: t  reason: collision with root package name */
    private static final int f39961t = 4;

    /* renamed from: u  reason: collision with root package name */
    private static final int f39962u = 8;

    /* renamed from: v  reason: collision with root package name */
    private static final int f39963v = 16;

    /* renamed from: w  reason: collision with root package name */
    private static final int f39964w = 24;

    /* renamed from: x  reason: collision with root package name */
    private static final int f39965x = 10;

    /* renamed from: y  reason: collision with root package name */
    private static final int f39966y = 172;

    /* renamed from: z  reason: collision with root package name */
    private static final int f39967z = 16;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final g f39968c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final f0<String> f39969d = new f0<>();
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f39970e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final f0<l> f39971f = new f0<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final f0<String> f39972g = new f0<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final f0<k> f39973h = new f0<>();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0015\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/security/norton/viewmodel/PublicIpLookupViewModel$a;", "", "", "MAX_ADDRESS_NUM", "I", "", "MAX_IPV4_BYTE_VALUE", "J", "MAX_NUM_OF_DECIMAL", "", "NONE_BSSID", "Ljava/lang/String;", "NUM_1", "NUM_16", "NUM_2", "NUM_24", "NUM_3", "NUM_4", "NUM_8", "NUM_FFFFFFL", "NUM_FFFFL", "NUM_FFL", "RESERVED_IP_CLOUD_ERROR", "SECTION_1", "SECTION_2", "SECTION_3", "SECTION_4", "SECTION_5", "SECTION_6", "SIXTEEN_POSITION_ONE_OF_BINARY", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public PublicIpLookupViewModel(@NotNull m0 m0Var, @NotNull g gVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(gVar, "publicIpLookupRepository");
        this.f39968c = gVar;
    }

    /* access modifiers changed from: private */
    public static final void C(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void D(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean P(byte[] r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            if (r7 == 0) goto L_0x000e
            int r2 = r7.length
            if (r2 != 0) goto L_0x0009
            r2 = r0
            goto L_0x000a
        L_0x0009:
            r2 = r1
        L_0x000a:
            if (r2 != r0) goto L_0x000e
            r2 = r0
            goto L_0x000f
        L_0x000e:
            r2 = r1
        L_0x000f:
            if (r2 != 0) goto L_0x0091
            if (r7 == 0) goto L_0x0015
            int r2 = r7.length
            goto L_0x0016
        L_0x0015:
            r2 = r1
        L_0x0016:
            r3 = 2
            if (r2 >= r3) goto L_0x001b
            goto L_0x0091
        L_0x001b:
            r2 = 0
            if (r7 == 0) goto L_0x0025
            byte r3 = r7[r1]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            goto L_0x0026
        L_0x0025:
            r3 = r2
        L_0x0026:
            if (r7 == 0) goto L_0x002e
            byte r7 = r7[r0]
            java.lang.Byte r2 = java.lang.Byte.valueOf(r7)
        L_0x002e:
            if (r3 == 0) goto L_0x003a
            byte r7 = r3.byteValue()
            r4 = 10
            if (r7 != r4) goto L_0x003a
            r7 = r0
            goto L_0x003b
        L_0x003a:
            r7 = r1
        L_0x003b:
            if (r7 == 0) goto L_0x003e
            goto L_0x0091
        L_0x003e:
            if (r3 == 0) goto L_0x004a
            byte r7 = r3.byteValue()
            r4 = -84
            if (r7 != r4) goto L_0x004a
            r7 = r0
            goto L_0x004b
        L_0x004a:
            r7 = r1
        L_0x004b:
            r4 = -88
            if (r7 == 0) goto L_0x0073
            if (r2 == 0) goto L_0x0065
            kotlin.ranges.l r7 = new kotlin.ranges.l
            r3 = 16
            r5 = 31
            r7.<init>(r3, r5)
            byte r3 = r2.byteValue()
            boolean r7 = kotlin.ranges.u.H0(r7, r3)
            if (r7 == 0) goto L_0x0065
            return r0
        L_0x0065:
            if (r2 == 0) goto L_0x006f
            byte r7 = r2.byteValue()
            if (r7 != r4) goto L_0x006f
            r7 = r0
            goto L_0x0070
        L_0x006f:
            r7 = r1
        L_0x0070:
            if (r7 == 0) goto L_0x0090
            return r0
        L_0x0073:
            if (r3 == 0) goto L_0x007f
            byte r7 = r3.byteValue()
            r3 = -64
            if (r7 != r3) goto L_0x007f
            r7 = r0
            goto L_0x0080
        L_0x007f:
            r7 = r1
        L_0x0080:
            if (r7 == 0) goto L_0x0090
            if (r2 == 0) goto L_0x008c
            byte r7 = r2.byteValue()
            if (r7 != r4) goto L_0x008c
            r7 = r0
            goto L_0x008d
        L_0x008c:
            r7 = r1
        L_0x008d:
            if (r7 == 0) goto L_0x0090
            return r0
        L_0x0090:
            r0 = r1
        L_0x0091:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.viewmodel.PublicIpLookupViewModel.P(byte[]):boolean");
    }

    private final boolean Q(Context context) {
        return PlatformUtils.v(context);
    }

    private final void R(k kVar) {
        this.f39968c.e(kVar).N0(b.d()).L0(new k0(this, kVar), new l0(PublicIpLookupViewModel$saveHistory$2.f39974a));
    }

    /* access modifiers changed from: private */
    public static final void S(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T(PublicIpLookupViewModel publicIpLookupViewModel, k kVar) {
        kotlin.jvm.internal.f0.p(publicIpLookupViewModel, "this$0");
        kotlin.jvm.internal.f0.p(kVar, "$history");
        publicIpLookupViewModel.G().n(kVar);
    }

    private final byte[] V(String str) {
        if (str.length() == 0) {
            return null;
        }
        Object[] array = new Regex("\\.").split(str, 0).toArray(new String[0]);
        kotlin.jvm.internal.f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        try {
            int length = strArr.length;
            if (length == 1) {
                return s(strArr);
            }
            if (length == 2) {
                return u(strArr);
            }
            if (length == 3) {
                return t(strArr);
            }
            if (length != 4) {
                return null;
            }
            return r(strArr);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0093  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(com.tplink.apps.data.security.norton.model.l r7) {
        /*
            r6 = this;
            androidx.lifecycle.f0 r0 = r6.G()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.data.security.norton.model.k r0 = (com.tplink.apps.data.security.norton.model.k) r0
            if (r0 == 0) goto L_0x0012
            java.util.ArrayList r0 = r0.d()
            if (r0 != 0) goto L_0x0017
        L_0x0012:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0017:
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto L_0x0020
        L_0x001e:
            r1 = r2
            goto L_0x003f
        L_0x0020:
            java.util.Iterator r1 = r0.iterator()
        L_0x0024:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x001e
            java.lang.Object r3 = r1.next()
            com.tplink.apps.data.security.norton.model.l r3 = (com.tplink.apps.data.security.norton.model.l) r3
            java.lang.String r3 = r3.f()
            java.lang.String r4 = r7.f()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x0024
            r1 = 1
        L_0x003f:
            if (r1 == 0) goto L_0x006b
            java.util.Iterator r1 = r0.iterator()
        L_0x0045:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0061
            java.lang.Object r3 = r1.next()
            r4 = r3
            com.tplink.apps.data.security.norton.model.l r4 = (com.tplink.apps.data.security.norton.model.l) r4
            java.lang.String r4 = r4.f()
            java.lang.String r5 = r7.f()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r4 == 0) goto L_0x0045
            goto L_0x0062
        L_0x0061:
            r3 = 0
        L_0x0062:
            com.tplink.apps.data.security.norton.model.l r3 = (com.tplink.apps.data.security.norton.model.l) r3
            java.util.Collection r1 = kotlin.jvm.internal.t0.a(r0)
            r1.remove(r3)
        L_0x006b:
            r0.add(r2, r7)
            int r7 = r0.size()
            int r1 = r6.N()
            if (r7 <= r1) goto L_0x0093
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r1 = r6.N()
            java.util.List r0 = r0.subList(r2, r1)
            java.util.Collection r0 = (java.util.Collection) r0
            r7.addAll(r0)
            com.tplink.apps.data.security.norton.model.k r0 = new com.tplink.apps.data.security.norton.model.k
            r0.<init>(r7)
            r6.R(r0)
            goto L_0x009b
        L_0x0093:
            com.tplink.apps.data.security.norton.model.k r7 = new com.tplink.apps.data.security.norton.model.k
            r7.<init>(r0)
            r6.R(r7)
        L_0x009b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.viewmodel.PublicIpLookupViewModel.q(com.tplink.apps.data.security.norton.model.l):void");
    }

    private final byte[] r(String[] strArr) {
        byte[] bArr = new byte[4];
        for (int i10 = 0; i10 < 4; i10++) {
            long parseInt = (long) Integer.parseInt(strArr[i10]);
            if (parseInt < 0 || parseInt > f39955n) {
                return null;
            }
            bArr[i10] = (byte) ((int) (parseInt & f39955n));
        }
        return bArr;
    }

    private final byte[] s(String[] strArr) {
        byte[] bArr = new byte[4];
        long parseLong = Long.parseLong(strArr[0]);
        if (parseLong < 0 || parseLong > 4294967295L) {
            return null;
        }
        bArr[0] = (byte) ((int) ((parseLong >> 24) & f39955n));
        bArr[1] = (byte) ((int) (((16777215 & parseLong) >> 16) & f39955n));
        bArr[2] = (byte) ((int) (((65535 & parseLong) >> 8) & f39955n));
        bArr[3] = (byte) ((int) (parseLong & f39955n));
        return bArr;
    }

    private final byte[] t(String[] strArr) {
        byte[] bArr = new byte[4];
        for (int i10 = 0; i10 < 2; i10++) {
            long parseInt = (long) Integer.parseInt(strArr[i10]);
            if (parseInt < 0 || parseInt > f39955n) {
                return null;
            }
            bArr[i10] = (byte) ((int) (parseInt & f39955n));
        }
        long parseInt2 = (long) Integer.parseInt(strArr[2]);
        if (parseInt2 < 0 || parseInt2 > 65535) {
            return null;
        }
        bArr[2] = (byte) ((int) ((parseInt2 >> 8) & f39955n));
        bArr[3] = (byte) ((int) (parseInt2 & f39955n));
        return bArr;
    }

    private final byte[] u(String[] strArr) {
        byte[] bArr = new byte[4];
        long parseInt = (long) Integer.parseInt(strArr[0]);
        if (parseInt >= 0 && parseInt <= f39955n) {
            bArr[0] = (byte) ((int) (parseInt & f39955n));
            long parseInt2 = (long) Integer.parseInt(strArr[1]);
            if (parseInt2 >= 0 && parseInt2 <= 16777215) {
                bArr[1] = (byte) ((int) ((parseInt2 >> 16) & f39955n));
                bArr[2] = (byte) ((int) (((65535 & parseInt2) >> 8) & f39955n));
                bArr[3] = (byte) ((int) (parseInt2 & f39955n));
                return bArr;
            }
        }
        return null;
    }

    private final f w(l lVar, ListType listType) {
        return new f(lVar.f(), lVar.h(), lVar.g(), listType);
    }

    @Nullable
    public final String A() {
        return this.f39970e;
    }

    public final void B() {
        this.f39968c.f().subscribe(new i0(new PublicIpLookupViewModel$getCurrentIp$1(this)), new j0(new PublicIpLookupViewModel$getCurrentIp$2(this)));
    }

    @NotNull
    public final String E() {
        String str = this.f39970e;
        return str == null ? "" : str;
    }

    @NotNull
    public final f0<String> F() {
        return this.f39972g;
    }

    @NotNull
    public final f0<k> G() {
        return this.f39973h;
    }

    public final void H(@NotNull String str, @NotNull Context context) {
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        kotlin.jvm.internal.f0.p(context, "context");
        if (str.length() == 0) {
            this.f39972g.n(context.getString(c.g.mp_hs_security_norton_not_connect_to_internet));
        } else {
            this.f39968c.d(str).subscribe(new g0(new PublicIpLookupViewModel$getIPLocation$1(str, "--", this)), new h0(new PublicIpLookupViewModel$getIPLocation$2(this, context, str)));
        }
    }

    public final void K() {
        this.f39968c.c().subscribeOn(b.d()).subscribe(new e0(new PublicIpLookupViewModel$getLookUpHistoryList$1(this)), new f0(new PublicIpLookupViewModel$getLookUpHistoryList$2(this)));
    }

    public final int N() {
        return this.f39968c.a();
    }

    public final boolean O(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return P(V(str)) || kotlin.jvm.internal.f0.g("127.0.0.1", str);
    }

    public final void U(@Nullable String str) {
        this.f39970e = str;
    }

    @NotNull
    public final f0<String> getEditTextIp() {
        return this.f39969d;
    }

    @NotNull
    public final f0<l> getResult() {
        return this.f39971f;
    }

    public final void v() {
        R(new k(new ArrayList()));
    }

    @NotNull
    public final ArrayList<f> x(@NotNull ArrayList<l> arrayList) {
        l lVar;
        ListType listType;
        kotlin.jvm.internal.f0.p(arrayList, "publicIpLookupResults");
        ArrayList<f> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (arrayList.size() == 1) {
                l lVar2 = arrayList.get(i10);
                kotlin.jvm.internal.f0.o(lVar2, "publicIpLookupResults[i]");
                lVar = lVar2;
                listType = ListType.ONLY;
            } else if (i10 == 0) {
                l lVar3 = arrayList.get(i10);
                kotlin.jvm.internal.f0.o(lVar3, "publicIpLookupResults[i]");
                lVar = lVar3;
                listType = ListType.TOP;
            } else if (i10 == arrayList.size() - 1) {
                l lVar4 = arrayList.get(i10);
                kotlin.jvm.internal.f0.o(lVar4, "publicIpLookupResults[i]");
                lVar = lVar4;
                listType = ListType.BOTTOM;
            } else {
                l lVar5 = arrayList.get(i10);
                kotlin.jvm.internal.f0.o(lVar5, "publicIpLookupResults[i]");
                lVar = lVar5;
                listType = ListType.MIDDLE;
            }
            arrayList2.add(w(lVar, listType));
        }
        return arrayList2;
    }

    public final void y(@NotNull String str) {
        ArrayList<l> arrayList;
        T t10;
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        k f10 = G().f();
        if (f10 == null || (arrayList = f10.d()) == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<T> it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it2.next();
            if (kotlin.jvm.internal.f0.g(((l) t10).f(), str)) {
                break;
            }
        }
        t0.a(arrayList).remove((l) t10);
        R(new k(arrayList));
    }

    public final void z(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        f0<String> f0Var = this.f39969d;
        String str = this.f39970e;
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        f0Var.n(str);
        String str3 = this.f39970e;
        if (str3 != null) {
            str2 = str3;
        }
        H(str2, context);
    }
}
