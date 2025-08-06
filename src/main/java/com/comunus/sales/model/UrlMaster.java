package com.comunus.sales.model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UrlMaster implements Serializable {
	private static final long serialVersionUID = 1L;

	private String name;

	private String url;

	private String timeout;

//	private Date createdDate;
//
//	private Date modifiedDate;
//
//	private Boolean isProxy;
//
//	private String proxyServer;
//
//	private String proxyPort;

}
