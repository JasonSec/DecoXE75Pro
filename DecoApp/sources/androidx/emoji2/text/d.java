package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.provider.f;
import androidx.core.util.r;
import androidx.emoji2.text.EmojiCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class d {

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class a {
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private static final String f11197b = "emoji2.text.DefaultEmojiConfig";
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        private static final String f11198c = "androidx.content.action.LOAD_EMOJI_FONT";
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        private static final String f11199d = "emojicompat-emoji-font";

        /* renamed from: a  reason: collision with root package name */
        private final b f11200a;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public a(@Nullable b bVar) {
            this.f11200a = bVar == null ? e() : bVar;
        }

        @Nullable
        private EmojiCompat.c a(@NonNull Context context, @Nullable f fVar) {
            if (fVar == null) {
                return null;
            }
            return new j(context, fVar);
        }

        @NonNull
        private List<List<byte[]>> b(@NonNull Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature byteArray : signatureArr) {
                arrayList.add(byteArray.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        @NonNull
        private f d(@NonNull ProviderInfo providerInfo, @NonNull PackageManager packageManager) throws PackageManager.NameNotFoundException {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new f(str, str2, f11199d, b(this.f11200a.b(packageManager, str2)));
        }

        @NonNull
        private static b e() {
            return Build.VERSION.SDK_INT >= 28 ? new C0098d() : new c();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
            r2 = r2.applicationInfo;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private boolean f(@androidx.annotation.Nullable android.content.pm.ProviderInfo r2) {
            /*
                r1 = this;
                if (r2 == 0) goto L_0x000d
                android.content.pm.ApplicationInfo r2 = r2.applicationInfo
                if (r2 == 0) goto L_0x000d
                int r2 = r2.flags
                r0 = 1
                r2 = r2 & r0
                if (r2 != r0) goto L_0x000d
                goto L_0x000e
            L_0x000d:
                r0 = 0
            L_0x000e:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.d.a.f(android.content.pm.ProviderInfo):boolean");
        }

        @Nullable
        private ProviderInfo g(@NonNull PackageManager packageManager) {
            for (ResolveInfo a10 : this.f11200a.c(packageManager, new Intent(f11198c), 0)) {
                ProviderInfo a11 = this.f11200a.a(a10);
                if (f(a11)) {
                    return a11;
                }
            }
            return null;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public EmojiCompat.c c(@NonNull Context context) {
            return a(context, h(context));
        }

        /* access modifiers changed from: package-private */
        @VisibleForTesting
        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public f h(@NonNull Context context) {
            PackageManager packageManager = context.getPackageManager();
            r.m(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo g10 = g(packageManager);
            if (g10 == null) {
                return null;
            }
            try {
                return d(g10, packageManager);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf(f11197b, e10);
                return null;
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class b {
        @Nullable
        public ProviderInfo a(@NonNull ResolveInfo resolveInfo) {
            throw new IllegalStateException("Unable to get provider info prior to API 19");
        }

        @NonNull
        public Signature[] b(@NonNull PackageManager packageManager, @NonNull String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        @NonNull
        public List<ResolveInfo> c(@NonNull PackageManager packageManager, @NonNull Intent intent, int i10) {
            return Collections.emptyList();
        }
    }

    @RequiresApi(19)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class c extends b {
        @Nullable
        public ProviderInfo a(@NonNull ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @NonNull
        public List<ResolveInfo> c(@NonNull PackageManager packageManager, @NonNull Intent intent, int i10) {
            return packageManager.queryIntentContentProviders(intent, i10);
        }
    }

    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: androidx.emoji2.text.d$d  reason: collision with other inner class name */
    public static class C0098d extends c {
        @NonNull
        public Signature[] b(@NonNull PackageManager packageManager, @NonNull String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    private d() {
    }

    @Nullable
    public static j a(@NonNull Context context) {
        return (j) new a((b) null).c(context);
    }
}
