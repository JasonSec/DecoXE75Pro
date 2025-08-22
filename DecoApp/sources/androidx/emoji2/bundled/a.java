package androidx.emoji2.bundled;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.n;

public class a extends EmojiCompat.c {

    /* renamed from: androidx.emoji2.bundled.a$a  reason: collision with other inner class name */
    private static class C0096a implements EmojiCompat.g {

        /* renamed from: a  reason: collision with root package name */
        private final Context f11133a;

        C0096a(@NonNull Context context) {
            this.f11133a = context.getApplicationContext();
        }

        @RequiresApi(19)
        public void a(@NonNull EmojiCompat.h hVar) {
            r.m(hVar, "loaderCallback cannot be null");
            Thread thread = new Thread(new b(this.f11133a, hVar));
            thread.setDaemon(false);
            thread.start();
        }
    }

    @RequiresApi(19)
    private static class b implements Runnable {

        /* renamed from: c  reason: collision with root package name */
        private static final String f11134c = "NotoColorEmojiCompat.ttf";

        /* renamed from: a  reason: collision with root package name */
        private final EmojiCompat.h f11135a;

        /* renamed from: b  reason: collision with root package name */
        private final Context f11136b;

        b(Context context, EmojiCompat.h hVar) {
            this.f11136b = context;
            this.f11135a = hVar;
        }

        public void run() {
            try {
                this.f11135a.b(n.b(this.f11136b.getAssets(), f11134c));
            } catch (Throwable th2) {
                this.f11135a.a(th2);
            }
        }
    }

    public a(@NonNull Context context) {
        super(new C0096a(context));
    }
}
