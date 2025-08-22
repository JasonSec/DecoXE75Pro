package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.media.f;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(26)
class g {

    /* renamed from: a  reason: collision with root package name */
    private static final String f12377a = "MBSCompatApi26";

    /* renamed from: b  reason: collision with root package name */
    static Field f12378b;

    static class a extends f.a {
        a(Context context, c cVar) {
            super(context, cVar);
        }

        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            ((c) this.f12375a).d(str, new b(result), bundle);
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        MediaBrowserService.Result f12379a;

        b(MediaBrowserService.Result result) {
            this.f12379a = result;
        }

        public void a() {
            this.f12379a.detach();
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

        public void c(List<Parcel> list, int i10) {
            try {
                g.f12378b.setInt(this.f12379a, i10);
            } catch (IllegalAccessException e10) {
                Log.w(g.f12377a, e10);
            }
            this.f12379a.sendResult(b(list));
        }
    }

    public interface c extends f.b {
        void d(String str, b bVar, Bundle bundle);
    }

    static {
        try {
            Field declaredField = MediaBrowserService.Result.class.getDeclaredField("mFlags");
            f12378b = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e10) {
            Log.w(f12377a, e10);
        }
    }

    private g() {
    }

    public static Object a(Context context, c cVar) {
        return new a(context, cVar);
    }

    public static Bundle b(Object obj) {
        return ((MediaBrowserService) obj).getBrowserRootHints();
    }

    public static void c(Object obj, String str, Bundle bundle) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str, bundle);
    }
}
