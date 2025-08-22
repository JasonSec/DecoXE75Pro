package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import androidx.annotation.RequiresApi;
import androidx.core.util.m;
import androidx.media.h;

@RequiresApi(28)
class o extends i {

    /* renamed from: h  reason: collision with root package name */
    MediaSessionManager f12387h;

    static final class a implements h.c {

        /* renamed from: a  reason: collision with root package name */
        final MediaSessionManager.RemoteUserInfo f12388a;

        a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f12388a = remoteUserInfo;
        }

        a(String str, int i10, int i11) {
            this.f12388a = new MediaSessionManager.RemoteUserInfo(str, i10, i11);
        }

        public int a() {
            return this.f12388a.getPid();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            return this.f12388a.equals(((a) obj).f12388a);
        }

        public String getPackageName() {
            return this.f12388a.getPackageName();
        }

        public int getUid() {
            return this.f12388a.getUid();
        }

        public int hashCode() {
            return m.b(this.f12388a);
        }
    }

    o(Context context) {
        super(context);
        this.f12387h = (MediaSessionManager) context.getSystemService("media_session");
    }

    public boolean a(h.c cVar) {
        if (cVar instanceof a) {
            return this.f12387h.isTrustedForMediaControl(((a) cVar).f12388a);
        }
        return false;
    }
}
