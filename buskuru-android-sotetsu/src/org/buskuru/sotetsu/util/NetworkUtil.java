/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.util;

/* $Id: NetworkUtil.java 449 2015-01-31 16:22:09Z nagashiba $ */

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/**
 * ネットワーク関連の共通処理を行います。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public final class NetworkUtil {

	/**
	 * ネットワークに接続されているか確認します。
	 * 
	 * @param context
	 *            コンテキスト
	 * @return 接続されている場合 true を返します
	 */
	public static boolean isConnected(Context context) {
		ConnectivityManager cm = (ConnectivityManager) context
				.getSystemService(Context.CONNECTIVITY_SERVICE);
		NetworkInfo networkInfo = cm.getActiveNetworkInfo();
		if (networkInfo != null) {
			return cm.getActiveNetworkInfo().isConnected();
		}
		return false;
	}
}
