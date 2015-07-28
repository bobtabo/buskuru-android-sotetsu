/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.parse;

/**
 * 時刻表乗車バス停HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 457 $ $Date: 2015-02-01 04:15:16 +0900 (日, 01 2 2015) $
 */
public class TimeTableFromParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String parseString(String html) {
		int start = html.indexOf("<td align=\"center\" valign=\"middle\"><h4><font size=\"+1\">");
		int end = html.indexOf("</font></h4></td>", start);
		if (start > -1 && end > -1) {
			html = html
					.substring(
							start
									+ "<td align=\"center\" valign=\"middle\"><h4><font size=\"+1\">"
											.length(), end);
		}

		return html;
	}
}
