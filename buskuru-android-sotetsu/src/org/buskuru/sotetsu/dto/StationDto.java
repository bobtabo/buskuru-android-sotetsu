/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.dto;

/* $Id: StationDto.java 449 2015-01-31 16:22:09Z nagashiba $ */

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public class StationDto implements Serializable {
	private static final long serialVersionUID = 2400384159109814701L;

	public String fromto;
	public List<Map<String, String>> stationMapList;

	public Map<String, String> resultMap;
}
