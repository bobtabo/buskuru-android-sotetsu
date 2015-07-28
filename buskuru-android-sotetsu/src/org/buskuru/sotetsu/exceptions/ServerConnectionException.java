/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.exceptions;

/* $Id: ServerConnectionException.java 449 2015-01-31 16:22:09Z nagashiba $ */

/**
 * サーバ接続失敗時にスローされる例外クラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public class ServerConnectionException extends RuntimeException {

	/** 　シリアルバージョンID　 */
	private static final long serialVersionUID = 8080156003121348364L;

	/**
	 * コンストラクタ
	 */
	public ServerConnectionException() {
		super();
	}

	/**
	 * コンストラクタ
	 * 
	 * @param s
	 */
	public ServerConnectionException(String s) {
		super(s);
	}

	/**
	 * コンストラクタ
	 * 
	 * @param s
	 * @param throwable
	 */
	public ServerConnectionException(String s, Throwable throwable) {
		super(s, throwable);
	}

	/**
	 * コンストラクタ
	 * 
	 * @param throwable
	 */
	public ServerConnectionException(Throwable throwable) {
		super(throwable);
	}
}
