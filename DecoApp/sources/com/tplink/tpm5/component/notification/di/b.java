package com.tplink.tpm5.component.notification.di;

import androidx.annotation.DrawableRes;
import cl.a;
import com.tplink.apps.network.notification.h;
import com.tplink.apps.network.notification.model.CustomIconRes;
import com.tplink.apps.network.notification.model.SmallIconRes;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.avira.onthego.notification.d;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.multibindings.IntoSet;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0004\u001a\u00020\u0002H\u0007J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\b\u001a\u00020\u0007H\u0007J\b\u0010\t\u001a\u00020\u0007H\u0007J\b\u0010\n\u001a\u00020\u0007H\u0007J\b\u0010\u000b\u001a\u00020\u0007H\u0007J\b\u0010\f\u001a\u00020\u0007H\u0007J\b\u0010\r\u001a\u00020\u0007H\u0007J\b\u0010\u000e\u001a\u00020\u0007H\u0007J\b\u0010\u000f\u001a\u00020\u0007H\u0007J\b\u0010\u0010\u001a\u00020\u0007H\u0007J\b\u0010\u0011\u001a\u00020\u0007H\u0007J\b\u0010\u0012\u001a\u00020\u0007H\u0007J\b\u0010\u0013\u001a\u00020\u0007H\u0007J\b\u0010\u0014\u001a\u00020\u0007H\u0007J\b\u0010\u0015\u001a\u00020\u0007H\u0007J\b\u0010\u0016\u001a\u00020\u0007H\u0007J\b\u0010\u0017\u001a\u00020\u0007H\u0007J\b\u0010\u0018\u001a\u00020\u0007H\u0007J\b\u0010\u0019\u001a\u00020\u0007H\u0007J\b\u0010\u001a\u001a\u00020\u0007H\u0007J\b\u0010\u001b\u001a\u00020\u0007H\u0007J\b\u0010\u001c\u001a\u00020\u0007H\u0007¨\u0006\u001f"}, d2 = {"Lcom/tplink/tpm5/component/notification/di/b;", "", "", "d", "t", "", "e", "Lcom/tplink/apps/network/notification/h;", "j", "a", "v", "l", "m", "b", "u", "h", "w", "k", "f", "p", "n", "o", "q", "s", "r", "x", "c", "i", "g", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({a.class})
@Module
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f75185a = new b();

    private b() {
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h a() {
        com.tplink.tpm5.component.account.security.notification.a aVar = com.tplink.tpm5.component.account.security.notification.a.f58779c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h b() {
        com.tplink.tpm5.component.more.firmware.notification.a aVar = com.tplink.tpm5.component.more.firmware.notification.a.f62880c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h c() {
        com.tplink.tpm5.component.more.camerasecurity.notification.a aVar = com.tplink.tpm5.component.more.camerasecurity.notification.a.f61491c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @DrawableRes
    @Singleton
    @CustomIconRes
    @Provides
    public final int d() {
        return R.mipmap.ic_launcher;
    }

    @Singleton
    @NotNull
    @Provides
    public final String e() {
        return "Deco";
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h f() {
        com.tplink.tpm5.component.more.report.avira.notification.a aVar = com.tplink.tpm5.component.more.report.avira.notification.a.f64446d;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h g() {
        com.tplink.tpm5.component.account.iac.a aVar = com.tplink.tpm5.component.account.iac.a.f58510c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h h() {
        com.tplink.tpm5.component.smart.notification.a aVar = com.tplink.tpm5.component.smart.notification.a.f79162c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h i() {
        d dVar = d.f75659c;
        f0.o(dVar, "INSTANCE");
        return dVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h j() {
        com.tplink.tpm5.component.account.security.notification.b bVar = com.tplink.tpm5.component.account.security.notification.b.f58781c;
        f0.o(bVar, "INSTANCE");
        return bVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h k() {
        com.tplink.tpm5.component.more.report.tm.notification.a aVar = com.tplink.tpm5.component.more.report.tm.notification.a.f64500e;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h l() {
        com.tplink.tpm5.component.network.client.notification.a aVar = com.tplink.tpm5.component.network.client.notification.a.f72459c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h m() {
        com.tplink.tpm5.component.more.firmware.notification.b bVar = com.tplink.tpm5.component.more.firmware.notification.b.f62884f;
        f0.o(bVar, "INSTANCE");
        return bVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h n() {
        com.tplink.tpm5.component.parentalcontrol.avira.athome.notification.a aVar = com.tplink.tpm5.component.parentalcontrol.avira.athome.notification.a.f75326c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h o() {
        com.tplink.tpm5.component.parentalcontrol.avira.homecare.notification.a aVar = com.tplink.tpm5.component.parentalcontrol.avira.homecare.notification.a.f75521c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h p() {
        com.tplink.tpm5.component.parentalcontrol.tm.notification.a aVar = com.tplink.tpm5.component.parentalcontrol.tm.notification.a.f75789c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h q() {
        com.tplink.tpm5.component.antivirus.tm.notification.a aVar = com.tplink.tpm5.component.antivirus.tm.notification.a.f59911c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h r() {
        com.tplink.tpm5.component.antivirus.tm.notification.b bVar = com.tplink.tpm5.component.antivirus.tm.notification.b.f59912c;
        f0.o(bVar, "INSTANCE");
        return bVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h s() {
        com.tplink.tpm5.component.antivirus.avira.notification.a aVar = com.tplink.tpm5.component.antivirus.avira.notification.a.f59702c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @DrawableRes
    @Singleton
    @SmallIconRes
    @Provides
    public final int t() {
        return R.drawable.ic_notification_msg;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h u() {
        com.tplink.tpm5.component.account.subscription.notification.a aVar = com.tplink.tpm5.component.account.subscription.notification.a.f59034c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h v() {
        com.tplink.tpm5.component.smart.tss.notification.a aVar = com.tplink.tpm5.component.smart.tss.notification.a.f79385e;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h w() {
        com.tplink.tpm5.component.more.datasetting.notification.a aVar = com.tplink.tpm5.component.more.datasetting.notification.a.f62324c;
        f0.o(aVar, "INSTANCE");
        return aVar;
    }

    @IntoSet
    @Singleton
    @NotNull
    @Provides
    public final h x() {
        com.tplink.tpm5.component.network.client.notification.b bVar = com.tplink.tpm5.component.network.client.notification.b.f72460c;
        f0.o(bVar, "INSTANCE");
        return bVar;
    }
}
