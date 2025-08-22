package kc;

import android.content.Context;
import android.content.res.AssetManager;
import android.media.SoundPool;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0007B\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bR0\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u000bj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006`\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001e\u0010\u0015\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lkc/e;", "", "", "musicName", "Lkotlin/d1;", "b", "", "a", "", "isMuted", "c", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "mMusicMap", "Landroid/media/SoundPool;", "Landroid/media/SoundPool;", "mSoundPool", "Landroid/content/res/AssetManager;", "kotlin.jvm.PlatformType", "Landroid/content/res/AssetManager;", "mAssetManager", "d", "Z", "mIsMuted", "Landroid/content/Context;", "context", "poolSize", "<init>", "(Landroid/content/Context;I)V", "e", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f67158e = new a((u) null);

    /* renamed from: f  reason: collision with root package name */
    public static final float f67159f = 1.0f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, Integer> f67160a = new HashMap<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private SoundPool f67161b;

    /* renamed from: c  reason: collision with root package name */
    private AssetManager f67162c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f67163d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lkc/e$a;", "", "", "DEFAULT_MUSIC_VOLUME", "F", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public e(@NotNull Context context, int i10) {
        f0.p(context, "context");
        this.f67161b = new SoundPool(i10, 3, 0);
        this.f67162c = context.getAssets();
    }

    public final int a(@NotNull String str) {
        f0.p(str, "musicName");
        try {
            int load = this.f67161b.load(this.f67162c.openFd(str), 0);
            this.f67160a.put(str, Integer.valueOf(load));
            return load;
        } catch (IOException e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    public final void b(@NotNull String str) {
        f0.p(str, "musicName");
        Integer num = this.f67160a.get(str);
        if (num != null && !this.f67163d) {
            this.f67161b.play(num.intValue(), 1.0f, 1.0f, 0, 0, 1.0f);
        }
    }

    public final void c(boolean z10) {
        this.f67163d = z10;
    }
}
