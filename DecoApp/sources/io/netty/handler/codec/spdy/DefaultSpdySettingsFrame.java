package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class DefaultSpdySettingsFrame implements SpdySettingsFrame {
    private boolean clear;
    private final Map<Integer, Setting> settingsMap = new TreeMap();

    private static final class Setting {
        private boolean persist;
        private boolean persisted;
        private int value;

        Setting(int i10, boolean z10, boolean z11) {
            this.value = i10;
            this.persist = z10;
            this.persisted = z11;
        }

        /* access modifiers changed from: package-private */
        public int getValue() {
            return this.value;
        }

        /* access modifiers changed from: package-private */
        public boolean isPersist() {
            return this.persist;
        }

        /* access modifiers changed from: package-private */
        public boolean isPersisted() {
            return this.persisted;
        }

        /* access modifiers changed from: package-private */
        public void setPersist(boolean z10) {
            this.persist = z10;
        }

        /* access modifiers changed from: package-private */
        public void setPersisted(boolean z10) {
            this.persisted = z10;
        }

        /* access modifiers changed from: package-private */
        public void setValue(int i10) {
            this.value = i10;
        }
    }

    private void appendSettings(StringBuilder sb2) {
        for (Map.Entry next : getSettings()) {
            Setting setting = (Setting) next.getValue();
            sb2.append("--> ");
            sb2.append(next.getKey());
            sb2.append(':');
            sb2.append(setting.getValue());
            sb2.append(" (persist value: ");
            sb2.append(setting.isPersist());
            sb2.append("; persisted: ");
            sb2.append(setting.isPersisted());
            sb2.append(')');
            sb2.append(StringUtil.NEWLINE);
        }
    }

    private Set<Map.Entry<Integer, Setting>> getSettings() {
        return this.settingsMap.entrySet();
    }

    public boolean clearPreviouslyPersistedSettings() {
        return this.clear;
    }

    public int getValue(int i10) {
        Setting setting = this.settingsMap.get(Integer.valueOf(i10));
        if (setting != null) {
            return setting.getValue();
        }
        return -1;
    }

    public Set<Integer> ids() {
        return this.settingsMap.keySet();
    }

    public boolean isPersistValue(int i10) {
        Setting setting = this.settingsMap.get(Integer.valueOf(i10));
        return setting != null && setting.isPersist();
    }

    public boolean isPersisted(int i10) {
        Setting setting = this.settingsMap.get(Integer.valueOf(i10));
        return setting != null && setting.isPersisted();
    }

    public boolean isSet(int i10) {
        return this.settingsMap.containsKey(Integer.valueOf(i10));
    }

    public SpdySettingsFrame removeValue(int i10) {
        this.settingsMap.remove(Integer.valueOf(i10));
        return this;
    }

    public SpdySettingsFrame setClearPreviouslyPersistedSettings(boolean z10) {
        this.clear = z10;
        return this;
    }

    public SpdySettingsFrame setPersistValue(int i10, boolean z10) {
        Setting setting = this.settingsMap.get(Integer.valueOf(i10));
        if (setting != null) {
            setting.setPersist(z10);
        }
        return this;
    }

    public SpdySettingsFrame setPersisted(int i10, boolean z10) {
        Setting setting = this.settingsMap.get(Integer.valueOf(i10));
        if (setting != null) {
            setting.setPersisted(z10);
        }
        return this;
    }

    public SpdySettingsFrame setValue(int i10, int i11) {
        return setValue(i10, i11, false, false);
    }

    public SpdySettingsFrame setValue(int i10, int i11, boolean z10, boolean z11) {
        if (i10 < 0 || i10 > 16777215) {
            throw new IllegalArgumentException("Setting ID is not valid: " + i10);
        }
        Integer valueOf = Integer.valueOf(i10);
        Setting setting = this.settingsMap.get(valueOf);
        if (setting != null) {
            setting.setValue(i11);
            setting.setPersist(z10);
            setting.setPersisted(z11);
        } else {
            this.settingsMap.put(valueOf, new Setting(i11, z10, z11));
        }
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName((Object) this));
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        appendSettings(sb2);
        sb2.setLength(sb2.length() - str.length());
        return sb2.toString();
    }
}
