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

import java.io.InputStream;

public interface ICteEditor {

  void init( ICteEnvironment environment ) throws InitializationException;

  /**
   * Blank editor ( no file )
   *
   * @return blank editor
   */
  InputStream getEditor( boolean bypassCache ) throws Exception;

  /**
   * return editor for the content of a file
   *
   * @param file - content of a file to display
   * @return editor for the content of a file
   */
  InputStream getEditor( InputStream file, boolean bypassCache ) throws Exception;

}
