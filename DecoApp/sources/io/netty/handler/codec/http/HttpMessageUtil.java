package io.netty.handler.codec.http;

import io.netty.util.internal.StringUtil;
import java.util.Iterator;
import java.util.Map;
import kl.a;

final class HttpMessageUtil {
    private HttpMessageUtil() {
    }

    private static void appendCommon(StringBuilder sb2, HttpMessage httpMessage) {
        sb2.append(StringUtil.simpleClassName((Object) httpMessage));
        sb2.append("(decodeResult: ");
        sb2.append(httpMessage.decoderResult());
        sb2.append(", version: ");
        sb2.append(httpMessage.protocolVersion());
        sb2.append(')');
        sb2.append(StringUtil.NEWLINE);
    }

    private static void appendFullCommon(StringBuilder sb2, FullHttpMessage fullHttpMessage) {
        sb2.append(StringUtil.simpleClassName((Object) fullHttpMessage));
        sb2.append("(decodeResult: ");
        sb2.append(fullHttpMessage.decoderResult());
        sb2.append(", version: ");
        sb2.append(fullHttpMessage.protocolVersion());
        sb2.append(", content: ");
        sb2.append(fullHttpMessage.content());
        sb2.append(')');
        sb2.append(StringUtil.NEWLINE);
    }

    static StringBuilder appendFullRequest(StringBuilder sb2, FullHttpRequest fullHttpRequest) {
        appendFullCommon(sb2, fullHttpRequest);
        appendInitialLine(sb2, (HttpRequest) fullHttpRequest);
        appendHeaders(sb2, fullHttpRequest.headers());
        appendHeaders(sb2, fullHttpRequest.trailingHeaders());
        removeLastNewLine(sb2);
        return sb2;
    }

    static StringBuilder appendFullResponse(StringBuilder sb2, FullHttpResponse fullHttpResponse) {
        appendFullCommon(sb2, fullHttpResponse);
        appendInitialLine(sb2, (HttpResponse) fullHttpResponse);
        appendHeaders(sb2, fullHttpResponse.headers());
        appendHeaders(sb2, fullHttpResponse.trailingHeaders());
        removeLastNewLine(sb2);
        return sb2;
    }

    private static void appendHeaders(StringBuilder sb2, HttpHeaders httpHeaders) {
        Iterator<Map.Entry<String, String>> it2 = httpHeaders.iterator();
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            sb2.append((String) next.getKey());
            sb2.append(a.f87086c);
            sb2.append((String) next.getValue());
            sb2.append(StringUtil.NEWLINE);
        }
    }

    private static void appendInitialLine(StringBuilder sb2, HttpRequest httpRequest) {
        sb2.append(httpRequest.method());
        sb2.append(' ');
        sb2.append(httpRequest.uri());
        sb2.append(' ');
        sb2.append(httpRequest.protocolVersion());
        sb2.append(StringUtil.NEWLINE);
    }

    private static void appendInitialLine(StringBuilder sb2, HttpResponse httpResponse) {
        sb2.append(httpResponse.protocolVersion());
        sb2.append(' ');
        sb2.append(httpResponse.status());
        sb2.append(StringUtil.NEWLINE);
    }

    static StringBuilder appendRequest(StringBuilder sb2, HttpRequest httpRequest) {
        appendCommon(sb2, httpRequest);
        appendInitialLine(sb2, httpRequest);
        appendHeaders(sb2, httpRequest.headers());
        removeLastNewLine(sb2);
        return sb2;
    }

    static StringBuilder appendResponse(StringBuilder sb2, HttpResponse httpResponse) {
        appendCommon(sb2, httpResponse);
        appendInitialLine(sb2, httpResponse);
        appendHeaders(sb2, httpResponse.headers());
        removeLastNewLine(sb2);
        return sb2;
    }

    private static void removeLastNewLine(StringBuilder sb2) {
        sb2.setLength(sb2.length() - StringUtil.NEWLINE.length());
    }
}
