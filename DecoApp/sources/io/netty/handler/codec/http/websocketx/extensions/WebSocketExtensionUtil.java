package io.netty.handler.codec.http.websocketx.extensions;

import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.util.AsciiString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class WebSocketExtensionUtil {
    private static final String EXTENSION_SEPARATOR = ",";
    private static final Pattern PARAMETER = Pattern.compile("^([^=]+)(=[\\\"]?([^\\\"]+)[\\\"]?)?$");
    private static final char PARAMETER_EQUAL = '=';
    private static final String PARAMETER_SEPARATOR = ";";

    private WebSocketExtensionUtil() {
    }

    static String computeMergeExtensionsHeaderValue(String str, List<WebSocketExtensionData> list) {
        WebSocketExtensionData webSocketExtensionData;
        for (WebSocketExtensionData next : str != null ? extractExtensions(str) : Collections.emptyList()) {
            int i10 = 0;
            while (true) {
                if (i10 >= list.size()) {
                    webSocketExtensionData = null;
                    break;
                }
                webSocketExtensionData = list.get(i10);
                if (webSocketExtensionData.name().equals(next.name())) {
                    break;
                }
                i10++;
            }
            if (webSocketExtensionData == null) {
                list.add(next);
            } else {
                HashMap hashMap = new HashMap(webSocketExtensionData.parameters());
                hashMap.putAll(next.parameters());
                list.set(i10, new WebSocketExtensionData(webSocketExtensionData.name(), hashMap));
            }
        }
        StringBuilder sb2 = new StringBuilder(150);
        for (WebSocketExtensionData next2 : list) {
            sb2.append(next2.name());
            for (Map.Entry next3 : next2.parameters().entrySet()) {
                sb2.append(PARAMETER_SEPARATOR);
                sb2.append((String) next3.getKey());
                if (next3.getValue() != null) {
                    sb2.append(PARAMETER_EQUAL);
                    sb2.append((String) next3.getValue());
                }
            }
            sb2.append(",");
        }
        if (!list.isEmpty()) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public static List<WebSocketExtensionData> extractExtensions(String str) {
        Map map;
        String[] split = str.split(",");
        if (split.length <= 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(split.length);
        for (String split2 : split) {
            String[] split3 = split2.split(PARAMETER_SEPARATOR);
            String trim = split3[0].trim();
            if (split3.length > 1) {
                map = new HashMap(split3.length - 1);
                for (int i10 = 1; i10 < split3.length; i10++) {
                    Matcher matcher = PARAMETER.matcher(split3[i10].trim());
                    if (matcher.matches() && matcher.group(1) != null) {
                        map.put(matcher.group(1), matcher.group(3));
                    }
                }
            } else {
                map = Collections.emptyMap();
            }
            arrayList.add(new WebSocketExtensionData(trim, map));
        }
        return arrayList;
    }

    static boolean isWebsocketUpgrade(HttpHeaders httpHeaders) {
        AsciiString asciiString = HttpHeaderNames.UPGRADE;
        return httpHeaders.contains((CharSequence) asciiString) && httpHeaders.containsValue(HttpHeaderNames.CONNECTION, HttpHeaderValues.UPGRADE, true) && httpHeaders.contains((CharSequence) asciiString, (CharSequence) HttpHeaderValues.WEBSOCKET, true);
    }
}
