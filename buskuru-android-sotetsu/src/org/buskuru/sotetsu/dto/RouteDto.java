/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.sotetsu.dto;

/* $Id: RouteDto.java 449 2015-01-31 16:22:09Z nagashiba $ */

import java.io.Serializable;
import java.util.Map;

/**
 * 
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 449 $ $Date: 2015-02-01 01:22:09 +0900 (日, 01 2 2015) $
 */
public class RouteDto implements Serializable {
	private static final long serialVersionUID = 8146709634185146453L;

	public Integer busId;
	public String fromto;
	public Map<String, String> fromMap;
	public Map<String, String> toMap;
}
