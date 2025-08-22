package com.tplink.apps.feature.smart.onboarding.view.utils;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotBrandVendor;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ob.a;
import org.xmlpull.v1.XmlPullParserException;

public class IotInfoXmlParser {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, Integer> f41840a;

    /* renamed from: b  reason: collision with root package name */
    private IotProfileBean f41841b;

    /* renamed from: c  reason: collision with root package name */
    private b f41842c;

    private static class IotXmlParserException extends RuntimeException {
        private IotXmlParserException() {
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private String f41843a;

        /* renamed from: b  reason: collision with root package name */
        private int f41844b;

        public String a() {
            return this.f41843a;
        }

        public int b() {
            return this.f41844b;
        }

        public void c(String str) {
            this.f41843a = str;
        }

        public void d(int i10) {
            this.f41844b = i10;
        }
    }

    private static class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final IotInfoXmlParser f41845a = new IotInfoXmlParser();

        private c() {
        }
    }

    private IotInfoXmlParser() {
        this.f41840a = null;
        this.f41841b = null;
        this.f41842c = null;
    }

    public static IotInfoXmlParser a() {
        return c.f41845a;
    }

    private IotBrandVendor b(int i10, XmlResourceParser xmlResourceParser) {
        return IotBrandVendor.fromString(xmlResourceParser.getAttributeValue(i10));
    }

    private EnumIotCategoryType c(int i10, XmlResourceParser xmlResourceParser) {
        return EnumIotCategoryType.fromString(xmlResourceParser.getAttributeValue(i10));
    }

    private EnumIotModuleType e(int i10, XmlResourceParser xmlResourceParser) {
        return EnumIotModuleType.fromString(xmlResourceParser.getAttributeValue(i10));
    }

    private int g(int i10, XmlResourceParser xmlResourceParser) {
        return xmlResourceParser.getAttributeIntValue(i10, 0);
    }

    private String h(int i10, XmlResourceParser xmlResourceParser) {
        return xmlResourceParser.getAttributeValue(i10);
    }

    private String i(Context context, int i10, XmlResourceParser xmlResourceParser) {
        int attributeResourceValue = xmlResourceParser.getAttributeResourceValue(i10, -1);
        return attributeResourceValue > 0 ? context.getString(attributeResourceValue) : xmlResourceParser.getAttributeValue(i10);
    }

    private void j(XmlResourceParser xmlResourceParser) {
        if (this.f41842c == null) {
            this.f41842c = new b();
        }
        for (int i10 = 0; i10 < xmlResourceParser.getAttributeCount(); i10++) {
            String attributeName = xmlResourceParser.getAttributeName(i10);
            attributeName.hashCode();
            if (attributeName.equals(com.tplink.tpresourceupdate.b.f79972i)) {
                this.f41842c.d(xmlResourceParser.getAttributeResourceValue(i10, -1));
            } else if (attributeName.equals(a.e.f49635i)) {
                this.f41842c.c(xmlResourceParser.getAttributeValue(i10));
            }
        }
    }

    private void k(Context context, XmlResourceParser xmlResourceParser) {
        if (this.f41841b == null) {
            this.f41841b = new IotProfileBean();
        }
        IotClientBean iotClientBean = new IotClientBean();
        for (int i10 = 0; i10 < xmlResourceParser.getAttributeCount(); i10++) {
            String attributeName = xmlResourceParser.getAttributeName(i10);
            attributeName.hashCode();
            char c10 = 65535;
            switch (attributeName.hashCode()) {
                case -1068784020:
                    if (attributeName.equals("module")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -675554107:
                    if (attributeName.equals("typename")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 50511102:
                    if (attributeName.equals("category")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 93997959:
                    if (attributeName.equals(a.e.f49634h)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 110371416:
                    if (attributeName.equals("title")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 951530617:
                    if (attributeName.equals("content")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 1300380478:
                    if (attributeName.equals("subcategory")) {
                        c10 = 6;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    EnumIotModuleType e10 = e(i10, xmlResourceParser);
                    if (e10 == null) {
                        this.f41841b.putNewModule(EnumIotModuleType.ZIGBEE);
                        this.f41841b.putNewModule(EnumIotModuleType.BLE);
                        break;
                    } else {
                        iotClientBean.setModule(e10);
                        this.f41841b.putNewModule(e10);
                        break;
                    }
                case 1:
                    iotClientBean.setType_name(h(i10, xmlResourceParser));
                    break;
                case 2:
                    iotClientBean.setCategory(c(i10, xmlResourceParser));
                    break;
                case 3:
                    this.f41841b.setIotBrandVendor(b(i10, xmlResourceParser));
                    break;
                case 4:
                    this.f41841b.setName(i(context, i10, xmlResourceParser));
                    break;
                case 5:
                    this.f41841b.setModel(i(context, i10, xmlResourceParser));
                    break;
                case 6:
                    iotClientBean.setSubcategory(Integer.valueOf(g(i10, xmlResourceParser)));
                    break;
            }
        }
        this.f41841b.setIotDeviceBean(iotClientBean);
    }

    public Map<String, Integer> d(Context context, int i10) {
        b bVar;
        if (a().f41840a == null) {
            XmlResourceParser xml = context.getResources().getXml(i10);
            this.f41840a = new HashMap();
            try {
                xml.next();
                for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                    if (eventType == 2) {
                        j(xml);
                    } else if (eventType == 3 && (bVar = this.f41842c) != null) {
                        if (!TextUtils.isEmpty(bVar.a()) && this.f41842c.b() > 0) {
                            this.f41840a.put(this.f41842c.a(), Integer.valueOf(this.f41842c.b()));
                        }
                        this.f41842c = null;
                    }
                }
            } catch (IOException | XmlPullParserException e10) {
                e10.printStackTrace();
            }
        }
        return a().f41840a;
    }

    public List<IotProfileBean> f(Context context, int i10, boolean z10, boolean z11) {
        IotProfileBean iotProfileBean;
        ArrayList arrayList = new ArrayList();
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            xml.next();
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    k(context, xml);
                } else if (eventType == 3 && xml.getName().equals("iot") && (iotProfileBean = this.f41841b) != null) {
                    arrayList.add(iotProfileBean);
                    this.f41841b = null;
                }
            }
            if (z10 && z11) {
                return arrayList;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                IotProfileBean iotProfileBean2 = (IotProfileBean) it2.next();
                if (!z10) {
                    iotProfileBean2.getTargetModuleList().remove(EnumIotModuleType.ZIGBEE);
                }
                if (!z11) {
                    iotProfileBean2.getTargetModuleList().remove(EnumIotModuleType.BLE);
                }
                if (iotProfileBean2.getTargetModuleList().isEmpty()) {
                    it2.remove();
                }
            }
            return arrayList;
        } catch (IOException | XmlPullParserException e10) {
            e10.printStackTrace();
            throw new IotXmlParserException();
        }
    }
}
