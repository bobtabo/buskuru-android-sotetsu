/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.activity;

/* $Id: TimeTableMainActivity.java 460 2015-02-03 16:12:29Z nagashiba $ */

import java.text.MessageFormat;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import org.buskuru.sotetsu.BusNaviApplication;
import org.buskuru.sotetsu.R;
import org.buskuru.sotetsu.adapter.TimeTableFavoritesAdapter;
import org.buskuru.sotetsu.db.entity.TimeTableFavorites;
import org.buskuru.sotetsu.db.logic.TimeTableFavoritesLogic;
import org.buskuru.sotetsu.dto.RouteDto;
import org.buskuru.sotetsu.parse.TimeTableFromParser;
import org.buskuru.sotetsu.util.HttpUtil;
import org.buskuru.sotetsu.util.MessageUtil;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

/**
 * 時刻表メイン画面を処理するアクティビティクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 460 $ $Date: 2015-02-04 01:12:29 +0900 (水, 04 2 2015) $
 */
public class TimeTableMainActivity extends BaseActivity implements OnItemClickListener,
		OnClickListener {

	private TextView fromStation;
	private Button fromSyllabary;
	private Button fromHistry;
	private Button fromTime;
	private ListView listView;
	private TimeTableFavoritesLogic timeTableFavoritesLogic;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.time_table_main);

		timeTableFavoritesLogic = new TimeTableFavoritesLogic(this);

		fromStation = (TextView) findViewById(R.id.fromStation);
		fromSyllabary = (Button) findViewById(R.id.fromSyllabary);
		fromSyllabary.setOnClickListener(this);
		fromHistry = (Button) findViewById(R.id.fromHistry);
		fromHistry.setOnClickListener(this);
		fromTime = (Button) findViewById(R.id.fromTime);
		fromTime.setOnClickListener(this);

		listView = (ListView) findViewById(R.id.ListView01);
		listView.setOnItemClickListener(this);
		listView.setScrollingCacheEnabled(false);

		BusNaviApplication app = (BusNaviApplication) this.getApplication();
		RouteDto routeDto = app.getRouteDto();

		if ("from".equals(getBusNaviApplication().getStationFromToDto().fromto)) {
			routeDto.fromMap = getBusNaviApplication().getStationFromToDto().getStation().resultMap;
		} else if ("to".equals(getBusNaviApplication().getStationFromToDto().fromto)) {
			routeDto.toMap = getBusNaviApplication().getStationFromToDto().getStation().resultMap;
		}
		if (routeDto.fromMap != null && routeDto.fromMap.size() > 0) {
			fromStation.setText(routeDto.fromMap.get("name"));
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onClick(View paramView) {
		if (paramView == fromSyllabary) {
			Map<String, Object> params = new LinkedHashMap<String, Object>();
			params.put("fromto", "from");
			params.put("classSimpleName", this.getClass().getSimpleName());
			((ParentActivityGroup) getParent()).showActivity(TimeTableStationActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, params);
		} else if (paramView == fromHistry) {
			Map<String, Object> params = new LinkedHashMap<String, Object>();
			params.put("fromto", "from");
			params.put("classSimpleName", this.getClass().getSimpleName());
			((ParentActivityGroup) getParent()).showActivity(TimeTableStationHistoryActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, params);
		} else if (paramView == fromTime) {
			BusNaviApplication app = (BusNaviApplication) getApplication();
			RouteDto routeDto = app.getRouteDto();

			if (routeDto.fromMap == null || routeDto.fromMap.get("name") == null) {
				MessageUtil.openError(this, "バス停が選択されていません。");
				return;
			}

			getBusNaviApplication().getTimeTableDto().nameLinkMap = routeDto.fromMap;
			((ParentActivityGroup) getParent()).showActivity(TimeTableBusActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP);
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void onItemClick(AdapterView<?> paramAdapterView, View paramView, int paramInt,
			long paramLong) {
		Map<String, Object> map = (Map<String, Object>) listView.getItemAtPosition(paramInt);
		TimeTableFavorites entity = timeTableFavoritesLogic.getEntityById((Integer) map.get("id"));

		Map<String, Object> params = new LinkedHashMap<String, Object>();
		params.put("station", entity.getName());
		params.put("param", entity.getUrl());
		((ParentActivityGroup) getParent()).showActivity(TimeTableActivity.class,
				Intent.FLAG_ACTIVITY_CLEAR_TOP, null, params);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onResume() {
		super.onResume();

		FavoritesTask favoritesTask = new FavoritesTask();
		favoritesTask.execute();

		try {
			listView.setAdapter(favoritesTask.get());
		} catch (InterruptedException e) {
			e.printStackTrace();
		} catch (ExecutionException e) {
			e.printStackTrace();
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
	 * お気に入りマップのリストを取得します。
	 * 
	 * @return お気に入りマップのリスト
	 */
	private List<Map<String, Object>> getFavoritesMapList() {
		List<Map<String, Object>> result = new LinkedList<Map<String, Object>>();

		List<TimeTableFavorites> list = timeTableFavoritesLogic.findAll();
		for (TimeTableFavorites entity : list) {
			Map<String, Object> map = new HashMap<String, Object>();
			map.put("id", entity.getId());
			map.put("name", entity.getName());
			map.put("next", entity.getNextTime());

			String html = HttpUtil.getHtmlEx(MessageFormat.format(
					getString(R.string.sotetsu_time_bus_url), entity.getUrl()));
			TimeTableFromParser parser = new TimeTableFromParser();
			String fromName = parser.parseString(html);
			map.put("from_name", fromName);

			result.add(map);
		}

		return result;
	}

	/**
	 * お気に入りリストアダプタ作成タスクのインナークラスです。
	 */
	private class FavoritesTask extends AsyncTask<Void, Integer, TimeTableFavoritesAdapter> {
		@Override
		protected TimeTableFavoritesAdapter doInBackground(Void... paramArrayOfParams) {
			return new TimeTableFavoritesAdapter(TimeTableMainActivity.this, getFavoritesMapList(),
					R.layout.favorires_time_table_row, new String[] { "id", "name" }, new int[] {
							android.R.id.text1, android.R.id.text2 });
		}
	}
}