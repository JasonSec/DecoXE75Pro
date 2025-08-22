package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.widget.TextViewCompat;
import java.util.ArrayList;
import java.util.List;
import o.a;

@Deprecated
class d implements AdapterView.OnItemClickListener {

    /* renamed from: f  reason: collision with root package name */
    private static final String f2539f = "BrowserActionskMenuUi";

    /* renamed from: a  reason: collision with root package name */
    final Context f2540a;

    /* renamed from: b  reason: collision with root package name */
    final Uri f2541b;

    /* renamed from: c  reason: collision with root package name */
    private final List<a> f2542c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    C0025d f2543d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private c f2544e;

    class a implements Runnable {
        a() {
        }

        public void run() {
            ((ClipboardManager) d.this.f2540a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("url", d.this.f2541b.toString()));
            Toast.makeText(d.this.f2540a, d.this.f2540a.getString(a.e.copy_toast_msg), 0).show();
        }
    }

    class b implements DialogInterface.OnShowListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f2546a;

        b(View view) {
            this.f2546a = view;
        }

        public void onShow(DialogInterface dialogInterface) {
            C0025d dVar = d.this.f2543d;
            if (dVar == null) {
                Log.e(d.f2539f, "Cannot trigger menu item listener, it is null");
            } else {
                dVar.a(this.f2546a);
            }
        }
    }

    class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f2548a;

        /* renamed from: c  reason: collision with root package name */
        private sb.c f2550c;

        c(TextView textView) {
            this.f2548a = textView;
        }

        public void onClick(View view) {
            TextView textView;
            TextUtils.TruncateAt truncateAt;
            if (this.f2550c == null) {
                this.f2550c = new sb.c();
            }
            if (!this.f2550c.b(sb.d.b("androidx/browser/browseractions/BrowserActionsFallbackMenuUi$3", "onClick", new Object[]{view}))) {
                if (TextViewCompat.k(this.f2548a) == Integer.MAX_VALUE) {
                    this.f2548a.setMaxLines(1);
                    textView = this.f2548a;
                    truncateAt = TextUtils.TruncateAt.END;
                } else {
                    this.f2548a.setMaxLines(Integer.MAX_VALUE);
                    textView = this.f2548a;
                    truncateAt = null;
                }
                textView.setEllipsize(truncateAt);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    /* renamed from: androidx.browser.browseractions.d$d  reason: collision with other inner class name */
    interface C0025d {
        void a(View view);
    }

    d(@NonNull Context context, @NonNull Uri uri, @NonNull List<a> list) {
        this.f2540a = context;
        this.f2541b = uri;
        this.f2542c = b(list);
    }

    private Runnable a() {
        return new a();
    }

    @NonNull
    private List<a> b(List<a> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a(this.f2540a.getString(a.e.fallback_menu_item_open_in_browser), c()));
        arrayList.add(new a(this.f2540a.getString(a.e.fallback_menu_item_copy_link), a()));
        arrayList.add(new a(this.f2540a.getString(a.e.fallback_menu_item_share_link), d()));
        arrayList.addAll(list);
        return arrayList;
    }

    private PendingIntent c() {
        return PendingIntent.getActivity(this.f2540a, 0, new Intent("android.intent.action.VIEW", this.f2541b), 67108864);
    }

    private PendingIntent d() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", this.f2541b.toString());
        intent.setType("text/plain");
        return PendingIntent.getActivity(this.f2540a, 0, intent, 67108864);
    }

    private BrowserActionsFallbackMenuView f(View view) {
        BrowserActionsFallbackMenuView browserActionsFallbackMenuView = (BrowserActionsFallbackMenuView) view.findViewById(a.c.browser_actions_menu_view);
        TextView textView = (TextView) view.findViewById(a.c.browser_actions_header_text);
        textView.setText(this.f2541b.toString());
        textView.setOnClickListener(new c(textView));
        ListView listView = (ListView) view.findViewById(a.c.browser_actions_menu_items);
        listView.setAdapter(new b(this.f2542c, this.f2540a));
        listView.setOnItemClickListener(this);
        return browserActionsFallbackMenuView;
    }

    public void e() {
        View inflate = LayoutInflater.from(this.f2540a).inflate(a.d.browser_actions_context_menu_page, (ViewGroup) null);
        c cVar = new c(this.f2540a, f(inflate));
        this.f2544e = cVar;
        cVar.setContentView(inflate);
        if (this.f2543d != null) {
            this.f2544e.setOnShowListener(new b(inflate));
        }
        this.f2544e.show();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void g(@Nullable C0025d dVar) {
        this.f2543d = dVar;
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        a aVar = this.f2542c.get(i10);
        if (aVar.a() != null) {
            try {
                aVar.a().send();
            } catch (PendingIntent.CanceledException e10) {
                Log.e(f2539f, "Failed to send custom item action", e10);
            }
        } else if (aVar.d() != null) {
            aVar.d().run();
        }
        c cVar = this.f2544e;
        if (cVar == null) {
            Log.e(f2539f, "Cannot dismiss dialog, it has already been dismissed.");
        } else {
            cVar.dismiss();
        }
    }
}
