/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.parse;

/* $Id: AccessNoticeParser.java 464 2015-02-04 06:45:25Z nagashiba $ */

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.buskuru.sotetsu.util.MapUtil;
import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 接近情報HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 464 $ $Date: 2015-02-04 15:45:25 +0900 (水, 04 2 2015) $
 */
public class AccessNoticeParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Map<String, String> parse(String html) {
		Map<String, String> result = new LinkedHashMap<String, String>();

		int start = html.indexOf("<table class=\"result_table\" summary=\"layout\">");
		int end = html.indexOf("</table>", start);
		if (start > -1 && end > -1) {
			html = html.substring(start, end + "</table>".length());
			html = html.replaceAll("<tbody>", "");
			html = html.replaceAll("</tbody>", "");
			html = html.replaceAll("<th", "<td");
			html = html.replaceAll("</th>", "</td>");
		}
		result = htmlCleaner(html);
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
	@SuppressWarnings("unchecked")
	public Map<String, String> htmlCleaner(String html) {
		Map<String, String> result = new LinkedHashMap<String, String>();
		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		int target = -1;

		List<TagNode> trList = tagNode.getElementListByName("tr", true);
		for (TagNode tr : trList) {
			if (MapUtil.isNotEmpty(result)) {
				break;
			}
			List<TagNode> tdList = tr.getElementListByName("td", true);
			for (int i = 0; i < tdList.size(); i++) {
				TagNode td = tdList.get(i);
				if (target == -1) {
					if ("運行状況".equals(td.getText().toString())) {
						target = i;
						break;
					}
				}
				if (i == target) {
					String text = td.getText().toString().replaceAll("&nbsp;", "");
					result.put("notice", text);
					break;
				}
			}
		}

		return result;
	}
}
