package chip.platform;

import java.util.Map;

public class ChipMdnsCallbackImpl implements ChipMdnsCallback {
    public byte[] getTextEntryData(Map<String, byte[]> map, String str) {
        return map.get(str);
    }

    public String[] getTextEntryKeys(Map<String, byte[]> map) {
        return (String[]) map.keySet().toArray(new String[map.size()]);
    }

    public native void handleServiceBrowse(String[] strArr, String str, long j10, long j11);

    public native void handleServiceResolve(String str, String str2, String str3, String str4, int i10, Map<String, byte[]> map, long j10, long j11);
}
