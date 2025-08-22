package androidx.emoji2.text;

import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiCompatInitializer;
import java.util.concurrent.ThreadPoolExecutor;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer.b f11204a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EmojiCompat.h f11205b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f11206c;

    public /* synthetic */ f(EmojiCompatInitializer.b bVar, EmojiCompat.h hVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f11204a = bVar;
        this.f11205b = hVar;
        this.f11206c = threadPoolExecutor;
    }

    public final void run() {
        this.f11204a.d(this.f11205b, this.f11206c);
    }
}
