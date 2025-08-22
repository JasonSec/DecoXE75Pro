package androidx.browser.customtabs;

import android.os.IBinder;
import androidx.browser.customtabs.CustomTabsService;

public final /* synthetic */ class d implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CustomTabsService.a f2675a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f2676b;

    public /* synthetic */ d(CustomTabsService.a aVar, g gVar) {
        this.f2675a = aVar;
        this.f2676b = gVar;
    }

    public final void binderDied() {
        this.f2675a.h(this.f2676b);
    }
}
