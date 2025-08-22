#!/bin/sh
#
# Copyright (c) 2015 The Linux Foundation. All rights reserved.
# Copyright (C) 2011 OpenWrt.org

. /lib/ipq806x.sh

do_load_ipq4019_board_bin()
{
    local board=$(ipq806x_board_name)
    local mtdblock=$(find_mtd_part 0:ART)

    local apdk="/tmp"
    local dft_country='US'
    local suffix='.b292'
    local country=$(getfirm COUNTRY)
    local sid=$(getfirm SPECIAL_ID)
    local model=$(getfirm MODEL)
    local hw_ver=$(getfirm HW_VER)
    local product_ver=$(getfirm HARDVERSION)
    
    local bd_filename dft_bd_filename target_board_bd_filename target_bd_filename
    local bd_filename_2g dft_bd_filename_2g target_bd_filename_2g
    local bd_filename_5g dft_bd_filename_5g target_bd_filename_5g
    local bd_filename_6g dft_bd_filename_6g target_bd_filename_6g


    if [ -z "$mtdblock" ]; then
        # read from mmc
        mtdblock=$(find_mmc_part 0:ART)
    fi

    [ -n "$mtdblock" ] || return

    # load board.bin
    case "$board" in
            ap-dk0*)
                    mkdir -p ${apdk}
                    dd if=${mtdblock} of=${apdk}/wifi0.caldata bs=32 count=377 skip=128
                    dd if=${mtdblock} of=${apdk}/wifi1.caldata bs=32 count=377 skip=640
            ;;
            ap16* | ap148*)
                    mkdir -p ${apdk}
                    dd if=${mtdblock} of=${apdk}/wifi0.caldata bs=32 count=377 skip=128
                    dd if=${mtdblock} of=${apdk}/wifi1.caldata bs=32 count=377 skip=640
                    dd if=${mtdblock} of=${apdk}/wifi2.caldata bs=32 count=377 skip=1152
            ;;
            ap-hk14 | ap-hk01-c6)
                    FILESIZE=131072
                    mkdir -p ${apdk}/IPQ8074
                    dd if=${mtdblock} of=${apdk}/IPQ8074/caldata.bin bs=1 count=$FILESIZE skip=4096
                    ln -s ${apdk}/IPQ8074/caldata.bin /lib/firmware/IPQ8074/caldata.bin

                    mkdir -p ${apdk}/qcn9000
                    dd if=${mtdblock} of=${apdk}/qcn9000/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    ln -s ${apdk}/qcn9000/caldata_1.bin /lib/firmware/qcn9000/caldata_1.bin

                    bd_filename="/lib/firmware/IPQ8074/bdwlan_""$country"".b210"
                    dft_bd_filename="/lib/firmware/IPQ8074/bdwlan_""$dft_country"".b210"
                    target_bd_filename=${apdk}"/IPQ8074/bdwlan.b210"
                    bd_filename_6g="/lib/firmware/qcn9000/bdwlan_""$country"".ba4"
                    dft_bd_filename_6g="/lib/firmware/qcn9000/bdwlan_""$dft_country"".ba4"
                    target_bd_filename_6g=${apdk}"/qcn9000/bdwlan.ba4"

                    if [ -f $bd_filename ] && [ -f $bd_filename_6g ]; then
                        cp $bd_filename $target_bd_filename
                        cp $bd_filename_6g $target_bd_filename_6g
                    elif [ -f $dft_bd_filename ] && [ -f $dft_bd_filename_6g ]; then 
                        cp $dft_bd_filename $target_bd_filename
                        cp $dft_bd_filename_6g $target_bd_filename_6g
                    fi
            ;;
            ap-hk01-*)
                    HK_BD_FILENAME=/lib/firmware/IPQ8074/bdwlan.bin
                    mkdir -p ${apdk}/IPQ8074
                    if [ -f "$HK_BD_FILENAME" ]; then
                        FILESIZE=$(stat -Lc%s "$HK_BD_FILENAME")
                    else
                        FILESIZE=131072
                    fi
                    dd if=${mtdblock} of=${apdk}/IPQ8074/caldata.bin bs=1 count=$FILESIZE skip=4096
                    [ -L /lib/firmware/IPQ8074/caldata.bin ] || \
                    ln -s ${apdk}/IPQ8074/caldata.bin /lib/firmware/IPQ8074/caldata.bin


                    bd_filename="/lib/firmware/IPQ8074/bdwlan_""$country"".bin"
                    dft_bd_filename="/lib/firmware/IPQ8074/bdwlan_""$dft_country"".bin"
                    target_bd_filename=${apdk}"/IPQ8074/bdwlan.bin"

                    if [ -f $bd_filename ]; then
                        cp $bd_filename $target_bd_filename
                    elif [ -f $dft_bd_filename ]; then 
                        cp $dft_bd_filename $target_bd_filename
                    fi
            ;;
            ap-hk10-*)
                    FILESIZE=131072
                    mkdir -p ${apdk}/IPQ8074
                    dd if=${mtdblock} of=${apdk}/IPQ8074/caldata.bin bs=1 count=$FILESIZE skip=4096
                    ln -s ${apdk}/IPQ8074/caldata.bin /lib/firmware/IPQ8074/caldata.bin

                    mkdir -p ${apdk}/qcn9000
                    dd if=${mtdblock} of=${apdk}/qcn9000/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    dd if=${mtdblock} of=${apdk}/qcn9000/caldata_2.bin bs=1 count=$FILESIZE skip=311296
                    ln -s ${apdk}/qcn9000/caldata_1.bin /lib/firmware/qcn9000/caldata_1.bin
                    ln -s ${apdk}/qcn9000/caldata_2.bin /lib/firmware/qcn9000/caldata_2.bin
	    ;;
            ap-hk* | ap-ac* | ap-oa*)
                    HK_BD_FILENAME=/lib/firmware/IPQ8074/bdwlan.bin
                    mkdir -p ${apdk}/IPQ8074

                    [ "$board" == "ap-ac01" ] && suffix='.b91'
                    [ "$board" == "ap-ac02" ] && suffix='.b92'			
                    [ "$board" == "ap-ac03" ] && suffix='.b291'			
                    [ "$board" == "ap-ac04" ] && suffix='.b292'			

                    bd_filename="/lib/firmware/IPQ8074/bdwlan_""$country""$suffix"
                    dft_bd_filename="/lib/firmware/IPQ8074/bdwlan_""$dft_country""$suffix"
                    target_board_bd_filename=${apdk}"/IPQ8074/bdwlan""$suffix"
                    target_bd_filename=${apdk}"/IPQ8074/bdwlan.bin"

                    if [ -f $bd_filename ]; then
                    	cp $bd_filename $target_board_bd_filename
                    	cp $bd_filename $target_bd_filename
                    elif [ -f $dft_bd_filename ]; then 
                    	cp $dft_bd_filename $target_board_bd_filename
                    	cp $dft_bd_filename $target_bd_filename
                    fi
	
                    dd if=${mtdblock} of=${apdk}/wifi1.caldata bs=1 count=12064 skip=208896
                    if [ -f "$HK_BD_FILENAME" ]; then
                        FILESIZE=$(stat -Lc%s "$HK_BD_FILENAME")
                    else
                        FILESIZE=131072
                    fi
                    dd if=${mtdblock} of=${apdk}/IPQ8074/caldata.bin bs=1 count=$FILESIZE skip=4096
#                    [ -L /lib/firmware/IPQ8074/caldata.bin ] || \
#                    ln -s ${apdk}/IPQ8074/caldata.bin /lib/firmware/IPQ8074/caldata.bin
            ;;
            ap-cp01-c3*)
                    CP_BD_FILENAME=/lib/firmware/IPQ6018/bdwlan.bin
                    mkdir -p ${apdk}/IPQ6018
                    if [ -f "$CP_BD_FILENAME" ]; then
                        FILESIZE=$(stat -Lc%s "$CP_BD_FILENAME")
                    else
                        FILESIZE=65536
                    fi
                    dd if=${mtdblock} of=${apdk}/IPQ6018/caldata.bin bs=1 count=$FILESIZE skip=4096
                    [ -L /lib/firmware/IPQ6018/caldata.bin ] || \
                    ln -s ${apdk}/IPQ6018/caldata.bin /lib/firmware/IPQ6018/caldata.bin

                    mkdir -p ${apdk}/qcn9000
                    FILESIZE=131072
                    dd if=${mtdblock} of=${apdk}/qcn9000/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    ln -s ${apdk}/qcn9000/caldata_1.bin /lib/firmware/qcn9000/caldata_1.bin
            ;;
            ap-mp02.1* | db-mp02.1*)
                    mkdir -p ${apdk}/IPQ5018
                    FILESIZE=131072

                    #FTM Daemon compresses the caldata and writes the lzma file in ART Partition
                    dd if=${mtdblock} of=${apdk}/virtual_art.bin.lzma
                    lzma -fdv --single-stream ${apdk}/virtual_art.bin.lzma || {
                    # Create dummy virtual_art.bin file of size 512K
                    dd if=/dev/zero of=${apdk}/virtual_art.bin bs=1024 count=512
                    }

                    dd if=${apdk}/virtual_art.bin of=${apdk}/IPQ5018/caldata.bin bs=1 count=$FILESIZE skip=4096

                    mkdir -p ${apdk}/qcn6122
                    # Read after 154KB
                    dd if=${apdk}/virtual_art.bin of=${apdk}/qcn6122/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    # Read after 304KB
                    dd if=${apdk}/virtual_art.bin of=${apdk}/qcn6122/caldata_2.bin bs=1 count=$FILESIZE skip=311296

                    ln -s ${apdk}/IPQ5018/caldata.bin /lib/firmware/IPQ5018/caldata.bin
                    # To Remove later
                    ln -s ${apdk}/qcn6122/caldata_1.bin /lib/firmware/qcn9100/caldata_1.bin
                    ln -s ${apdk}/qcn6122/caldata_2.bin /lib/firmware/qcn9100/caldata_2.bin

                    ln -s ${apdk}/qcn6122/caldata_1.bin /lib/firmware/qcn6122/caldata_1.bin
                    ln -s ${apdk}/qcn6122/caldata_2.bin /lib/firmware/qcn6122/caldata_2.bin
            ;;
            ap-mp03.1)
                    mkdir -p ${apdk}/IPQ5018
                    FILESIZE=131072

                    if [ -e /sys/firmware/devicetree/base/compressed_art ]
                    then
                        #FTM Daemon compresses the caldata and writes the lzma file in ART Partition
                        dd if=${mtdblock} of=${apdk}/virtual_art.bin.lzma
                        lzma -fdv --single-stream ${apdk}/virtual_art.bin.lzma || {
                        # Create dummy virtual_art.bin file of size 512K
                        dd if=/dev/zero of=${apdk}/virtual_art.bin bs=1024 count=512
                        }

                        dd if=${apdk}/virtual_art.bin of=${apdk}/IPQ5018/caldata.bin bs=1 count=$FILESIZE skip=4096

                        mkdir -p ${apdk}/qcn9000
                        # Read after 154KB
                        dd if=${apdk}/virtual_art.bin of=${apdk}/qcn9000/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    else
                        dd if=${mtdblock} of=${apdk}/IPQ5018/caldata.bin bs=1 count=$FILESIZE skip=4096

                        mkdir -p ${apdk}/qcn9000
                        dd if=${mtdblock} of=${apdk}/qcn9000/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    fi

                    ln -s ${apdk}/IPQ5018/caldata.bin /lib/firmware/IPQ5018/caldata.bin
                    ln -s ${apdk}/qcn9000/caldata_1.bin /lib/firmware/qcn9000/caldata_1.bin
            ;;
            ap-mp03.1-* | db-mp03.1-* | ap-mp03.6*)
                    MP_BD_FILENAME=/lib/firmware/IPQ5018/bdwlan.bin
                    mkdir -p ${apdk}/IPQ5018
                    if [ -f "$MP_BD_FILENAME" ]; then
                        FILESIZE=$(stat -Lc%s "$MP_BD_FILENAME")
                    else
                        FILESIZE=131072
                    fi
                    dd if=${mtdblock} of=${apdk}/IPQ5018/caldata.bin bs=1 count=$FILESIZE skip=4096
                    ln -s ${apdk}/IPQ5018/caldata.bin /lib/firmware/IPQ5018/caldata.bin

                    mkdir -p ${apdk}/qcn9000
                    dd if=${mtdblock} of=${apdk}/qcn9000/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    ln -s ${apdk}/qcn9000/caldata_1.bin /lib/firmware/qcn9000/caldata_1.bin
            ;;
            ap-mp03.5*)
                    MP_BD_FILENAME=/lib/firmware/IPQ5018/bdwlan.bin
                    mkdir -p ${apdk}/IPQ5018
                    if [ -f "$MP_BD_FILENAME" ]; then
                        FILESIZE=$(stat -Lc%s "$MP_BD_FILENAME")
                    else
                        FILESIZE=131072
                    fi
                    dd if=${mtdblock} of=${apdk}/IPQ5018/caldata.bin bs=1 count=$FILESIZE skip=4096
                    ln -s ${apdk}/IPQ5018/caldata.bin /lib/firmware/IPQ5018/caldata.bin

                    mkdir -p ${apdk}/qcn6122
                    dd if=${mtdblock} of=${apdk}/qcn6122/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    # To remove later
                    ln -s ${apdk}/qcn6122/caldata_1.bin /lib/firmware/qcn9100/caldata_1.bin

                    ln -s ${apdk}/qcn6122/caldata_1.bin /lib/firmware/qcn6122/caldata_1.bin

                    dd if=${mtdblock} of=${apdk}/qcn6122/caldata_2.bin bs=1 count=$FILESIZE skip=311296
                    # To remove later
                    ln -s ${apdk}/qcn6122/caldata_2.bin /lib/firmware/qcn9100/caldata_2.bin
                    ln -s ${apdk}/qcn6122/caldata_2.bin /lib/firmware/qcn6122/caldata_2.bin

                    if [ "$sid" == "42340000" ]; then
                	country='B4'
            	    fi
		    if [ "$sid" == "43410000" ]; then
                	country='CA'
            	    fi
		    #if [ "$sid" == "53470000" ]; then
                	#country='US'
            	    #fi

		    if [ "$sid" == "53450000" ]; then
                	country='DE'
            	    fi

                    if [ -z "$hw_ver" ]; then
            	    	echo "===> no hw_ver, set hw_ver=0" > /dev/console
            	    	hw_ver=0
            	    else
            	    	local is_number=`echo $hw_ver|sed 's/[0-9]//g'`

            	    	if [ -n "$is_number" ]; then
            	    		# hw_ver is not number
            	    		hw_ver=0
            	    	fi
            	    fi
            	    echo "===> hw_ver:$hw_ver" > /dev/console
                    
                    dft_bd_filename_2g="/lib/firmware/IPQ5018/bdwlan_""$dft_country"".b24"
                    
                    target_bd_filename_2g=${apdk}"/IPQ5018/bdwlan.b24"
                    target_bd_filename_5g=${apdk}"/qcn6122/bdwlan.b60"
                    if [ "$model" == "X75" ]; then
			
			#only for X75
			if [ "$sid" == "53470000" ]; then
                		country='US'
            	    	fi
			
                        bd_filename_2g="/lib/firmware/IPQ5018/bdwlan_""$model""_""$country"".b24"
                        if [ "$hw_ver" -ge "1" ]; then
                            bd_filename_5g="/lib/firmware/qcn6122/bdwlan_""$model""_""$country""_v""$hw_ver"".b60"
                            bd_filename_6g="/lib/firmware/qcn6122/bdwlan_""$country""_v""$hw_ver"".b61"
                        else
                            bd_filename_5g="/lib/firmware/qcn6122/bdwlan_""$model""_""$country"".b60"
                            bd_filename_6g="/lib/firmware/qcn6122/bdwlan_""$country"".b61"
                        fi
                        dft_bd_filename_2g="/lib/firmware/IPQ5018/bdwlan_""$model""_""$dft_country"".b24"
                        dft_bd_filename_5g="/lib/firmware/qcn6122/bdwlan_""$model""_""$dft_country"".b60"
                        dft_bd_filename_6g="/lib/firmware/qcn6122/bdwlan_""$dft_country"".b61"
                        target_bd_filename_6g=${apdk}"/qcn6122/bdwlan.b61"
                    else
                        if [ "$hw_ver" -ge "1" ]; then
                            bd_filename_5g="/lib/firmware/qcn6122/bdwlan_""$country""_v""$hw_ver"".b60"
                        else
                            bd_filename_5g="/lib/firmware/qcn6122/bdwlan_""$country"".b60"
                        fi
                        bd_filename_2g="/lib/firmware/IPQ5018/bdwlan_""$country"".b24"
                        bd_filename_6g="/lib/firmware/qcn6122/bdwlan_""$country"".bb0"
                        dft_bd_filename_5g="/lib/firmware/qcn6122/bdwlan_""$dft_country"".b60"
                        dft_bd_filename_6g="/lib/firmware/qcn6122/bdwlan_""$dft_country"".bb0"
                        target_bd_filename_6g=${apdk}"/qcn6122/bdwlan.bb0"
                    fi
		    
		    if [ "$product_ver" == "3.0" ] && [ "$model" == "XE75Pro" -o "$model" == "XE75" -o "$model" == "WE10800" -o "$model" == "XE5300" -o "$model" == "XE70Pro" ] ; then
                # XE75 JP 不开启 band3， 不和XE75Pro共用bdf
                if [ "JP" == "$country" ] && [ "XE75" == "$model" ]; then
                    bd_filename_2g="/lib/firmware/IPQ5018/bdwlan_XE75""_""$country""_v""$hw_ver"".b24"
                    bd_filename_5g="/lib/firmware/qcn6122/bdwlan_XE75""_""$country""_v""$hw_ver"".b60"
                    bd_filename_6g="/lib/firmware/qcn6122/bdwlan_XE75""_""$country""_v""$hw_ver"".bb0"
                else
                    bd_filename_2g="/lib/firmware/IPQ5018/bdwlan_XE75Pro""_""$country""_v""$hw_ver"".b24"
                    bd_filename_5g="/lib/firmware/qcn6122/bdwlan_XE75Pro""_""$country""_v""$hw_ver"".b60"
                    bd_filename_6g="/lib/firmware/qcn6122/bdwlan_XE75Pro""_""$country""_v""$hw_ver"".bb0"
                fi
		    fi

                    if [ -f $bd_filename_2g ] && [ -f $bd_filename_5g ] && [ -f $bd_filename_6g ]; then
                       cp $bd_filename_2g $target_bd_filename_2g
                       cp $bd_filename_5g $target_bd_filename_5g
                       cp $bd_filename_6g $target_bd_filename_6g
                    elif [ -f $dft_bd_filename_2g ] && [ -f $dft_bd_filename_5g ] && [ -f $dft_bd_filename_6g ]; then 
                       cp $dft_bd_filename_2g $target_bd_filename_2g
                       cp $dft_bd_filename_5g $target_bd_filename_5g
                       cp $dft_bd_filename_6g $target_bd_filename_6g
                    fi

            ;;
            ap-mp03.3* | db-mp03.3* | tb-mp04*)
                    MP_BD_FILENAME=/lib/firmware/IPQ5018/bdwlan.bin
                    mkdir -p ${apdk}/IPQ5018
                    if [ -f "$MP_BD_FILENAME" ]; then
                        FILESIZE=$(stat -Lc%s "$MP_BD_FILENAME")
                    else
                        FILESIZE=131072
                    fi
                    dd if=${mtdblock} of=${apdk}/IPQ5018/caldata.bin bs=1 count=$FILESIZE skip=4096
                    ln -s ${apdk}/IPQ5018/caldata.bin /lib/firmware/IPQ5018/caldata.bin

                    mkdir -p ${apdk}/qcn6122
                    dd if=${mtdblock} of=${apdk}/qcn6122/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    # To remove later
                    ln -s ${apdk}/qcn6122/caldata_1.bin /lib/firmware/qcn9100/caldata_1.bin

                    ln -s ${apdk}/qcn6122/caldata_1.bin /lib/firmware/qcn6122/caldata_1.bin

                    mkdir -p ${apdk}/qcn9000
                    dd if=${mtdblock} of=${apdk}/qcn9000/caldata_2.bin bs=1 count=$FILESIZE skip=311296
                    ln -s ${apdk}/qcn9000/caldata_2.bin /lib/firmware/qcn9000/caldata_2.bin

		    bd_filename_2g="/lib/firmware/IPQ5018/bdwlan_""$country"".b24"
		    bd_filename_5g="/lib/firmware/qcn6122/bdwlan_""$country"".b60"
		    dft_bd_filename_2g="/lib/firmware/IPQ5018/bdwlan_""$dft_country"".b24"
		    dft_bd_filename_5g="/lib/firmware/qcn6122/bdwlan_""$dft_country"".b60"
                    target_bd_filename_2g=${apdk}"/IPQ5018/bdwlan.b24"
                    target_bd_filename_5g=${apdk}"/qcn6122/bdwlan.b60"

		    if [ -f $bd_filename_2g ] && [ -f $bd_filename_5g ]; then
                    	cp $bd_filename_2g $target_bd_filename_2g
                    	cp $bd_filename_5g $target_bd_filename_5g
                    elif [ -f $dft_bd_filename_2g ] && [ -f $dft_bd_filename_2g ]; then 
                    	cp $dft_bd_filename_2g $target_bd_filename_2g
                    	cp $dft_bd_filename_5g $target_bd_filename_5g
                    fi
            ;;
            ap-mp03.4*)
                    MP_BD_FILENAME=/lib/firmware/IPQ5018/bdwlan.bin
                    mkdir -p ${apdk}/IPQ5018
                    if [ -f "$MP_BD_FILENAME" ]; then
                        FILESIZE=$(stat -Lc%s "$MP_BD_FILENAME")
                    else
                        FILESIZE=131072
                    fi
                    dd if=${mtdblock} of=${apdk}/IPQ5018/caldata.bin bs=1 count=$FILESIZE skip=4096
                    ln -s ${apdk}/IPQ5018/caldata.bin /lib/firmware/IPQ5018/caldata.bin

                    mkdir -p ${apdk}/qcn9000
                    dd if=${mtdblock} of=${apdk}/qcn9000/caldata_1.bin bs=1 count=$FILESIZE skip=157696
                    ln -s ${apdk}/qcn9000/caldata_1.bin /lib/firmware/qcn9000/caldata_1.bin

                    mkdir -p ${apdk}/qcn9000
                    dd if=${mtdblock} of=${apdk}/qcn9000/caldata_2.bin bs=1 count=$FILESIZE skip=311296
                    ln -s ${apdk}/qcn9000/caldata_2.bin /lib/firmware/qcn9000/caldata_2.bin
            ;;
            ap-mp*)
                    MP_BD_FILENAME=/lib/firmware/IPQ5018/bdwlan.bin
                    mkdir -p ${apdk}/IPQ5018
                    if [ -f "$MP_BD_FILENAME" ]; then
                        FILESIZE=$(stat -Lc%s "$MP_BD_FILENAME")
                    else
                        FILESIZE=131072
                    fi
                    dd if=${mtdblock} of=${apdk}/IPQ5018/caldata.bin bs=1 count=$FILESIZE skip=4096
                    [ -L /lib/firmware/IPQ5018/caldata.bin ] || \
                    ln -s ${apdk}/IPQ5018/caldata.bin /lib/firmware/IPQ5018/caldata.bin
            ;;
            ap-cp*)
                    CP_BD_FILENAME=/lib/firmware/IPQ6018/bdwlan.bin
                    mkdir -p ${apdk}/IPQ6018
                    if [ -f "$CP_BD_FILENAME" ]; then
                        FILESIZE=$(stat -Lc%s "$CP_BD_FILENAME")
                    else
                        FILESIZE=65536
                    fi
                    dd if=${mtdblock} of=${apdk}/IPQ6018/caldata.bin bs=1 count=$FILESIZE skip=4096
                    [ -L /lib/firmware/IPQ6018/caldata.bin ] || \
                    ln -s ${apdk}/IPQ6018/caldata.bin /lib/firmware/IPQ6018/caldata.bin
            ;;
   esac
}

