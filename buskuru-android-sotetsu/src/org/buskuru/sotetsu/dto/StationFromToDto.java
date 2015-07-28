/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.dto;

/* $Id: StationFromToDto.java 449 2015-01-31 16:22:09Z nagashiba $ */

import java.io.Serializable;

import org.buskuru.sotetsu.util.StringUtil;

/**
 * 
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public class StationFromToDto implements Serializable {
	private static final long serialVersionUID = -722357529983109803L;

	public String fromto;

	private StationDto from;
	private StationDto to;

	/**
	 * @return fromto
	 */
	public String getFromto() {
		return fromto;
	}

	/**
	 * @param fromto
	 *            セットする fromto
	 */
	public void setFromto(String fromto) {
		this.fromto = fromto;
	}

	/**
	 * @return from
	 */
	public StationDto getFrom() {
		if (from == null) {
			from = new StationDto();
		}
		return from;
	}

	/**
	 * @param from
	 *            セットする from
	 */
	public void setFrom(StationDto from) {
		this.from = from;
	}

	/**
	 * @return to
	 */
	public StationDto getTo() {
		if (to == null) {
			to = new StationDto();
		}
		return to;
	}

	/**
	 * @param to
	 *            セットする to
	 */
	public void setTo(StationDto to) {
		this.to = to;
	}

	public StationDto getStation() {
		StationDto result = null;
		if (StringUtil.isEmpty(fromto)) {
			result = getFrom();
		} else {
			if ("from".equals(fromto)) {
				result = getFrom();
			} else {
				result = getTo();
			}
		}
		return result;
	}
}
