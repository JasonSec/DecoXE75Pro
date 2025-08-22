package com.tplink.apps.extensions.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.RequiresPermission;
import com.tplink.libtputility.platform.PlatformUtils;
import e7.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0017R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/extensions/net/NetworkStateReceiver;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Lkotlin/d1;", "c", "e", "Lcom/tplink/apps/extensions/net/NetworkStateReceiver$a;", "observer", "b", "d", "", "networkType", "a", "Landroid/content/Intent;", "intent", "onReceive", "", "Ljava/util/List;", "networkStateObservers", "Ljava/lang/String;", "TAG", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class NetworkStateReceiver extends BroadcastReceiver {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final NetworkStateReceiver f29740a = new NetworkStateReceiver();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<a> f29741b = new ArrayList();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f29742c = "NetworkStateReceiver";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u001c\u0010\b\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/tplink/apps/extensions/net/NetworkStateReceiver$a;", "", "Lkotlin/d1;", "b", "Landroid/content/Context;", "context", "", "networkType", "a", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@Nullable Context context, @Nullable String str) {
        }

        void b() {
        }
    }

    private NetworkStateReceiver() {
    }

    private final void a(Context context, String str) {
        if (f0.g("none", str)) {
            td.a.B(f29742c, "onNetworkDisconnected");
            for (a b10 : f29741b) {
                b10.b();
            }
            return;
        }
        td.a.B(f29742c, "onNetworkConnected：" + str);
        for (a a10 : f29741b) {
            a10.a(context, str);
        }
    }

    @JvmStatic
    public static final void b(@Nullable a aVar) {
        if (aVar != null) {
            List<a> list = f29741b;
            if (!list.contains(aVar)) {
                list.add(aVar);
            }
        }
    }

    @JvmStatic
    public static final void c(@NotNull Context context) {
        f0.p(context, "context");
        c.v(context, f29740a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @JvmStatic
    public static final void d(@Nullable a aVar) {
        if (aVar != null) {
            f29741b.remove(aVar);
        }
    }

    @JvmStatic
    public static final void e(@NotNull Context context) {
        f0.p(context, "context");
        try {
            context.unregisterReceiver(f29740a);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        f0.p(context, "context");
        f0.p(intent, "intent");
        if (f0.g("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
            String e10 = PlatformUtils.e(context);
            f0.o(e10, "networkType");
            a(context, e10);
        }
    }
}
