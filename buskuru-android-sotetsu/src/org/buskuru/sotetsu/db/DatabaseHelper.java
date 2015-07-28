/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.db;

/* $Id: DatabaseHelper.java 449 2015-01-31 16:22:09Z nagashiba $ */

import java.sql.SQLException;

import org.buskuru.sotetsu.db.entity.Favorites;
import org.buskuru.sotetsu.db.entity.StationHistory;
import org.buskuru.sotetsu.db.entity.TimeTableFavorites;
import org.buskuru.sotetsu.db.entity.TimeTableStationHistory;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;

/**
 * データベースのヘルパークラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public class DatabaseHelper extends OrmLiteSqliteOpenHelper {
	private static final String DATABASE_NAME = "baskuru.db";
	private static final int DATABASE_VERSION = 1;

	/**
	 * コンストラクタ
	 * 
	 * @param context
	 *            コンテキスト
	 */
	public DatabaseHelper(Context context) {
		super(context, DATABASE_NAME, null, DATABASE_VERSION);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(SQLiteDatabase sqLiteDatabase, ConnectionSource connectionSource) {
		try {
			TableUtils.createTable(connectionSource, Favorites.class);
			TableUtils.createTable(connectionSource, StationHistory.class);
			TableUtils.createTable(connectionSource, TimeTableFavorites.class);
			TableUtils.createTable(connectionSource, TimeTableStationHistory.class);
		} catch (SQLException e) {
			Log.e(DatabaseHelper.class.getName(), "データベースを作成できませんでした", e);
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onUpgrade(SQLiteDatabase sqLiteDatabase, ConnectionSource connectionSource,
			int paramInt1, int paramInt2) {

	}
}
