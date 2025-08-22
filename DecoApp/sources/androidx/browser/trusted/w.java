package androidx.browser.trusted;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import java.util.List;

public final class w {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Intent f2777a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final List<Uri> f2778b;

    w(@NonNull Intent intent, @NonNull List<Uri> list) {
        this.f2777a = intent;
        this.f2778b = list;
    }

    private void b(Context context) {
        for (Uri grantUriPermission : this.f2778b) {
            context.grantUriPermission(this.f2777a.getPackage(), grantUriPermission, 1);
        }
    }

    @NonNull
    public Intent a() {
        return this.f2777a;
    }

    public void c(@NonNull Context context) {
        b(context);
        ContextCompat.startActivity(context, this.f2777a, (Bundle) null);
    }
}
