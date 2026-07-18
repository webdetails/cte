/*! ******************************************************************************
 *
 * Pentaho
 *
 * Copyright (C) 2002 - 2026 by Pentaho Canada Inc. : http://www.pentaho.com
 *
 * Use of this software is governed by the Business Source License included
 * in the LICENSE.TXT file.
 *
 * Change Date: 2030-06-15
 ******************************************************************************/

package pt.webdetails.cte.api;

import pt.webdetails.cpf.context.api.IUrlProvider;
import pt.webdetails.cpf.exceptions.InitializationException;
import pt.webdetails.cpf.repository.api.IRWAccess;
import pt.webdetails.cpf.repository.api.IReadAccess;
import pt.webdetails.cpf.repository.api.IUserContentAccess;
import pt.webdetails.cpf.session.IUserSession;

import java.util.Locale;

public interface ICteEnvironment {

  void init() throws InitializationException;

  void refresh();

  Locale getLocale();

  String getSystemEncoding();

  String getPluginId();

  String getApplicationBaseUrl();

  String getPluginBaseUrl();

  String getPluginRepositoryDir();

  String getPluginSystemDir();

  IUserContentAccess getUserContentAccess( String path );

  IReadAccess getPluginRepositoryReader( String path );

  IRWAccess getPluginRepositoryWriter( String path );

  IReadAccess getPluginSystemReader( String path );

  IReadAccess getOtherPluginSystemReader( String pluginId, String path );

  IRWAccess getPluginSystemWriter( String path );

  IRWAccess getOtherPluginSystemWriter( String pluginId, String path );

  IUrlProvider getUrlProvider();

  String[] getRegisteredPluginIds();

  IUserSession getUserSession();
}
