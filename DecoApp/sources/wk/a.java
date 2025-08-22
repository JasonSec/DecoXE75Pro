package wk;

import android.content.Context;
import android.media.SoundPool;
import androidx.annotation.RawRes;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\u0018\u0000 \b2\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR*\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lwk/a;", "", "Landroid/content/Context;", "context", "", "resId", "Lkotlin/d1;", "b", "d", "e", "Landroid/media/SoundPool;", "a", "Landroid/media/SoundPool;", "soundPool", "I", "soundId", "", "value", "c", "F", "()F", "f", "(F)V", "soundPlayVolume", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final C0541a f87511d = new C0541a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SoundPool f87512a;

    /* renamed from: b  reason: collision with root package name */
    private int f87513b;

    /* renamed from: c  reason: collision with root package name */
    private float f87514c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, d2 = {"Lwk/a$a;", "", "Lwk/a;", "a", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: wk.a$a  reason: collision with other inner class name */
    public static final class C0541a {
        private C0541a() {
        }

        public /* synthetic */ C0541a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a() {
            return new a((u) null);
        }
    }

    private a() {
        SoundPool build = new SoundPool.Builder().build();
        f0.o(build, "{\n        SoundPool.Builder().build()\n    }");
        this.f87512a = build;
    }

    public /* synthetic */ a(u uVar) {
        this();
    }

    @JvmStatic
    @NotNull
    public static final a c() {
        return f87511d.a();
    }

    public final float a() {
        return this.f87514c;
    }

    public final void b(@NotNull Context context, @RawRes int i10) {
        f0.p(context, "context");
        this.f87513b = this.f87512a.load(context, i10, 1);
    }

    public final void d() {
        int i10 = this.f87513b;
        if (i10 != 0) {
            SoundPool soundPool = this.f87512a;
            float f10 = this.f87514c;
            soundPool.play(i10, f10, f10, 1, 0, 1.0f);
        }
    }

    public final void e() {
        this.f87512a.release();
    }

    public final void f(float f10) {
        this.f87514c = Math.min(1.0f, Math.max(f10, 0.0f));
    }
}
