#!/bin/sh

add_global_reject(){

	local exist=$( iptables -w -S deco_dev_list | grep deco_dev_list)
	if [ -z "$exist" ]; then
        echo [creat] new chain deco_dev_list >/dev/console
    	iptables -w -N deco_dev_list

		iptables -w -I INPUT  -p tcp --dport 20001 -j deco_dev_list

		iptables -w -A deco_dev_list -p tcp  -j REJECT --reject-with tcp-reset
	fi
}

remove_global_reject(){

	iptables -w -D INPUT  -p tcp --dport 20001 -j deco_dev_list

	iptables -w -F deco_dev_list

	iptables -w -X deco_dev_list
}

add_client_accept(){
	local client_ip
	local found

	client_ip="$1"
	found=$(iptables -w --list-rules deco_dev_list | grep "$client_ip/" | wc -l)

	if [ "$found" -eq "0" ]; then
		echo [add] accept client:$client_ip  >/dev/console
		iptables -w -I deco_dev_list -s $client_ip -j ACCEPT
	fi
}

remove_client_accept(){

	local client_ip
	local found

	client_ip="$1"
	found=$(iptables -w --list-rules deco_dev_list | grep "$client_ip/" | wc -l)

	if [ "$found" -ne "0" ]; then

		if [ -f "/tmp/deco_dev/$client_ip" ]; then

            echo [remove] deco client:$client_ip  >/dev/console 
		    iptables -w -D deco_dev_list -s $client_ip -j ACCEPT
			rm -rf /tmp/deco_dev/$client_ip  2>/dev/null
		else

			echo [remove] app client:$client_ip  >/dev/console 
		    iptables -w -D deco_dev_list -s $client_ip -j ACCEPT
		fi
	fi	
}

# remove_app_client(){

# 	local app_ip
# 	local client_ip_list

# 	app_ip="$1"
# 	client_ip_list=$( iptables -n --list deco_dev_list | grep -e "ACCEPT.*tcp.*dpt:20001" | awk '{print $4}')

# 	for client_ip in $client_ip_list
# 	do
# 		if [ ! -f "/tmp/deco_dev/$client_ip" -a "$client_ip" != "$app_ip" ]; then			
# 			echo [remove] app client:$client_ip  >/dev/console
# 			iptables -D deco_dev_list -s $client_ip -p tcp --dport 20001 -j ACCEPT
# 		fi
# 	done
# }

remove_app_client(){

	local app_ip
	local found

	app_ip="$1"
	found=$(iptables -w --list-rules deco_dev_list | grep "$app_ip/" | wc -l)

	if [ "$found" -ne "0" ]; then
		echo [remove] app client:$app_ip  >/dev/console 
		iptables -w -D deco_dev_list -s $app_ip -j ACCEPT
	fi	
}

check_role_for_remove(){

	local client_ip="$1"
    
	if [ ! -f "/tmp/deco_dev/$client_ip" ]; then
		remove_app_client $client_ip
	fi
}

remove_deco_client(){

	local dev_file="/tmp/sync-server/mesh_dev_list  /tmp/sync-server/unbind_dev_list"
	local in_dev_list
	local client_ip_list

	client_ip_list=$(iptables -w -n --list deco_dev_list | grep "ACCEPT" | awk '{print $4}')
    
	for client_ip in $client_ip_list
	do
		in_dev_list=$(cat $dev_file | grep "\"$client_ip\"")
		if [ -f "/tmp/deco_dev/$client_ip" -a -z "$in_dev_list" ]; then
        	echo [remove] deco client:$client_ip  >/dev/console 
			iptables -w -D deco_dev_list -s $client_ip -j ACCEPT
			rm -rf /tmp/deco_dev/$client_ip  2>/dev/null
		fi
	done
}

check_state_for_remove(){

	local is_binded=$(cat /tmp/is_binded 2>/dev/null)
    
	if [ "$is_binded" -eq "1" ]; then
		remove_deco_client
	fi
}

remove_all_client_accept(){

	local client_ip_list

	client_ip_list=$(iptables -w -n --list deco_dev_list | grep "ACCEPT" | awk '{print $4}')

	for client_ip in $client_ip_list
	do
		if [ -f "/tmp/deco_dev/$client_ip" ]; then

            echo [remove] deco client:$client_ip  >/dev/console 
		    iptables -w -D deco_dev_list -s $client_ip -j ACCEPT
			rm -rf /tmp/deco_dev/$client_ip  2>/dev/null
		else

			echo [remove] app client:$client_ip  >/dev/console 
		    iptables -w -D deco_dev_list -s $client_ip -j ACCEPT
		fi
	done
}

case "$1" in
	start)       add_global_reject ;;
	stop)        remove_global_reject ;;
	add)         add_client_accept $2 ;;
	remove)      remove_client_accept $2 ;;
	remove_app)  check_role_for_remove $2 ;;
	remove_deco) check_state_for_remove ;;
	remove_all)  remove_all_client_accept ;;
	restart)     remove_global_reject; add_global_reject ;;
	*)           echo "[error] Undefined function." >/dev/console ;;
esac
