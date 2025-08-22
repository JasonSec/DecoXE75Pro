package net.posick.mdns;

import java.io.Serializable;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.xbill.DNS.Name;
import org.xbill.DNS.SRVRecord;
import org.xbill.DNS.TXTRecord;
import org.xbill.DNS.TextParseException;

public class ServiceInstance implements Serializable {
    private static final long serialVersionUID = 201210181454L;
    private List<InetAddress> addresses;
    private Name host;
    private final ServiceName name;
    private String niceText;
    private final List<Name> pointers;
    private int port;
    private int priority;
    private String[] text;
    private final Map<String, String> textAttributes;
    private int weight;

    public ServiceInstance(ServiceName serviceName, int i10, int i11, int i12, Name name2, String... strArr) throws UnknownHostException {
        this(serviceName, i10, i11, i12, name2, new InetAddress[]{InetAddress.getLocalHost()}, strArr);
    }

    public ServiceInstance(ServiceName serviceName, int i10, int i11, int i12, Name name2, InetAddress[] inetAddressArr, Collection collection) {
        this(serviceName, i10, i11, i12, name2, inetAddressArr, parseTextRecords(collection));
    }

    public ServiceInstance(ServiceName serviceName, int i10, int i11, int i12, Name name2, InetAddress[] inetAddressArr, Map<String, String> map) {
        this.pointers = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.textAttributes = linkedHashMap;
        this.addresses = new ArrayList();
        this.name = serviceName;
        this.host = name2;
        this.priority = i10;
        this.weight = i11;
        this.port = i12;
        if (inetAddressArr != null) {
            this.addresses = new ArrayList(Arrays.asList(inetAddressArr));
        }
        if (map != null) {
            linkedHashMap.putAll(map);
            this.text = new String[map.size()];
            Map.Entry[] entryArr = (Map.Entry[]) map.entrySet().toArray(new Map.Entry[0]);
            for (int i13 = 0; i13 < entryArr.length; i13++) {
                String[] strArr = this.text;
                strArr[i13] = entryArr[i13].getKey() + "=" + entryArr[i13].getValue();
            }
        }
    }

    public ServiceInstance(ServiceName serviceName, int i10, int i11, int i12, Name name2, InetAddress[] inetAddressArr, String... strArr) {
        this(serviceName, i10, i11, i12, name2, inetAddressArr, parseTextRecords(strArr));
    }

    public ServiceInstance(ServiceName serviceName, int i10, int i11, int i12, Name name2, InetAddress[] inetAddressArr, TXTRecord... tXTRecordArr) {
        this(serviceName, i10, i11, i12, name2, inetAddressArr, parseTextRecords(tXTRecordArr));
    }

    public ServiceInstance(SRVRecord sRVRecord) throws TextParseException {
        this(new ServiceName(sRVRecord.getName()), sRVRecord.getPriority(), sRVRecord.getWeight(), sRVRecord.getPort(), sRVRecord.getTarget(), (InetAddress[]) null, (Map<String, String>) null);
    }

    protected static Map<String, String> parseTextRecords(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            return (Map) obj;
        }
        if (obj.getClass().isArray()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                linkedHashMap = new LinkedHashMap();
                for (Object parseTextRecords : objArr) {
                    Map<String, String> parseTextRecords2 = parseTextRecords(parseTextRecords);
                    if (parseTextRecords2 != null && parseTextRecords2.size() > 0) {
                        linkedHashMap.putAll(parseTextRecords2);
                    }
                }
            }
            return linkedHashMap;
        } else if (obj instanceof Collection) {
            return parseTextRecords(((Collection) obj).toArray());
        } else {
            if (obj instanceof TXTRecord) {
                return parseTextRecords(((TXTRecord) obj).getStrings().toArray());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (String str : split(obj.toString())) {
                if (str != null && str.length() > 0) {
                    int indexOf = str.indexOf(61);
                    String str2 = "";
                    if (indexOf >= 0) {
                        String substring = str.substring(0, indexOf);
                        int i10 = indexOf + 1;
                        if (i10 <= str.length()) {
                            str2 = str.substring(i10);
                        }
                        str = substring;
                    }
                    linkedHashMap2.put(str, str2);
                }
            }
            return linkedHashMap2;
        }
    }

    private static String[] split(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        char[] charArray = (str + 10).toCharArray();
        int length = charArray.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = charArray[i10];
            if (Character.isWhitespace(c10)) {
                arrayList.add(sb2.toString());
                sb2.setLength(0);
            } else if (c10 != '\"') {
                if (c10 != '\\') {
                    sb2.append(c10);
                    if (z10) {
                        z10 = false;
                    }
                } else {
                    z10 = true;
                }
            } else if (z10) {
                sb2.append(c10);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public void addAddress(InetAddress inetAddress) {
        if (!this.addresses.contains(inetAddress)) {
            this.addresses.add(inetAddress);
        }
    }

    public void addPointer(Name name2) {
        if (!this.pointers.contains(name2)) {
            this.pointers.add(name2);
        }
    }

    public void addText(String str, String str2) {
        this.textAttributes.put(str, str2);
    }

    public void addText(Map<String, String> map) {
        if (map != null) {
            this.textAttributes.putAll(map);
        }
    }

    public void addTextRecords(TXTRecord... tXTRecordArr) {
        Map<String, String> parseTextRecords = parseTextRecords(tXTRecordArr);
        if (parseTextRecords != null) {
            this.textAttributes.putAll(parseTextRecords);
        }
    }

    public InetAddress[] getAddresses() {
        List<InetAddress> list = this.addresses;
        if (list == null || list.size() == 0) {
            return null;
        }
        return (InetAddress[]) this.addresses.toArray(new InetAddress[0]);
    }

    public Name getHost() {
        return this.host;
    }

    public ServiceName getName() {
        return this.name;
    }

    public String getNiceText() {
        return this.niceText;
    }

    public Name[] getPointers() {
        if (this.pointers.size() == 0) {
            return null;
        }
        return (Name[]) this.pointers.toArray(new Name[0]);
    }

    public int getPort() {
        return this.port;
    }

    public int getPriority() {
        return this.priority;
    }

    public String[] getText() {
        return this.text;
    }

    public Map getTextAttributes() {
        return this.textAttributes;
    }

    public int getWeight() {
        return this.weight;
    }

    public void removeAddress(InetAddress inetAddress) {
        this.addresses.remove(inetAddress);
    }

    public void removePointer(Name name2) {
        this.pointers.remove(name2);
    }

    public void removeTextRecords(TXTRecord... tXTRecordArr) {
        Map<String, String> parseTextRecords = parseTextRecords(tXTRecordArr);
        if (parseTextRecords != null) {
            for (String remove : parseTextRecords.keySet()) {
                this.textAttributes.remove(remove);
            }
        }
    }

    public void setAddresses(List<InetAddress> list) {
        if (list != null) {
            this.addresses.clear();
            this.addresses.addAll(list);
        }
    }

    public void setHost(Name name2) {
        this.host = name2;
    }

    public void setNiceText(String str) {
        this.niceText = str;
    }

    public void setPointers(List<Name> list) {
        if (list != null) {
            this.pointers.clear();
            this.pointers.addAll(list);
        }
    }

    public void setPort(int i10) {
        this.port = i10;
    }

    public void setPriority(int i10) {
        this.priority = i10;
    }

    public void setWeight(int i10) {
        this.weight = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Service (\"");
        sb2.append(this.name);
        sb2.append("\"");
        if (this.host != null) {
            sb2.append(" can be reached at \"");
            sb2.append(this.host);
            sb2.append("\" ");
            sb2.append(Arrays.toString(getAddresses()));
        }
        if (this.port > 0) {
            sb2.append(" on port ");
            sb2.append(getPort());
        }
        StringBuilder sb3 = new StringBuilder();
        if (this.textAttributes.size() > 0) {
            for (Map.Entry next : this.textAttributes.entrySet()) {
                if (sb3.length() == 0) {
                    sb2.append("\n\tTXT: ");
                }
                sb3.append(next.getKey());
                Object value = next.getValue();
                if (value != null) {
                    sb3.append("=\"");
                    sb3.append(value.toString());
                    sb3.append("\"");
                }
                sb3.append(", ");
                if (sb3.length() > 100) {
                    sb3.setLength(sb2.length() - 2);
                    sb2.append(sb3);
                    sb3.setLength(0);
                }
            }
            if (sb3.length() > 0) {
                sb3.setLength(sb2.length() - 2);
                sb2.append(sb3);
                sb3.setLength(0);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }
}
