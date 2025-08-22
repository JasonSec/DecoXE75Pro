package org.extra.tools;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
import org.libpag.PAG;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicReference f102636a = new AtomicReference(b.Unreported);

    class a implements Runnable {
        a() {
        }

        public void run() {
            e.f();
        }
    }

    private enum b {
        Unreported,
        Reporting,
        Reported
    }

    private static boolean b(String str, String str2, String str3, String str4) {
        boolean z10 = false;
        try {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL("https://otheve.beacon.qq.com/analytics/v2_upload").openConnection();
            httpsURLConnection.setConnectTimeout(2000);
            httpsURLConnection.setReadTimeout(5000);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream(), "UTF-8");
            BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
            bufferedWriter.write(d(str, str2, str3, str4));
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStreamWriter.close();
            httpsURLConnection.connect();
            if (httpsURLConnection.getResponseCode() == 200) {
                StringBuilder sb2 = new StringBuilder();
                InputStreamReader inputStreamReader = new InputStreamReader(httpsURLConnection.getInputStream(), "UTF-8");
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb2.append(readLine);
                }
                bufferedReader.close();
                inputStreamReader.close();
                if (new JSONObject(sb2.toString()).optInt("result") == 200) {
                    z10 = true;
                }
            }
            httpsURLConnection.disconnect();
        } catch (Throwable unused) {
        }
        return z10;
    }

    private static String c() {
        return new SimpleDateFormat("yyyy-MM").format(new Date());
    }

    private static String d(String str, String str2, String str3, String str4) {
        return "{\"appVersion\":\"\",\"sdkId\":\"\",\"sdkVersion\":\"" + str + "\",\"mainAppKey\":\"0DOU0K0WD05SLYU3\",\"platformId\":\"\",\"common\":{\"A2\":\"pag_sdk_report\"},\"events\":[{\"eventCode\":\"pag_sdk_report\",\"eventTime\":\"" + System.currentTimeMillis() + "\",\"mapValue\":{\"appName\":\"" + str2 + "\",\"appID\":\"" + str3 + "\",\"appPlatform\":\"Android\",\"previousSDKVersion\":\"" + str4 + "\"}}]}";
    }

    public static void e() {
        ThreadPoolExecutor threadPoolExecutor;
        Throwable th2;
        AtomicReference atomicReference = f102636a;
        if (atomicReference.get() == b.Unreported) {
            atomicReference.set(b.Reporting);
            try {
                threadPoolExecutor = new ThreadPoolExecutor(2, 4, 1, TimeUnit.SECONDS, new ArrayBlockingQueue(2));
                try {
                    threadPoolExecutor.execute(new a());
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                threadPoolExecutor = null;
                th2 = th4;
                try {
                    th2.printStackTrace();
                    threadPoolExecutor.shutdown();
                } catch (Throwable th5) {
                    threadPoolExecutor.shutdown();
                    throw th5;
                }
            }
            threadPoolExecutor.shutdown();
        }
    }

    /* access modifiers changed from: private */
    public static void f() {
        b bVar;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        b bVar2;
        Context a10 = a.a();
        if (a10 != null) {
            String SDKVersion = PAG.SDKVersion();
            if (!TextUtils.isEmpty(SDKVersion)) {
                SharedPreferences sharedPreferences = a10.getSharedPreferences("pag_reporter", 0);
                String str = "";
                String string = sharedPreferences.getString("last_pag_version", str);
                String string2 = sharedPreferences.getString("pag_report_time", str);
                String c10 = c();
                if (!SDKVersion.equals(string) || !c10.equals(string2)) {
                    String packageName = a10.getPackageName();
                    if (!TextUtils.isEmpty(packageName)) {
                        PackageManager packageManager = a10.getPackageManager();
                        try {
                            str = packageManager.getPackageInfo(packageName, 0).applicationInfo.loadLabel(packageManager).toString();
                        } catch (Throwable unused) {
                        }
                        if (packageManager.checkPermission("android.permission.INTERNET", packageName) == 0) {
                            if (b(SDKVersion, str, packageName, string)) {
                                sharedPreferences.edit().putString("last_pag_version", SDKVersion).apply();
                                sharedPreferences.edit().putString("pag_report_time", c10).apply();
                                atomicReference = f102636a;
                                bVar = b.Reported;
                            } else {
                                atomicReference = f102636a;
                                bVar = b.Unreported;
                            }
                            atomicReference.set(bVar);
                            return;
                        }
                    }
                } else {
                    atomicReference2 = f102636a;
                    bVar2 = b.Reported;
                    atomicReference2.set(bVar2);
                }
            }
        }
        atomicReference2 = f102636a;
        bVar2 = b.Unreported;
        atomicReference2.set(bVar2);
    }
}
