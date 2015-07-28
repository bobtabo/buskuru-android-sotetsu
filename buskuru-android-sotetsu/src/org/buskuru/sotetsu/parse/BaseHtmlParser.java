/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.parse;

/* $Id: BaseHtmlParser.java 449 2015-01-31 16:22:09Z nagashiba $ */

import java.util.List;
import java.util.Map;

/**
 * HTMLを解析する基底クラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public abstract class BaseHtmlParser implements HtmlParser<String, String> {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Map<String, String> parse(String html) {
		return null;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<Map<String, String>> parseList(String html) {
		return null;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String parseString(String html) {
		return null;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String[] parseStrings(String html) {
		return null;
	}
}
