#!/bin/sh
local server_id=$1
local extra=""

# try to get better performance with these procedures
board=$(uci -c /etc/profile.d/ get profile.speedtest.board)
if [ "$board" = "mt7621" ]; then
	/etc/init.d/shortcut-fe stop
	echo 1 > /proc/mt7621/lro_enable
fi

if [ -n "$server_id" ]; then
    extra="-s $server_id"
fi

cd /etc/speed-test/
if [ -e /tmp/speedtest_locally ]; then
	speed-test -p -f json > /tmp/log/speed_test.result "$extra" 2>&1
else
	speed-test --configurl=http://www.speedtest.net/api/embed/tplink/m5/config  --selection-details -p -f json $extra > /tmp/log/speed_test.result 2>&1
fi
cd - > /dev/null

# restore system configuration
if [ "$board" = "mt7621" ]; then
	echo 0 > /proc/mt7621/lro_enable
	/etc/init.d/shortcut-fe start
fi
