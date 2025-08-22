package com.tplink.apps.feature.nat.porttriggering.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo;
import com.tplink.apps.data.nat.porttriggering.model.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.nat.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 P2\u00020\u0001:\u0002QRB\u0019\b\u0007\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010)\u001a\u00020&¢\u0006\u0004\bN\u0010OJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\u000fJK\u0010\u001d\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004J\u000e\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004J\u001a\u0010\"\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004J\u001a\u0010#\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004JK\u0010$\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00101R3\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000405j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`68\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R$\u0010A\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b<\u00101\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010E\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bB\u00101\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006S"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "B", "", "serviceType", "Landroid/content/Context;", "context", "Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel$b;", "y", "R", "L", "Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "portTriggeringBean", "p", "", "K", "portRange", "", "M", "targetBean", "N", "E", "serviceName", "externalPort", "externalProtocol", "triggeringPort", "triggeringProtocol", "enable", "z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "x", "protocol", "G", "u", "t", "v", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Z", "Lb6/a;", "c", "Lb6/a;", "portTriggeringRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "F", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "portTriggeringUpdateEvent", "e", "Ljava/lang/String;", "startIP", "f", "endIP", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "g", "Ljava/util/LinkedHashMap;", "H", "()Ljava/util/LinkedHashMap;", "protocolTypeMap", "h", "I", "()Ljava/lang/String;", "T", "(Ljava/lang/String;)V", "selectServiceType", "i", "J", "U", "subnet", "j", "Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "D", "()Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "S", "(Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;)V", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lb6/a;)V", "k", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class PortTriggeringEditViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f32983k = new a((u) null);

    /* renamed from: l  reason: collision with root package name */
    public static final int f32984l = 1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f32985m = 65535;

    /* renamed from: n  reason: collision with root package name */
    public static final int f32986n = 5;

    /* renamed from: o  reason: collision with root package name */
    public static final int f32987o = 32;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b6.a f32988c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f32989d = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public String f32990e = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public String f32991f = "";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LinkedHashMap<String, String> f32992g = new LinkedHashMap<>();
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f32993h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f32994i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private PortTriggeringInfo f32995j;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel$a;", "", "", "MAX_PAIR", "I", "SERVICE_NAME_MAX_LENGTH", "VALID_PORT_END_ID", "VALID_PORT_START_ID", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J9\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel$b;", "", "", "a", "b", "c", "d", "triggeringPort", "triggeringProtocol", "externalPort", "externalProtocol", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "j", "n", "g", "k", "h", "l", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private String f32996a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private String f32997b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private String f32998c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private String f32999d;

        public b() {
            this((String) null, (String) null, (String) null, (String) null, 15, (u) null);
        }

        public b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.f32996a = str;
            this.f32997b = str2;
            this.f32998c = str3;
            this.f32999d = str4;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(String str, String str2, String str3, String str4, int i10, u uVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
        }

        public static /* synthetic */ b f(b bVar, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f32996a;
            }
            if ((i10 & 2) != 0) {
                str2 = bVar.f32997b;
            }
            if ((i10 & 4) != 0) {
                str3 = bVar.f32998c;
            }
            if ((i10 & 8) != 0) {
                str4 = bVar.f32999d;
            }
            return bVar.e(str, str2, str3, str4);
        }

        @Nullable
        public final String a() {
            return this.f32996a;
        }

        @Nullable
        public final String b() {
            return this.f32997b;
        }

        @Nullable
        public final String c() {
            return this.f32998c;
        }

        @Nullable
        public final String d() {
            return this.f32999d;
        }

        @NotNull
        public final b e(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            return new b(str, str2, str3, str4);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return f0.g(this.f32996a, bVar.f32996a) && f0.g(this.f32997b, bVar.f32997b) && f0.g(this.f32998c, bVar.f32998c) && f0.g(this.f32999d, bVar.f32999d);
        }

        @Nullable
        public final String g() {
            return this.f32998c;
        }

        @Nullable
        public final String h() {
            return this.f32999d;
        }

        public int hashCode() {
            String str = this.f32996a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f32997b;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f32998c;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f32999d;
            if (str4 != null) {
                i10 = str4.hashCode();
            }
            return hashCode3 + i10;
        }

        @Nullable
        public final String i() {
            return this.f32996a;
        }

        @Nullable
        public final String j() {
            return this.f32997b;
        }

        public final void k(@Nullable String str) {
            this.f32998c = str;
        }

        public final void l(@Nullable String str) {
            this.f32999d = str;
        }

        public final void m(@Nullable String str) {
            this.f32996a = str;
        }

        public final void n(@Nullable String str) {
            this.f32997b = str;
        }

        @NotNull
        public String toString() {
            return "Config(triggeringPort=" + this.f32996a + ", triggeringProtocol=" + this.f32997b + ", externalPort=" + this.f32998c + ", externalProtocol=" + this.f32999d + ')';
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public PortTriggeringEditViewModel(@NotNull m0 m0Var, @NotNull b6.a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "portTriggeringRepository");
        this.f32988c = aVar;
        B();
    }

    public static /* synthetic */ PortTriggeringInfo A(PortTriggeringEditViewModel portTriggeringEditViewModel, String str, String str2, String str3, String str4, String str5, Boolean bool, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            bool = Boolean.TRUE;
        }
        return portTriggeringEditViewModel.z(str, str2, str3, str4, str5, bool);
    }

    private final void B() {
        this.f32988c.b().subscribe(new g(new PortTriggeringEditViewModel$getLanIpInfo$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void C(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void O(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P(PortTriggeringEditViewModel portTriggeringEditViewModel) {
        f0.p(portTriggeringEditViewModel, "this$0");
        portTriggeringEditViewModel.f32989d.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void Q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r(PortTriggeringEditViewModel portTriggeringEditViewModel) {
        f0.p(portTriggeringEditViewModel, "this$0");
        portTriggeringEditViewModel.f32989d.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void s(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ boolean w(PortTriggeringEditViewModel portTriggeringEditViewModel, String str, String str2, String str3, String str4, String str5, Boolean bool, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            bool = null;
        }
        return portTriggeringEditViewModel.v(str, str2, str3, str4, str5, bool);
    }

    @Nullable
    public final PortTriggeringInfo D() {
        return this.f32995j;
    }

    public final int E() {
        Integer e10;
        c f10 = this.f32988c.f().f();
        if (f10 == null || (e10 = f10.e()) == null) {
            return 16;
        }
        return e10.intValue();
    }

    @NotNull
    public final SingleLiveEvent2<Boolean> F() {
        return this.f32989d;
    }

    @NotNull
    public final String G(@NotNull String str) {
        f0.p(str, "protocol");
        Set<String> keySet = this.f32992g.keySet();
        f0.o(keySet, "protocolTypeMap.keys");
        for (String str2 : keySet) {
            if (f0.g(this.f32992g.get(str2), str)) {
                f0.o(str2, "it");
                return str2;
            }
        }
        Locale locale = Locale.ROOT;
        f0.o(locale, Logger.ROOT_LOGGER_NAME);
        String upperCase = str.toUpperCase(locale);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }

    @NotNull
    public final LinkedHashMap<String, String> H() {
        return this.f32992g;
    }

    @Nullable
    public final String I() {
        return this.f32993h;
    }

    @Nullable
    public final String J() {
        return this.f32994i;
    }

    public final int K() {
        return c.e.mp_wl_port_triggering;
    }

    public final void L(@NotNull Context context) {
        f0.p(context, "context");
        if (this.f32992g.isEmpty()) {
            LinkedHashMap<String, String> linkedHashMap = this.f32992g;
            String string = context.getString(c.e.mp_wl_port_forwarding_protocol_tcp_and_udp);
            f0.o(string, "context.getString(R.stri…ing_protocol_tcp_and_udp)");
            linkedHashMap.put(string, "ALL");
            LinkedHashMap<String, String> linkedHashMap2 = this.f32992g;
            String string2 = context.getString(c.e.mp_wl_port_forwarding_protocol_tcp);
            f0.o(string2, "context.getString(R.stri…_forwarding_protocol_tcp)");
            linkedHashMap2.put(string2, "TCP");
            LinkedHashMap<String, String> linkedHashMap3 = this.f32992g;
            String string3 = context.getString(c.e.mp_wl_port_forwarding_protocol_udp);
            f0.o(string3, "context.getString(R.stri…_forwarding_protocol_udp)");
            linkedHashMap3.put(string3, "UDP");
        }
    }

    public final boolean M(@NotNull String str) {
        f0.p(str, "portRange");
        Iterable<String> S4 = StringsKt__StringsKt.S4(str, new char[]{StringUtil.COMMA}, false, 0, 6, (Object) null);
        ArrayList<String> arrayList = new ArrayList<>(v.Z(S4, 10));
        for (String E5 : S4) {
            arrayList.add(StringsKt__StringsKt.E5(E5).toString());
        }
        if (arrayList.size() > 5) {
            return true;
        }
        for (String str2 : arrayList) {
            if (StringsKt__StringsKt.U2(str2, org.apache.commons.codec.language.l.f94698d, false, 2, (Object) null)) {
                Iterable<String> S42 = StringsKt__StringsKt.S4(str2, new char[]{org.apache.commons.codec.language.l.f94698d}, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(v.Z(S42, 10));
                for (String E52 : S42) {
                    arrayList2.add(t.X0(StringsKt__StringsKt.E5(E52).toString()));
                }
                if (arrayList2.size() != 2) {
                    return true;
                }
                Integer num = (Integer) arrayList2.get(0);
                Integer num2 = (Integer) arrayList2.get(1);
                if (num == null || num2 == null || num.intValue() < 1 || num2.intValue() > 65535 || num.intValue() > num2.intValue()) {
                    return true;
                }
            } else {
                Integer X0 = t.X0(str2);
                if (X0 == null || X0.intValue() < 1 || X0.intValue() > 65535) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void N(@NotNull PortTriggeringInfo portTriggeringInfo) {
        f0.p(portTriggeringInfo, "targetBean");
        this.f32988c.c(portTriggeringInfo).R(new d(new PortTriggeringEditViewModel$modifyPortTriggeringItem$1(this))).L0(new e(this), new f(new PortTriggeringEditViewModel$modifyPortTriggeringItem$3(this)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x005d A[ORIG_RETURN, RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String R(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "serviceType"
            kotlin.jvm.internal.f0.p(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -2140598043: goto L_0x0055;
                case -1780368414: goto L_0x004c;
                case -1584904844: goto L_0x0043;
                case -1049330969: goto L_0x003a;
                case -638164458: goto L_0x0031;
                case -395953083: goto L_0x0028;
                case -248929401: goto L_0x001f;
                case 609567060: goto L_0x0016;
                case 2047080140: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x005d
        L_0x000d:
            java.lang.String r0 = "Dilpad"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
            goto L_0x005d
        L_0x0016:
            java.lang.String r0 = "Baldurs Gate II"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
            goto L_0x005d
        L_0x001f:
            java.lang.String r0 = "Battle.net"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
            goto L_0x005d
        L_0x0028:
            java.lang.String r0 = "MSN Gaming Zone"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
            goto L_0x005d
        L_0x0031:
            java.lang.String r0 = "PC-to-Phone"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
            goto L_0x005d
        L_0x003a:
            java.lang.String r0 = "Sudden Strike"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
            goto L_0x005d
        L_0x0043:
            java.lang.String r0 = "Quick Time 4"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
            goto L_0x005d
        L_0x004c:
            java.lang.String r0 = "AOE II Client"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
            goto L_0x005d
        L_0x0055:
            java.lang.String r0 = "ICU II"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
        L_0x005d:
            java.lang.String r0 = "Custom"
        L_0x005f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel.R(java.lang.String):java.lang.String");
    }

    public final void S(@Nullable PortTriggeringInfo portTriggeringInfo) {
        this.f32995j = portTriggeringInfo;
    }

    public final void T(@Nullable String str) {
        this.f32993h = str;
    }

    public final void U(@Nullable String str) {
        this.f32994i = str;
    }

    public final void p(@NotNull PortTriggeringInfo portTriggeringInfo) {
        f0.p(portTriggeringInfo, "portTriggeringBean");
        this.f32988c.e(portTriggeringInfo).R(new a(new PortTriggeringEditViewModel$addPortTriggeringItem$1(this))).L0(new b(this), new c(new PortTriggeringEditViewModel$addPortTriggeringItem$3(this)));
    }

    public final boolean t(@Nullable String str, @Nullable String str2) {
        ArrayList<PortTriggeringInfo> f10;
        boolean z10;
        com.tplink.apps.data.nat.porttriggering.model.c f11 = this.f32988c.f().f();
        T t10 = null;
        if (!(f11 == null || (f10 = f11.f()) == null)) {
            Iterator<T> it2 = f10.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                T next = it2.next();
                PortTriggeringInfo portTriggeringInfo = (PortTriggeringInfo) next;
                if (!f0.g(portTriggeringInfo.getExternalPort(), str) || !f0.g(portTriggeringInfo.getExternalProtocol(), this.f32992g.get(str2))) {
                    z10 = false;
                    continue;
                } else {
                    z10 = true;
                    continue;
                }
                if (z10) {
                    t10 = next;
                    break;
                }
            }
            t10 = (PortTriggeringInfo) t10;
        }
        return t10 != null;
    }

    public final boolean u(@Nullable String str, @Nullable String str2) {
        ArrayList<PortTriggeringInfo> f10;
        boolean z10;
        com.tplink.apps.data.nat.porttriggering.model.c f11 = this.f32988c.f().f();
        T t10 = null;
        if (!(f11 == null || (f10 = f11.f()) == null)) {
            Iterator<T> it2 = f10.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                T next = it2.next();
                PortTriggeringInfo portTriggeringInfo = (PortTriggeringInfo) next;
                if (!f0.g(portTriggeringInfo.getTriggeringPort(), str) || !f0.g(portTriggeringInfo.getTriggeringProtocol(), this.f32992g.get(str2))) {
                    z10 = false;
                    continue;
                } else {
                    z10 = true;
                    continue;
                }
                if (z10) {
                    t10 = next;
                    break;
                }
            }
            t10 = (PortTriggeringInfo) t10;
        }
        return t10 != null;
    }

    public final boolean v(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool) {
        PortTriggeringInfo portTriggeringInfo = this.f32995j;
        Boolean bool2 = null;
        if (f0.g(portTriggeringInfo != null ? portTriggeringInfo.getServiceType() : null, str)) {
            PortTriggeringInfo portTriggeringInfo2 = this.f32995j;
            if (f0.g(portTriggeringInfo2 != null ? portTriggeringInfo2.getExternalPort() : null, str2)) {
                PortTriggeringInfo portTriggeringInfo3 = this.f32995j;
                if (f0.g(portTriggeringInfo3 != null ? portTriggeringInfo3.getExternalProtocol() : null, this.f32992g.get(str3))) {
                    PortTriggeringInfo portTriggeringInfo4 = this.f32995j;
                    if (f0.g(portTriggeringInfo4 != null ? portTriggeringInfo4.getTriggeringPort() : null, str4)) {
                        PortTriggeringInfo portTriggeringInfo5 = this.f32995j;
                        if (f0.g(portTriggeringInfo5 != null ? portTriggeringInfo5.getTriggeringProtocol() : null, this.f32992g.get(str5))) {
                            PortTriggeringInfo portTriggeringInfo6 = this.f32995j;
                            if (portTriggeringInfo6 != null) {
                                bool2 = portTriggeringInfo6.getEnable();
                            }
                            return !f0.g(bool2, bool);
                        }
                    }
                }
            }
        }
    }

    public final boolean x(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "serviceName");
        f0.p(str2, "externalPort");
        f0.p(str3, "triggeringPort");
        if (!(str.length() == 0)) {
            Charset charset = d.f92868b;
            byte[] bytes = str.getBytes(charset);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length <= 32) {
                if (!(str2.length() == 0)) {
                    if (!(str3.length() == 0) && !TextUtils.isEmpty(str)) {
                        byte[] bytes2 = str.getBytes(charset);
                        f0.o(bytes2, "this as java.lang.String).getBytes(charset)");
                        if (bytes2.length <= 32 && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
                            return !(str2.length() > 0) || !M(str2);
                        }
                    }
                }
            }
        }
        return false;
    }

    @NotNull
    public final b y(@NotNull String str, @NotNull Context context) {
        f0.p(str, "serviceType");
        f0.p(context, "context");
        String string = context.getString(c.e.mp_wl_port_forwarding_protocol_tcp_and_udp);
        f0.o(string, "context.getString(R.stri…ing_protocol_tcp_and_udp)");
        switch (str.hashCode()) {
            case -2140598043:
                if (str.equals("ICU II")) {
                    return new b("2019", string, "2000-2038,2050-2051,2069,2085,3010-3030", string);
                }
                break;
            case -1780368414:
                if (str.equals("AOE II Client")) {
                    return new b("47624", string, "2300-2400,28800-29000", string);
                }
                break;
            case -1584904844:
                if (str.equals("Quick Time 4")) {
                    return new b("554", string, "6970-6999", string);
                }
                break;
            case -1049330969:
                if (str.equals("Sudden Strike")) {
                    return new b("47624", string, "2300-2400", string);
                }
                break;
            case -638164458:
                if (str.equals("PC-to-Phone")) {
                    return new b("12053", string, "12120,12122,24150-24220", string);
                }
                break;
            case -395953083:
                if (str.equals("MSN Gaming Zone")) {
                    return new b("47624", string, "2300-2400,28800-29000", string);
                }
                break;
            case -248929401:
                if (str.equals("Battle.net")) {
                    return new b("6112", string, "6112", string);
                }
                break;
            case 609567060:
                if (str.equals("Baldurs Gate II")) {
                    return new b("47624", string, "2300-2400", string);
                }
                break;
            case 2047080140:
                if (str.equals("Dilpad")) {
                    return new b("7115", string, "51200-51201,51210", string);
                }
                break;
        }
        return new b((String) null, string, (String) null, string, 5, (u) null);
    }

    @NotNull
    public final PortTriggeringInfo z(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool) {
        PortTriggeringInfo portTriggeringInfo = new PortTriggeringInfo((String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (u) null);
        String str6 = str;
        portTriggeringInfo.setServiceType(str);
        String str7 = str2;
        portTriggeringInfo.setExternalPort(str2);
        String str8 = str3;
        String str9 = this.f32992g.get(str3);
        String str10 = "TCP";
        if (str9 == null) {
            str9 = str10;
        }
        portTriggeringInfo.setExternalProtocol(str9);
        portTriggeringInfo.setTriggeringPort(str4);
        String str11 = this.f32992g.get(str5);
        if (str11 != null) {
            str10 = str11;
        }
        portTriggeringInfo.setTriggeringProtocol(str10);
        if (bool != null) {
            portTriggeringInfo.setEnable(Boolean.valueOf(bool.booleanValue()));
        }
        return portTriggeringInfo;
    }
}
