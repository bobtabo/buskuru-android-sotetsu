/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.parse;

/* $Id: TimeTableBusListParser.java 457 2015-01-31 19:15:16Z nagashiba $ */

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.buskuru.sotetsu.util.StringUtil;
import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 時刻表／バスリストHTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 457 $ $Date: 2015-02-01 04:15:16 +0900 (日, 01 2 2015) $
 */
public class TimeTableBusListParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<Map<String, String>> parseList(String html) {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();
		try {
			int start = html
					.indexOf("<table border=\"0\" align=\"center\" cellpadding=\"3\" cellspacing=\"0\">");
			int end = html.indexOf("</table>", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end + "</table>".length());
				html = html
						.replaceAll(
								"<table border=\"0\" align=\"center\" cellpadding=\"3\" cellspacing=\"0\">",
								"");
				html = html.replaceAll("</table>", "");
				html = html.replaceAll("<tbody>", "");
				html = html.replaceAll("</tbody>", "");
				html = html.replaceAll("<tr>", "");
				html = html.replaceAll("</tr>", "");
				html = html.replaceAll("<td>", "");
				html = html.replaceAll("</td>", "");
				html = html.replaceAll("../jikoku/jikoku", "");
				html = html.replaceAll(".html", "");
				html = html.replaceAll("class=\"contentslink\"", "");
				html = html.replaceAll("<td><p class=\"fontGreen_komidashi01\">行き先</p></td>", "");
				html = html.replaceAll("<span class=\"destination\">", "");
				html = html.replaceAll("</span>", "");
				html = html.replaceAll("<br>", ";");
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
	 * @return バス停マップのリスト
	 * @throws MalformedURLException
	 *             不正な形式の URL が見つかったことを示すためにスローされる例外です
	 * @throws IOException
	 *             I/O例外
	 */
	@SuppressWarnings({ "unchecked" })
	protected List<Map<String, String>> htmlCleaner(String html) throws MalformedURLException,
			IOException {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();

		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> aList = tagNode.getElementListByName("a", true);
		for (TagNode a : aList) {
			String[] names = StringUtil.split(a.getText().toString(), ";");
			String link = a.getAttributeByName("href");
			StringBuilder name = new StringBuilder();
			name.append("【").append(names[0]).append("】").append(names[1]);

			Map<String, String> map = new LinkedHashMap<String, String>();
			map.put("name", name.toString());
			map.put("link", link);
			result.add(map);
		}

		return result;
	}
}
