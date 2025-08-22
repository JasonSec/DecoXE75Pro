package com.tplink.base.util.wireless.onvif.util;

import android.net.Uri;
import android.util.Xml;
import com.amazon.identity.auth.device.datastore.h;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.ByteArrayInputStream;
import jb.a;
import org.xmlpull.v1.XmlPullParser;

public class c {
    public static a a(String str) throws Exception {
        td.a.B("Onvif", str);
        a aVar = new a();
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(new ByteArrayInputStream(str.getBytes()), "UTF-8");
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType == 2) {
                if (newPullParser.getName().equals("XAddrs")) {
                    aVar.x(newPullParser.nextText().split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)[0]);
                }
                if (newPullParser.getName().equals("MessageID")) {
                    aVar.z(newPullParser.nextText());
                }
                if (newPullParser.getName().equals(h.f17766x2)) {
                    String[] split = newPullParser.nextText().split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    int length = split.length;
                    for (int i10 = 0; i10 < length; i10++) {
                        String str2 = split[i10];
                        String path = Uri.parse(str2).getPath();
                        if (path != null) {
                            str2 = path;
                        }
                        if (str2.contains("name/")) {
                            aVar.o(str2.split("name/")[1]);
                        } else if (str2.contains("hardware/")) {
                            aVar.n(str2.split("hardware/")[1]);
                        } else if (str2.contains("vendor/")) {
                            aVar.p(str2.split("vendor/")[1]);
                        } else if (str2.contains("location/")) {
                            aVar.s(str2.split("location/")[1]);
                        }
                    }
                }
            }
        }
        return aVar;
    }
}
