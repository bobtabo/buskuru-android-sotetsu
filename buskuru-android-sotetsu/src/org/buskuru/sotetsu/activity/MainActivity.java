/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.activity;

/* $Id: MainActivity.java 460 2015-02-03 16:12:29Z nagashiba $ */

import java.util.List;

import org.buskuru.sotetsu.R;
import org.buskuru.sotetsu.adapter.FavoritesAdapter;
import org.buskuru.sotetsu.annotation.UseMenu;
import org.buskuru.sotetsu.db.entity.Favorites;
import org.buskuru.sotetsu.db.logic.FavoritesLogic;
import org.buskuru.sotetsu.dto.NavigationDto;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ArrayAdapter;
import android.widget.ListView;

/**
 * トップ画面を処理するアクティビティクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 460 $ $Date: 2015-02-04 01:12:29 +0900 (水, 04 2 2015) $
 */
@UseMenu
public class MainActivity extends BaseActivity implements OnItemClickListener {
	private ListView listView;
	private FavoritesLogic favoritesLogic;
	private Handler handler = new Handler();

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.main);

		favoritesLogic = new FavoritesLogic(this);

		listView = (ListView) findViewById(R.id.ListView01);
		listView.setOnItemClickListener(this);

		FavoritesAdapter adapter = new FavoritesAdapter(this, android.R.layout.simple_list_item_1);
		listView.setAdapter(adapter);

		showVersionUpInfo();
	}

	/**
	 * {@inheritDoc}
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void onResume() {
		super.onResume();

		ArrayAdapter<String> adapter = (ArrayAdapter<String>) listView.getAdapter();
		adapter.clear();
		List<Favorites> list = favoritesLogic.findAll();
		for (Favorites entity : list) {
			adapter.add(entity.getName());
		}

		accessNowProcess();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onItemClick(AdapterView<?> paramAdapterView, View paramView, int paramInt,
			long paramLong) {
		Favorites entity = favoritesLogic.getEntityByName((String) listView
				.getItemAtPosition(paramInt));

		NavigationDto navigationDto = new NavigationDto();
		navigationDto.setFromId(entity.getFromId());
		navigationDto.setFrom(entity.getFromName());
		navigationDto.setToId(entity.getToId());
		navigationDto.setTo(entity.getToName());
		navigationDto.setUrl(entity.getUrl());

		((ParentActivityGroup) getParent()).showActivity(NavigationActivity.class,
				Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "navigationDto", navigationDto);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		if (keyCode == KeyEvent.KEYCODE_MENU) {
			return ((ParentActivityGroup) getParent()).onKeyDown(keyCode, event);
		}
		if (keyCode == KeyEvent.KEYCODE_BACK) {
			((ParentActivityGroup) getParent()).displayInterstitialAd();
		}
		return true;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onPrepareOptionsMenu(Menu menu) {
		for (int i = 0; i < menu.size(); i++) {
			MenuItem menuItem = menu.getItem(i);
			menuItem.setVisible((menuItem.getItemId() != R.id.favorites));
		}
		return true;
	}

	/**
	 * 直近バス確認ボタンの表示更新処理を行います。
	 */
	private void accessNowProcess() {
		AccessNowThread accessNowThread = new AccessNowThread();
		accessNowThread.start();
	}

	/**
	 * 直近バス確認ボタンの表示更新スレッドクラスです。
	 */
	private class AccessNowThread extends Thread {
		public void run() {
			while (true) {
				try {
					Thread.sleep(DEFAULT_INTERVAL * 1000);
				} catch (InterruptedException e) {
				}

				handler.post(new Runnable() {
					public void run() {
						((FavoritesAdapter) listView.getAdapter()).setAccessNowText();
					}
				});
			}
		}
	}
}