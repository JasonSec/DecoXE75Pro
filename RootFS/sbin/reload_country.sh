#!/bin/sh
#
#

sid=$(getfirm SPECIAL_ID)

country='US'

case $sid in
	55530000)
		uci set wifi.radio_2g.country='US'
		uci set wifi.radio_5g.country='US'
		uci set wifi.radio_5g_2.country='US'
		uci set wifi.radio_6g.country='US'
		country='US'
		;;
	45550000)
		uci set wifi.radio_2g.country='DE'
		uci set wifi.radio_5g.country='DE'
		uci set wifi.radio_5g_2.country='DE'
		uci set wifi.radio_6g.country='DE'
		country='DE'
		;;
	4A500000)
		uci set wifi.radio_2g.country='JP'
		uci set wifi.radio_5g.country='JP'
		uci set wifi.radio_5g_2.country='JP'
		uci set wifi.radio_6g.country='JP'
		country='JP'
		;;
	43410000)
		uci set wifi.radio_2g.country='CA'
		uci set wifi.radio_5g.country='CA'
		uci set wifi.radio_5g_2.country='CA'
		uci set wifi.radio_6g.country='CA'
		country='CA'
		;;
	41550000)
		uci set wifi.radio_2g.country='AU'
		uci set wifi.radio_5g.country='AU'
		uci set wifi.radio_5g_2.country='AU'
		uci set wifi.radio_6g.country='AU'
		country='AU'
		;;
	4B520000)
		uci set wifi.radio_2g.country='US'
		uci set wifi.radio_5g.country='US'
		uci set wifi.radio_5g_2.country='US'
		uci set wifi.radio_6g.country='US'
		country='KR'
		;;
	49440000)
		uci set wifi.radio_2g.country='ID'
		uci set wifi.radio_5g.country='ID'
		uci set wifi.radio_5g_2.country='ID'
		uci set wifi.radio_6g.country='ID'
		country='ID'
		;;		
	53470000)
		uci set wifi.radio_2g.country='US'
		uci set wifi.radio_5g.country='US'
		uci set wifi.radio_5g_2.country='US'
		uci set wifi.radio_6g.country='US'
		country='US'
		;;
	53450000)
		uci set wifi.radio_2g.country='DE'
		uci set wifi.radio_5g.country='DE'
		uci set wifi.radio_5g_2.country='DE'
		uci set wifi.radio_6g.country='DE'
		country='DE'
		;;
esac

uci commit

echo $country > /tmp/country
