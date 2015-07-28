/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.adapter;

/* $Id: TimeTableFavoritesAdapter.java 460 2015-02-03 16:12:29Z nagashiba $ */

import java.util.List;
import java.util.Map;

import org.buskuru.sotetsu.R;
import org.buskuru.sotetsu.activity.TimeTableMainActivity;
import org.buskuru.sotetsu.db.entity.TimeTableFavorites;
import org.buskuru.sotetsu.db.logic.TimeTableFavoritesLogic;
import org.buskuru.sotetsu.util.StringUtil;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

/**
 * 停留所リストのアダプタクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 460 $ $Date: 2015-02-04 01:12:29 +0900 (水, 04 2 2015) $
 */
public class TimeTableFavoritesAdapter extends SimpleAdapter implements OnClickListener {
	private List<? extends Map<String, ?>> _data;
	private LayoutInflater mInflater;
	private TimeTableFavoritesLogic timeTableFavoritesLogic;
	private TimeTableMainActivity activity;

	/**
	 * コンストラクタ。
	 * 
	 * @param context
	 * @param data
	 * @param resource
	 * @param from
	 * @param to
	 */
	public TimeTableFavoritesAdapter(Context context, List<? extends Map<String, ?>> data,
			int resource, String[] from, int[] to) {
		super(context, data, resource, from, to);

		_data = data;

		activity = (TimeTableMainActivity) context;
		mInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		timeTableFavoritesLogic = new TimeTableFavoritesLogic(context);
	}

	/**
	 * {@inheritDoc}
	 */
	@SuppressWarnings({ "unchecked" })
	@Override
	public View getView(final int position, View convertView, ViewGroup parent) {
		convertView = mInflater.inflate(R.layout.favorires_time_table_row, null);
		Map<String, Object> map = (Map<String, Object>) ((ListView) parent)
				.getItemAtPosition(position);

		TextView textView1 = (TextView) convertView.findViewById(R.id.textView1);

		StringBuilder name = new StringBuilder();
		if (StringUtil.isNotEmpty((String) map.get("from_name"))) {
			name.append((String) map.get("from_name")).append(" －");
		}
		name.append((String) map.get("name"));

		map.put("favorires", name.toString());
		map.put("position", position);
		map.put("parent", parent);

		textView1.setText(name.toString());
		textView1.setTextSize(15);
		textView1.setTag(map.get("id"));

		Button remove = (Button) convertView.findViewById(R.id.remove);
		remove.setOnClickListener(this);
		remove.setTextSize(12f);
		remove.setTag(map);

		return convertView;
	}

	/**
	 * {@inheritDoc}
	 */
	@SuppressWarnings("unchecked")
	public void onClick(View v) {
		Map<String, Object> map = (Map<String, Object>) ((Button) v).getTag();
		TimeTableFavorites entity = new TimeTableFavorites();
		entity.setId((Integer) map.get("id"));
		entity.setName((String) map.get("name"));
		timeTableFavoritesLogic.deleteByName(entity);
		getData().remove((String) map.get("favorires"));
		notifyDataSetChanged();
		activity.onResume();
	}

	/**
	 * リストデータを取得します。
	 * 
	 * @return リストデータ
	 */
	public List<? extends Map<String, ?>> getData() {
		return _data;
	}
}
