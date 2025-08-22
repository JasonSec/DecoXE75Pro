package com.tplink.libtpnetwork.resource.lifecycle;

import android.content.Intent;
import android.os.Bundle;
import com.google.gson.Gson;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import ol.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u000f*\u0004\b\u0000\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002:\u0001\u0006B\u0019\u0012\u0006\u0010\b\u001a\u00028\u0000\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R\u0014\u0010\b\u001a\u00028\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/resource/lifecycle/d;", "P", "Lol/g;", "", "throwable", "Lkotlin/d1;", "a", "Ljava/lang/Object;", "params", "Landroid/os/Bundle;", "b", "Landroid/os/Bundle;", "failBundle", "<init>", "(Ljava/lang/Object;Landroid/os/Bundle;)V", "c", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public class d<P> implements g<Throwable> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f56992c = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final Gson f56993d;

    /* renamed from: a  reason: collision with root package name */
    private final P f56994a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Bundle f56995b;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\rJ/\u0010\u0007\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0002X\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtpnetwork/resource/lifecycle/d$a;", "", "T", "Landroid/content/Intent;", "intent", "Ljava/lang/Class;", "classOfT", "a", "(Landroid/content/Intent;Ljava/lang/Class;)Ljava/lang/Object;", "Lcom/google/gson/Gson;", "GSON", "Lcom/google/gson/Gson;", "getGSON$annotations", "()V", "<init>", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void b() {
        }

        @JvmStatic
        @Nullable
        public final <T> T a(@Nullable Intent intent, @NotNull Class<T> cls) {
            f0.p(cls, "classOfT");
            if (intent != null) {
                Bundle extras = intent.getExtras();
                Serializable serializable = extras != null ? extras.getSerializable(c.f56991d) : null;
                if (serializable != null && cls.isAssignableFrom((Class) serializable)) {
                    return d.f56993d.n(extras.getString(c.f56990c), cls);
                }
            }
            return null;
        }
    }

    static {
        Gson a10 = b.a();
        f0.o(a10, "getUnifiedGson()");
        f56993d = a10;
    }

    public d(P p10, @Nullable Bundle bundle) {
        this.f56994a = p10;
        this.f56995b = bundle;
    }

    @JvmStatic
    @Nullable
    public static final <T> T c(@Nullable Intent intent, @NotNull Class<T> cls) {
        return f56992c.a(intent, cls);
    }

    /* renamed from: a */
    public void accept(@Nullable Throwable th2) throws Exception {
        Bundle bundle = this.f56995b;
        if (bundle != null) {
            String string = bundle.getString(c.f56988a);
            P p10 = this.f56994a;
            this.f56995b.putString(c.f56990c, f56993d.z(p10));
            Bundle bundle2 = this.f56995b;
            f0.m(p10);
            bundle2.putSerializable(c.f56991d, p10.getClass());
            this.f56995b.putSerializable(c.f56989b, th2);
            GlobalMsgLooper globalMsgLooper = GlobalMsgLooper.f56976a;
            f0.m(string);
            globalMsgLooper.j(new a(string, this.f56995b));
        }
    }
}
