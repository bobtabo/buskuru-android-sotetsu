/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.parse;

/* $Id: HtmlParser.java 449 2015-01-31 16:22:09Z nagashiba $ */

import java.util.List;
import java.util.Map;

/**
 * HTML解析機能を提供するインターフェースです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public interface HtmlParser<K, V> {

	/**
	 * HTMLを解析します。
	 * 
	 * @param html
	 *            HTMLソース
	 * @return 解析結果マップ
	 */
	public Map<K, V> parse(String html);

	/**
	 * HTMLを解析します。
	 * 
	 * @param html
	 *            HTMLソース
	 * @return 解析結果マップ
	 */
	public List<Map<K, V>> parseList(String html);

	/**
	 * HTMLを解析します。
	 * 
	 * @param html
	 *            HTMLソース
	 * @return 解析結果
	 */
	public String parseString(String html);

	/**
	 * HTMLを解析します。
	 * 
	 * @param html
	 *            HTMLソース
	 * @return 解析結果
	 */
	public String[] parseStrings(String html);
}
