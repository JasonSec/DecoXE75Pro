package androidx.core.app;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;

public final class a5 implements Iterable<Intent> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f8440c = "TaskStackBuilder";

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Intent> f8441a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final Context f8442b;

    @RequiresApi(16)
    static class a {
        private a() {
        }

        @DoNotInline
        static PendingIntent a(Context context, int i10, Intent[] intentArr, int i11, Bundle bundle) {
            return PendingIntent.getActivities(context, i10, intentArr, i11, bundle);
        }
    }

    public interface b {
        @Nullable
        Intent p();
    }

    private a5(Context context) {
        this.f8442b = context;
    }

    @NonNull
    public static a5 k(@NonNull Context context) {
        return new a5(context);
    }

    @Deprecated
    public static a5 n(Context context) {
        return k(context);
    }

    @NonNull
    public a5 b(@NonNull Intent intent) {
        this.f8441a.add(intent);
        return this;
    }

    @NonNull
    public a5 c(@NonNull Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f8442b.getPackageManager());
        }
        if (component != null) {
            f(component);
        }
        b(intent);
        return this;
    }

    @NonNull
    public a5 d(@NonNull Activity activity) {
        Intent p10 = activity instanceof b ? ((b) activity).p() : null;
        if (p10 == null) {
            p10 = y.a(activity);
        }
        if (p10 != null) {
            ComponentName component = p10.getComponent();
            if (component == null) {
                component = p10.resolveActivity(this.f8442b.getPackageManager());
            }
            f(component);
            b(p10);
        }
        return this;
    }

    @NonNull
    public a5 f(@NonNull ComponentName componentName) {
        int size = this.f8441a.size();
        try {
            Context context = this.f8442b;
            while (true) {
                Intent b10 = y.b(context, componentName);
                if (b10 == null) {
                    return this;
                }
                this.f8441a.add(size, b10);
                context = this.f8442b;
                componentName = b10.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e(f8440c, "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    @NonNull
    public a5 i(@NonNull Class<?> cls) {
        return f(new ComponentName(this.f8442b, cls));
    }

    @NonNull
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f8441a.iterator();
    }

    @Nullable
    public Intent m(int i10) {
        return this.f8441a.get(i10);
    }

    @Deprecated
    public Intent o(int i10) {
        return m(i10);
    }

    public int p() {
        return this.f8441a.size();
    }

    @NonNull
    public Intent[] s() {
        int size = this.f8441a.size();
        Intent[] intentArr = new Intent[size];
        if (size == 0) {
            return intentArr;
        }
        intentArr[0] = new Intent(this.f8441a.get(0)).addFlags(268484608);
        for (int i10 = 1; i10 < size; i10++) {
            intentArr[i10] = new Intent(this.f8441a.get(i10));
        }
        return intentArr;
    }

    @Nullable
    public PendingIntent t(int i10, int i11) {
        return u(i10, i11, (Bundle) null);
    }

    @Nullable
    public PendingIntent u(int i10, int i11, @Nullable Bundle bundle) {
        if (!this.f8441a.isEmpty()) {
            Intent[] intentArr = (Intent[]) this.f8441a.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            return a.a(this.f8442b, i10, intentArr, i11, bundle);
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
    }

    public void v() {
        w((Bundle) null);
    }

    public void w(@Nullable Bundle bundle) {
        if (!this.f8441a.isEmpty()) {
            Intent[] intentArr = (Intent[]) this.f8441a.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!ContextCompat.startActivities(this.f8442b, intentArr, bundle)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                this.f8442b.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }
}
