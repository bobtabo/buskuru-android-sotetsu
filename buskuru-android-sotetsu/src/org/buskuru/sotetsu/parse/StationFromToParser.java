/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.parse;

/* $Id: StationFromToParser.java 497 2015-03-28 18:45:33Z nagashiba $ */

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.buskuru.sotetsu.util.StringUtil;
import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 停留所選択HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 497 $ $Date: 2015-03-29 03:45:33 +0900 (日, 29 3 2015) $
 */
public class StationFromToParser extends BaseHtmlParser {
	private String _to;

	/**
	 * コンストラクタ。
	 * 
	 * @param to
	 *            TOバス停名
	 */
	public StationFromToParser(String to) {
		_to = to;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Map<String, String> parse(String html) {
		Map<String, String> result = new HashMap<String, String>();
		try {
			String fromHtml = null;
			String toHtml = null;
			int start = html.indexOf("<div class=\"contents_body\">");
			int end = html.indexOf("<div class=\"contents_radioSeq\">", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end);
				html = html.replaceAll("<!-- 発停留所コードをリストにセットする（先頭がデフォルト選択） -->", "");
				html = html.replaceAll("<div class=\"contents_body\">", "");
				html = html.replaceAll("<div class=\"contents_centerBar\">", "");
				html = html.replaceAll("<div class=\"contents_stopList\">", "");
				html = html.replaceAll("<a href=\"JavaScript:ChangeStop();\">乗降入替</a>", "");
				html = html.replaceAll("</div>", "");
				html = html.replaceAll("<h4>乗車停留所：</h4>", "");
				html = html.replaceAll("<h4>降車停留所：</h4>", "");
				html = html.replaceAll("\t", "");
				html = html.replaceAll("\n", "");
			}

			start = html.indexOf("<select name=\"DSMK\"");
			end = html.indexOf("</select>", start);
			if (start > -1 && end > -1) {
				fromHtml = html.substring(start, end);
				result.put("from", htmlCleaner(fromHtml));
			}

			start = html.indexOf("<select name=\"ASMK\"");
			end = html.indexOf("</select>", start);
			if (start > -1 && end > -1) {
				toHtml = html.substring(start, end);
				result.put("to", htmlCleanerByTo(toHtml));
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
	 * @return バス停コード
	 * @throws MalformedURLException
	 *             不正な形式の URL が見つかったことを示すためにスローされる例外です
	 * @throws IOException
	 *             I/O例外
	 */
	@SuppressWarnings("unchecked")
	protected String htmlCleaner(String html) throws MalformedURLException, IOException {
		String result = null;
		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> optionList = tagNode.getElementListByName("option", true);
		for (TagNode option : optionList) {
			String value = option.getAttributeByName("value");
			result = value;
			break;
		}

		return result;
	}

	/**
	 * HTMLを解析し、バス停マップを作成します。
	 * 
	 * @param html
	 *            HTML
	 * @return バス停コード
	 * @throws MalformedURLException
	 *             不正な形式の URL が見つかったことを示すためにスローされる例外です
	 * @throws IOException
	 *             I/O例外
	 */
	@SuppressWarnings("unchecked")
	protected String htmlCleanerByTo(String html) throws MalformedURLException, IOException {
		String result = null;
		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> optionList = tagNode.getElementListByName("option", true);
		for (TagNode option : optionList) {
			String value = option.getAttributeByName("value");
			String text = option.getText().toString();
			String str = StringUtil.remove(text, _to);
			if (StringUtil.isEmpty(str)) {
				result = value;
				break;
			}
		}

		return result;
	}
}
