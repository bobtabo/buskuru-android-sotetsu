/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.activity;

/* $Id: RouteActivity.java 461 2015-02-03 16:53:16Z nagashiba $ */

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.MessageFormat;
import java.util.Map;

import org.buskuru.sotetsu.BusNaviApplication;
import org.buskuru.sotetsu.R;
import org.buskuru.sotetsu.db.entity.StationHistory;
import org.buskuru.sotetsu.db.logic.StationHistoryLogic;
import org.buskuru.sotetsu.dto.NavigationDto;
import org.buskuru.sotetsu.dto.RouteDto;
import org.buskuru.sotetsu.dto.StationFromToDto;
import org.buskuru.sotetsu.parse.StationFromToParser;
import org.buskuru.sotetsu.util.MapUtil;
import org.buskuru.sotetsu.util.MessageUtil;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebSettings.ZoomDensity;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.TextView;

/**
 * 経路検索画面を処理するアクティビティクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 461 $ $Date: 2015-02-04 01:53:16 +0900 (水, 04 2 2015) $
 */
public class RouteActivity extends BaseActivity implements OnClickListener {

	private TextView fromStation;
	private Button fromSyllabary;
	private Button fromHistry;

	private TextView toStation;
	private Button toSyllabary;
	private Button toHistry;

	private Button search;

	private Handler handler = new Handler();
	private StationHistoryLogic stationHistoryLogic;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.route);

		stationHistoryLogic = new StationHistoryLogic(this);

		fromStation = (TextView) findViewById(R.id.fromStation);
		fromSyllabary = (Button) findViewById(R.id.fromSyllabary);
		fromSyllabary.setOnClickListener(this);
		fromHistry = (Button) findViewById(R.id.fromHistry);
		fromHistry.setOnClickListener(this);

		toStation = (TextView) findViewById(R.id.toStation);
		toSyllabary = (Button) findViewById(R.id.toSyllabary);
		toSyllabary.setOnClickListener(this);
		toHistry = (Button) findViewById(R.id.toHistry);
		toHistry.setOnClickListener(this);

		search = (Button) findViewById(R.id.search);
		search.setOnClickListener(this);

		StationFromToDto stationFromToDto = getBusNaviApplication().getStationFromToDto();
		RouteDto routeDto = getBusNaviApplication().getRouteDto();

		if (MapUtil.isNotEmpty(stationFromToDto.getFrom().resultMap)) {
			routeDto.fromMap = stationFromToDto.getFrom().resultMap;
		}
		if (MapUtil.isNotEmpty(stationFromToDto.getTo().resultMap)) {
			routeDto.toMap = stationFromToDto.getTo().resultMap;
		}
		if (routeDto.fromMap != null && routeDto.fromMap.size() > 0) {
			fromStation.setText(routeDto.fromMap.get("name"));
		}
		if (routeDto.toMap != null && routeDto.toMap.size() > 0) {
			toStation.setText(routeDto.toMap.get("name"));
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onClick(View paramView) {
		if (paramView == fromSyllabary) {
			((ParentActivityGroup) getParent()).showActivity(StationActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "fromto", "from");
		} else if (paramView == toSyllabary) {
			((ParentActivityGroup) getParent()).showActivity(StationActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "fromto", "to");
		} else if (paramView == fromHistry) {
			((ParentActivityGroup) getParent()).showActivity(StationHistoryActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "fromto", "from");
		} else if (paramView == toHistry) {
			((ParentActivityGroup) getParent()).showActivity(StationHistoryActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "fromto", "to");
		} else {
			BusNaviApplication app = (BusNaviApplication) this.getApplication();
			RouteDto routeDto = app.getRouteDto();

			// バス停選択を確認します
			if (routeDto.fromMap == null || routeDto.fromMap.get("link") == null) {
				MessageUtil.openError(this, "乗車バス停が選択されていません。");
				return;
			}
			if (routeDto.toMap == null || routeDto.toMap.get("link") == null) {
				MessageUtil.openError(this, "降車バス停が選択されていません。");
				return;
			}

			startActivity(routeDto.fromMap.get("name"), routeDto.toMap.get("name"));
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		if (keyCode == KeyEvent.KEYCODE_BACK) {
			((ParentActivityGroup) getParent()).showActivity(MainActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP);
		}
		return true;
	}

	/**
	 * 時刻表アクティビティを開始します。
	 * 
	 * @param station
	 *            バス停名
	 */
	private void startActivity(String from, String to) {
		try {
			String url = getString(R.string.sotetsu_station_id_search);
			url = MessageFormat.format(url, URLEncoder.encode(from, "UTF-8"),
					URLEncoder.encode(to, "UTF-8"));
			getWebView().loadUrl(url);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}

	/**
	 * WebView設定を行います。
	 */
	@SuppressLint("SetJavaScriptEnabled")
	private WebView getWebView() {
		WebView webView = new WebView(this);
		webView.setVisibility(View.GONE);
		webView.addJavascriptInterface(this, "activity");
		webView.setWebViewClient(new WebViewClient() {
			public void onPageFinished(WebView view, String url) {
				view.loadUrl("javascript:window.activity.viewSource(document.documentElement.outerHTML);");
			}
		});

		WebSettings ws = webView.getSettings();
		ws.setBuiltInZoomControls(true);
		ws.setSupportZoom(true);
		ws.setJavaScriptEnabled(true);
		ws.setDefaultFontSize(18);
		ws.setDefaultZoom(ZoomDensity.FAR);

		webView.setInitialScale(25);

		return webView;
	}

	/**
	 * HTMLソースを解析し、Webページを表示します。
	 * 
	 * @param src
	 *            HTMLソース
	 */
	@JavascriptInterface
	public synchronized void viewSource(final String src) {
		handler.post(new Runnable() {
			@Override
			public void run() {
				try {
					BusNaviApplication app = (BusNaviApplication) RouteActivity.this
							.getApplication();
					RouteDto routeDto = app.getRouteDto();

					StationFromToParser parser = new StationFromToParser(routeDto.toMap.get("name"));
					Map<String, String> result = parser.parse(src);
					if (MapUtil.isNotEmpty(result)) {
						routeDto.fromMap.put("link", result.get("from"));
						routeDto.toMap.put("link", result.get("to"));

						insertStationHistory(routeDto.fromMap, "from");
						insertStationHistory(routeDto.toMap, "to");

						Object[] params = {
								URLEncoder.encode(routeDto.fromMap.get("name"), "UTF-8"),
								URLEncoder.encode(routeDto.toMap.get("name"), "UTF-8"),
								routeDto.fromMap.get("link"), routeDto.toMap.get("link") };
						String url = MessageFormat.format(getString(R.string.sotetsu_navigation),
								params);

						NavigationDto navigationDto = new NavigationDto();
						navigationDto.setFromId(Integer.valueOf(routeDto.fromMap.get("link")));
						navigationDto.setFrom(fromStation.getText().toString());
						navigationDto.setToId(Integer.valueOf(routeDto.toMap.get("link")));
						navigationDto.setTo(toStation.getText().toString());
						navigationDto.setUrl(url);

						((ParentActivityGroup) getParent()).showActivity(NavigationActivity.class,
								Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "navigationDto",
								navigationDto);
					} else {
						// TODO exception
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * 停留所履歴を登録します。
	 * 
	 * @param stationMap
	 *            バス停マップ
	 * @param fromTo
	 *            from or to
	 */
	private void insertStationHistory(Map<String, String> stationMap, String fromTo) {
		StationHistory entity = new StationHistory();
		entity.setBusId(((BusNaviApplication) getApplication()).getBusId());
		entity.setStationId(Integer.valueOf(stationMap.get("link")));
		entity.setName(stationMap.get("name"));
		entity.setFromto(fromTo);
		stationHistoryLogic.insertOrUpdate(entity);
	}
}