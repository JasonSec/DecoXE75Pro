package com.tplink.tpm5.component.core.lifecycle;

import android.content.Context;
import com.tplink.apps.extensions.net.NetworkStateReceiver;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import io.reactivex.disposables.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u001c\u0010\b\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/tpm5/component/core/lifecycle/e0;", "Lcom/tplink/apps/extensions/net/NetworkStateReceiver$a;", "Lkotlin/d1;", "b", "Landroid/content/Context;", "context", "", "networkType", "a", "Lio/reactivex/disposables/a;", "Lio/reactivex/disposables/a;", "localDiscoverDisposable", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class e0 implements NetworkStateReceiver.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e0 f60625a = new e0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final a f60626b = new a();

    private e0() {
    }

    public void a(@Nullable Context context, @Nullable String str) {
        MeshNetworkManager meshNetworkManager = (MeshNetworkManager) c.a(AppCloudNetworkService.o(), MeshNetworkManager.class);
        if (f0.g("wifi", str)) {
            f60626b.b(meshNetworkManager.N3(context).J0());
        } else {
            f60626b.e();
        }
    }

    public void b() {
        f60626b.e();
    }
}
