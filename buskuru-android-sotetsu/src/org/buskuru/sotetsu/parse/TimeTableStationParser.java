/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.parse;

/* $Id: TimeTableStationParser.java 457 2015-01-31 19:15:16Z nagashiba $ */

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 時刻表／バス停HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 457 $ $Date: 2015-02-01 04:15:16 +0900 (日, 01 2 2015) $
 */
public class TimeTableStationParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Map<String, String> parse(String html) {
		Map<String, String> result = null;
		try {
			int start = html.indexOf("バス停留所名");
			int end = html.indexOf("</tbody>", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end);
				html = html.replaceAll("バス停留所名", "");
				html = html.replaceAll("</strong></td>", "");
				html = html.replaceAll("/TR", "/tr");
				html = html.replaceAll("<TD", "<td");
				html = html.replaceAll("/TD", "/td");
				html = html.replaceAll("<tr>", "");
				html = html.replaceAll("</tr>", "");
				html = html.replaceAll("<td align=\"left\">", "");
				html = html.replaceAll("</td>", "");
				html = html.replaceAll("../teiryujo/teiryujo", "");
				html = html.replaceAll(".html", "");
				html = html.replaceAll("class=\"contentslink\"", "");
				html = html.replaceAll("\n", "");
				result = htmlCleaner(html);
			}
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * HTMLを解析し、バス停マップを作成します。
	 * 
	 * @param html
	 *            HTML
	 * @return バス停マップ
	 * @throws MalformedURLException
	 *             不正な形式の URL が見つかったことを示すためにスローされる例外です
	 * @throws IOException
	 *             I/O例外
	 */
	@SuppressWarnings("unchecked")
	protected Map<String, String> htmlCleaner(String html) throws MalformedURLException,
			IOException {
		Map<String, String> result = new LinkedHashMap<String, String>();

		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> aList = tagNode.getElementListByName("a", true);
		String href = "";
		for (TagNode a : aList) {
			if (href.equals(a.getAttributeByName("href"))) {
				continue;
			}
			href = a.getAttributeByName("href");
			result.put(href, a.getText().toString());
		}

		return result;
	}
}
