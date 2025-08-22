package com.tplink.tpm5.component.core;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import com.tplink.apps.data.security.homeshield.repository.n0;
import com.tplink.apps.feature.account.accessibility.view.AccessibilitySettingsActivity;
import com.tplink.apps.feature.account.accessibility.view.AppDynamicFontSizeSettingActivity;
import com.tplink.apps.feature.account.accessibility.viewmodel.AccessibilitySettingsViewModel;
import com.tplink.apps.feature.advanced.more.afc.view.AfcActivity;
import com.tplink.apps.feature.advanced.more.afc.view.ChannelSettingFragment;
import com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel;
import com.tplink.apps.feature.advanced.more.firewall.view.FirewallSettingActivity;
import com.tplink.apps.feature.advanced.more.firewall.view.FirewallSettingFragment;
import com.tplink.apps.feature.advanced.more.firewall.view.SPIFirewallFragment;
import com.tplink.apps.feature.advanced.more.firewall.viewmodel.FirewallViewModel;
import com.tplink.apps.feature.advanced.more.led.view.LEDControlActivity;
import com.tplink.apps.feature.advanced.more.led.viewmodel.LedControlViewModel;
import com.tplink.apps.feature.advanced.more.mountingguide.view.MountDeviceFragment;
import com.tplink.apps.feature.advanced.more.mountingguide.view.MountPlaceFragment;
import com.tplink.apps.feature.advanced.more.mountingguide.view.MountPlaceStartFragment;
import com.tplink.apps.feature.advanced.more.mountingguide.view.MountingGuideActivity;
import com.tplink.apps.feature.advanced.more.mountingguide.view.MountingGuideFragment;
import com.tplink.apps.feature.advanced.more.mountingguide.viewModel.MountGuideViewModel;
import com.tplink.apps.feature.advanced.more.operationmode.view.OperationModeActivity;
import com.tplink.apps.feature.advanced.more.operationmode.viewmodel.OperationModeViewModel;
import com.tplink.apps.feature.advanced.more.rebootschedule.view.RebootScheduleActivity;
import com.tplink.apps.feature.advanced.more.rebootschedule.view.RebootScheduleFragment;
import com.tplink.apps.feature.advanced.more.rebootschedule.view.RepeatFragment;
import com.tplink.apps.feature.advanced.more.rebootschedule.viewModel.RebootScheduleViewModel;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideAdvancedCustomSyncFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideAdvancedWorkdayEditFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideEffectiveTimeFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideFeatureFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeChooseFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeIntroduceFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerPeriodSetFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideScheduleTimeFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideSelectFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideSheetFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoModeActivity;
import com.tplink.apps.feature.ecomode.advanced.view.EcoModeAdvancedCardFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoModeEffectiveTimeSelectFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoModeFeatureSheet;
import com.tplink.apps.feature.ecomode.advanced.view.EcoModeIntroduceGuideFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoModeSavingPowerPeriodSetFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoModeSelectFragment;
import com.tplink.apps.feature.ecomode.advanced.view.EcoModeSettingFragment;
import com.tplink.apps.feature.ecomode.advanced.view.smart.EcoAutoGuideSheetFragment;
import com.tplink.apps.feature.ecomode.advanced.view.smart.EcoControlSheetFragment;
import com.tplink.apps.feature.ecomode.advanced.view.smart.EcoDeviceSettingsFragment;
import com.tplink.apps.feature.ecomode.advanced.view.smart.EcoDeviceStatusFragment;
import com.tplink.apps.feature.ecomode.advanced.view.smart.EcoSmartSettingsFragment;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.e1;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.h1;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.k1;
import com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment;
import com.tplink.apps.feature.ecomode.general.view.EcoModeGeneralActivity;
import com.tplink.apps.feature.ecomode.general.view.EcoModeGeneralCardFragment;
import com.tplink.apps.feature.ecomode.general.view.EcoModeGuideFragment;
import com.tplink.apps.feature.ecomode.general.view.EcoModeSelectModeActivity;
import com.tplink.apps.feature.ecomode.general.view.EcoModeSelectTimeActivity;
import com.tplink.apps.feature.ecomode.general.view.LedGuideFragment;
import com.tplink.apps.feature.ecomode.general.view.WifiScheduleGuideFragment;
import com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralCardViewModel;
import com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel;
import com.tplink.apps.feature.internet.multiwan.view.InternetMultiWanConnectionFragment;
import com.tplink.apps.feature.internet.multiwan.view.InternetMultiWanProfileActivity;
import com.tplink.apps.feature.internet.multiwan.viewmodel.InternetMultiWanConnectionViewModel;
import com.tplink.apps.feature.internet.multiwan.viewmodel.InternetProfileListViewModel;
import com.tplink.apps.feature.internet.wan.view.InternetConnectionActivity;
import com.tplink.apps.feature.internet.wan.view.InternetConnectionTypeFragment;
import com.tplink.apps.feature.internet.wan.view.InternetDnsAddressFragment;
import com.tplink.apps.feature.internet.wan.view.InternetIPTVVlanSettingFragment;
import com.tplink.apps.feature.internet.wan.view.InternetIPv4HomeFragment;
import com.tplink.apps.feature.internet.wan.view.InternetIPv4SettingFragment;
import com.tplink.apps.feature.internet.wan.view.InternetIPv6HomeFragment;
import com.tplink.apps.feature.internet.wan.view.InternetIPv6InfoSelectFragment;
import com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment;
import com.tplink.apps.feature.internet.wan.view.InternetPPPoEAdvanceFragment;
import com.tplink.apps.feature.internet.wan.view.InternetProfileAdvancedFragment;
import com.tplink.apps.feature.internet.wan.view.InternetProfileContainerFragment;
import com.tplink.apps.feature.internet.wan.view.InternetProfileMacClientFragment;
import com.tplink.apps.feature.internet.wan.view.InternetProfileNameFragment;
import com.tplink.apps.feature.internet.wan.view.InternetProfileSettingFragment;
import com.tplink.apps.feature.internet.wan.view.b2;
import com.tplink.apps.feature.internet.wan.view.f2;
import com.tplink.apps.feature.internet.wan.view.m1;
import com.tplink.apps.feature.internet.wan.view.o2;
import com.tplink.apps.feature.internet.wan.view.p0;
import com.tplink.apps.feature.internet.wan.view.v1;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetIPv4HomeViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetIPv6HomeViewModel;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVConnectionIPv4Fragment;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVConnectionIPv6Fragment;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanActivity;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanConnectionFragment;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanInitialSheet;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanProfileActivity;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanProfileFragment;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVVendorIdFragment;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanParamViewModel;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanProfileViewModel;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel;
import com.tplink.apps.feature.iptv.wan.view.IPTVPortActivity;
import com.tplink.apps.feature.iptv.wan.view.IPTVPortDeviceFragment;
import com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment;
import com.tplink.apps.feature.iptv.wan.view.IPTVPortSelectFragment;
import com.tplink.apps.feature.iptv.wan.view.IPTVWanActivity;
import com.tplink.apps.feature.iptv.wan.viewmodel.IPTVViewModel;
import com.tplink.apps.feature.lan.ip.dhcp.view.DHCPModeFragment;
import com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerActivity;
import com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment;
import com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel;
import com.tplink.apps.feature.lan.ip.lanip.view.AddressTypeFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.LanFlowControlFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.LanIpActivity;
import com.tplink.apps.feature.lan.ip.lanip.view.LanIpFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv4Fragment;
import com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv6Fragment;
import com.tplink.apps.feature.lan.ip.lanip.view.LanSettingSubnetMaskFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApLanTypeSelectFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.SitePrefixTypeFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.SubnetMaskFragment;
import com.tplink.apps.feature.lan.ip.lanip.view.ULAPrefixTypeFragment;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationActivity;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment;
import com.tplink.apps.feature.nat.addressreservation.view.CustomMACAddressSheet;
import com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment;
import com.tplink.apps.feature.nat.addressreservation.view.SelectClientsSheet;
import com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel;
import com.tplink.apps.feature.nat.addressreservation.viewmodel.s;
import com.tplink.apps.feature.nat.alg.view.AlgActivity;
import com.tplink.apps.feature.nat.alg.viewmodel.AlgViewModel;
import com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity;
import com.tplink.apps.feature.nat.dmz.view.SelectClientIpAddressSheet;
import com.tplink.apps.feature.nat.dmz.view.SelectDeviceSheet;
import com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel;
import com.tplink.apps.feature.nat.ipmacbinding.view.AddClientBindingItemsSheet;
import com.tplink.apps.feature.nat.ipmacbinding.view.AddCustomBindingItemSheet;
import com.tplink.apps.feature.nat.ipmacbinding.view.BindingDetailFragment;
import com.tplink.apps.feature.nat.ipmacbinding.view.IpMacBindingActivity;
import com.tplink.apps.feature.nat.ipmacbinding.view.IpMacBindingFragment;
import com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingActivity;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingAddSheet;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingDeviceSheet;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingEditActivity;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingExternalIpSheet;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingSelectInternalIpSheet;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingServiceSheet;
import com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel;
import com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingViewModel;
import com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringActivity;
import com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringAddSheet;
import com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringEditActivity;
import com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringServiceSheet;
import com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel;
import com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringViewModel;
import com.tplink.apps.feature.nat.scaffold.view.NatActivity;
import com.tplink.apps.feature.nat.scaffold.viewmodel.NatViewModel;
import com.tplink.apps.feature.nat.upnp.view.UPnPActivity;
import com.tplink.apps.feature.nat.upnp.view.UPnPPortMapTableActivity;
import com.tplink.apps.feature.nat.upnp.viewmodel.UPnPViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.view.AtHomeProfileFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlProfileUpdateFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacGuideDetailFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacGuideFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed.DpiAllowSelectAppFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed.DpiAllowSelectCategoryFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed.DpiAlwaysAllowedFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock.DpiFilterContentFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock.DpiWebFilterFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiAppLimitsFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiEditLimitsActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiLimitsSelectCategoryFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiSetLimitsActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiTimeLimitsFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.AtHomeClientEditActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.AtHomeClientListFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.AtHomeClientRebindFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.family.ParentControlFamilyDeviceFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.family.ParentControlFamilySettingFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.family.ParentControlFamilyTimeGuideFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeAppBlockFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeBlockListFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeFilterContentFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeSafeSearchFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeWhiteListFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsDetailFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsDetailTabActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiClientUsageFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiDateModeSelectActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiMostUsedFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.ParentControlHistoryActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeContainerActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileCreateActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileInfoActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileSettingFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeBedtimeEditFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeBedtimeFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeOffTimeEditFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeOffTimeFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeTimeLimitsFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.ParentControlFamilyTimeViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.ParentControlProfileUpdateViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.a3;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.i2;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u2;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.y1;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.z0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.OnTheGoProfileFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.OnTheGoProfileRequestActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.OnTheGoProfileRequestFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed.OnTheGoAllowSelectAppFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed.OnTheGoAllowSelectCategoryFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed.OnTheGoAlwaysAllowedFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.appblock.OnTheGoAppBlockFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit.OnTheGoAppLimitFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit.OnTheGoEditLimitsActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit.OnTheGoLimitsSelectCategoryFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit.OnTheGoSetLimitsActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.client.OnTheGoClientActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.filter.OnTheGoBlockListFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.filter.OnTheGoWebFilterFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.filter.OnTheGoWhiteListActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.OnTheGoInsightsActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.OnTheGoInsightsModeFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.OnTheGoInsightsWebsitesActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.OnTheGoInsightsWebsitesFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.KidShieldLocationActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.guide.KidShieldAuthorizationGuideDetailFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.guide.KidShieldLocationGetFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.map.KidShieldHistoryLocationFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.map.LocationMapFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.KidProfileManageSheet;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoContainerActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileInfoActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileSettingFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.systemmanage.OnTheGoSystemManageFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoBedtimeEditFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoBedtimeFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoOffTimeEditFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoOffTimeFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoTimeLimitsFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoWorkdayEditFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.f0;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.y0;
import com.tplink.apps.feature.parentalcontrols.scaffold.view.ParentControlContainerFragment;
import com.tplink.apps.feature.parentalcontrols.scaffold.view.ParentalControlAviraScaffoldFragment;
import com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel.ParentControlAviraScaffoldViewModel;
import com.tplink.apps.feature.qos.dpi.view.DpiQosActivity;
import com.tplink.apps.feature.qos.dpi.view.DpiQosInitContainerFragment;
import com.tplink.apps.feature.qos.dpi.view.DpiQosSelectCategoryFragment;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.i0;
import com.tplink.apps.feature.qos.dpi.viewmodel.t;
import com.tplink.apps.feature.qos.dpi.viewmodel.w;
import com.tplink.apps.feature.report.view.HomeCareAviraReportActivity;
import com.tplink.apps.feature.report.view.HomeCareDpiReportActivity;
import com.tplink.apps.feature.report.view.HomecareAviraReportSettingActivity;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportSettingViewModel;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel;
import com.tplink.apps.feature.report.viewmodel.z;
import com.tplink.apps.feature.security.homeshield.view.AllowListAddByMacAddressFragment;
import com.tplink.apps.feature.security.homeshield.view.AllowListSelectClientsFragment;
import com.tplink.apps.feature.security.homeshield.view.AntivirusAllowListActivity;
import com.tplink.apps.feature.security.homeshield.view.AntivirusContainerFragment;
import com.tplink.apps.feature.security.homeshield.view.AntivirusScanScaffoldFragment;
import com.tplink.apps.feature.security.homeshield.view.AntivirusSecurityDetailActivity;
import com.tplink.apps.feature.security.homeshield.view.AntivirusSecurityTypeActivity;
import com.tplink.apps.feature.security.homeshield.view.FSecurePrivacyPolicyFragment;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusAllowListViewModel;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusScanScaffoldViewModel;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityDetailViewModel;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel;
import com.tplink.apps.feature.security.homeshield.viewmodel.a0;
import com.tplink.apps.feature.security.homeshield.viewmodel.m0;
import com.tplink.apps.feature.security.homeshield.viewmodel.s1;
import com.tplink.apps.feature.security.norton.view.MacAddressLookupActivity;
import com.tplink.apps.feature.security.norton.view.NortonSecurityActivity;
import com.tplink.apps.feature.security.norton.view.NortonTabFragment;
import com.tplink.apps.feature.security.norton.view.PortCheckerActivity;
import com.tplink.apps.feature.security.norton.view.PortCheckerFragment;
import com.tplink.apps.feature.security.norton.view.PortCheckerHistoryListFragment;
import com.tplink.apps.feature.security.norton.view.PublicIpLookUpActivity;
import com.tplink.apps.feature.security.norton.viewmodel.MacAddressLookupViewModel;
import com.tplink.apps.feature.security.norton.viewmodel.NortonSecurityViewModel;
import com.tplink.apps.feature.security.norton.viewmodel.NortonTabViewModel;
import com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel;
import com.tplink.apps.feature.security.norton.viewmodel.PublicIpLookupViewModel;
import com.tplink.apps.feature.security.norton.viewmodel.d0;
import com.tplink.apps.feature.security.norton.viewmodel.o0;
import com.tplink.apps.feature.security.norton.viewmodel.r;
import com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartClientBaseActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartClientDetailActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartClientInfoEditActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartClientLightSettingActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartClientLightStripLengthActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartClientLinkPriorityActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartClientMeshTechnologyActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartClientNameSettingActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLightActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLightStripActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLightStripUserGuideActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLockActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartOccupancyTagActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartSensorActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartSwitchActivity;
import com.tplink.apps.feature.smart.management.client.viewmodel.PairingCodeViewModel;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientLinkPriorityViewModel;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartActionMainFragment;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartClientListCardFragment;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartClientListFragment;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartDetailActivity;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartGuideCardFragment;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartGuideFragment;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartClientListCardViewModel;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartClientListViewModel;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartScaffoldViewModel;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartShortcutMainViewModel;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.u;
import com.tplink.apps.feature.smart.management.space.view.ClientSpaceActivity;
import com.tplink.apps.feature.smart.management.space.view.ClientSpaceAddFragment;
import com.tplink.apps.feature.smart.management.space.viewmodel.ClientSpaceVewModel;
import com.tplink.apps.feature.smart.onboarding.view.IoTHueBridgeListActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTHueBridgeOfflineActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTOnboardingActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTOtherDeviceCategoryActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTOtherDeviceTypeListActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTPSECertificationJPActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTProductBrandSelectActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTTPLinkDeviceCategoryActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTTPLinkDeviceTypeListActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTWifiCheckPreparedActivity;
import com.tplink.apps.feature.smart.onboarding.view.IotTssResultFragment;
import com.tplink.apps.feature.smart.onboarding.view.IotWhiteListAddActivity;
import com.tplink.apps.feature.smart.onboarding.view.step.devicesetting.IoTKasaDeviceInheritFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.quicksetup.IoTDeviceAddSpaceFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.newfirmware.IoTTapoDeviceInheritFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.oldfirmware.IoTDeviceSearchFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.tss.devicesetting.IoTDeviceTssModifyFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceCommunicationViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceConnectViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceFoundViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceInstallGuideViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceNewFirmwareAddViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceNewFirmwareSearchViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceOnboardingSuccessViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceQsViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceSearchViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceTssAddViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceWifiScanViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IotWhiteListAddViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.SetupHueDeviceViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.c3;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTDeviceTypeViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTProductBrandSelectViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTTPLinkDeviceCategoryViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.y;
import com.tplink.apps.feature.smart.onboarding.viewmodel.h2;
import com.tplink.apps.feature.smart.onboarding.viewmodel.i3;
import com.tplink.apps.feature.smart.onboarding.viewmodel.l0;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterBleConnectViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterDeviceAddViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.MatterPayloadViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.o1;
import com.tplink.apps.feature.smart.onboarding.viewmodel.p3;
import com.tplink.apps.feature.smart.onboarding.viewmodel.r1;
import com.tplink.apps.feature.smart.onboarding.viewmodel.s0;
import com.tplink.apps.feature.smart.onboarding.viewmodel.t2;
import com.tplink.apps.feature.smart.onboarding.viewmodel.w0;
import com.tplink.apps.feature.smart.onboarding.viewmodel.z1;
import com.tplink.apps.feature.smart.onboarding.viewmodel.z2;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionCategoryFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightDetailSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightStripDetailSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLockSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionNetworkSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionNotificationSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionSwitchSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel;
import com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationHistoryActivity;
import com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationListActivity;
import com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationMainFragment;
import com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationNameFragment;
import com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationSettingActivity;
import com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationSettingFragment;
import com.tplink.apps.feature.smart.smartaction.automation.viewmodel.SmartAutomationViewModel;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionActivity;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseCategoryFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseHistoryActivity;
import com.tplink.apps.feature.smart.smartaction.schedule.view.SmartScheduleAddFragment;
import com.tplink.apps.feature.smart.smartaction.schedule.view.SmartScheduleEditActivity;
import com.tplink.apps.feature.smart.smartaction.schedule.view.SmartScheduleListActivity;
import com.tplink.apps.feature.smart.smartaction.schedule.viewmodel.SmartClientScheduleViewModel;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutHistoryActivity;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutMainFragment;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutNameFragment;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutSettingActivity;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutSettingFragment;
import com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel.SmartShortcutViewModel;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerCategoryFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerLightSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerLightStripSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerLockSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerNetworkDeviceSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerOccupancySettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerSecuritySettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerSensorSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerSwitchSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerTimeSettingFragment;
import com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.SmartTriggerViewModel;
import com.tplink.apps.feature.subscription.view.BillingActivity;
import com.tplink.apps.feature.subscription.view.BillingFragment;
import com.tplink.apps.feature.subscription.view.BillingResultFragment;
import com.tplink.apps.feature.subscription.view.PromotionCodeActivity;
import com.tplink.apps.feature.subscription.view.PromotionCodeFragment;
import com.tplink.apps.feature.subscription.viewmodel.BillingViewModel;
import com.tplink.apps.feature.subscription.viewmodel.v;
import com.tplink.apps.feature.telephony.scaffold.view.TelephonyActivity;
import com.tplink.apps.feature.telephony.scaffold.viewmodel.TelephonyViewModel;
import com.tplink.apps.feature.trafficusage.view.ParentControlGuideSheet;
import com.tplink.apps.feature.trafficusage.view.TrafficUsageActivity;
import com.tplink.apps.feature.trafficusage.view.TrafficUsageClientActivity;
import com.tplink.apps.feature.trafficusage.view.TrafficUsageClientInfoFragment;
import com.tplink.apps.feature.trafficusage.view.TrafficUsageInfoFragment;
import com.tplink.apps.feature.trafficusage.view.TrafficUsageSettingsActivity;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageViewModel;
import com.tplink.apps.feature.trafficusage.viewmodel.g0;
import com.tplink.apps.feature.trafficusage.viewmodel.r0;
import com.tplink.apps.feature.tss.view.DownloadAppGuideActivity;
import com.tplink.apps.feature.tss.view.QuickSetupSelectActivity;
import com.tplink.apps.feature.tss.view.TssBaseMvvmModalSheet;
import com.tplink.apps.feature.tss.view.TssFoundIoTDeviceFragment;
import com.tplink.apps.feature.tss.view.TssFoundLocalDeviceFragment;
import com.tplink.apps.feature.tss.view.TssFoundMeshDeviceFragment;
import com.tplink.apps.feature.tss.viewmodel.TssCloudDeviceViewModel;
import com.tplink.apps.feature.tss.viewmodel.TssLocalDeviceViewModel;
import com.tplink.apps.feature.voip.view.VoIPConnectionIPv4Fragment;
import com.tplink.apps.feature.voip.view.VoIPConnectionIPv6Fragment;
import com.tplink.apps.feature.voip.view.VoIPConnectionInfoActivity;
import com.tplink.apps.feature.voip.view.VoIPMultiWanProfileActivity;
import com.tplink.apps.feature.voip.viewmodel.VoIPProfileListViewModel;
import com.tplink.apps.network.notification.AppFirebaseMessagingService;
import com.tplink.tpm5.component.core.g;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import com.tplink.tpm5.component.more.firmware.view.FirmwareFragment;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartySubscribeActivity;
import com.tplink.tpm5.component.more.wireless.view.BandwidthSwitchCountDownActivity;
import com.tplink.tpm5.component.more.workingmode.di.OperationModeModule;
import com.tplink.tpm5.component.network.client.view.ClientOwnerAviraActivity;
import com.tplink.tpm5.component.network.client.view.ClientOwnerHomeCareActivity;
import com.tplink.tpm5.component.network.scaffold.view.NetworkScaffoldFragment;
import com.tplink.tpm5.component.notification.di.x;
import com.tplink.tpm5.component.parentalcontrol.avira.onthego.notification.AlarmReceiver;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ClientOwnerActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.view.client.ParentControlTMClientEditActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.MeshScanDeviceActivity;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.internal.DaggerGenerated;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import org.xbill.DNS.WKSRecord;

@DaggerGenerated
public final class c {

    private static final class b implements g.a.C0474a {

        /* renamed from: a  reason: collision with root package name */
        private final k f60398a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60399b;

        /* renamed from: c  reason: collision with root package name */
        private Activity f60400c;

        private b(k kVar, e eVar) {
            this.f60398a = kVar;
            this.f60399b = eVar;
        }

        /* renamed from: a */
        public b d(Activity activity) {
            this.f60400c = (Activity) dagger.internal.j.b(activity);
            return this;
        }

        /* renamed from: b */
        public g.a c() {
            dagger.internal.j.a(this.f60400c, Activity.class);
            return new C0472c(this.f60398a, this.f60399b, this.f60400c);
        }
    }

    /* renamed from: com.tplink.tpm5.component.core.c$c  reason: collision with other inner class name */
    private static final class C0472c extends g.a {

        /* renamed from: a  reason: collision with root package name */
        private final k f60401a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60402b;

        /* renamed from: c  reason: collision with root package name */
        private final C0472c f60403c;

        private C0472c(k kVar, e eVar, Activity activity) {
            this.f60403c = this;
            this.f60401a = kVar;
            this.f60402b = eVar;
        }

        public void A(IoTTPLinkDeviceCategoryActivity ioTTPLinkDeviceCategoryActivity) {
        }

        public void A0(SmartSensorActivity smartSensorActivity) {
        }

        public void B(IoTWifiCheckPreparedActivity ioTWifiCheckPreparedActivity) {
        }

        public void B0(DHCPServerActivity dHCPServerActivity) {
        }

        public void C(PortForwardingActivity portForwardingActivity) {
        }

        public void C0(DownloadAppGuideActivity downloadAppGuideActivity) {
        }

        public void D(SmartDetailActivity smartDetailActivity) {
        }

        public void D0(TrafficUsageSettingsActivity trafficUsageSettingsActivity) {
        }

        public void E(EcoModeSelectModeActivity ecoModeSelectModeActivity) {
        }

        public void E0(SmartAutomationListActivity smartAutomationListActivity) {
        }

        public void F(OnTheGoContainerActivity onTheGoContainerActivity) {
        }

        public void F0(LEDControlActivity lEDControlActivity) {
        }

        public void G(VPNClientActivity vPNClientActivity) {
        }

        public void G0(OnTheGoWhiteListActivity onTheGoWhiteListActivity) {
        }

        public void H(IoTProductBrandSelectActivity ioTProductBrandSelectActivity) {
        }

        public void H0(LanIpActivity lanIpActivity) {
        }

        public void I(ClientOwnerActivity clientOwnerActivity) {
        }

        public void I0(PromotionCodeActivity promotionCodeActivity) {
        }

        public void J(UPnPActivity uPnPActivity) {
        }

        public void J0(OnTheGoSetLimitsActivity onTheGoSetLimitsActivity) {
        }

        public void K(InternetConnectionActivity internetConnectionActivity) {
        }

        public void K0(SmartScheduleListActivity smartScheduleListActivity) {
        }

        public void L(MatterPairingCodeActivity matterPairingCodeActivity) {
        }

        public void L0(IPTVPortActivity iPTVPortActivity) {
        }

        public void M(ParentControlHistoryActivity parentControlHistoryActivity) {
        }

        public void M0(DpiDateModeSelectActivity dpiDateModeSelectActivity) {
        }

        public void N(FirmwareActivity firmwareActivity) {
        }

        public void N0(MacAddressLookupActivity macAddressLookupActivity) {
        }

        public void O(SmartShortcutHistoryActivity smartShortcutHistoryActivity) {
        }

        public void O0(MeshScanDeviceActivity meshScanDeviceActivity) {
        }

        public void P(AtHomeInsightsActivity atHomeInsightsActivity) {
        }

        public void P0(SmartClientLightStripLengthActivity smartClientLightStripLengthActivity) {
        }

        public void Q(PortForwardingEditActivity portForwardingEditActivity) {
        }

        public void Q0(AtHomeClientEditActivity atHomeClientEditActivity) {
        }

        public void R(SmartClientMeshTechnologyActivity smartClientMeshTechnologyActivity) {
        }

        public void R0(EcoModeSelectTimeActivity ecoModeSelectTimeActivity) {
        }

        public void S(AddressReservationActivity addressReservationActivity) {
        }

        public void S0(SmartOccupancyTagActivity smartOccupancyTagActivity) {
        }

        public void T(AtHomeProfileInfoActivity atHomeProfileInfoActivity) {
        }

        public void T0(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity) {
        }

        public void U(TrafficUsageActivity trafficUsageActivity) {
        }

        public void U0(ThirdPartySubscribeActivity thirdPartySubscribeActivity) {
        }

        public al.e V() {
            return new l(this.f60401a, this.f60402b, this.f60403c);
        }

        public void V0(SmartBaseHistoryActivity smartBaseHistoryActivity) {
        }

        public void W(ClientOwnerHomeCareActivity clientOwnerHomeCareActivity) {
        }

        public void W0(PortTriggeringEditActivity portTriggeringEditActivity) {
        }

        public void X(IoTOtherDeviceCategoryActivity ioTOtherDeviceCategoryActivity) {
        }

        public void X0(DmzSettingActivity dmzSettingActivity) {
        }

        public void Y(TrafficUsageClientActivity trafficUsageClientActivity) {
        }

        public void Y0(MountingGuideActivity mountingGuideActivity) {
        }

        public void Z(PublicIpLookUpActivity publicIpLookUpActivity) {
        }

        public void Z0(QuickSetupSelectActivity quickSetupSelectActivity) {
        }

        public a.d a() {
            return dagger.hilt.android.internal.lifecycle.b.c(z(), new n(this.f60401a, this.f60402b));
        }

        public void a0(IoTPSECertificationJPActivity ioTPSECertificationJPActivity) {
        }

        public void a1(SmartActionActivity smartActionActivity) {
        }

        public void b(AntivirusSecurityTypeActivity antivirusSecurityTypeActivity) {
        }

        public void b0(KidShieldLocationActivity kidShieldLocationActivity) {
        }

        public void b1(IoTHueBridgeOfflineActivity ioTHueBridgeOfflineActivity) {
        }

        public void c(IoTOtherDeviceTypeListActivity ioTOtherDeviceTypeListActivity) {
        }

        public void c0(MainActivity mainActivity) {
        }

        public void c1(IPTVMultiWanProfileActivity iPTVMultiWanProfileActivity) {
        }

        public void d(SmartAutomationHistoryActivity smartAutomationHistoryActivity) {
        }

        public void d0(ClientOwnerAviraActivity clientOwnerAviraActivity) {
        }

        public void d1(NortonSecurityActivity nortonSecurityActivity) {
        }

        public void e(SmartClientDetailActivity smartClientDetailActivity) {
        }

        public void e0(IoTOnboardingActivity ioTOnboardingActivity) {
        }

        public void e1(SmartShortcutSettingActivity smartShortcutSettingActivity) {
        }

        public void f(FirewallSettingActivity firewallSettingActivity) {
        }

        public void f0(IPTVMultiWanActivity iPTVMultiWanActivity) {
        }

        public void f1(HomeCareDpiReportActivity homeCareDpiReportActivity) {
        }

        public void g(OnTheGoProfileInfoActivity onTheGoProfileInfoActivity) {
        }

        public void g0(AntivirusSecurityDetailActivity antivirusSecurityDetailActivity) {
        }

        public void g1(SmartSwitchActivity smartSwitchActivity) {
        }

        public void h(OnTheGoProfileRequestActivity onTheGoProfileRequestActivity) {
        }

        public void h0(UPnPPortMapTableActivity uPnPPortMapTableActivity) {
        }

        public void h1(ParentControlRandomMacActivity parentControlRandomMacActivity) {
        }

        public void i(OperationModeActivity operationModeActivity) {
        }

        public void i0(SmartLightActivity smartLightActivity) {
        }

        public void i1(SmartLockActivity smartLockActivity) {
        }

        public void j(SmartClientNameSettingActivity smartClientNameSettingActivity) {
        }

        public void j0(AlgActivity algActivity) {
        }

        public void j1(IPTVWanActivity iPTVWanActivity) {
        }

        public void k(InternetMultiWanProfileActivity internetMultiWanProfileActivity) {
        }

        public void k0(VoIPConnectionInfoActivity voIPConnectionInfoActivity) {
        }

        public void k1(SmartLightStripActivity smartLightStripActivity) {
        }

        public void l(IpMacBindingActivity ipMacBindingActivity) {
        }

        public void l0(ClientSpaceActivity clientSpaceActivity) {
        }

        public void l1(IotWhiteListAddActivity iotWhiteListAddActivity) {
        }

        public void m(AfcActivity afcActivity) {
        }

        public void m0(HomecareAviraReportSettingActivity homecareAviraReportSettingActivity) {
        }

        public void m1(DpiQosActivity dpiQosActivity) {
        }

        public void n(SmartClientBaseActivity smartClientBaseActivity) {
        }

        public void n0(BandwidthSwitchCountDownActivity bandwidthSwitchCountDownActivity) {
        }

        public void n1(RebootScheduleActivity rebootScheduleActivity) {
        }

        public void o(PortTriggeringActivity portTriggeringActivity) {
        }

        public void o0(SmartLightStripUserGuideActivity smartLightStripUserGuideActivity) {
        }

        public void o1(OnTheGoInsightsWebsitesActivity onTheGoInsightsWebsitesActivity) {
        }

        public void p(OnTheGoClientActivity onTheGoClientActivity) {
        }

        public void p0(PortCheckerActivity portCheckerActivity) {
        }

        public void p1(SmartClientLinkPriorityActivity smartClientLinkPriorityActivity) {
        }

        public void q(HomeCareAviraReportActivity homeCareAviraReportActivity) {
        }

        public void q0(IoTTPLinkDeviceTypeListActivity ioTTPLinkDeviceTypeListActivity) {
        }

        public void q1(EcoModeActivity ecoModeActivity) {
        }

        public void r(AntivirusAllowListActivity antivirusAllowListActivity) {
        }

        public void r0(AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity) {
        }

        public void r1(IoTHueBridgeListActivity ioTHueBridgeListActivity) {
        }

        public void s(OnTheGoInsightsActivity onTheGoInsightsActivity) {
        }

        public void s0(OnTheGoEditLimitsActivity onTheGoEditLimitsActivity) {
        }

        public void s1(AtHomeProfileCreateActivity atHomeProfileCreateActivity) {
        }

        public void t(TelephonyActivity telephonyActivity) {
        }

        public void t0(BillingActivity billingActivity) {
        }

        public void t1(SmartClientLightSettingActivity smartClientLightSettingActivity) {
        }

        public void u(DpiEditLimitsActivity dpiEditLimitsActivity) {
        }

        public void u0(EcoModeGeneralActivity ecoModeGeneralActivity) {
        }

        public void u1(ParentControlTMClientEditActivity parentControlTMClientEditActivity) {
        }

        public void v(SmartScheduleEditActivity smartScheduleEditActivity) {
        }

        public void v0(SmartAutomationSettingActivity smartAutomationSettingActivity) {
        }

        public al.f v1() {
            return new n(this.f60401a, this.f60402b);
        }

        public void w(DpiSetLimitsActivity dpiSetLimitsActivity) {
        }

        public void w0(AtHomeContainerActivity atHomeContainerActivity) {
        }

        public al.c w1() {
            return new g(this.f60401a, this.f60402b, this.f60403c);
        }

        public void x(AccessibilitySettingsActivity accessibilitySettingsActivity) {
        }

        public void x0(NatActivity natActivity) {
        }

        public void y(com.tplink.tpm5.component.more.wan.view.InternetConnectionActivity internetConnectionActivity) {
        }

        public void y0(AtHomeInsightsDetailTabActivity atHomeInsightsDetailTabActivity) {
        }

        public Set<String> z() {
            return dagger.internal.l.d(100).a(com.tplink.apps.feature.account.accessibility.viewmodel.c.c()).a(s.c()).a(com.tplink.apps.feature.advanced.more.afc.viewmodel.q.c()).a(com.tplink.apps.feature.nat.alg.viewmodel.l.c()).a(com.tplink.apps.feature.security.homeshield.viewmodel.n.c()).a(a0.c()).a(m0.c()).a(s1.c()).a(z0.c()).a(y1.c()).a(i2.c()).a(v.c()).a(com.tplink.apps.feature.smart.management.space.viewmodel.k.c()).a(com.tplink.apps.feature.smart.onboarding.viewmodel.k.c()).a(com.tplink.apps.feature.lan.ip.dhcp.viewmodel.j.c()).a(com.tplink.apps.feature.nat.dmz.viewmodel.j.c()).a(com.tplink.apps.feature.qos.dpi.viewmodel.e.c()).a(t.c()).a(w.c()).a(i0.c()).a(com.tplink.apps.feature.ecomode.general.viewmodel.c.c()).a(com.tplink.apps.feature.ecomode.general.viewmodel.q.c()).a(e1.c()).a(h1.c()).a(com.tplink.apps.feature.advanced.more.firewall.viewmodel.e.c()).a(com.tplink.apps.feature.report.viewmodel.c.c()).a(z.c()).a(com.tplink.apps.feature.iptv.multiwan.viewmodel.c.c()).a(com.tplink.apps.feature.iptv.multiwan.viewmodel.i.c()).a(com.tplink.apps.feature.iptv.multiwan.viewmodel.v.c()).a(com.tplink.apps.feature.iptv.wan.viewmodel.d.c()).a(com.tplink.apps.feature.internet.wan.viewmodel.i.c()).a(com.tplink.apps.feature.internet.wan.viewmodel.q.c()).a(com.tplink.apps.feature.internet.multiwan.viewmodel.d.c()).a(com.tplink.apps.feature.internet.multiwan.viewmodel.m.c()).a(com.tplink.apps.feature.smart.onboarding.viewmodel.w.c()).a(l0.c()).a(s0.c()).a(w0.c()).a(com.tplink.apps.feature.smart.onboarding.viewmodel.e1.c()).a(o1.c()).a(r1.c()).a(z1.c()).a(h2.c()).a(t2.c()).a(com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.e.c()).a(z2.c()).a(com.tplink.apps.feature.smart.onboarding.viewmodel.matter.e.c()).a(com.tplink.apps.feature.smart.onboarding.viewmodel.matter.l.c()).a(c3.c()).a(com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.o.c()).a(y.c()).a(i3.c()).a(com.tplink.apps.feature.nat.ipmacbinding.viewmodel.j.c()).a(com.tplink.apps.feature.lan.ip.lanip.viewmodel.i.c()).a(com.tplink.apps.feature.lan.ip.lanip.viewmodel.p.c()).a(com.tplink.apps.feature.advanced.more.led.viewmodel.q.c()).a(com.tplink.apps.feature.security.norton.viewmodel.h.c()).a(com.tplink.apps.feature.smart.onboarding.viewmodel.matter.p.c()).a(com.tplink.apps.feature.advanced.more.mountingguide.viewModel.c.c()).a(com.tplink.apps.feature.nat.scaffold.viewmodel.f.c()).a(com.tplink.apps.feature.security.norton.viewmodel.n.c()).a(r.c()).a(com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.z.c()).a(f0.c()).a(y0.c()).a(com.tplink.apps.feature.advanced.more.operationmode.viewmodel.g.c()).a(com.tplink.apps.feature.smart.management.client.viewmodel.f.c()).a(com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel.j.c()).a(u2.c()).a(a3.c()).a(d0.c()).a(com.tplink.apps.feature.nat.portforwarding.viewmodel.j.c()).a(com.tplink.apps.feature.nat.portforwarding.viewmodel.s.c()).a(com.tplink.apps.feature.nat.porttriggering.viewmodel.j.c()).a(com.tplink.apps.feature.nat.porttriggering.viewmodel.s.c()).a(k1.c()).a(o0.c()).a(com.tplink.apps.feature.advanced.more.rebootschedule.viewModel.k.c()).a(p3.c()).a(com.tplink.apps.feature.smart.smartaction.action.viewmodel.e.c()).a(com.tplink.apps.feature.smart.smartaction.automation.viewmodel.q.c()).a(com.tplink.apps.feature.smart.management.client.viewmodel.l.c()).a(com.tplink.apps.feature.smart.management.scaffold.viewmodel.l.c()).a(u.c()).a(com.tplink.apps.feature.smart.smartaction.schedule.viewmodel.u.c()).a(com.tplink.apps.feature.smart.management.client.viewmodel.i0.c()).a(com.tplink.apps.feature.smart.smartaction.base.viewmodel.f.c()).a(com.tplink.apps.feature.smart.management.scaffold.viewmodel.a0.c()).a(com.tplink.apps.feature.smart.management.scaffold.viewmodel.f0.c()).a(com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel.r.c()).a(com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.c.c()).a(com.tplink.apps.feature.telephony.scaffold.viewmodel.c.c()).a(com.tplink.apps.feature.trafficusage.viewmodel.r.c()).a(g0.c()).a(r0.c()).a(com.tplink.apps.feature.tss.viewmodel.c.c()).a(com.tplink.apps.feature.tss.viewmodel.f.c()).a(com.tplink.apps.feature.nat.upnp.viewmodel.j.c()).a(com.tplink.apps.feature.voip.viewmodel.k.c()).c();
        }

        public void z0(SmartClientInfoEditActivity smartClientInfoEditActivity) {
        }
    }

    private static final class d implements g.c.a {

        /* renamed from: a  reason: collision with root package name */
        private final k f60404a;

        private d(k kVar) {
            this.f60404a = kVar;
        }

        /* renamed from: a */
        public g.c c() {
            return new e(this.f60404a);
        }
    }

    private static final class e extends g.c {

        /* renamed from: a  reason: collision with root package name */
        private final k f60405a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60406b;

        /* renamed from: c  reason: collision with root package name */
        private sl.a<dagger.hilt.android.a> f60407c;

        private static final class a<T> implements sl.a<T> {

            /* renamed from: a  reason: collision with root package name */
            private final k f60408a;

            /* renamed from: b  reason: collision with root package name */
            private final e f60409b;

            /* renamed from: c  reason: collision with root package name */
            private final int f60410c;

            a(k kVar, e eVar, int i10) {
                this.f60408a = kVar;
                this.f60409b = eVar;
                this.f60410c = i10;
            }

            public T get() {
                if (this.f60410c == 0) {
                    return dagger.hilt.android.internal.managers.c.c();
                }
                throw new AssertionError(this.f60410c);
            }
        }

        private e(k kVar) {
            this.f60406b = this;
            this.f60405a = kVar;
            c();
        }

        private void c() {
            this.f60407c = dagger.internal.d.b(new a(this.f60405a, this.f60406b, 0));
        }

        public al.a a() {
            return new b(this.f60405a, this.f60406b);
        }

        public dagger.hilt.android.a b() {
            return this.f60407c.get();
        }
    }

    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        private dagger.hilt.android.internal.modules.c f60411a;

        private f() {
        }

        public f a(dagger.hilt.android.internal.modules.c cVar) {
            this.f60411a = (dagger.hilt.android.internal.modules.c) dagger.internal.j.b(cVar);
            return this;
        }

        public g.i b() {
            dagger.internal.j.a(this.f60411a, dagger.hilt.android.internal.modules.c.class);
            return new k(this.f60411a);
        }

        @Deprecated
        public f c(dagger.hilt.android.flags.a aVar) {
            dagger.internal.j.b(aVar);
            return this;
        }

        @Deprecated
        public f d(com.tplink.tpm5.component.notification.di.b bVar) {
            dagger.internal.j.b(bVar);
            return this;
        }
    }

    private static final class g implements g.e.a {

        /* renamed from: a  reason: collision with root package name */
        private final k f60412a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60413b;

        /* renamed from: c  reason: collision with root package name */
        private final C0472c f60414c;

        /* renamed from: d  reason: collision with root package name */
        private Fragment f60415d;

        private g(k kVar, e eVar, C0472c cVar) {
            this.f60412a = kVar;
            this.f60413b = eVar;
            this.f60414c = cVar;
        }

        /* renamed from: b */
        public g.e c() {
            dagger.internal.j.a(this.f60415d, Fragment.class);
            return new h(this.f60412a, this.f60413b, this.f60414c, this.f60415d);
        }

        /* renamed from: d */
        public g a(Fragment fragment) {
            this.f60415d = (Fragment) dagger.internal.j.b(fragment);
            return this;
        }
    }

    private static final class h extends g.e {

        /* renamed from: a  reason: collision with root package name */
        private final k f60416a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60417b;

        /* renamed from: c  reason: collision with root package name */
        private final C0472c f60418c;

        /* renamed from: d  reason: collision with root package name */
        private final h f60419d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public sl.a<com.tplink.libtpnetwork.mesh.context.c> f60420e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public sl.a<com.tplink.tpm5.component.more.wan.di.factory.a> f60421f;

        /* renamed from: g  reason: collision with root package name */
        private sl.a<com.tplink.apps.feature.internet.wan.viewmodel.z> f60422g;

        private static final class a<T> implements sl.a<T> {

            /* renamed from: a  reason: collision with root package name */
            private final k f60423a;

            /* renamed from: b  reason: collision with root package name */
            private final e f60424b;

            /* renamed from: c  reason: collision with root package name */
            private final C0472c f60425c;
            /* access modifiers changed from: private */

            /* renamed from: d  reason: collision with root package name */
            public final h f60426d;

            /* renamed from: e  reason: collision with root package name */
            private final int f60427e;

            /* renamed from: com.tplink.tpm5.component.core.c$h$a$a  reason: collision with other inner class name */
            class C0473a implements com.tplink.tpm5.component.more.wan.di.factory.a {
                C0473a() {
                }

                public com.tplink.tpm5.component.more.wan.di.factory.d a(Fragment fragment) {
                    return new com.tplink.tpm5.component.more.wan.di.factory.d(fragment, (com.tplink.libtpnetwork.mesh.context.c) a.this.f60426d.f60420e.get());
                }
            }

            a(k kVar, e eVar, C0472c cVar, h hVar, int i10) {
                this.f60423a = kVar;
                this.f60424b = eVar;
                this.f60425c = cVar;
                this.f60426d = hVar;
                this.f60427e = i10;
            }

            public T get() {
                int i10 = this.f60427e;
                if (i10 == 0) {
                    return com.tplink.tpm5.component.more.wan.di.f.c((com.tplink.tpm5.component.more.wan.di.factory.a) this.f60426d.f60421f.get());
                }
                if (i10 == 1) {
                    return new C0473a();
                }
                if (i10 == 2) {
                    return com.tplink.tpm5.component.more.wan.di.g.c();
                }
                throw new AssertionError(this.f60427e);
            }
        }

        private h(k kVar, e eVar, C0472c cVar, Fragment fragment) {
            this.f60419d = this;
            this.f60416a = kVar;
            this.f60417b = eVar;
            this.f60418c = cVar;
            u3(fragment);
        }

        @CanIgnoreReturnValue
        private InternetProfileContainerFragment A3(InternetProfileContainerFragment internetProfileContainerFragment) {
            b2.c(internetProfileContainerFragment, this.f60422g.get());
            return internetProfileContainerFragment;
        }

        @CanIgnoreReturnValue
        private InternetProfileMacClientFragment B3(InternetProfileMacClientFragment internetProfileMacClientFragment) {
            f2.c(internetProfileMacClientFragment, this.f60422g.get());
            return internetProfileMacClientFragment;
        }

        @CanIgnoreReturnValue
        private InternetProfileNameFragment C3(InternetProfileNameFragment internetProfileNameFragment) {
            com.tplink.apps.feature.internet.wan.view.i2.c(internetProfileNameFragment, this.f60422g.get());
            return internetProfileNameFragment;
        }

        @CanIgnoreReturnValue
        private InternetProfileSettingFragment D3(InternetProfileSettingFragment internetProfileSettingFragment) {
            o2.c(internetProfileSettingFragment, this.f60422g.get());
            return internetProfileSettingFragment;
        }

        private void u3(Fragment fragment) {
            this.f60420e = dagger.internal.d.b(new a(this.f60416a, this.f60417b, this.f60418c, this.f60419d, 2));
            this.f60421f = dagger.internal.n.a(new a(this.f60416a, this.f60417b, this.f60418c, this.f60419d, 1));
            this.f60422g = dagger.internal.d.b(new a(this.f60416a, this.f60417b, this.f60418c, this.f60419d, 0));
        }

        @CanIgnoreReturnValue
        private InternetDnsAddressFragment v3(InternetDnsAddressFragment internetDnsAddressFragment) {
            com.tplink.apps.feature.internet.wan.view.l.c(internetDnsAddressFragment, this.f60422g.get());
            return internetDnsAddressFragment;
        }

        @CanIgnoreReturnValue
        private InternetIPTVVlanSettingFragment w3(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment) {
            com.tplink.apps.feature.internet.wan.view.u.c(internetIPTVVlanSettingFragment, this.f60422g.get());
            return internetIPTVVlanSettingFragment;
        }

        @CanIgnoreReturnValue
        private InternetIPv4SettingFragment x3(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            p0.c(internetIPv4SettingFragment, this.f60422g.get());
            return internetIPv4SettingFragment;
        }

        @CanIgnoreReturnValue
        private InternetIPv6SettingFragment y3(InternetIPv6SettingFragment internetIPv6SettingFragment) {
            m1.c(internetIPv6SettingFragment, this.f60422g.get());
            return internetIPv6SettingFragment;
        }

        @CanIgnoreReturnValue
        private InternetProfileAdvancedFragment z3(InternetProfileAdvancedFragment internetProfileAdvancedFragment) {
            v1.c(internetProfileAdvancedFragment, this.f60422g.get());
            return internetProfileAdvancedFragment;
        }

        public void A(SmartActionSwitchSettingFragment smartActionSwitchSettingFragment) {
        }

        public void A0(PortCheckerFragment portCheckerFragment) {
        }

        public void A1(InternetProfileMacClientFragment internetProfileMacClientFragment) {
            B3(internetProfileMacClientFragment);
        }

        public void A2(OnTheGoAppBlockFragment onTheGoAppBlockFragment) {
        }

        public void B(SmartActionNetworkSettingFragment smartActionNetworkSettingFragment) {
        }

        public void B0(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment) {
        }

        public void B1(PortForwardingServiceSheet portForwardingServiceSheet) {
        }

        public void B2(AtHomeClientListFragment atHomeClientListFragment) {
        }

        public void C(LanIpIpv6Fragment lanIpIpv6Fragment) {
        }

        public void C0(SmartTriggerTimeSettingFragment smartTriggerTimeSettingFragment) {
        }

        public void C1(SmartTriggerDeviceListFragment smartTriggerDeviceListFragment) {
        }

        public void C2(IpMacBindingFragment ipMacBindingFragment) {
        }

        public void D(ParentControlRandomMacGuideFragment parentControlRandomMacGuideFragment) {
        }

        public void D0(OnTheGoLimitsSelectCategoryFragment onTheGoLimitsSelectCategoryFragment) {
        }

        public void D1(LanSettingsApFragment lanSettingsApFragment) {
        }

        public void D2(IPTVConnectionIPv4Fragment iPTVConnectionIPv4Fragment) {
        }

        public void E(RebootScheduleFragment rebootScheduleFragment) {
        }

        public void E0(PromotionCodeFragment promotionCodeFragment) {
        }

        public void E1(DpiClientUsageFragment dpiClientUsageFragment) {
        }

        public void E2(KidShieldAuthorizationGuideDetailFragment kidShieldAuthorizationGuideDetailFragment) {
        }

        public void F(OnTheGoProfileSettingFragment onTheGoProfileSettingFragment) {
        }

        public void F0(IPTVMultiWanConnectionFragment iPTVMultiWanConnectionFragment) {
        }

        public void F1(IoTDeviceAddSpaceFragment ioTDeviceAddSpaceFragment) {
        }

        public void F2(OnTheGoProfileRequestFragment onTheGoProfileRequestFragment) {
        }

        public void G(InternetConnectionTypeFragment internetConnectionTypeFragment) {
        }

        public void G0(SmartGuideFragment smartGuideFragment) {
        }

        public void G1(AllowListSelectClientsFragment allowListSelectClientsFragment) {
        }

        public void G2(SmartAutomationNameFragment smartAutomationNameFragment) {
        }

        public void H(EcoGuideFeatureFragment ecoGuideFeatureFragment) {
        }

        public void H0(OnTheGoTimeLimitsFragment onTheGoTimeLimitsFragment) {
        }

        public void H1(LanSettingSubnetMaskFragment lanSettingSubnetMaskFragment) {
        }

        public void H2(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment) {
        }

        public void I(PortForwardingAddSheet portForwardingAddSheet) {
        }

        public void I0(SmartTriggerSecuritySettingFragment smartTriggerSecuritySettingFragment) {
        }

        public void I1(EcoAutoGuideSheetFragment ecoAutoGuideSheetFragment) {
        }

        public void I2(OnTheGoWebFilterFragment onTheGoWebFilterFragment) {
        }

        public void J(SitePrefixTypeFragment sitePrefixTypeFragment) {
        }

        public void J0(DpiFilterContentFragment dpiFilterContentFragment) {
        }

        public void J1(LocationMapFragment locationMapFragment) {
        }

        public void J2(SmartAutomationMainFragment smartAutomationMainFragment) {
        }

        public void K(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment) {
        }

        public void K0(EcoModeGeneralCardFragment ecoModeGeneralCardFragment) {
        }

        public void K1(IPTVMultiWanInitialSheet iPTVMultiWanInitialSheet) {
        }

        public void K2(IotTssResultFragment iotTssResultFragment) {
        }

        public void L(EcoGuideSelectFragment ecoGuideSelectFragment) {
        }

        public void L0(EcoModeIntroduceGuideFragment ecoModeIntroduceGuideFragment) {
        }

        public void L1(SmartShortcutMainFragment smartShortcutMainFragment) {
        }

        public void L2(InternetIPv4HomeFragment internetIPv4HomeFragment) {
        }

        public void M(LanIpIpv4Fragment lanIpIpv4Fragment) {
        }

        public void M0(AtHomeWhiteListFragment atHomeWhiteListFragment) {
        }

        public void M1(OnTheGoProfileFragment onTheGoProfileFragment) {
        }

        public void M2(SelectClientIpAddressSheet selectClientIpAddressSheet) {
        }

        public void N(InternetProfileContainerFragment internetProfileContainerFragment) {
            A3(internetProfileContainerFragment);
        }

        public void N0(OnTheGoInsightsModeFragment onTheGoInsightsModeFragment) {
        }

        public void N1(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        }

        public void N2(EcoGuideAdvancedCustomSyncFragment ecoGuideAdvancedCustomSyncFragment) {
        }

        public void O(AtHomeOffTimeFragment atHomeOffTimeFragment) {
        }

        public void O0(LanSettingsApLanTypeSelectFragment lanSettingsApLanTypeSelectFragment) {
        }

        public void O1(AntivirusScanScaffoldFragment antivirusScanScaffoldFragment) {
        }

        public void O2(AtHomeBedtimeFragment atHomeBedtimeFragment) {
        }

        public void P(InternetIPv6SettingFragment internetIPv6SettingFragment) {
            y3(internetIPv6SettingFragment);
        }

        public void P0(ClientSpaceAddFragment clientSpaceAddFragment) {
        }

        public void P1(PortTriggeringServiceSheet portTriggeringServiceSheet) {
        }

        public void P2(OnTheGoAlwaysAllowedFragment onTheGoAlwaysAllowedFragment) {
        }

        public void Q(SmartActionCategoryFragment smartActionCategoryFragment) {
        }

        public void Q0(DpiMostUsedFragment dpiMostUsedFragment) {
        }

        public void Q1(PortForwardingDeviceSheet portForwardingDeviceSheet) {
        }

        public void Q2(PortForwardingExternalIpSheet portForwardingExternalIpSheet) {
        }

        public void R(SelectDeviceSheet selectDeviceSheet) {
        }

        public void R0(IoTTapoDeviceInheritFragment ioTTapoDeviceInheritFragment) {
        }

        public void R1(AddCustomBindingItemSheet addCustomBindingItemSheet) {
        }

        public void R2(EcoGeneralGuideSheetFragment ecoGeneralGuideSheetFragment) {
        }

        public void S(SmartShortcutSettingFragment smartShortcutSettingFragment) {
        }

        public void S0(SmartTriggerNetworkDeviceSettingFragment smartTriggerNetworkDeviceSettingFragment) {
        }

        public void S1(SmartTriggerLightStripSettingFragment smartTriggerLightStripSettingFragment) {
        }

        public void S2(AtHomeBedtimeEditFragment atHomeBedtimeEditFragment) {
        }

        public void T(EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment) {
        }

        public void T0(SmartActionLightSettingFragment smartActionLightSettingFragment) {
        }

        public void T1(OnTheGoInsightsWebsitesFragment onTheGoInsightsWebsitesFragment) {
        }

        public void T2(EcoGuideAdvancedWorkdayEditFragment ecoGuideAdvancedWorkdayEditFragment) {
        }

        public void U(AddClientBindingItemsSheet addClientBindingItemsSheet) {
        }

        public void U0(ParentControlFamilyDeviceFragment parentControlFamilyDeviceFragment) {
        }

        public void U1(IPTVMultiWanFragment iPTVMultiWanFragment) {
        }

        public void U2(LanIpFragment lanIpFragment) {
        }

        public void V(DpiAlwaysAllowedFragment dpiAlwaysAllowedFragment) {
        }

        public void V0(OnTheGoBlockListFragment onTheGoBlockListFragment) {
        }

        public void V1(IPTVPortSelectFragment iPTVPortSelectFragment) {
        }

        public void V2(SmartGuidePageFragment smartGuidePageFragment) {
        }

        public void W(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            x3(internetIPv4SettingFragment);
        }

        public void W0(SmartTriggerSwitchSettingFragment smartTriggerSwitchSettingFragment) {
        }

        public void W1(OnTheGoAppLimitFragment onTheGoAppLimitFragment) {
        }

        public void W2(OnTheGoBedtimeEditFragment onTheGoBedtimeEditFragment) {
        }

        public void X(SmartBaseCategoryFragment smartBaseCategoryFragment) {
        }

        public void X0(AddressTypeFragment addressTypeFragment) {
        }

        public void X1(RepeatFragment repeatFragment) {
        }

        public void X2(InternetProfileNameFragment internetProfileNameFragment) {
            C3(internetProfileNameFragment);
        }

        public void Y(AllowListAddByMacAddressFragment allowListAddByMacAddressFragment) {
        }

        public void Y0(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        }

        public void Y1(DpiAllowSelectAppFragment dpiAllowSelectAppFragment) {
        }

        public void Y2(IPTVPortFragment iPTVPortFragment) {
        }

        public void Z(OnTheGoProfileCreateFragment onTheGoProfileCreateFragment) {
        }

        public void Z0(InternetIPv6InfoSelectFragment internetIPv6InfoSelectFragment) {
        }

        public void Z1(DpiLimitsSelectCategoryFragment dpiLimitsSelectCategoryFragment) {
        }

        public void Z2(OnTheGoOffTimeFragment onTheGoOffTimeFragment) {
        }

        public a.d a() {
            return this.f60418c.a();
        }

        public void a0(OnTheGoBedtimeFragment onTheGoBedtimeFragment) {
        }

        public void a1(AtHomeClientRebindFragment atHomeClientRebindFragment) {
        }

        public void a2(OnTheGoSystemManageFragment onTheGoSystemManageFragment) {
        }

        public void a3(AtHomeProfileSettingFragment atHomeProfileSettingFragment) {
        }

        public void b(NortonTabFragment nortonTabFragment) {
        }

        public void b0(EcoModeSettingFragment ecoModeSettingFragment) {
        }

        public void b1(KidShieldLocationGetFragment kidShieldLocationGetFragment) {
        }

        public void b2(InternetMultiWanConnectionFragment internetMultiWanConnectionFragment) {
        }

        public void b3(EcoGuideSheetFragment ecoGuideSheetFragment) {
        }

        public void c(DpiQosInitContainerFragment dpiQosInitContainerFragment) {
        }

        public void c0(KidShieldHistoryLocationFragment kidShieldHistoryLocationFragment) {
        }

        public void c1(EcoGuidePowerPeriodSetFragment ecoGuidePowerPeriodSetFragment) {
        }

        public void c2(AtHomeBlockListFragment atHomeBlockListFragment) {
        }

        public void c3(OnTheGoWorkdayEditFragment onTheGoWorkdayEditFragment) {
        }

        public void d(ParentalControlAviraScaffoldFragment parentalControlAviraScaffoldFragment) {
        }

        public void d0(MountDeviceFragment mountDeviceFragment) {
        }

        public void d1(AtHomeTimeLimitsFragment atHomeTimeLimitsFragment) {
        }

        public void d2(AtHomeInsightsDetailFragment atHomeInsightsDetailFragment) {
        }

        public void d3(TssFoundLocalDeviceFragment tssFoundLocalDeviceFragment) {
        }

        public void e(AddressReservationFragment addressReservationFragment) {
        }

        public void e0(PortTriggeringAddSheet portTriggeringAddSheet) {
        }

        public void e1(FSecurePrivacyPolicyFragment fSecurePrivacyPolicyFragment) {
        }

        public void e2(EcoSmartSettingsFragment ecoSmartSettingsFragment) {
        }

        public void e3(VoIPConnectionIPv4Fragment voIPConnectionIPv4Fragment) {
        }

        public void f(InternetProfileSettingFragment internetProfileSettingFragment) {
            D3(internetProfileSettingFragment);
        }

        public void f0(ParentControlFamilySettingFragment parentControlFamilySettingFragment) {
        }

        public void f1(IPTVConnectionIPv6Fragment iPTVConnectionIPv6Fragment) {
        }

        public void f2(ParentControlContainerFragment parentControlContainerFragment) {
        }

        public void f3(AtHomeSafeSearchFragment atHomeSafeSearchFragment) {
        }

        public void g(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment) {
        }

        public void g0(TssBaseMvvmModalSheet tssBaseMvvmModalSheet) {
        }

        public void g1(VoIPConnectionIPv6Fragment voIPConnectionIPv6Fragment) {
        }

        public void g2(SmartBaseDeviceListFragment smartBaseDeviceListFragment) {
        }

        public void g3(InternetDnsAddressFragment internetDnsAddressFragment) {
            v3(internetDnsAddressFragment);
        }

        public void h(ParentControlRandomMacGuideDetailFragment parentControlRandomMacGuideDetailFragment) {
        }

        public void h0(CustomMACAddressSheet customMACAddressSheet) {
        }

        public void h1(PortCheckerHistoryListFragment portCheckerHistoryListFragment) {
        }

        public void h2(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment) {
        }

        public void h3(SubnetMaskFragment subnetMaskFragment) {
        }

        public void i(IPTVVendorIdFragment iPTVVendorIdFragment) {
        }

        public void i0(KidProfileManageSheet kidProfileManageSheet) {
        }

        public void i1(EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment) {
        }

        public void i2(IoTKasaDeviceInheritFragment ioTKasaDeviceInheritFragment) {
        }

        public void i3(ParentControlFamilyTimeGuideFragment parentControlFamilyTimeGuideFragment) {
        }

        public void j(com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit.OnTheGoTimeLimitsFragment onTheGoTimeLimitsFragment) {
        }

        public al.g j0() {
            return new p(this.f60416a, this.f60417b, this.f60418c, this.f60419d);
        }

        public void j1(ParentControlProfileUpdateFragment parentControlProfileUpdateFragment) {
        }

        public void j2(DpiAppLimitsFragment dpiAppLimitsFragment) {
        }

        public void j3(SmartActionDeviceListFragment smartActionDeviceListFragment) {
        }

        public void k(BillingResultFragment billingResultFragment) {
        }

        public void k0(EcoDeviceStatusFragment ecoDeviceStatusFragment) {
        }

        public void k1(IoTDeviceSearchFragment ioTDeviceSearchFragment) {
        }

        public void k2(SmartTriggerOccupancySettingFragment smartTriggerOccupancySettingFragment) {
        }

        public void k3(DHCPModeFragment dHCPModeFragment) {
        }

        public void l(SmartActionLightDetailSettingFragment smartActionLightDetailSettingFragment) {
        }

        public void l0(EcoControlSheetFragment ecoControlSheetFragment) {
        }

        public void l1(TssFoundIoTDeviceFragment tssFoundIoTDeviceFragment) {
        }

        public void l2(FirmwareFragment firmwareFragment) {
        }

        public void l3(SmartActionBaseSettingFragment smartActionBaseSettingFragment) {
        }

        public void m(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment) {
        }

        public void m0(BindingDetailFragment bindingDetailFragment) {
        }

        public void m1(DpiWebFilterFragment dpiWebFilterFragment) {
        }

        public void m2(ChannelSettingFragment channelSettingFragment) {
        }

        public void m3(EcoDeviceSettingsFragment ecoDeviceSettingsFragment) {
        }

        public void n(SmartGuideCardFragment smartGuideCardFragment) {
        }

        public void n0(MountPlaceFragment mountPlaceFragment) {
        }

        public void n1(ParentControlGuideSheet parentControlGuideSheet) {
        }

        public void n2(DpiTypeUsageFragment dpiTypeUsageFragment) {
        }

        public void n3(AntivirusContainerFragment antivirusContainerFragment) {
        }

        public void o(SmartTriggerCategoryFragment smartTriggerCategoryFragment) {
        }

        public void o0(SmartScheduleAddFragment smartScheduleAddFragment) {
        }

        public void o1(SmartAutomationSettingFragment smartAutomationSettingFragment) {
        }

        public void o2(AtHomeWorkdaySplitEditFragment atHomeWorkdaySplitEditFragment) {
        }

        public void o3(LanFlowControlFragment lanFlowControlFragment) {
        }

        public void p(DHCPServerConfigFragment dHCPServerConfigFragment) {
        }

        public void p0(NetworkScaffoldFragment networkScaffoldFragment) {
        }

        public void p1(LanSettingsFragment lanSettingsFragment) {
        }

        public void p2(EcoModeGuideFragment ecoModeGuideFragment) {
        }

        public void p3(InternetProfileAdvancedFragment internetProfileAdvancedFragment) {
            z3(internetProfileAdvancedFragment);
        }

        public void q(AtHomeAppBlockFragment atHomeAppBlockFragment) {
        }

        public void q0(BillingFragment billingFragment) {
        }

        public void q1(ULAPrefixTypeFragment uLAPrefixTypeFragment) {
        }

        public void q2(SmartShortcutNameFragment smartShortcutNameFragment) {
        }

        public void q3(EcoModeSavingPowerPeriodSetFragment ecoModeSavingPowerPeriodSetFragment) {
        }

        public void r(FirewallSettingFragment firewallSettingFragment) {
        }

        public void r0(EcoModeSelectFragment ecoModeSelectFragment) {
        }

        public void r1(MountPlaceStartFragment mountPlaceStartFragment) {
        }

        public void r2(OnTheGoAllowSelectAppFragment onTheGoAllowSelectAppFragment) {
        }

        public void r3(SmartTriggerLockSettingFragment smartTriggerLockSettingFragment) {
        }

        public void s(SmartActionMainFragment smartActionMainFragment) {
        }

        public void s0(AtHomeFilterContentFragment atHomeFilterContentFragment) {
        }

        public void s1(SmartTriggerLightSettingFragment smartTriggerLightSettingFragment) {
        }

        public void s2(PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet) {
        }

        public void t(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment) {
            w3(internetIPTVVlanSettingFragment);
        }

        public void t0(WifiScheduleGuideFragment wifiScheduleGuideFragment) {
        }

        public void t1(DpiTimeLimitsFragment dpiTimeLimitsFragment) {
        }

        public void t2(SmartClientListFragment smartClientListFragment) {
        }

        public void u(EcoModeFeatureSheet ecoModeFeatureSheet) {
        }

        public void u0(SelectClientsSheet selectClientsSheet) {
        }

        public void u1(LanSettingsApEditFragment lanSettingsApEditFragment) {
        }

        public void u2(SmartTriggerSensorSettingFragment smartTriggerSensorSettingFragment) {
        }

        public void v(InternetIPv6HomeFragment internetIPv6HomeFragment) {
        }

        public void v0(AtHomeProfileFragment atHomeProfileFragment) {
        }

        public void v1(SPIFirewallFragment sPIFirewallFragment) {
        }

        public void v2(MountingGuideFragment mountingGuideFragment) {
        }

        public void w(AtHomeInsightsModeFragment atHomeInsightsModeFragment) {
        }

        public void w0(SmartActionLockSettingFragment smartActionLockSettingFragment) {
        }

        public void w1(AtHomeOffTimeEditFragment atHomeOffTimeEditFragment) {
        }

        public void w2(OnTheGoAllowSelectCategoryFragment onTheGoAllowSelectCategoryFragment) {
        }

        public void x(IoTDeviceTssModifyFragment ioTDeviceTssModifyFragment) {
        }

        public void x0(SmartActionLightStripDetailSettingFragment smartActionLightStripDetailSettingFragment) {
        }

        public void x1(LedGuideFragment ledGuideFragment) {
        }

        public void x2(DpiAllowSelectCategoryFragment dpiAllowSelectCategoryFragment) {
        }

        public void y(AtHomeWorkdayEditFragment atHomeWorkdayEditFragment) {
        }

        public void y0(DeviceDetailFragment deviceDetailFragment) {
        }

        public void y1(IPTVPortDeviceFragment iPTVPortDeviceFragment) {
        }

        public void y2(OnTheGoOffTimeEditFragment onTheGoOffTimeEditFragment) {
        }

        public void z(InternetPPPoEAdvanceFragment internetPPPoEAdvanceFragment) {
        }

        public void z0(EcoGuideEffectiveTimeFragment ecoGuideEffectiveTimeFragment) {
        }

        public void z1(SmartActionNotificationSettingFragment smartActionNotificationSettingFragment) {
        }

        public void z2(SmartClientListCardFragment smartClientListCardFragment) {
        }
    }

    private static final class i implements g.C0475g.a {

        /* renamed from: a  reason: collision with root package name */
        private final k f60429a;

        /* renamed from: b  reason: collision with root package name */
        private Service f60430b;

        private i(k kVar) {
            this.f60429a = kVar;
        }

        /* renamed from: b */
        public g.C0475g c() {
            dagger.internal.j.a(this.f60430b, Service.class);
            return new j(this.f60429a, this.f60430b);
        }

        /* renamed from: d */
        public i a(Service service) {
            this.f60430b = (Service) dagger.internal.j.b(service);
            return this;
        }
    }

    private static final class j extends g.C0475g {

        /* renamed from: a  reason: collision with root package name */
        private final k f60431a;

        /* renamed from: b  reason: collision with root package name */
        private final j f60432b;

        private j(k kVar, Service service) {
            this.f60432b = this;
            this.f60431a = kVar;
        }

        @CanIgnoreReturnValue
        private AppFirebaseMessagingService b(AppFirebaseMessagingService appFirebaseMessagingService) {
            com.tplink.apps.network.notification.b.b(appFirebaseMessagingService, this.f60431a.n());
            com.tplink.apps.network.notification.b.d(appFirebaseMessagingService, this.f60431a.m());
            return appFirebaseMessagingService;
        }

        public void a(AppFirebaseMessagingService appFirebaseMessagingService) {
            b(appFirebaseMessagingService);
        }
    }

    private static final class k extends g.i {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final dagger.hilt.android.internal.modules.c f60433a;

        /* renamed from: b  reason: collision with root package name */
        private final k f60434b;

        /* renamed from: c  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60435c;

        /* renamed from: d  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60436d;

        /* renamed from: e  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60437e;

        /* renamed from: f  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60438f;

        /* renamed from: g  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60439g;

        /* renamed from: h  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60440h;

        /* renamed from: i  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60441i;

        /* renamed from: j  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60442j;

        /* renamed from: k  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60443k;

        /* renamed from: l  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60444l;

        /* renamed from: m  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60445m;

        /* renamed from: n  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60446n;

        /* renamed from: o  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60447o;

        /* renamed from: p  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60448p;

        /* renamed from: q  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60449q;

        /* renamed from: r  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60450r;

        /* renamed from: s  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60451s;

        /* renamed from: t  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60452t;

        /* renamed from: u  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60453u;

        /* renamed from: v  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60454v;

        /* renamed from: w  reason: collision with root package name */
        private sl.a<com.tplink.apps.network.notification.h> f60455w;

        /* renamed from: x  reason: collision with root package name */
        private sl.a<Integer> f60456x;

        /* renamed from: y  reason: collision with root package name */
        private sl.a<Integer> f60457y;

        /* renamed from: z  reason: collision with root package name */
        private sl.a<String> f60458z;

        private static final class a<T> implements sl.a<T> {

            /* renamed from: a  reason: collision with root package name */
            private final k f60459a;

            /* renamed from: b  reason: collision with root package name */
            private final int f60460b;

            a(k kVar, int i10) {
                this.f60459a = kVar;
                this.f60460b = i10;
            }

            public T get() {
                int d10;
                switch (this.f60460b) {
                    case 0:
                        return com.tplink.tpm5.component.notification.di.l.c();
                    case 1:
                        return com.tplink.tpm5.component.notification.di.c.c();
                    case 2:
                        return x.c();
                    case 3:
                        return com.tplink.tpm5.component.notification.di.n.c();
                    case 4:
                        return com.tplink.tpm5.component.notification.di.o.c();
                    case 5:
                        return com.tplink.tpm5.component.notification.di.d.c();
                    case 6:
                        return com.tplink.tpm5.component.notification.di.w.c();
                    case 7:
                        return com.tplink.tpm5.component.notification.di.j.c();
                    case 8:
                        return com.tplink.tpm5.component.notification.di.y.c();
                    case 9:
                        return com.tplink.tpm5.component.notification.di.m.c();
                    case 10:
                        return com.tplink.tpm5.component.notification.di.h.c();
                    case 11:
                        return com.tplink.tpm5.component.notification.di.r.c();
                    case 12:
                        return com.tplink.tpm5.component.notification.di.p.c();
                    case 13:
                        return com.tplink.tpm5.component.notification.di.q.c();
                    case 14:
                        return com.tplink.tpm5.component.notification.di.s.c();
                    case 15:
                        return com.tplink.tpm5.component.notification.di.u.c();
                    case 16:
                        return com.tplink.tpm5.component.notification.di.t.c();
                    case 17:
                        return com.tplink.tpm5.component.notification.di.z.c();
                    case 18:
                        return com.tplink.tpm5.component.notification.di.e.c();
                    case 19:
                        return com.tplink.tpm5.component.notification.di.k.c();
                    case 20:
                        return com.tplink.tpm5.component.notification.di.i.c();
                    case 21:
                        d10 = com.tplink.tpm5.component.notification.di.b.f75185a.d();
                        break;
                    case 22:
                        d10 = com.tplink.tpm5.component.notification.di.b.f75185a.t();
                        break;
                    case 23:
                        return com.tplink.tpm5.component.notification.di.g.c();
                    default:
                        throw new AssertionError(this.f60460b);
                }
                return Integer.valueOf(d10);
            }
        }

        private k(dagger.hilt.android.internal.modules.c cVar) {
            this.f60434b = this;
            this.f60433a = cVar;
            k(cVar);
        }

        private void k(dagger.hilt.android.internal.modules.c cVar) {
            this.f60435c = dagger.internal.d.b(new a(this.f60434b, 0));
            this.f60436d = dagger.internal.d.b(new a(this.f60434b, 1));
            this.f60437e = dagger.internal.d.b(new a(this.f60434b, 2));
            this.f60438f = dagger.internal.d.b(new a(this.f60434b, 3));
            this.f60439g = dagger.internal.d.b(new a(this.f60434b, 4));
            this.f60440h = dagger.internal.d.b(new a(this.f60434b, 5));
            this.f60441i = dagger.internal.d.b(new a(this.f60434b, 6));
            this.f60442j = dagger.internal.d.b(new a(this.f60434b, 7));
            this.f60443k = dagger.internal.d.b(new a(this.f60434b, 8));
            this.f60444l = dagger.internal.d.b(new a(this.f60434b, 9));
            this.f60445m = dagger.internal.d.b(new a(this.f60434b, 10));
            this.f60446n = dagger.internal.d.b(new a(this.f60434b, 11));
            this.f60447o = dagger.internal.d.b(new a(this.f60434b, 12));
            this.f60448p = dagger.internal.d.b(new a(this.f60434b, 13));
            this.f60449q = dagger.internal.d.b(new a(this.f60434b, 14));
            this.f60450r = dagger.internal.d.b(new a(this.f60434b, 15));
            this.f60451s = dagger.internal.d.b(new a(this.f60434b, 16));
            this.f60452t = dagger.internal.d.b(new a(this.f60434b, 17));
            this.f60453u = dagger.internal.d.b(new a(this.f60434b, 18));
            this.f60454v = dagger.internal.d.b(new a(this.f60434b, 19));
            this.f60455w = dagger.internal.d.b(new a(this.f60434b, 20));
            this.f60456x = dagger.internal.d.b(new a(this.f60434b, 21));
            this.f60457y = dagger.internal.d.b(new a(this.f60434b, 22));
            this.f60458z = dagger.internal.d.b(new a(this.f60434b, 23));
        }

        @CanIgnoreReturnValue
        private AlarmReceiver l(AlarmReceiver alarmReceiver) {
            com.tplink.tpm5.component.parentalcontrol.avira.onthego.notification.b.c(alarmReceiver, m());
            return alarmReceiver;
        }

        /* access modifiers changed from: private */
        public com.tplink.apps.network.notification.f m() {
            return new com.tplink.apps.network.notification.f(n(), this.f60456x.get().intValue(), this.f60457y.get().intValue(), this.f60458z.get());
        }

        /* access modifiers changed from: private */
        public Set<com.tplink.apps.network.notification.h> n() {
            return dagger.internal.l.d(21).a(this.f60435c.get()).a(this.f60436d.get()).a(this.f60437e.get()).a(this.f60438f.get()).a(this.f60439g.get()).a(this.f60440h.get()).a(this.f60441i.get()).a(this.f60442j.get()).a(this.f60443k.get()).a(this.f60444l.get()).a(this.f60445m.get()).a(this.f60446n.get()).a(this.f60447o.get()).a(this.f60448p.get()).a(this.f60449q.get()).a(this.f60450r.get()).a(this.f60451s.get()).a(this.f60452t.get()).a(this.f60453u.get()).a(this.f60454v.get()).a(this.f60455w.get()).c();
        }

        public void a(MeshApplication meshApplication) {
        }

        public void b(String str) {
        }

        public al.d c() {
            return new i(this.f60434b);
        }

        public Set<Boolean> d() {
            return Collections.emptySet();
        }

        public qj.b e() {
            return new qj.b(m());
        }

        public void f(AlarmReceiver alarmReceiver) {
            l(alarmReceiver);
        }

        public al.b g() {
            return new d(this.f60434b);
        }
    }

    private static final class l implements g.j.a {

        /* renamed from: a  reason: collision with root package name */
        private final k f60461a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60462b;

        /* renamed from: c  reason: collision with root package name */
        private final C0472c f60463c;

        /* renamed from: d  reason: collision with root package name */
        private View f60464d;

        private l(k kVar, e eVar, C0472c cVar) {
            this.f60461a = kVar;
            this.f60462b = eVar;
            this.f60463c = cVar;
        }

        /* renamed from: b */
        public g.j c() {
            dagger.internal.j.a(this.f60464d, View.class);
            return new m(this.f60461a, this.f60462b, this.f60463c, this.f60464d);
        }

        /* renamed from: d */
        public l a(View view) {
            this.f60464d = (View) dagger.internal.j.b(view);
            return this;
        }
    }

    private static final class m extends g.j {

        /* renamed from: a  reason: collision with root package name */
        private final k f60465a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60466b;

        /* renamed from: c  reason: collision with root package name */
        private final C0472c f60467c;

        /* renamed from: d  reason: collision with root package name */
        private final m f60468d;

        private m(k kVar, e eVar, C0472c cVar, View view) {
            this.f60468d = this;
            this.f60465a = kVar;
            this.f60466b = eVar;
            this.f60467c = cVar;
        }
    }

    private static final class n implements g.l.a {

        /* renamed from: a  reason: collision with root package name */
        private final k f60469a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60470b;

        /* renamed from: c  reason: collision with root package name */
        private androidx.lifecycle.m0 f60471c;

        /* renamed from: d  reason: collision with root package name */
        private dagger.hilt.android.e f60472d;

        private n(k kVar, e eVar) {
            this.f60469a = kVar;
            this.f60470b = eVar;
        }

        /* renamed from: d */
        public g.l c() {
            dagger.internal.j.a(this.f60471c, androidx.lifecycle.m0.class);
            dagger.internal.j.a(this.f60472d, dagger.hilt.android.e.class);
            return new o(this.f60469a, this.f60470b, new OperationModeModule(), this.f60471c, this.f60472d);
        }

        /* renamed from: e */
        public n a(androidx.lifecycle.m0 m0Var) {
            this.f60471c = (androidx.lifecycle.m0) dagger.internal.j.b(m0Var);
            return this;
        }

        /* renamed from: f */
        public n b(dagger.hilt.android.e eVar) {
            this.f60472d = (dagger.hilt.android.e) dagger.internal.j.b(eVar);
            return this;
        }
    }

    private static final class o extends g.l {
        /* access modifiers changed from: private */
        public sl.a<com.tplink.apps.data.parentalcontrols.athome.repository.g0> A;
        private sl.a<IoTDeviceNewFirmwareSearchViewModel> A0;
        /* access modifiers changed from: private */
        public sl.a<b6.a> A1;
        /* access modifiers changed from: private */
        public sl.a<q4.d> B;
        /* access modifiers changed from: private */
        public sl.a<com.tplink.apps.data.tss.repository.h> B0;
        private sl.a<PortTriggeringEditViewModel> B1;
        private sl.a<AtHomeProfileDetailViewModel> C;
        private sl.a<IoTDeviceOnboardingSuccessViewModel> C0;
        private sl.a<PortTriggeringViewModel> C1;
        /* access modifiers changed from: private */
        public sl.a<com.tplink.apps.data.parentalcontrols.athome.repository.f0> D;
        private sl.a<IoTDeviceQsViewModel> D0;
        private sl.a<PowerPeriodViewModel> D1;
        private sl.a<AtHomeProfileInsightsViewModel> E;
        private sl.a<IoTDeviceSearchViewModel> E0;
        /* access modifiers changed from: private */
        public sl.a<com.tplink.apps.data.security.norton.repository.g> E1;
        private sl.a<AtHomeProfileViewModel> F;
        /* access modifiers changed from: private */
        public sl.a<com.tplink.apps.data.tss.repository.c> F0;
        private sl.a<PublicIpLookupViewModel> F1;
        /* access modifiers changed from: private */
        public sl.a<com.tplink.apps.data.subscription.repository.p> G;
        /* access modifiers changed from: private */
        public sl.a<com.tplink.apps.data.tss.repository.f> G0;
        /* access modifiers changed from: private */
        public sl.a<o4.a> G1;
        private sl.a<BillingViewModel> H;
        private sl.a<IoTDeviceTssAddViewModel> H0;
        private sl.a<RebootScheduleViewModel> H1;
        /* access modifiers changed from: private */
        public sl.a<k5.b> I;
        private sl.a<IoTDeviceTypeViewModel> I0;
        private sl.a<SetupHueDeviceViewModel> I1;
        /* access modifiers changed from: private */
        public sl.a<k5.c> J;
        private sl.a<IoTDeviceWifiScanViewModel> J0;
        /* access modifiers changed from: private */
        public sl.a<p6.a> J1;
        /* access modifiers changed from: private */
        public sl.a<k5.a> K;
        /* access modifiers changed from: private */
        public sl.a<ae.j> K0;
        private sl.a<SmartActionViewModel> K1;
        private sl.a<ClientSpaceVewModel> L;
        /* access modifiers changed from: private */
        public sl.a<com.tplink.apps.data.iot.onboarding.repository.d0> L0;
        private sl.a<SmartAutomationViewModel> L1;
        private sl.a<com.tplink.apps.feature.smart.onboarding.viewmodel.ClientSpaceVewModel> M;
        private sl.a<IoTMatterBleConnectViewModel> M0;
        private sl.a<SmartClientLinkPriorityViewModel> M1;
        /* access modifiers changed from: private */
        public sl.a<p5.a> N;
        private sl.a<IoTMatterDeviceAddViewModel> N0;
        /* access modifiers changed from: private */
        public sl.a<p6.b> N1;
        private sl.a<DHCPServerViewModel> O;
        private sl.a<IoTOnboardingFlowBaseViewModel> O0;
        private sl.a<SmartClientListCardViewModel> O1;
        /* access modifiers changed from: private */
        public sl.a<x5.a> P;
        private sl.a<IoTProductBrandSelectViewModel> P0;
        private sl.a<SmartClientListViewModel> P1;
        private sl.a<DmzSettingViewModel> Q;
        private sl.a<IoTTPLinkDeviceCategoryViewModel> Q0;
        private sl.a<SmartClientScheduleViewModel> Q1;
        /* access modifiers changed from: private */
        public sl.a<k6.a> R;
        private sl.a<IotWhiteListAddViewModel> R0;
        private sl.a<SmartClientViewModel> R1;
        private sl.a<DpiQosAppViewModel> S;
        /* access modifiers changed from: private */
        public sl.a<z5.a> S0;
        private sl.a<com.tplink.apps.feature.smart.smartaction.base.viewmodel.SmartClientViewModel> S1;
        /* access modifiers changed from: private */
        public sl.a<q4.b> T;
        private sl.a<IpMacBindingViewModel> T0;
        private sl.a<SmartScaffoldViewModel> T1;
        private sl.a<DpiQosCreateViewModel> U;
        /* access modifiers changed from: private */
        public sl.a<q5.a> U0;
        private sl.a<SmartShortcutMainViewModel> U1;
        private sl.a<DpiQosModifyViewModel> V;
        private sl.a<LanIpViewModel> V0;
        private sl.a<SmartShortcutViewModel> V1;
        private sl.a<DpiQosViewModel> W;
        private sl.a<LanSettingsViewModel> W0;
        private sl.a<SmartTriggerViewModel> W1;
        /* access modifiers changed from: private */
        public sl.a<s4.a> X;
        /* access modifiers changed from: private */
        public sl.a<j4.a> X0;
        /* access modifiers changed from: private */
        public sl.a<t6.a> X1;
        private sl.a<EcoModeGeneralCardViewModel> Y;
        private sl.a<LedControlViewModel> Y0;
        private sl.a<TelephonyViewModel> Y1;
        private sl.a<EcoModeGeneralViewModel> Z;
        /* access modifiers changed from: private */
        public sl.a<com.tplink.apps.data.security.norton.repository.b> Z0;
        /* access modifiers changed from: private */
        public sl.a<w6.a> Z1;
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final androidx.lifecycle.m0 f60473a;
        /* access modifiers changed from: private */

        /* renamed from: a0  reason: collision with root package name */
        public sl.a<r4.a> f60474a0;

        /* renamed from: a1  reason: collision with root package name */
        private sl.a<MacAddressLookupViewModel> f60475a1;

        /* renamed from: a2  reason: collision with root package name */
        private sl.a<TrafficUsageClientViewModel> f60476a2;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final OperationModeModule f60477b;

        /* renamed from: b0  reason: collision with root package name */
        private sl.a<EcoModeViewModel> f60478b0;

        /* renamed from: b1  reason: collision with root package name */
        private sl.a<MatterPayloadViewModel> f60479b1;

        /* renamed from: b2  reason: collision with root package name */
        private sl.a<TrafficUsageDetailViewModel> f60480b2;

        /* renamed from: c  reason: collision with root package name */
        private final k f60481c;

        /* renamed from: c0  reason: collision with root package name */
        private sl.a<EcoTimeSyncViewModel> f60482c0;
        /* access modifiers changed from: private */

        /* renamed from: c1  reason: collision with root package name */
        public sl.a<k4.a> f60483c1;

        /* renamed from: c2  reason: collision with root package name */
        private sl.a<TrafficUsageViewModel> f60484c2;

        /* renamed from: d  reason: collision with root package name */
        private final e f60485d;
        /* access modifiers changed from: private */

        /* renamed from: d0  reason: collision with root package name */
        public sl.a<i4.a> f60486d0;

        /* renamed from: d1  reason: collision with root package name */
        private sl.a<MountGuideViewModel> f60487d1;

        /* renamed from: d2  reason: collision with root package name */
        private sl.a<TssCloudDeviceViewModel> f60488d2;

        /* renamed from: e  reason: collision with root package name */
        private final o f60489e;

        /* renamed from: e0  reason: collision with root package name */
        private sl.a<FirewallViewModel> f60490e0;
        /* access modifiers changed from: private */

        /* renamed from: e1  reason: collision with root package name */
        public sl.a<c6.a> f60491e1;

        /* renamed from: e2  reason: collision with root package name */
        private sl.a<TssLocalDeviceViewModel> f60492e2;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public sl.a<d4.a> f60493f;
        /* access modifiers changed from: private */

        /* renamed from: f0  reason: collision with root package name */
        public sl.a<com.tplink.apps.data.report.repository.k> f60494f0;

        /* renamed from: f1  reason: collision with root package name */
        private sl.a<NatViewModel> f60495f1;
        /* access modifiers changed from: private */

        /* renamed from: f2  reason: collision with root package name */
        public sl.a<e6.a> f60496f2;

        /* renamed from: g  reason: collision with root package name */
        private sl.a<AccessibilitySettingsViewModel> f60497g;

        /* renamed from: g0  reason: collision with root package name */
        private sl.a<HomecareAviraReportSettingViewModel> f60498g0;
        /* access modifiers changed from: private */

        /* renamed from: g1  reason: collision with root package name */
        public sl.a<com.tplink.apps.data.security.norton.repository.c> f60499g1;

        /* renamed from: g2  reason: collision with root package name */
        private sl.a<UPnPViewModel> f60500g2;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public sl.a<com.tplink.libtpnetwork.mesh.context.c> f60501h;

        /* renamed from: h0  reason: collision with root package name */
        private sl.a<HomecareAviraReportViewModel> f60502h0;

        /* renamed from: h1  reason: collision with root package name */
        private sl.a<NortonSecurityViewModel> f60503h1;
        /* access modifiers changed from: private */

        /* renamed from: h2  reason: collision with root package name */
        public sl.a<z6.a> f60504h2;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public sl.a<t5.a> f60505i;

        /* renamed from: i0  reason: collision with root package name */
        private sl.a<IPTVMultiWanParamViewModel> f60506i0;

        /* renamed from: i1  reason: collision with root package name */
        private sl.a<NortonTabViewModel> f60507i1;
        /* access modifiers changed from: private */

        /* renamed from: i2  reason: collision with root package name */
        public sl.a<u4.a> f60508i2;

        /* renamed from: j  reason: collision with root package name */
        private sl.a<AddressReservationViewModel> f60509j;
        /* access modifiers changed from: private */

        /* renamed from: j0  reason: collision with root package name */
        public sl.a<u4.a> f60510j0;
        /* access modifiers changed from: private */

        /* renamed from: j1  reason: collision with root package name */
        public sl.a<v0> f60511j1;

        /* renamed from: j2  reason: collision with root package name */
        private sl.a<VoIPProfileListViewModel> f60512j2;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public sl.a<g4.a> f60513k;

        /* renamed from: k0  reason: collision with root package name */
        private sl.a<IPTVMultiWanProfileViewModel> f60514k0;

        /* renamed from: k1  reason: collision with root package name */
        private sl.a<OnTheGoProfileDetailViewModel> f60515k1;

        /* renamed from: l  reason: collision with root package name */
        private sl.a<AfcViewModel> f60516l;
        /* access modifiers changed from: private */

        /* renamed from: l0  reason: collision with root package name */
        public sl.a<o5.a> f60517l0;

        /* renamed from: l1  reason: collision with root package name */
        private sl.a<OnTheGoProfileInsightsViewModel> f60518l1;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public sl.a<v5.a> f60519m;

        /* renamed from: m0  reason: collision with root package name */
        private sl.a<IPTVMultiWanViewModel> f60520m0;

        /* renamed from: m1  reason: collision with root package name */
        private sl.a<OnTheGoProfileViewModel> f60521m1;

        /* renamed from: n  reason: collision with root package name */
        private sl.a<AlgViewModel> f60522n;

        /* renamed from: n0  reason: collision with root package name */
        private sl.a<IPTVViewModel> f60523n0;
        /* access modifiers changed from: private */

        /* renamed from: n1  reason: collision with root package name */
        public sl.a<m4.a> f60524n1;
        /* access modifiers changed from: private */

        /* renamed from: o  reason: collision with root package name */
        public sl.a<com.tplink.apps.data.security.homeshield.repository.m0> f60525o;
        /* access modifiers changed from: private */

        /* renamed from: o0  reason: collision with root package name */
        public sl.a<v4.a> f60526o0;

        /* renamed from: o1  reason: collision with root package name */
        private sl.a<OperationModeViewModel> f60527o1;
        /* access modifiers changed from: private */

        /* renamed from: p  reason: collision with root package name */
        public sl.a<q4.a> f60528p;

        /* renamed from: p0  reason: collision with root package name */
        private sl.a<InternetIPv4HomeViewModel> f60529p0;

        /* renamed from: p1  reason: collision with root package name */
        private sl.a<PairingCodeViewModel> f60530p1;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public sl.a<q4.c> f60531q;

        /* renamed from: q0  reason: collision with root package name */
        private sl.a<InternetIPv6HomeViewModel> f60532q0;
        /* access modifiers changed from: private */

        /* renamed from: q1  reason: collision with root package name */
        public sl.a<i6.a> f60533q1;

        /* renamed from: r  reason: collision with root package name */
        private sl.a<AntivirusAllowListViewModel> f60534r;
        /* access modifiers changed from: private */

        /* renamed from: r0  reason: collision with root package name */
        public sl.a<u4.a> f60535r0;

        /* renamed from: r1  reason: collision with root package name */
        private sl.a<ParentControlAviraScaffoldViewModel> f60536r1;
        /* access modifiers changed from: private */

        /* renamed from: s  reason: collision with root package name */
        public sl.a<ae.g> f60537s;

        /* renamed from: s0  reason: collision with root package name */
        private sl.a<InternetMultiWanConnectionViewModel> f60538s0;
        /* access modifiers changed from: private */

        /* renamed from: s1  reason: collision with root package name */
        public sl.a<com.tplink.apps.data.parentalcontrols.athome.repository.a> f60539s1;
        /* access modifiers changed from: private */

        /* renamed from: t  reason: collision with root package name */
        public sl.a<com.tplink.apps.data.security.homeshield.repository.l0> f60540t;

        /* renamed from: t0  reason: collision with root package name */
        private sl.a<InternetProfileListViewModel> f60541t0;

        /* renamed from: t1  reason: collision with root package name */
        private sl.a<ParentControlFamilyTimeViewModel> f60542t1;
        /* access modifiers changed from: private */

        /* renamed from: u  reason: collision with root package name */
        public sl.a<n0> f60543u;
        /* access modifiers changed from: private */

        /* renamed from: u0  reason: collision with root package name */
        public sl.a<c0> f60544u0;

        /* renamed from: u1  reason: collision with root package name */
        private sl.a<ParentControlProfileUpdateViewModel> f60545u1;

        /* renamed from: v  reason: collision with root package name */
        private sl.a<AntivirusScanScaffoldViewModel> f60546v;

        /* renamed from: v0  reason: collision with root package name */
        private sl.a<IoTDeviceCommunicationViewModel> f60547v0;
        /* access modifiers changed from: private */

        /* renamed from: v1  reason: collision with root package name */
        public sl.a<com.tplink.apps.data.security.norton.repository.d> f60548v1;

        /* renamed from: w  reason: collision with root package name */
        private sl.a<AntivirusSecurityDetailViewModel> f60549w;

        /* renamed from: w0  reason: collision with root package name */
        private sl.a<IoTDeviceConnectViewModel> f60550w0;

        /* renamed from: w1  reason: collision with root package name */
        private sl.a<PortCheckerViewModel> f60551w1;

        /* renamed from: x  reason: collision with root package name */
        private sl.a<AntivirusSecurityViewModel> f60552x;

        /* renamed from: x0  reason: collision with root package name */
        private sl.a<IoTDeviceFoundViewModel> f60553x0;
        /* access modifiers changed from: private */

        /* renamed from: x1  reason: collision with root package name */
        public sl.a<a6.a> f60554x1;
        /* access modifiers changed from: private */

        /* renamed from: y  reason: collision with root package name */
        public sl.a<lb.u> f60555y;

        /* renamed from: y0  reason: collision with root package name */
        private sl.a<IoTDeviceInstallGuideViewModel> f60556y0;

        /* renamed from: y1  reason: collision with root package name */
        private sl.a<PortForwardingEditViewModel> f60557y1;
        /* access modifiers changed from: private */

        /* renamed from: z  reason: collision with root package name */
        public sl.a<ae.o> f60558z;

        /* renamed from: z0  reason: collision with root package name */
        private sl.a<IoTDeviceNewFirmwareAddViewModel> f60559z0;

        /* renamed from: z1  reason: collision with root package name */
        private sl.a<PortForwardingViewModel> f60560z1;

        private static final class a<T> implements sl.a<T> {

            /* renamed from: a  reason: collision with root package name */
            private final k f60561a;

            /* renamed from: b  reason: collision with root package name */
            private final e f60562b;

            /* renamed from: c  reason: collision with root package name */
            private final o f60563c;

            /* renamed from: d  reason: collision with root package name */
            private final int f60564d;

            a(k kVar, e eVar, o oVar, int i10) {
                this.f60561a = kVar;
                this.f60562b = eVar;
                this.f60563c = oVar;
                this.f60564d = i10;
            }

            private T a() {
                switch (this.f60564d) {
                    case 0:
                        return new AccessibilitySettingsViewModel(this.f60563c.f60473a, (d4.a) this.f60563c.f60493f.get());
                    case 1:
                        return com.tplink.tpm5.component.account.accessibility.di.b.c();
                    case 2:
                        return new AddressReservationViewModel(this.f60563c.f60473a, (t5.a) this.f60563c.f60505i.get());
                    case 3:
                        return com.tplink.tpm5.component.more.ipreservation.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 4:
                        return com.tplink.tpm5.component.core.di.c.c();
                    case 5:
                        return new AfcViewModel(this.f60563c.f60473a, (g4.a) this.f60563c.f60513k.get());
                    case 6:
                        return com.tplink.tpm5.component.more.afc.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 7:
                        return new AlgViewModel(this.f60563c.f60473a, (v5.a) this.f60563c.f60519m.get());
                    case 8:
                        return com.tplink.tpm5.component.more.alg.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 9:
                        return new AntivirusAllowListViewModel(this.f60563c.f60473a, (com.tplink.apps.data.security.homeshield.repository.m0) this.f60563c.f60525o.get(), (q4.a) this.f60563c.f60528p.get(), (q4.c) this.f60563c.f60531q.get());
                    case 10:
                        return com.tplink.tpm5.component.antivirus.avira.di.b.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 11:
                        return com.tplink.tpm5.component.network.client.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 12:
                        return com.tplink.tpm5.component.smart.client.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 13:
                        return new AntivirusScanScaffoldViewModel(this.f60563c.f60473a, (com.tplink.apps.data.security.homeshield.repository.l0) this.f60563c.f60540t.get(), (q4.a) this.f60563c.f60528p.get(), (n0) this.f60563c.f60543u.get());
                    case 14:
                        return com.tplink.tpm5.component.antivirus.avira.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get(), (ae.g) this.f60563c.f60537s.get());
                    case 15:
                        return com.tplink.tpm5.component.core.di.b.c();
                    case 16:
                        return com.tplink.tpm5.component.antivirus.avira.di.c.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 17:
                        return new AntivirusSecurityDetailViewModel(this.f60563c.f60473a, (com.tplink.apps.data.security.homeshield.repository.l0) this.f60563c.f60540t.get(), (q4.a) this.f60563c.f60528p.get(), (n0) this.f60563c.f60543u.get());
                    case 18:
                        return new AntivirusSecurityViewModel(this.f60563c.f60473a, (com.tplink.apps.data.security.homeshield.repository.l0) this.f60563c.f60540t.get(), (com.tplink.apps.data.security.homeshield.repository.m0) this.f60563c.f60525o.get(), (q4.a) this.f60563c.f60528p.get());
                    case 19:
                        return new AtHomeProfileDetailViewModel(this.f60563c.f60473a, (com.tplink.apps.data.parentalcontrols.athome.repository.g0) this.f60563c.A.get(), (q4.d) this.f60563c.B.get());
                    case 20:
                        return com.tplink.tpm5.component.parentalcontrol.avira.b.c(dagger.hilt.android.internal.modules.e.c(this.f60561a.f60433a), (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get(), (ae.g) this.f60563c.f60537s.get(), (lb.u) this.f60563c.f60555y.get(), (ae.o) this.f60563c.f60558z.get());
                    case 21:
                        return com.tplink.tpm5.component.core.di.e.c();
                    case 22:
                        return com.tplink.tpm5.component.core.di.d.c();
                    case 23:
                        return com.tplink.tpm5.component.network.client.di.c.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 24:
                        return new AtHomeProfileInsightsViewModel(this.f60563c.f60473a, (com.tplink.apps.data.parentalcontrols.athome.repository.f0) this.f60563c.D.get(), (q4.d) this.f60563c.B.get());
                    case 25:
                        return com.tplink.tpm5.component.parentalcontrol.avira.a.c(dagger.hilt.android.internal.modules.e.c(this.f60561a.f60433a), (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get(), (ae.g) this.f60563c.f60537s.get(), (lb.u) this.f60563c.f60555y.get(), (ae.o) this.f60563c.f60558z.get());
                    case 26:
                        return new AtHomeProfileViewModel(this.f60563c.f60473a, (com.tplink.apps.data.parentalcontrols.athome.repository.f0) this.f60563c.D.get(), (q4.d) this.f60563c.B.get());
                    case 27:
                        return new BillingViewModel(dagger.hilt.android.internal.modules.d.c(this.f60561a.f60433a), this.f60563c.f60473a, (com.tplink.apps.data.subscription.repository.p) this.f60563c.G.get());
                    case 28:
                        return com.tplink.tpm5.component.account.subscription.di.a.c(dagger.hilt.android.internal.modules.e.c(this.f60561a.f60433a), (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 29:
                        return new ClientSpaceVewModel(this.f60563c.f60473a, (k5.b) this.f60563c.I.get(), (k5.c) this.f60563c.J.get(), (k5.a) this.f60563c.K.get());
                    case 30:
                        return com.tplink.tpm5.component.smart.di.f.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 31:
                        return com.tplink.tpm5.component.smart.di.h.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 32:
                        return com.tplink.tpm5.component.smart.di.d.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 33:
                        return new com.tplink.apps.feature.smart.onboarding.viewmodel.ClientSpaceVewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.c) this.f60563c.J.get(), (k5.b) this.f60563c.I.get());
                    case 34:
                        return new DHCPServerViewModel(this.f60563c.f60473a, (p5.a) this.f60563c.N.get());
                    case 35:
                        return com.tplink.tpm5.component.more.lan.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 36:
                        return new DmzSettingViewModel(this.f60563c.f60473a, (x5.a) this.f60563c.P.get());
                    case 37:
                        return com.tplink.tpm5.component.more.dmz.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 38:
                        return new DpiQosAppViewModel(this.f60563c.f60473a, (k6.a) this.f60563c.R.get());
                    case 39:
                        return com.tplink.tpm5.component.network.dpiqos.di.a.c(dagger.hilt.android.internal.modules.e.c(this.f60561a.f60433a), (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 40:
                        return new DpiQosCreateViewModel(this.f60563c.f60473a, (k6.a) this.f60563c.R.get(), (q4.b) this.f60563c.T.get());
                    case 41:
                        return com.tplink.tpm5.component.network.client.di.b.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 42:
                        return new DpiQosModifyViewModel(this.f60563c.f60473a, (k6.a) this.f60563c.R.get());
                    case 43:
                        return new DpiQosViewModel(this.f60563c.f60473a, (k6.a) this.f60563c.R.get(), (q4.b) this.f60563c.T.get());
                    case 44:
                        return new EcoModeGeneralCardViewModel(this.f60563c.f60473a, (s4.a) this.f60563c.X.get());
                    case 45:
                        return com.tplink.tpm5.component.more.ecomode.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 46:
                        return new EcoModeGeneralViewModel(this.f60563c.f60473a, (s4.a) this.f60563c.X.get());
                    case 47:
                        return new EcoModeViewModel(this.f60563c.f60473a, (r4.a) this.f60563c.f60474a0.get());
                    case 48:
                        return com.tplink.tpm5.component.more.ecomode.di.b.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 49:
                        return new EcoTimeSyncViewModel(this.f60563c.f60473a);
                    case 50:
                        return new FirewallViewModel(this.f60563c.f60473a, (i4.a) this.f60563c.f60486d0.get());
                    case 51:
                        return com.tplink.tpm5.component.more.firewall.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 52:
                        return new HomecareAviraReportSettingViewModel(this.f60563c.f60473a, (com.tplink.apps.data.report.repository.k) this.f60563c.f60494f0.get());
                    case 53:
                        return com.tplink.tpm5.component.more.report.avira.di.a.c(dagger.hilt.android.internal.modules.e.c(this.f60561a.f60433a), (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get(), (ae.g) this.f60563c.f60537s.get());
                    case 54:
                        return new HomecareAviraReportViewModel(this.f60563c.f60473a, (com.tplink.apps.data.report.repository.k) this.f60563c.f60494f0.get(), (q4.a) this.f60563c.f60528p.get());
                    case 55:
                        return new IPTVMultiWanParamViewModel(this.f60563c.f60473a);
                    case 56:
                        return new IPTVMultiWanProfileViewModel(this.f60563c.f60473a, (u4.a) this.f60563c.f60510j0.get());
                    case 57:
                        return com.tplink.tpm5.component.more.wan.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 58:
                        return new IPTVMultiWanViewModel(this.f60563c.f60473a, (o5.a) this.f60563c.f60517l0.get(), (u4.a) this.f60563c.f60510j0.get());
                    case 59:
                        return com.tplink.tpm5.component.more.wan.di.b.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 60:
                        return new IPTVViewModel(this.f60563c.f60473a, (o5.a) this.f60563c.f60517l0.get());
                    case 61:
                        return new InternetIPv4HomeViewModel(this.f60563c.f60473a, (v4.a) this.f60563c.f60526o0.get());
                    case 62:
                        return com.tplink.tpm5.component.more.wan.di.c.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 63:
                        return new InternetIPv6HomeViewModel(this.f60563c.f60473a, (v4.a) this.f60563c.f60526o0.get());
                    case 64:
                        return new InternetMultiWanConnectionViewModel(this.f60563c.f60473a, (u4.a) this.f60563c.f60535r0.get());
                    case 65:
                        return com.tplink.tpm5.component.more.wan.di.d.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 66:
                        return new InternetProfileListViewModel(this.f60563c.f60473a, (u4.a) this.f60563c.f60535r0.get());
                    case 67:
                        return new IoTDeviceCommunicationViewModel(this.f60563c.f60473a, (c0) this.f60563c.f60544u0.get(), (k5.b) this.f60563c.I.get());
                    case 68:
                        return com.tplink.tpm5.component.smart.di.c.c(dagger.hilt.android.internal.modules.e.c(this.f60561a.f60433a), (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 69:
                        return new IoTDeviceConnectViewModel(this.f60563c.f60473a, (c0) this.f60563c.f60544u0.get(), (k5.b) this.f60563c.I.get());
                    case 70:
                        return new IoTDeviceFoundViewModel(this.f60563c.f60473a, (k5.b) this.f60563c.I.get(), (k5.a) this.f60563c.K.get(), (k5.c) this.f60563c.J.get());
                    case 71:
                        return new IoTDeviceInstallGuideViewModel(this.f60563c.f60473a);
                    case 72:
                        return new IoTDeviceNewFirmwareAddViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get());
                    case 73:
                        return new IoTDeviceNewFirmwareSearchViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get());
                    case 74:
                        return new IoTDeviceOnboardingSuccessViewModel(this.f60563c.f60473a, (k5.b) this.f60563c.I.get(), (com.tplink.apps.data.tss.repository.h) this.f60563c.B0.get());
                    case 75:
                        return com.tplink.tpm5.component.smart.tss.di.c.c();
                    case 76:
                        return new IoTDeviceQsViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.c) this.f60563c.J.get());
                    case 77:
                        return new IoTDeviceSearchViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get());
                    case 78:
                        return new IoTDeviceTssAddViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get(), (com.tplink.apps.data.tss.repository.h) this.f60563c.B0.get(), (com.tplink.apps.data.tss.repository.c) this.f60563c.F0.get(), (com.tplink.apps.data.tss.repository.f) this.f60563c.G0.get());
                    case 79:
                        return com.tplink.tpm5.component.smart.tss.di.a.c();
                    case 80:
                        return com.tplink.tpm5.component.smart.tss.di.b.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 81:
                        return new IoTDeviceTypeViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get(), (c0) this.f60563c.f60544u0.get());
                    case 82:
                        return new IoTDeviceWifiScanViewModel(this.f60563c.f60473a, (c0) this.f60563c.f60544u0.get());
                    case 83:
                        return new IoTMatterBleConnectViewModel(this.f60563c.f60473a, (com.tplink.apps.data.iot.onboarding.repository.d0) this.f60563c.L0.get());
                    case 84:
                        return com.tplink.tpm5.component.smart.di.e.c(dagger.hilt.android.internal.modules.e.c(this.f60561a.f60433a), (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get(), (ae.j) this.f60563c.K0.get());
                    case 85:
                        return com.tplink.tpm5.component.smart.di.a.c();
                    case 86:
                        return new IoTMatterDeviceAddViewModel(this.f60563c.f60473a, (com.tplink.apps.data.iot.onboarding.repository.d0) this.f60563c.L0.get());
                    case 87:
                        return new IoTOnboardingFlowBaseViewModel(this.f60563c.f60473a);
                    case 88:
                        return new IoTProductBrandSelectViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get(), (c0) this.f60563c.f60544u0.get(), (com.tplink.apps.data.iot.onboarding.repository.d0) this.f60563c.L0.get());
                    case 89:
                        return new IoTTPLinkDeviceCategoryViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get(), (com.tplink.apps.data.tss.repository.h) this.f60563c.B0.get(), (com.tplink.apps.data.tss.repository.c) this.f60563c.F0.get());
                    case 90:
                        return new IotWhiteListAddViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get(), (c0) this.f60563c.f60544u0.get());
                    case 91:
                        return new IpMacBindingViewModel(this.f60563c.f60473a, (z5.a) this.f60563c.S0.get());
                    case 92:
                        return com.tplink.tpm5.component.more.nat.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 93:
                        return new LanIpViewModel(this.f60563c.f60473a, (q5.a) this.f60563c.U0.get());
                    case 94:
                        return com.tplink.tpm5.component.more.lan.di.b.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 95:
                        return new LanSettingsViewModel(this.f60563c.f60473a, (q5.a) this.f60563c.U0.get());
                    case 96:
                        return new LedControlViewModel(this.f60563c.f60473a, (j4.a) this.f60563c.X0.get());
                    case 97:
                        return com.tplink.tpm5.component.more.led.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 98:
                        return new MacAddressLookupViewModel(this.f60563c.f60473a, (com.tplink.apps.data.security.norton.repository.b) this.f60563c.Z0.get());
                    case 99:
                        return com.tplink.tpm5.component.antivirus.norton.di.b.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    default:
                        throw new AssertionError(this.f60564d);
                }
            }

            private T b() {
                switch (this.f60564d) {
                    case 100:
                        return new MatterPayloadViewModel(this.f60563c.f60473a, (com.tplink.apps.data.iot.onboarding.repository.d0) this.f60563c.L0.get());
                    case 101:
                        return new MountGuideViewModel(this.f60563c.f60473a, (k4.a) this.f60563c.f60483c1.get());
                    case 102:
                        return com.tplink.tpm5.component.more.mounting.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 103:
                        return new NatViewModel(this.f60563c.f60473a, (c6.a) this.f60563c.f60491e1.get());
                    case 104:
                        return com.tplink.tpm5.component.more.nat.di.b.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 105:
                        return new NortonSecurityViewModel(this.f60563c.f60473a, (com.tplink.apps.data.security.norton.repository.c) this.f60563c.f60499g1.get());
                    case 106:
                        return com.tplink.tpm5.component.antivirus.norton.di.a.c(dagger.hilt.android.internal.modules.e.c(this.f60561a.f60433a), (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 107:
                        return new NortonTabViewModel(this.f60563c.f60473a, (com.tplink.apps.data.security.norton.repository.c) this.f60563c.f60499g1.get());
                    case 108:
                        return new OnTheGoProfileDetailViewModel(this.f60563c.f60473a, (com.tplink.apps.data.parentalcontrols.athome.repository.g0) this.f60563c.A.get(), (q4.d) this.f60563c.B.get(), (v0) this.f60563c.f60511j1.get());
                    case 109:
                        return com.tplink.tpm5.component.parentalcontrol.avira.e.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 110:
                        return new OnTheGoProfileInsightsViewModel(this.f60563c.f60473a, (com.tplink.apps.data.parentalcontrols.athome.repository.f0) this.f60563c.D.get(), (q4.d) this.f60563c.B.get(), (v0) this.f60563c.f60511j1.get());
                    case 111:
                        return new OnTheGoProfileViewModel(this.f60563c.f60473a, (v0) this.f60563c.f60511j1.get());
                    case 112:
                        return new OperationModeViewModel(this.f60563c.f60473a, (m4.a) this.f60563c.f60524n1.get());
                    case 113:
                        return com.tplink.tpm5.component.more.workingmode.di.a.c(this.f60563c.f60477b, (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 114:
                        return new PairingCodeViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get());
                    case 115:
                        return new ParentControlAviraScaffoldViewModel(this.f60563c.f60473a, (i6.a) this.f60563c.f60533q1.get(), (com.tplink.apps.data.parentalcontrols.athome.repository.g0) this.f60563c.A.get(), (v0) this.f60563c.f60511j1.get(), (q4.d) this.f60563c.B.get());
                    case 116:
                        return com.tplink.tpm5.component.parentalcontrol.avira.c.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 117:
                        return new ParentControlFamilyTimeViewModel(this.f60563c.f60473a, (com.tplink.apps.data.parentalcontrols.athome.repository.a) this.f60563c.f60539s1.get(), (q4.d) this.f60563c.B.get());
                    case 118:
                        return com.tplink.tpm5.component.parentalcontrol.avira.d.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 119:
                        return new ParentControlProfileUpdateViewModel(this.f60563c.f60473a, (com.tplink.apps.data.parentalcontrols.athome.repository.f0) this.f60563c.D.get(), (q4.d) this.f60563c.B.get());
                    case 120:
                        return new PortCheckerViewModel(this.f60563c.f60473a, (com.tplink.apps.data.security.norton.repository.d) this.f60563c.f60548v1.get(), (q4.a) this.f60563c.f60528p.get());
                    case 121:
                        return com.tplink.tpm5.component.antivirus.norton.di.c.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 122:
                        return new PortForwardingEditViewModel(this.f60563c.f60473a, (a6.a) this.f60563c.f60554x1.get());
                    case 123:
                        return com.tplink.tpm5.component.more.portforwarding.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 124:
                        return new PortForwardingViewModel(this.f60563c.f60473a, (a6.a) this.f60563c.f60554x1.get());
                    case 125:
                        return new PortTriggeringEditViewModel(this.f60563c.f60473a, (b6.a) this.f60563c.A1.get());
                    case 126:
                        return com.tplink.tpm5.component.more.nat.di.c.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 127:
                        return new PortTriggeringViewModel(this.f60563c.f60473a, (b6.a) this.f60563c.A1.get());
                    case 128:
                        return new PowerPeriodViewModel(this.f60563c.f60473a);
                    case 129:
                        return new PublicIpLookupViewModel(this.f60563c.f60473a, (com.tplink.apps.data.security.norton.repository.g) this.f60563c.E1.get());
                    case 130:
                        return com.tplink.tpm5.component.antivirus.norton.di.d.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 131:
                        return new RebootScheduleViewModel(this.f60563c.f60473a, (o4.a) this.f60563c.G1.get());
                    case WKSRecord.Service.CISCO_SYS /*132*/:
                        return com.tplink.tpm5.component.more.rebootschedule.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case WKSRecord.Service.STATSRV /*133*/:
                        return new SetupHueDeviceViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get());
                    case WKSRecord.Service.INGRES_NET /*134*/:
                        return new SmartActionViewModel(this.f60563c.f60473a, (k5.b) this.f60563c.I.get(), (k5.a) this.f60563c.K.get(), (p6.a) this.f60563c.J1.get());
                    case WKSRecord.Service.LOC_SRV /*135*/:
                        return com.tplink.tpm5.component.smart.di.b.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case WKSRecord.Service.PROFILE /*136*/:
                        return new SmartAutomationViewModel(this.f60563c.f60473a, (p6.a) this.f60563c.J1.get(), (k5.b) this.f60563c.I.get());
                    case WKSRecord.Service.NETBIOS_NS /*137*/:
                        return new SmartClientLinkPriorityViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get());
                    case WKSRecord.Service.NETBIOS_DGM /*138*/:
                        return new SmartClientListCardViewModel(this.f60563c.f60473a, (k5.b) this.f60563c.I.get(), (k5.a) this.f60563c.K.get(), (p6.b) this.f60563c.N1.get(), (k5.c) this.f60563c.J.get(), (p6.a) this.f60563c.J1.get());
                    case WKSRecord.Service.NETBIOS_SSN /*139*/:
                        return com.tplink.tpm5.component.smart.di.g.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 140:
                        return new SmartClientListViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.c) this.f60563c.J.get(), (p6.a) this.f60563c.J1.get(), (k5.b) this.f60563c.I.get());
                    case WKSRecord.Service.EMFIS_CNTL /*141*/:
                        return new SmartClientScheduleViewModel(this.f60563c.f60473a, (p6.a) this.f60563c.J1.get(), (k5.b) this.f60563c.I.get());
                    case WKSRecord.Service.BL_IDM /*142*/:
                        return new SmartClientViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get(), (k5.c) this.f60563c.J.get(), (p6.a) this.f60563c.J1.get());
                    case 143:
                        return new com.tplink.apps.feature.smart.smartaction.base.viewmodel.SmartClientViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get());
                    case 144:
                        return new SmartScaffoldViewModel(this.f60563c.f60473a, (k5.a) this.f60563c.K.get(), (p6.b) this.f60563c.N1.get(), (p6.a) this.f60563c.J1.get(), (k5.b) this.f60563c.I.get());
                    case 145:
                        return new SmartShortcutMainViewModel(this.f60563c.f60473a, (p6.b) this.f60563c.N1.get(), (k5.a) this.f60563c.K.get(), (k5.b) this.f60563c.I.get());
                    case 146:
                        return new SmartShortcutViewModel(this.f60563c.f60473a, (p6.b) this.f60563c.N1.get(), (k5.b) this.f60563c.I.get());
                    case 147:
                        return new SmartTriggerViewModel(this.f60563c.f60473a, (k5.b) this.f60563c.I.get(), (k5.a) this.f60563c.K.get(), (p6.a) this.f60563c.J1.get());
                    case 148:
                        return new TelephonyViewModel(this.f60563c.f60473a, (t6.a) this.f60563c.X1.get());
                    case 149:
                        return com.tplink.tpm5.component.more.wan.di.j.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 150:
                        return new TrafficUsageClientViewModel(this.f60563c.f60473a, (w6.a) this.f60563c.Z1.get());
                    case 151:
                        return com.tplink.tpm5.component.more.trafficusage.di.a.c(dagger.hilt.android.internal.modules.e.c(this.f60561a.f60433a), (com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 152:
                        return new TrafficUsageDetailViewModel(this.f60563c.f60473a, (w6.a) this.f60563c.Z1.get());
                    case 153:
                        return new TrafficUsageViewModel(this.f60563c.f60473a, (w6.a) this.f60563c.Z1.get());
                    case 154:
                        return new TssCloudDeviceViewModel(this.f60563c.f60473a, (com.tplink.apps.data.tss.repository.c) this.f60563c.F0.get(), (com.tplink.apps.data.tss.repository.h) this.f60563c.B0.get());
                    case 155:
                        return new TssLocalDeviceViewModel(this.f60563c.f60473a, (com.tplink.apps.data.tss.repository.f) this.f60563c.G0.get(), (com.tplink.apps.data.tss.repository.h) this.f60563c.B0.get());
                    case 156:
                        return new UPnPViewModel(this.f60563c.f60473a, (e6.a) this.f60563c.f60496f2.get());
                    case 157:
                        return com.tplink.tpm5.component.more.upnp.di.a.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 158:
                        return new VoIPProfileListViewModel(this.f60563c.f60473a, (z6.a) this.f60563c.f60504h2.get(), (u4.a) this.f60563c.f60508i2.get());
                    case 159:
                        return com.tplink.tpm5.component.more.wan.di.i.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    case 160:
                        return com.tplink.tpm5.component.more.wan.di.h.c((com.tplink.libtpnetwork.mesh.context.c) this.f60563c.f60501h.get());
                    default:
                        throw new AssertionError(this.f60564d);
                }
            }

            public T get() {
                int i10 = this.f60564d / 100;
                if (i10 == 0) {
                    return a();
                }
                if (i10 == 1) {
                    return b();
                }
                throw new AssertionError(this.f60564d);
            }
        }

        private o(k kVar, e eVar, OperationModeModule operationModeModule, androidx.lifecycle.m0 m0Var, dagger.hilt.android.e eVar2) {
            this.f60489e = this;
            this.f60481c = kVar;
            this.f60485d = eVar;
            this.f60473a = m0Var;
            this.f60477b = operationModeModule;
            m0(operationModeModule, m0Var, eVar2);
            n0(operationModeModule, m0Var, eVar2);
        }

        private void m0(OperationModeModule operationModeModule, androidx.lifecycle.m0 m0Var, dagger.hilt.android.e eVar) {
            this.f60493f = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 1));
            this.f60497g = new a(this.f60481c, this.f60485d, this.f60489e, 0);
            this.f60501h = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 4));
            this.f60505i = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 3));
            this.f60509j = new a(this.f60481c, this.f60485d, this.f60489e, 2);
            this.f60513k = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 6));
            this.f60516l = new a(this.f60481c, this.f60485d, this.f60489e, 5);
            this.f60519m = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 8));
            this.f60522n = new a(this.f60481c, this.f60485d, this.f60489e, 7);
            this.f60525o = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 10));
            this.f60528p = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 11));
            this.f60531q = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 12));
            this.f60534r = new a(this.f60481c, this.f60485d, this.f60489e, 9);
            this.f60537s = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 15));
            this.f60540t = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 14));
            this.f60543u = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 16));
            this.f60546v = new a(this.f60481c, this.f60485d, this.f60489e, 13);
            this.f60549w = new a(this.f60481c, this.f60485d, this.f60489e, 17);
            this.f60552x = new a(this.f60481c, this.f60485d, this.f60489e, 18);
            this.f60555y = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 21));
            this.f60558z = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 22));
            this.A = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 20));
            this.B = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 23));
            this.C = new a(this.f60481c, this.f60485d, this.f60489e, 19);
            this.D = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 25));
            this.E = new a(this.f60481c, this.f60485d, this.f60489e, 24);
            this.F = new a(this.f60481c, this.f60485d, this.f60489e, 26);
            this.G = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 28));
            this.H = new a(this.f60481c, this.f60485d, this.f60489e, 27);
            this.I = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 30));
            this.J = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 31));
            this.K = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 32));
            this.L = new a(this.f60481c, this.f60485d, this.f60489e, 29);
            this.M = new a(this.f60481c, this.f60485d, this.f60489e, 33);
            this.N = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 35));
            this.O = new a(this.f60481c, this.f60485d, this.f60489e, 34);
            this.P = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 37));
            this.Q = new a(this.f60481c, this.f60485d, this.f60489e, 36);
            this.R = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 39));
            this.S = new a(this.f60481c, this.f60485d, this.f60489e, 38);
            this.T = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 41));
            this.U = new a(this.f60481c, this.f60485d, this.f60489e, 40);
            this.V = new a(this.f60481c, this.f60485d, this.f60489e, 42);
            this.W = new a(this.f60481c, this.f60485d, this.f60489e, 43);
            this.X = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 45));
            this.Y = new a(this.f60481c, this.f60485d, this.f60489e, 44);
            this.Z = new a(this.f60481c, this.f60485d, this.f60489e, 46);
            this.f60474a0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 48));
            this.f60478b0 = new a(this.f60481c, this.f60485d, this.f60489e, 47);
            this.f60482c0 = new a(this.f60481c, this.f60485d, this.f60489e, 49);
            this.f60486d0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 51));
            this.f60490e0 = new a(this.f60481c, this.f60485d, this.f60489e, 50);
            this.f60494f0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 53));
            this.f60498g0 = new a(this.f60481c, this.f60485d, this.f60489e, 52);
            this.f60502h0 = new a(this.f60481c, this.f60485d, this.f60489e, 54);
            this.f60506i0 = new a(this.f60481c, this.f60485d, this.f60489e, 55);
            this.f60510j0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 57));
            this.f60514k0 = new a(this.f60481c, this.f60485d, this.f60489e, 56);
            this.f60517l0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 59));
            this.f60520m0 = new a(this.f60481c, this.f60485d, this.f60489e, 58);
            this.f60523n0 = new a(this.f60481c, this.f60485d, this.f60489e, 60);
            this.f60526o0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 62));
            this.f60529p0 = new a(this.f60481c, this.f60485d, this.f60489e, 61);
            this.f60532q0 = new a(this.f60481c, this.f60485d, this.f60489e, 63);
            this.f60535r0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 65));
            this.f60538s0 = new a(this.f60481c, this.f60485d, this.f60489e, 64);
            this.f60541t0 = new a(this.f60481c, this.f60485d, this.f60489e, 66);
            this.f60544u0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 68));
            this.f60547v0 = new a(this.f60481c, this.f60485d, this.f60489e, 67);
            this.f60550w0 = new a(this.f60481c, this.f60485d, this.f60489e, 69);
            this.f60553x0 = new a(this.f60481c, this.f60485d, this.f60489e, 70);
            this.f60556y0 = new a(this.f60481c, this.f60485d, this.f60489e, 71);
            this.f60559z0 = new a(this.f60481c, this.f60485d, this.f60489e, 72);
            this.A0 = new a(this.f60481c, this.f60485d, this.f60489e, 73);
            this.B0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 75));
            this.C0 = new a(this.f60481c, this.f60485d, this.f60489e, 74);
            this.D0 = new a(this.f60481c, this.f60485d, this.f60489e, 76);
            this.E0 = new a(this.f60481c, this.f60485d, this.f60489e, 77);
            this.F0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 79));
            this.G0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 80));
            this.H0 = new a(this.f60481c, this.f60485d, this.f60489e, 78);
            this.I0 = new a(this.f60481c, this.f60485d, this.f60489e, 81);
            this.J0 = new a(this.f60481c, this.f60485d, this.f60489e, 82);
            this.K0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 85));
            this.L0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 84));
            this.M0 = new a(this.f60481c, this.f60485d, this.f60489e, 83);
            this.N0 = new a(this.f60481c, this.f60485d, this.f60489e, 86);
            this.O0 = new a(this.f60481c, this.f60485d, this.f60489e, 87);
            this.P0 = new a(this.f60481c, this.f60485d, this.f60489e, 88);
            this.Q0 = new a(this.f60481c, this.f60485d, this.f60489e, 89);
            this.R0 = new a(this.f60481c, this.f60485d, this.f60489e, 90);
            this.S0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 92));
            this.T0 = new a(this.f60481c, this.f60485d, this.f60489e, 91);
            this.U0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 94));
            this.V0 = new a(this.f60481c, this.f60485d, this.f60489e, 93);
            this.W0 = new a(this.f60481c, this.f60485d, this.f60489e, 95);
            this.X0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 97));
            this.Y0 = new a(this.f60481c, this.f60485d, this.f60489e, 96);
            this.Z0 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 99));
            this.f60475a1 = new a(this.f60481c, this.f60485d, this.f60489e, 98);
        }

        private void n0(OperationModeModule operationModeModule, androidx.lifecycle.m0 m0Var, dagger.hilt.android.e eVar) {
            this.f60479b1 = new a(this.f60481c, this.f60485d, this.f60489e, 100);
            this.f60483c1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 102));
            this.f60487d1 = new a(this.f60481c, this.f60485d, this.f60489e, 101);
            this.f60491e1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 104));
            this.f60495f1 = new a(this.f60481c, this.f60485d, this.f60489e, 103);
            this.f60499g1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 106));
            this.f60503h1 = new a(this.f60481c, this.f60485d, this.f60489e, 105);
            this.f60507i1 = new a(this.f60481c, this.f60485d, this.f60489e, 107);
            this.f60511j1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 109));
            this.f60515k1 = new a(this.f60481c, this.f60485d, this.f60489e, 108);
            this.f60518l1 = new a(this.f60481c, this.f60485d, this.f60489e, 110);
            this.f60521m1 = new a(this.f60481c, this.f60485d, this.f60489e, 111);
            this.f60524n1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 113));
            this.f60527o1 = new a(this.f60481c, this.f60485d, this.f60489e, 112);
            this.f60530p1 = new a(this.f60481c, this.f60485d, this.f60489e, 114);
            this.f60533q1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 116));
            this.f60536r1 = new a(this.f60481c, this.f60485d, this.f60489e, 115);
            this.f60539s1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 118));
            this.f60542t1 = new a(this.f60481c, this.f60485d, this.f60489e, 117);
            this.f60545u1 = new a(this.f60481c, this.f60485d, this.f60489e, 119);
            this.f60548v1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 121));
            this.f60551w1 = new a(this.f60481c, this.f60485d, this.f60489e, 120);
            this.f60554x1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 123));
            this.f60557y1 = new a(this.f60481c, this.f60485d, this.f60489e, 122);
            this.f60560z1 = new a(this.f60481c, this.f60485d, this.f60489e, 124);
            this.A1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 126));
            this.B1 = new a(this.f60481c, this.f60485d, this.f60489e, 125);
            this.C1 = new a(this.f60481c, this.f60485d, this.f60489e, 127);
            this.D1 = new a(this.f60481c, this.f60485d, this.f60489e, 128);
            this.E1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 130));
            this.F1 = new a(this.f60481c, this.f60485d, this.f60489e, 129);
            this.G1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.CISCO_SYS));
            this.H1 = new a(this.f60481c, this.f60485d, this.f60489e, 131);
            this.I1 = new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.STATSRV);
            this.J1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.LOC_SRV));
            this.K1 = new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.INGRES_NET);
            this.L1 = new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.PROFILE);
            this.M1 = new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.NETBIOS_NS);
            this.N1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.NETBIOS_SSN));
            this.O1 = new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.NETBIOS_DGM);
            this.P1 = new a(this.f60481c, this.f60485d, this.f60489e, 140);
            this.Q1 = new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.EMFIS_CNTL);
            this.R1 = new a(this.f60481c, this.f60485d, this.f60489e, WKSRecord.Service.BL_IDM);
            this.S1 = new a(this.f60481c, this.f60485d, this.f60489e, 143);
            this.T1 = new a(this.f60481c, this.f60485d, this.f60489e, 144);
            this.U1 = new a(this.f60481c, this.f60485d, this.f60489e, 145);
            this.V1 = new a(this.f60481c, this.f60485d, this.f60489e, 146);
            this.W1 = new a(this.f60481c, this.f60485d, this.f60489e, 147);
            this.X1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 149));
            this.Y1 = new a(this.f60481c, this.f60485d, this.f60489e, 148);
            this.Z1 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 151));
            this.f60476a2 = new a(this.f60481c, this.f60485d, this.f60489e, 150);
            this.f60480b2 = new a(this.f60481c, this.f60485d, this.f60489e, 152);
            this.f60484c2 = new a(this.f60481c, this.f60485d, this.f60489e, 153);
            this.f60488d2 = new a(this.f60481c, this.f60485d, this.f60489e, 154);
            this.f60492e2 = new a(this.f60481c, this.f60485d, this.f60489e, 155);
            this.f60496f2 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 157));
            this.f60500g2 = new a(this.f60481c, this.f60485d, this.f60489e, 156);
            this.f60504h2 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 159));
            this.f60508i2 = dagger.internal.d.b(new a(this.f60481c, this.f60485d, this.f60489e, 160));
            this.f60512j2 = new a(this.f60481c, this.f60485d, this.f60489e, 158);
        }

        public Map<String, sl.a<u0>> a() {
            return dagger.internal.g.b(100).c("com.tplink.apps.feature.account.accessibility.viewmodel.AccessibilitySettingsViewModel", this.f60497g).c("com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel", this.f60509j).c("com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel", this.f60516l).c("com.tplink.apps.feature.nat.alg.viewmodel.AlgViewModel", this.f60522n).c("com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusAllowListViewModel", this.f60534r).c("com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusScanScaffoldViewModel", this.f60546v).c("com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityDetailViewModel", this.f60549w).c("com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel", this.f60552x).c("com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel", this.C).c("com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel", this.E).c("com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileViewModel", this.F).c("com.tplink.apps.feature.subscription.viewmodel.BillingViewModel", this.H).c("com.tplink.apps.feature.smart.management.space.viewmodel.ClientSpaceVewModel", this.L).c("com.tplink.apps.feature.smart.onboarding.viewmodel.ClientSpaceVewModel", this.M).c("com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel", this.O).c("com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel", this.Q).c("com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel", this.S).c("com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel", this.U).c("com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel", this.V).c("com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel", this.W).c("com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralCardViewModel", this.Y).c("com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel", this.Z).c("com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel", this.f60478b0).c("com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel", this.f60482c0).c("com.tplink.apps.feature.advanced.more.firewall.viewmodel.FirewallViewModel", this.f60490e0).c("com.tplink.apps.feature.report.viewmodel.HomecareAviraReportSettingViewModel", this.f60498g0).c("com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel", this.f60502h0).c("com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanParamViewModel", this.f60506i0).c("com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanProfileViewModel", this.f60514k0).c("com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel", this.f60520m0).c("com.tplink.apps.feature.iptv.wan.viewmodel.IPTVViewModel", this.f60523n0).c("com.tplink.apps.feature.internet.wan.viewmodel.InternetIPv4HomeViewModel", this.f60529p0).c("com.tplink.apps.feature.internet.wan.viewmodel.InternetIPv6HomeViewModel", this.f60532q0).c("com.tplink.apps.feature.internet.multiwan.viewmodel.InternetMultiWanConnectionViewModel", this.f60538s0).c("com.tplink.apps.feature.internet.multiwan.viewmodel.InternetProfileListViewModel", this.f60541t0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceCommunicationViewModel", this.f60547v0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceConnectViewModel", this.f60550w0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceFoundViewModel", this.f60553x0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceInstallGuideViewModel", this.f60556y0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceNewFirmwareAddViewModel", this.f60559z0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceNewFirmwareSearchViewModel", this.A0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceOnboardingSuccessViewModel", this.C0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceQsViewModel", this.D0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceSearchViewModel", this.E0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceTssAddViewModel", this.H0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTDeviceTypeViewModel", this.I0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceWifiScanViewModel", this.J0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterBleConnectViewModel", this.M0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterDeviceAddViewModel", this.N0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel", this.O0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTProductBrandSelectViewModel", this.P0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTTPLinkDeviceCategoryViewModel", this.Q0).c("com.tplink.apps.feature.smart.onboarding.viewmodel.IotWhiteListAddViewModel", this.R0).c("com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel", this.T0).c("com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel", this.V0).c("com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel", this.W0).c("com.tplink.apps.feature.advanced.more.led.viewmodel.LedControlViewModel", this.Y0).c("com.tplink.apps.feature.security.norton.viewmodel.MacAddressLookupViewModel", this.f60475a1).c("com.tplink.apps.feature.smart.onboarding.viewmodel.matter.MatterPayloadViewModel", this.f60479b1).c("com.tplink.apps.feature.advanced.more.mountingguide.viewModel.MountGuideViewModel", this.f60487d1).c("com.tplink.apps.feature.nat.scaffold.viewmodel.NatViewModel", this.f60495f1).c("com.tplink.apps.feature.security.norton.viewmodel.NortonSecurityViewModel", this.f60503h1).c("com.tplink.apps.feature.security.norton.viewmodel.NortonTabViewModel", this.f60507i1).c("com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel", this.f60515k1).c("com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileInsightsViewModel", this.f60518l1).c("com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileViewModel", this.f60521m1).c("com.tplink.apps.feature.advanced.more.operationmode.viewmodel.OperationModeViewModel", this.f60527o1).c("com.tplink.apps.feature.smart.management.client.viewmodel.PairingCodeViewModel", this.f60530p1).c("com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel.ParentControlAviraScaffoldViewModel", this.f60536r1).c("com.tplink.apps.feature.parentalcontrols.athome.viewmodel.ParentControlFamilyTimeViewModel", this.f60542t1).c("com.tplink.apps.feature.parentalcontrols.athome.viewmodel.ParentControlProfileUpdateViewModel", this.f60545u1).c("com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel", this.f60551w1).c("com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel", this.f60557y1).c("com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingViewModel", this.f60560z1).c("com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel", this.B1).c("com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringViewModel", this.C1).c("com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel", this.D1).c("com.tplink.apps.feature.security.norton.viewmodel.PublicIpLookupViewModel", this.F1).c("com.tplink.apps.feature.advanced.more.rebootschedule.viewModel.RebootScheduleViewModel", this.H1).c("com.tplink.apps.feature.smart.onboarding.viewmodel.SetupHueDeviceViewModel", this.I1).c("com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel", this.K1).c("com.tplink.apps.feature.smart.smartaction.automation.viewmodel.SmartAutomationViewModel", this.L1).c("com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientLinkPriorityViewModel", this.M1).c("com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartClientListCardViewModel", this.O1).c("com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartClientListViewModel", this.P1).c("com.tplink.apps.feature.smart.smartaction.schedule.viewmodel.SmartClientScheduleViewModel", this.Q1).c("com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel", this.R1).c("com.tplink.apps.feature.smart.smartaction.base.viewmodel.SmartClientViewModel", this.S1).c("com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartScaffoldViewModel", this.T1).c("com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartShortcutMainViewModel", this.U1).c("com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel.SmartShortcutViewModel", this.V1).c("com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.SmartTriggerViewModel", this.W1).c("com.tplink.apps.feature.telephony.scaffold.viewmodel.TelephonyViewModel", this.Y1).c("com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel", this.f60476a2).c("com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel", this.f60480b2).c("com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageViewModel", this.f60484c2).c("com.tplink.apps.feature.tss.viewmodel.TssCloudDeviceViewModel", this.f60488d2).c("com.tplink.apps.feature.tss.viewmodel.TssLocalDeviceViewModel", this.f60492e2).c("com.tplink.apps.feature.nat.upnp.viewmodel.UPnPViewModel", this.f60500g2).c("com.tplink.apps.feature.voip.viewmodel.VoIPProfileListViewModel", this.f60512j2).a();
        }
    }

    private static final class p implements g.n.a {

        /* renamed from: a  reason: collision with root package name */
        private final k f60565a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60566b;

        /* renamed from: c  reason: collision with root package name */
        private final C0472c f60567c;

        /* renamed from: d  reason: collision with root package name */
        private final h f60568d;

        /* renamed from: e  reason: collision with root package name */
        private View f60569e;

        private p(k kVar, e eVar, C0472c cVar, h hVar) {
            this.f60565a = kVar;
            this.f60566b = eVar;
            this.f60567c = cVar;
            this.f60568d = hVar;
        }

        /* renamed from: b */
        public g.n c() {
            dagger.internal.j.a(this.f60569e, View.class);
            return new q(this.f60565a, this.f60566b, this.f60567c, this.f60568d, this.f60569e);
        }

        /* renamed from: d */
        public p a(View view) {
            this.f60569e = (View) dagger.internal.j.b(view);
            return this;
        }
    }

    private static final class q extends g.n {

        /* renamed from: a  reason: collision with root package name */
        private final k f60570a;

        /* renamed from: b  reason: collision with root package name */
        private final e f60571b;

        /* renamed from: c  reason: collision with root package name */
        private final C0472c f60572c;

        /* renamed from: d  reason: collision with root package name */
        private final h f60573d;

        /* renamed from: e  reason: collision with root package name */
        private final q f60574e;

        private q(k kVar, e eVar, C0472c cVar, h hVar, View view) {
            this.f60574e = this;
            this.f60570a = kVar;
            this.f60571b = eVar;
            this.f60572c = cVar;
            this.f60573d = hVar;
        }
    }

    private c() {
    }

    public static f a() {
        return new f();
    }
}
