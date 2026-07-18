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

package pt.webdetails.cte.editor.ace;

import pt.webdetails.cpf.PluginEnvironment;
import pt.webdetails.cpf.exceptions.InitializationException;
import pt.webdetails.cte.api.ICteEditor;
import pt.webdetails.cte.api.ICteEnvironment;
import pt.webdetails.cte.engine.CteEngine;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class AceEditor implements ICteEditor {

  private byte[] editorContent;

  public AceEditor() {
  }

  @Override public void init( ICteEnvironment environment ) throws InitializationException {
  }

  @Override public InputStream getEditor( boolean bypassCache ) throws Exception {
    return getEditor( null, bypassCache );
  }

  @Override public InputStream getEditor( InputStream fileContent, boolean bypassCache ) throws Exception {

    if ( bypassCache || editorContent == null ) {

      editorContent =
          new ExtEditor( getEnvironment().getUrlProvider(), PluginEnvironment.repository() ).getExtEditor()
              .getBytes( getEnvironment().getSystemEncoding() );

    }

    return new ByteArrayInputStream( editorContent );
  }

  private ICteEnvironment getEnvironment() {
    return CteEngine.getInstance().getEnvironment();
  }
}
