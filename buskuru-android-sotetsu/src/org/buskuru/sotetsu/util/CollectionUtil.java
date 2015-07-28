/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.util;

/* $Id: CollectionUtil.java 449 2015-01-31 16:22:09Z nagashiba $ */

import java.util.Collection;

/**
 * コレクションに対する共通処理を行います。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public final class CollectionUtil {

	public static final String EMPTY = "";

	/**
	 * コレクションが空であるか確認します。
	 * 
	 * @param collection
	 *            コレクション
	 * @return 空の場合 true を返します
	 */
	@SuppressWarnings("rawtypes")
	public static boolean isEmpty(Collection collection) {
		return collection == null || collection.size() == 0;
	}

	/**
	 * コレクションが空ではないか確認します。
	 * 
	 * @param collection
	 *            コレクション
	 * @return 空ではない場合 true を返します
	 */
	@SuppressWarnings("rawtypes")
	public static boolean isNotEmpty(Collection collection) {
		return (!isEmpty(collection));
	}
}
