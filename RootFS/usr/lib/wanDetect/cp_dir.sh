#!/bin/sh

cd $2

files=$(ls $1)

dir_1=${1%/*}


if [ $3 == "0" ];then
    echo "delete ppp file" > /dev/console
    rm $dir_1/nf_athrs17_hnat_ppp_id
    rm $dir_1/nf_athrs17_hnat_ppp_peer_ip
    rm $dir_1/nf_athrs17_hnat_ppp_peer_mac
    rm $dir_1/nf_athrs17_hnat_wan_ip
    rm $dir_1/nf_athrs17_hnat_wan_mac
fi

for file in $files
do
    CON=$(cat $dir_1/$file)
    echo $CON > $file 
done

WAN_PORT=`cat nf_athrs17_hnat_wan_port`

if [ "$WAN_PORT"X == "5"X ]; then
    echo "3" > ./nf_athrs17_hnat_lan_port
else
    echo "5" > ./nf_athrs17_hnat_lan_port
fi

