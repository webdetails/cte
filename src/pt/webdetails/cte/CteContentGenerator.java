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

package pt.webdetails.cte;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import pt.webdetails.cpf.SimpleContentGenerator;
import pt.webdetails.cte.api.ICteEnvironment;
import pt.webdetails.cte.engine.CteEngine;

public class CteContentGenerator extends SimpleContentGenerator {

  private static Log logger = LogFactory.getLog( CteContentGenerator.class );

  @Override public void createContent() throws Exception {
    String path = getPathParameterAsString( Constants.PARAM_PATH, "" );

    if( isCallForEditor() ) {

      // base cte endpoint path ( /pentaho/plugin/cte/api  )
      StringBuffer sb = new StringBuffer( getEnvironment().getPluginBaseUrl() ).append( "api/" );

      // edit endpoint
      sb.append( Constants.ENDPOINT_EDITOR ).append( "?" );

      // send given path as a query parameter
      sb.append( Constants.PARAM_PATH ).append( "=" ).append( path );

      getResponse().sendRedirect( sb.toString() );

    } else {
      // back into the standard platform file handling with you...
      getResponse().sendRedirect( getRequest().getRequestURL().toString().replace( "/generatedContent", "/content" ) );
    }
  }

  @Override public String getPluginName() {
    return Constants.PLUGIN_ID;
  }

  private boolean isCallForEditor(){
    return getRequest().getRequestURI().endsWith( Constants.PLUGIN_EDITOR_PERSPECTIVE_ID );
  }

  private ICteEnvironment getEnvironment() {
    return CteEngine.getInstance().getEnvironment();
  }
}
