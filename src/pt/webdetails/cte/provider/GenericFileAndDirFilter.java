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

package pt.webdetails.cte.provider;

import pt.webdetails.cpf.repository.api.IBasicFile;

/**
 * this class extends on the existing GenericBasicFileFilter calculations, adding on top of it some basic directory
 * filtering
 */
public class GenericFileAndDirFilter extends GenericBasicFileFilter {

  /**
   * directories to be filtered
   */
  private String[] directories;

  public GenericFileAndDirFilter( String fileName, String[] fileExtensions, String[] directories,
      FilterType filterType ) {
    super( fileName, fileExtensions, filterType );
    setDirectories( directories != null ? directories : new String[]{} );
  }

  @Override
  public boolean accept( IBasicFile file ) {

    // superclass outcome
    boolean acceptFile = super.accept( file );

    boolean doDirectoryFiltering = directories != null && directories.length > 0;

    if ( acceptFile && doDirectoryFiltering && file.isDirectory() ) {

      boolean directoryMatched = false;

      for ( String directory : directories ) {
        // check if the file's path starts with the provided directory
        directoryMatched |= file.getFullPath().startsWith( directory );
      }

      acceptFile = getFilterType() == FilterType.FILTER_IN ?
          directoryMatched : /* FilterType.FILTER_OUT */ !directoryMatched;
    }

    return acceptFile;
  }

  public String[] getDirectories() {
    return directories;
  }

  public void setDirectories( String[] directories ) {
    this.directories = directories;
  }

}
