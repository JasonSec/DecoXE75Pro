package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.l;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ExperimentalRoomApi
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\r\u001a\u00020\u00068\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR&\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e8\u0000X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0000X\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0007\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/room/MultiInstanceInvalidationService;", "Landroid/app/Service;", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "", "a", "I", "c", "()I", "d", "(I)V", "maxClientId", "", "", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "clientNames", "Landroid/os/RemoteCallbackList;", "Landroidx/room/k;", "Landroid/os/RemoteCallbackList;", "()Landroid/os/RemoteCallbackList;", "callbackList", "Landroidx/room/l$b;", "Landroidx/room/l$b;", "binder", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: a  reason: collision with root package name */
    private int f13827a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, String> f13828b = new LinkedHashMap();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final RemoteCallbackList<k> f13829c = new b(this);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final l.b f13830d = new a(this);

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016J'\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"androidx/room/MultiInstanceInvalidationService$a", "Landroidx/room/l$b;", "Landroidx/room/k;", "callback", "", "name", "", "W", "clientId", "Lkotlin/d1;", "n0", "", "tables", "L", "(I[Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends l.b {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MultiInstanceInvalidationService f13831d;

        a(MultiInstanceInvalidationService multiInstanceInvalidationService) {
            this.f13831d = multiInstanceInvalidationService;
        }

        public void L(int i10, @NotNull String[] strArr) {
            f0.p(strArr, "tables");
            RemoteCallbackList<k> a10 = this.f13831d.a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.f13831d;
            synchronized (a10) {
                String str = multiInstanceInvalidationService.b().get(Integer.valueOf(i10));
                if (str == null) {
                    Log.w(q0.f14043b, "Remote invalidation client ID not registered");
                    return;
                }
                int beginBroadcast = multiInstanceInvalidationService.a().beginBroadcast();
                for (int i11 = 0; i11 < beginBroadcast; i11++) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService.a().getBroadcastCookie(i11);
                        f0.n(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                        int intValue = ((Integer) broadcastCookie).intValue();
                        String str2 = multiInstanceInvalidationService.b().get(Integer.valueOf(intValue));
                        if (i10 != intValue && f0.g(str, str2)) {
                            multiInstanceInvalidationService.a().getBroadcastItem(i11).i(strArr);
                        }
                    } catch (RemoteException e10) {
                        Log.w(q0.f14043b, "Error invoking a remote callback", e10);
                    } catch (Throwable th2) {
                        multiInstanceInvalidationService.a().finishBroadcast();
                        throw th2;
                    }
                }
                multiInstanceInvalidationService.a().finishBroadcast();
                d1 d1Var = d1.f92397a;
            }
        }

        public int W(@NotNull k kVar, @Nullable String str) {
            f0.p(kVar, "callback");
            int i10 = 0;
            if (str == null) {
                return 0;
            }
            RemoteCallbackList<k> a10 = this.f13831d.a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.f13831d;
            synchronized (a10) {
                multiInstanceInvalidationService.d(multiInstanceInvalidationService.c() + 1);
                int c10 = multiInstanceInvalidationService.c();
                if (multiInstanceInvalidationService.a().register(kVar, Integer.valueOf(c10))) {
                    multiInstanceInvalidationService.b().put(Integer.valueOf(c10), str);
                    i10 = c10;
                } else {
                    multiInstanceInvalidationService.d(multiInstanceInvalidationService.c() - 1);
                    multiInstanceInvalidationService.c();
                }
            }
            return i10;
        }

        public void n0(@NotNull k kVar, int i10) {
            f0.p(kVar, "callback");
            RemoteCallbackList<k> a10 = this.f13831d.a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.f13831d;
            synchronized (a10) {
                multiInstanceInvalidationService.a().unregister(kVar);
                String remove = multiInstanceInvalidationService.b().remove(Integer.valueOf(i10));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"androidx/room/MultiInstanceInvalidationService$b", "Landroid/os/RemoteCallbackList;", "Landroidx/room/k;", "callback", "", "cookie", "Lkotlin/d1;", "a", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RemoteCallbackList<k> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MultiInstanceInvalidationService f13832a;

        b(MultiInstanceInvalidationService multiInstanceInvalidationService) {
            this.f13832a = multiInstanceInvalidationService;
        }

        /* renamed from: a */
        public void onCallbackDied(@NotNull k kVar, @NotNull Object obj) {
            f0.p(kVar, "callback");
            f0.p(obj, "cookie");
            this.f13832a.b().remove((Integer) obj);
        }
    }

    @NotNull
    public final RemoteCallbackList<k> a() {
        return this.f13829c;
    }

    @NotNull
    public final Map<Integer, String> b() {
        return this.f13828b;
    }

    public final int c() {
        return this.f13827a;
    }

    public final void d(int i10) {
        this.f13827a = i10;
    }

    @NotNull
    public IBinder onBind(@NotNull Intent intent) {
        f0.p(intent, "intent");
        return this.f13830d;
    }
}
