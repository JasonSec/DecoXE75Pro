package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import androidx.annotation.RequiresApi;
import androidx.media.e;

@RequiresApi(23)
class f {

    static class a extends e.b {
        a(Context context, b bVar) {
            super(context, bVar);
        }

        public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
            ((b) this.f12375a).b(str, new e.c(result));
        }
    }

    public interface b extends e.d {
        void b(String str, e.c<Parcel> cVar);
    }

    private f() {
    }

    public static Object a(Context context, b bVar) {
        return new a(context, bVar);
    }
}
