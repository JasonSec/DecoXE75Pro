package com.tplink.tpm5.base.startup;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.a;
import androidx.emoji2.text.EmojiCompat;
import androidx.room.RoomDatabase;
import androidx.room.q0;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.base.constant.PingUrl;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.libtpnetwork.persistence.database.AppDatabase;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtpnetwork.persistence.datastore.m;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import com.tplink.libtpwifi.l;
import com.tplink.nbu.https.w;
import com.tplink.nbu.https.x;
import com.tplink.tls.session.g;
import com.tplink.tmp.util.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.e;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpresourceupdate.TPResourceUpdate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SupportFactory;
import org.jetbrains.annotations.NotNull;

@Keep
public class TPSDKInitializer implements androidx.startup.b<e> {
    private static final String ACCOUNT_NICKNAME_PREFIX = "ACCOUNT_NICKNAME_PREFIX_";
    private static final String APP_CURRENT_VERSION_HAD_CRASHES = "app_current_version_had_crashes";
    private static final String APP_MARKETING_LAST_QUERY_TIME_PREFIX = "app_marketing_last_query_time_";
    private static final String BILLING_STORAGE_KEY_STORE_ALIAS = "deco_billing_storage";
    private static final String DATA_STORE_NAME_GLOBAL = "global_info";
    private static final String FIRST_PUSH_HOMECARE = "first_push_homecare_";
    private static final String FIRST_TIME = "is_first";
    private static final String IS_AGREE_PRIVACY_TERMS = "is_agree_privacy_terms";
    private static final String IS_HOMECARE_AVIRA_FRAGMENT_FIRST_IN = "is_homecare_avira_fragment_first_in";
    private static final String LAST_LOGIN_ACCOUNT_EMAIL_KEY = "LAST_LOGIN_ACCOUNT_EMAIL_KEY";
    private static final String LATEST_IOT_DEVICE_CACHE_KEY_PREFIX = "latest_iot_device_cache_";
    private static final String ROOM_DATABASE_NAME = "deco_persist.db";
    private static final String SP_FILE_NAME = "aria_sp";
    private static final String TMP_TOKEN_PREFIX = "TMP_TOKEN_PREFIX_";
    private boolean passphraseChanged;

    class a implements a.b {
        a() {
        }

        public void a(int i10, String str, String str2) {
            if (i10 > 1) {
                td.a.B(str, str2);
            } else {
                td.a.e(str, str2);
            }
        }

        public boolean isEnabled(int i10) {
            return i10 >= 1;
        }
    }

    class b implements g.b {
        b() {
        }

        public void a(int i10, String str, String str2) {
            if (i10 > 1) {
                td.a.B(str, str2);
            } else {
                td.a.e(str, str2);
            }
        }

        public boolean isEnabled(int i10) {
            return i10 >= 1;
        }
    }

    class c extends RoomDatabase.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.tplink.libtpnetwork.persistence.database.b f21648a;

        c(com.tplink.libtpnetwork.persistence.database.b bVar) {
            this.f21648a = bVar;
        }

        public void a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            super.a(supportSQLiteDatabase);
            this.f21648a.g(supportSQLiteDatabase, true);
        }
    }

    static {
        System.setProperty("rx2.purge-enabled", ok.a.f87262g);
        System.setProperty("rx2.purge-period-seconds", "6000");
        io.reactivex.plugins.a.k0(new e());
    }

    private void accessibilityInitialize(@NonNull Context context) {
        AccessibilityManager.f58274a.i((Application) context.getApplicationContext());
    }

    private void contextInitialize(Context context) {
        w.c(x.a(context));
        e.s().v(context);
        io.reactivex.a.V(new f(this, context)).N0(io.reactivex.schedulers.b.g()).J0();
        Application application = (Application) context;
        com.tplink.tpm5.base.lifecycle.e.z(application);
        i.v(context);
        w3.c.G(application, false);
        ik.b.h(application);
        NetworkToolsBox.Companion.b().init(application, AppCloudNetworkService.o(), false, PingUrl.PING_URL.PING_GOOGLE);
        io.reactivex.a.V(new g()).N0(io.reactivex.schedulers.b.d()).J0();
        if (e.s().a() != null) {
            initResourceUpdate(context, e.s().a());
        }
    }

    private void dataStoreInitialize(Context context) {
        HashSet hashSet = new HashSet(2);
        hashSet.add(PlainEncryptKeyDelegate.f57202c);
        m.f56930c = new m(context, DATA_STORE_NAME_GLOBAL, "aria_sp", hashSet, new d());
        AppDataStoreDAO.f56849d = new AppDataStoreDAO(context);
    }

    private void databaseInitialize(Context context) {
        String databasePassphrase = getDatabasePassphrase(context);
        com.tplink.libtpnetwork.persistence.database.b bVar = new com.tplink.libtpnetwork.persistence.database.b(context);
        if (this.passphraseChanged && context.getDatabasePath(ROOM_DATABASE_NAME).exists()) {
            context.deleteDatabase(ROOM_DATABASE_NAME);
        }
        this.passphraseChanged = false;
        AppDatabase.f56747q = q0.a(context, AppDatabase.class, ROOM_DATABASE_NAME).b(new c(bVar)).q(new SupportFactory(SQLiteDatabase.getBytes(databasePassphrase.toCharArray()))).c(bVar).p().f();
        com.tplink.tpm5.component.account.iac.g.k((Application) context);
    }

    private void fixWebViewDataDirectoryBug(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                String processName = getProcessName(context);
                if (!context.getPackageName().equals(processName)) {
                    WebView.setDataDirectorySuffix(processName);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private String generateDatabasePassphrase(com.tplink.libtputility.security.b bVar) {
        this.passphraseChanged = true;
        String j10 = new com.tplink.libtputility.security.a().j();
        String b10 = bVar.b(j10, BILLING_STORAGE_KEY_STORE_ALIAS);
        if (b10 == null || b10.isEmpty()) {
            AppDataStoreDAO.f56849d.P0((String) null);
            return "";
        }
        AppDataStoreDAO.f56849d.P0(b10);
        return j10;
    }

    private String getDatabasePassphrase(Context context) {
        com.tplink.libtputility.security.b c10 = com.tplink.libtputility.security.b.c();
        if (c10.f(BILLING_STORAGE_KEY_STORE_ALIAS)) {
            String l10 = AppDataStoreDAO.f56849d.l();
            return (l10.isEmpty() || isBadBase64(l10)) ? generateDatabasePassphrase(c10) : c10.a(l10, BILLING_STORAGE_KEY_STORE_ALIAS);
        }
        c10.e(context, BILLING_STORAGE_KEY_STORE_ALIAS);
        return generateDatabasePassphrase(c10);
    }

    private String getProcessName(Context context) {
        if (context == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo next : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (next.pid == Process.myPid()) {
                return next.processName;
            }
        }
        return "";
    }

    private void initResourceUpdate(Context context, mb.c cVar) {
        String countryCode = AppCloudNetworkService.o().d() != null ? AppCloudNetworkService.o().d().getCountryCode() : "";
        List asList = Arrays.asList(new String[]{Locale.getDefault().toString()});
        String str = countryCode != null ? countryCode : "";
        com.tplink.tpresourceupdate.e eVar = r2;
        com.tplink.tpresourceupdate.e eVar2 = new com.tplink.tpresourceupdate.e(context, asList, str, false, false, cVar.v(), "", cVar.d(), "com.tplink.tpm5", cVar.p(), com.tplink.tpm5.b.f21603n, com.tplink.tpm5.b.f21608s, com.tplink.tpm5.b.Q, true, PlatformUtils.e(context));
        TPResourceUpdate.J().d(eVar, true);
    }

    private boolean isBadBase64(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Base64.decode(str, 0);
            } catch (IllegalArgumentException unused) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$contextInitialize$3(Context context) throws Exception {
        EmojiCompat.m(new androidx.emoji2.bundled.a(context));
        Application application = (Application) context;
        com.tplink.tpble.a.a(application);
        l.s().x(application);
        com.tplink.tpm5.component.smart.iotonboarding.view.utils.c.d().e(context);
        fixWebViewDataDirectoryBug(context);
        sk.c.k().l(application, AppCloudNetworkService.o(), AppDataStoreDAO.f56849d.a0() && AppDataStoreDAO.f56849d.u());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$0(Context context) {
        Looper.prepare();
        Toast.makeText(context, context.getString(R.string.deco_crash_toast_hint), 0).show();
        Looper.loop();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$1(Context context, Thread thread, Throwable th2) {
        new Thread(new b(context)).start();
        td.a.w("app crash:\n" + Log.getStackTraceString(th2));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ MutablePreferences lambda$dataStoreInitialize$2(MutablePreferences mutablePreferences) {
        mutablePreferences.n(androidx.datastore.preferences.core.c.f(LAST_LOGIN_ACCOUNT_EMAIL_KEY));
        mutablePreferences.n(androidx.datastore.preferences.core.c.a(IS_HOMECARE_AVIRA_FRAGMENT_FIRST_IN));
        mutablePreferences.n(androidx.datastore.preferences.core.c.a(IS_AGREE_PRIVACY_TERMS));
        mutablePreferences.n(androidx.datastore.preferences.core.c.a(APP_CURRENT_VERSION_HAD_CRASHES));
        mutablePreferences.n(androidx.datastore.preferences.core.c.a(FIRST_TIME));
        for (a.C0089a aVar : new ArrayList(mutablePreferences.a().keySet())) {
            String a10 = aVar.a();
            if (a10.startsWith(TMP_TOKEN_PREFIX) || a10.startsWith(ACCOUNT_NICKNAME_PREFIX) || a10.startsWith(APP_MARKETING_LAST_QUERY_TIME_PREFIX) || a10.startsWith(FIRST_PUSH_HOMECARE) || a10.startsWith(LATEST_IOT_DEVICE_CACHE_KEY_PREFIX) || xd.b.h(a10)) {
                mutablePreferences.n(aVar);
            }
        }
        return mutablePreferences;
    }

    @NotNull
    @NonNull
    public e create(@NotNull @NonNull Context context) {
        g7.a.a(new c(context));
        td.a.m(context, "Deco", false, false, true, (com.orhanobut.logger.g) null, new ud.c[0]);
        com.tplink.tmp.util.a.c(new a());
        g.c(new b());
        dataStoreInitialize(context);
        contextInitialize(context);
        databaseInitialize(context);
        accessibilityInitialize(context);
        return e.s();
    }

    @NotNull
    @NonNull
    public List<Class<? extends androidx.startup.b<?>>> dependencies() {
        return Collections.emptyList();
    }
}
