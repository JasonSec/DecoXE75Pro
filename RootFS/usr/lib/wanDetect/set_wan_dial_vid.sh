#!/bin/sh

local wan_eth=
local wan_vid=
#TODO fix: do not use fixed num of eth
wan_eth="$(brctl show br-wan 2>&1 | grep -E "eth1" | awk '{print $NF}' | head -n 1)"
wan_vid="${wan_eth:5}"

echo "we get wan_dial_vid:$wan_vid" > /dev/console 
echo $wan_vid  > /tmp/wan_dial_vid