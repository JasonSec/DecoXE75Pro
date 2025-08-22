package com.amazon.identity.auth.device.utils;

import com.amazon.identity.auth.map.device.utils.a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17961a = "com.amazon.identity.auth.device.utils.b";

    public static String[] a(JSONObject jSONObject, String str) {
        List<String> b10 = b(jSONObject, str);
        if (b10 == null) {
            return null;
        }
        return (String[]) b10.toArray(new String[b10.size()]);
    }

    public static List<String> b(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(optJSONArray.length());
        int i10 = 0;
        while (i10 < optJSONArray.length()) {
            try {
                arrayList.add(optJSONArray.getString(i10));
                i10++;
            } catch (JSONException unused) {
                String str2 = f17961a;
                a.g(str2, str + " has no mapping in json, returning null array");
                return null;
            }
        }
        return arrayList;
    }
}
