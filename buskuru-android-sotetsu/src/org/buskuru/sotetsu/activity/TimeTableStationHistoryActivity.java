/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.activity;

/* $Id: TimeTableStationHistoryActivity.java 449 2015-01-31 16:22:09Z nagashiba $ */

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.buskuru.sotetsu.R;
import org.buskuru.sotetsu.db.entity.TimeTableStationHistory;
import org.buskuru.sotetsu.db.logic.TimeTableStationHistoryLogic;
import org.buskuru.sotetsu.BusNaviApplication;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemLongClickListener;
import android.widget.ArrayAdapter;
import android.widget.ListView;

/**
 * 時刻表／停留所履歴を処理するアクティビティクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public class TimeTableStationHistoryActivity extends BaseActivity implements OnItemClickListener,
		OnItemLongClickListener {
	private ListView listView;

	private TimeTableStationHistoryLogic timeTableStationHistoryLogic;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.station_history);

		timeTableStationHistoryLogic = new TimeTableStationHistoryLogic(this);

		getBusNaviApplication().getStationFromToDto().setFromto(
				getIntent().getStringExtra("fromto"));

		listView = (ListView) this.findViewById(R.id.ListView01);
		listView.setOnItemClickListener(this);
		listView.setOnItemLongClickListener(this);

		ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
				android.R.layout.simple_list_item_1);
		TimeTableStationHistory parameter = new TimeTableStationHistory();
		parameter.setBusId(((BusNaviApplication) getApplication()).getBusId());
		List<TimeTableStationHistory> list = timeTableStationHistoryLogic.getList(parameter);
		for (TimeTableStationHistory entity : list) {
			adapter.add(entity.getName());
		}
		listView.setAdapter(adapter);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onItemClick(AdapterView<?> paramAdapterView, View paramView, int paramInt,
			long paramLong) {
		TimeTableStationHistory parameter = new TimeTableStationHistory();
		parameter.setBusId(((BusNaviApplication) getApplication()).getBusId());
		parameter.setName((String) listView.getItemAtPosition(paramInt));
		TimeTableStationHistory result = timeTableStationHistoryLogic.getEntityByName(parameter);

		Map<String, String> resultMap = new LinkedHashMap<String, String>();
		resultMap.put("name", result.getName());
		resultMap.put("link", result.getUrl());
		getBusNaviApplication().getStationFromToDto().getStation().resultMap = resultMap;

		((ParentActivityGroup) getParent()).showActivity(TimeTableMainActivity.class,
				Intent.FLAG_ACTIVITY_CLEAR_TOP);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onItemLongClick(AdapterView<?> paramAdapterView, View paramView, int paramInt,
			long paramLong) {
		final Object name = paramAdapterView.getItemAtPosition(paramInt);
		AlertDialog.Builder alertDialog = new AlertDialog.Builder(
				TimeTableStationHistoryActivity.this);
		alertDialog.setTitle("履歴の削除");
		alertDialog.setItems(R.array.list_history_action, new DialogInterface.OnClickListener() {
			@SuppressWarnings("unchecked")
			@Override
			public void onClick(DialogInterface dialog, int which) {
				if (which == 0) {
					TimeTableStationHistory parameter = new TimeTableStationHistory();
					parameter.setBusId(((BusNaviApplication) getApplication()).getBusId());
					parameter.setName((String) name);
					timeTableStationHistoryLogic.deleteByName(parameter);
					ArrayAdapter<String> adapter = (ArrayAdapter<String>) listView.getAdapter();
					adapter.remove((String) name);
					adapter.notifyDataSetChanged();
				}
			}
		});
		alertDialog.create().show();
		return false;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		if (keyCode == KeyEvent.KEYCODE_BACK) {
			((ParentActivityGroup) getParent()).showActivity(TimeTableMainActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP);
		}
		return true;
	}
}
