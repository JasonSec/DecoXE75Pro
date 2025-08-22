package androidx.browser.browseractions;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

@Deprecated
class b extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f2525a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f2526b;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f2527a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f2528b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ e3.a f2529c;

        a(String str, c cVar, e3.a aVar) {
            this.f2527a = str;
            this.f2528b = cVar;
            this.f2529c = aVar;
        }

        public void run() {
            Bitmap bitmap;
            if (TextUtils.equals(this.f2527a, this.f2528b.f2533b.getText())) {
                try {
                    bitmap = (Bitmap) this.f2529c.get();
                } catch (InterruptedException | ExecutionException unused) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    this.f2528b.f2532a.setVisibility(0);
                    this.f2528b.f2532a.setImageBitmap(bitmap);
                    return;
                }
                this.f2528b.f2532a.setVisibility(4);
                this.f2528b.f2532a.setImageBitmap((Bitmap) null);
            }
        }
    }

    /* renamed from: androidx.browser.browseractions.b$b  reason: collision with other inner class name */
    class C0024b implements Executor {
        C0024b() {
        }

        public void execute(@NonNull Runnable runnable) {
            runnable.run();
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        final ImageView f2532a;

        /* renamed from: b  reason: collision with root package name */
        final TextView f2533b;

        c(ImageView imageView, TextView textView) {
            this.f2532a = imageView;
            this.f2533b = textView;
        }
    }

    b(List<a> list, Context context) {
        this.f2525a = list;
        this.f2526b = context;
    }

    public int getCount() {
        return this.f2525a.size();
    }

    public Object getItem(int i10) {
        return this.f2525a.get(i10);
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: androidx.browser.browseractions.b$c} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View getView(int r4, android.view.View r5, android.view.ViewGroup r6) {
        /*
            r3 = this;
            java.util.List<androidx.browser.browseractions.a> r6 = r3.f2525a
            java.lang.Object r4 = r6.get(r4)
            androidx.browser.browseractions.a r4 = (androidx.browser.browseractions.a) r4
            r6 = 0
            if (r5 != 0) goto L_0x003c
            android.content.Context r5 = r3.f2526b
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            int r0 = o.a.d.browser_actions_context_menu_row
            android.view.View r5 = r5.inflate(r0, r6)
            int r0 = o.a.c.browser_actions_menu_item_icon
            android.view.View r0 = r5.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            int r1 = o.a.c.browser_actions_menu_item_text
            android.view.View r1 = r5.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r0 == 0) goto L_0x0034
            if (r1 == 0) goto L_0x0034
            androidx.browser.browseractions.b$c r2 = new androidx.browser.browseractions.b$c
            r2.<init>(r0, r1)
            r5.setTag(r2)
            goto L_0x0043
        L_0x0034:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Browser Actions fallback UI does not contain necessary Views."
            r4.<init>(r5)
            throw r4
        L_0x003c:
            java.lang.Object r0 = r5.getTag()
            r2 = r0
            androidx.browser.browseractions.b$c r2 = (androidx.browser.browseractions.b.c) r2
        L_0x0043:
            java.lang.String r0 = r4.e()
            android.widget.TextView r1 = r2.f2533b
            r1.setText(r0)
            int r1 = r4.b()
            if (r1 == 0) goto L_0x0066
            android.content.Context r0 = r3.f2526b
            android.content.res.Resources r0 = r0.getResources()
            int r4 = r4.b()
            android.graphics.drawable.Drawable r4 = androidx.core.content.res.h.g(r0, r4, r6)
            android.widget.ImageView r6 = r2.f2532a
            r6.setImageDrawable(r4)
            goto L_0x0093
        L_0x0066:
            android.net.Uri r1 = r4.c()
            if (r1 == 0) goto L_0x0088
            android.content.Context r6 = r3.f2526b
            android.content.ContentResolver r6 = r6.getContentResolver()
            android.net.Uri r4 = r4.c()
            e3.a r4 = androidx.browser.browseractions.e.l(r6, r4)
            androidx.browser.browseractions.b$a r6 = new androidx.browser.browseractions.b$a
            r6.<init>(r0, r2, r4)
            androidx.browser.browseractions.b$b r0 = new androidx.browser.browseractions.b$b
            r0.<init>()
            r4.addListener(r6, r0)
            goto L_0x0093
        L_0x0088:
            android.widget.ImageView r4 = r2.f2532a
            r4.setImageBitmap(r6)
            android.widget.ImageView r4 = r2.f2532a
            r6 = 4
            r4.setVisibility(r6)
        L_0x0093:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.browser.browseractions.b.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
