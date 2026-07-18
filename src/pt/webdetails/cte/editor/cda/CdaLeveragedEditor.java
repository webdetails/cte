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

package pt.webdetails.cte.editor.cda;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pt.webdetails.cpf.InterPluginCall;
import pt.webdetails.cpf.Util;
import pt.webdetails.cpf.exceptions.InitializationException;
import pt.webdetails.cte.Constants;
import pt.webdetails.cte.api.ICteEditor;
import pt.webdetails.cte.api.ICteEnvironment;
import pt.webdetails.cte.engine.CteEngine;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

public class CdaLeveragedEditor implements ICteEditor {

  private Logger logger = LoggerFactory.getLogger( CdaLeveragedEditor.class );

  @Override public void init( ICteEnvironment environment ) throws InitializationException {
  }

  @Override
  public InputStream getEditor( boolean bypassCache ) throws Exception {
    return getEditor( null, bypassCache );
  }

  @Override
  public InputStream getEditor( InputStream fileContent, boolean bypassCache ) throws Exception {

    Map<String, Object> params = new HashMap<String, Object>();

    params.put( "path", Util.joinPath( CteEngine.getInstance().getEnvironment().getPluginRepositoryDir(),
        Constants.PLUGIN_WELCOME_FILE ) );

    String reply = doCDAInterPluginCall( "getExtEditor", params );

    if ( reply != null ) {
      return new ByteArrayInputStream( reply.getBytes( Charset.defaultCharset() ) );
    }
    return null;
  }

  private String doCDAInterPluginCall( String method, Map<String, Object> params ) {
    InterPluginCall ipc = new InterPluginCall( InterPluginCall.CDA, method, params );
    return ipc.call();
  }
}
