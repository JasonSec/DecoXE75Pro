package androidx.media;

import android.media.VolumeProvider;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
class r {

    static class a extends VolumeProvider {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f12399a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(int i10, int i11, int i12, b bVar) {
            super(i10, i11, i12);
            this.f12399a = bVar;
        }

        public void onAdjustVolume(int i10) {
            this.f12399a.b(i10);
        }

        public void onSetVolumeTo(int i10) {
            this.f12399a.a(i10);
        }
    }

    public interface b {
        void a(int i10);

        void b(int i10);
    }

    private r() {
    }

    public static Object a(int i10, int i11, int i12, b bVar) {
        return new a(i10, i11, i12, bVar);
    }

    public static void b(Object obj, int i10) {
        ((VolumeProvider) obj).setCurrentVolume(i10);
    }
}
