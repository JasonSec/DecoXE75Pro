package com.tplink.base.util.wireless;

import android.os.Build;
import com.tplink.base.util.WifiUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static String f45625a = "b";

    public static HashMap<String, String> a() {
        String str;
        String str2;
        HashMap<String, String> hashMap = new HashMap<>();
        String str3 = "cat proc/net/arp";
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                str3 = "ip neigh show";
            }
            InputStream inputStream = Runtime.getRuntime().exec(str3).getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.contains("00:00:00:00:00:00") && !readLine.contains("IP")) {
                    String[] split = readLine.split("\\s+");
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (split.length > 4 && WifiUtil.g(split[0])) {
                            str = split[0];
                            str2 = split[4];
                        }
                    } else if (split.length >= 4 && WifiUtil.g(split[0])) {
                        str = split[0];
                        str2 = split[3];
                    }
                    hashMap.put(str, str2);
                }
            }
            inputStream.close();
            bufferedReader.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return hashMap;
    }

    public static HashMap<String, String> b(List<String> list) {
        HashMap<String, String> hashMap = new HashMap<>();
        HashMap<String, String> a10 = a();
        if (list != null && !a10.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (Map.Entry next : a10.entrySet()) {
                if (!hashSet.contains(next.getValue())) {
                    hashSet.add((String) next.getValue());
                } else if (list.contains(next.getKey())) {
                    hashMap.put((String) next.getKey(), (String) next.getValue());
                }
            }
        }
        return hashMap;
    }
}
