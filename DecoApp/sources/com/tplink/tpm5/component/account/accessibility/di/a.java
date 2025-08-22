package com.tplink.tpm5.component.account.accessibility.di;

import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import yk.f;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, d2 = {"Lcom/tplink/tpm5/component/account/accessibility/di/a;", "", "Ld4/a;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f58282a = new a();

    private a() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final d4.a a() {
        return AccessibilityManager.f58274a.o();
    }
}
