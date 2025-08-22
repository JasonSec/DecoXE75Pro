package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
class e {

    static class a {

        /* renamed from: a  reason: collision with root package name */
        final String f12373a;

        /* renamed from: b  reason: collision with root package name */
        final Bundle f12374b;

        a(String str, Bundle bundle) {
            this.f12373a = str;
            this.f12374b = bundle;
        }
    }

    static class b extends MediaBrowserService {

        /* renamed from: a  reason: collision with root package name */
        final d f12375a;

        b(Context context, d dVar) {
            attachBaseContext(context);
            this.f12375a = dVar;
        }

        public MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            a e10 = this.f12375a.e(str, i10, bundle == null ? null : new Bundle(bundle));
            if (e10 == null) {
                return null;
            }
            return new MediaBrowserService.BrowserRoot(e10.f12373a, e10.f12374b);
        }

        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
            this.f12375a.j(str, new c(result));
        }
    }

    static class c<T> {

        /* renamed from: a  reason: collision with root package name */
        MediaBrowserService.Result f12376a;

        c(MediaBrowserService.Result result) {
            this.f12376a = result;
        }

        public void a() {
            this.f12376a.detach();
        }

        /* access modifiers changed from: package-private */
        public List<MediaBrowser.MediaItem> b(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel next : list) {
                next.setDataPosition(0);
                arrayList.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(next));
                next.recycle();
            }
            return arrayList;
        }

        public void c(T t10) {
            if (t10 instanceof List) {
                this.f12376a.sendResult(b((List) t10));
            } else if (t10 instanceof Parcel) {
                Parcel parcel = (Parcel) t10;
                parcel.setDataPosition(0);
                this.f12376a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            } else {
                this.f12376a.sendResult((Object) null);
            }
        }
    }

    public interface d {
        a e(String str, int i10, Bundle bundle);

        void j(String str, c<List<Parcel>> cVar);
    }

    private e() {
    }

    public static Object a(Context context, d dVar) {
        return new b(context, dVar);
    }

    public static void b(Object obj, String str) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str);
    }

    public static IBinder c(Object obj, Intent intent) {
        return ((MediaBrowserService) obj).onBind(intent);
    }

    public static void d(Object obj) {
        ((MediaBrowserService) obj).onCreate();
    }

    public static void e(Object obj, Object obj2) {
        ((MediaBrowserService) obj).setSessionToken((MediaSession.Token) obj2);
    }
}
