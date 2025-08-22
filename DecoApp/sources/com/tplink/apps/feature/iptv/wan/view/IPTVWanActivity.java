package com.tplink.apps.feature.iptv.wan.view;

import android.os.Bundle;
import androidx.fragment.app.f0;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanConnectionFragment;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t7.b;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVWanActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lt7/b;", "Lkotlin/d1;", "l2", "Landroid/os/Bundle;", "savedInstanceState", "k2", "e2", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class IPTVWanActivity extends Hilt_IPTVWanActivity<b> {
    private final void l2() {
        f0 u10 = B0().u();
        kotlin.jvm.internal.f0.o(u10, "supportFragmentManager.beginTransaction()");
        u10.F(c.a.iptv_container, IPTVMultiWanConnectionFragment.class, (Bundle) null, "IPTVMultiWanConnectionFragment");
        u10.r();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        l2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: k2 */
    public b t1(@Nullable Bundle bundle) {
        b c10 = b.c(getLayoutInflater());
        kotlin.jvm.internal.f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
