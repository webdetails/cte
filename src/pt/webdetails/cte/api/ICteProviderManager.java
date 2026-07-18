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

import pt.webdetails.cpf.exceptions.InitializationException;

import java.util.List;

public interface ICteProviderManager {

  void init( ICteEnvironment environment, String[] blacklistedPlugins ) throws InitializationException;

  List<ICteProvider> getProviders();

  ICteProvider getProviderById( String id );

  boolean addProvider( ICteProvider provider, boolean override );

  boolean providerExists( String id );

}
