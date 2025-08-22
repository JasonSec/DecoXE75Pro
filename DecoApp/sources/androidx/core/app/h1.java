package androidx.core.app;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class h1 {

    /* renamed from: a  reason: collision with root package name */
    final String f8489a;

    /* renamed from: b  reason: collision with root package name */
    CharSequence f8490b;

    /* renamed from: c  reason: collision with root package name */
    String f8491c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f8492d;

    /* renamed from: e  reason: collision with root package name */
    private List<a1> f8493e;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final h1 f8494a;

        public a(@NonNull String str) {
            this.f8494a = new h1(str);
        }

        @NonNull
        public h1 a() {
            return this.f8494a;
        }

        @NonNull
        public a b(@Nullable String str) {
            this.f8494a.f8491c = str;
            return this;
        }

        @NonNull
        public a c(@Nullable CharSequence charSequence) {
            this.f8494a.f8490b = charSequence;
            return this;
        }
    }

    @RequiresApi(28)
    h1(@NonNull NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.emptyList());
    }

    @RequiresApi(26)
    h1(@NonNull NotificationChannelGroup notificationChannelGroup, @NonNull List<NotificationChannel> list) {
        this(notificationChannelGroup.getId());
        List<a1> list2;
        this.f8490b = notificationChannelGroup.getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            this.f8491c = notificationChannelGroup.getDescription();
        }
        if (i10 >= 28) {
            this.f8492d = notificationChannelGroup.isBlocked();
            list2 = b(notificationChannelGroup.getChannels());
        } else {
            list2 = b(list);
        }
        this.f8493e = list2;
    }

    h1(@NonNull String str) {
        this.f8493e = Collections.emptyList();
        this.f8489a = (String) r.l(str);
    }

    @RequiresApi(26)
    private List<a1> b(List<NotificationChannel> list) {
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel next : list) {
            if (this.f8489a.equals(next.getGroup())) {
                arrayList.add(new a1(next));
            }
        }
        return arrayList;
    }

    @NonNull
    public List<a1> a() {
        return this.f8493e;
    }

    @Nullable
    public String c() {
        return this.f8491c;
    }

    @NonNull
    public String d() {
        return this.f8489a;
    }

    @Nullable
    public CharSequence e() {
        return this.f8490b;
    }

    /* access modifiers changed from: package-private */
    public NotificationChannelGroup f() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26) {
            return null;
        }
        NotificationChannelGroup notificationChannelGroup = new NotificationChannelGroup(this.f8489a, this.f8490b);
        if (i10 >= 28) {
            notificationChannelGroup.setDescription(this.f8491c);
        }
        return notificationChannelGroup;
    }

    public boolean g() {
        return this.f8492d;
    }

    @NonNull
    public a h() {
        return new a(this.f8489a).c(this.f8490b).b(this.f8491c);
    }
}
