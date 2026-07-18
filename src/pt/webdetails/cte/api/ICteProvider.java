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
import pt.webdetails.cpf.repository.api.IBasicFile;
import pt.webdetails.cpf.session.IUserSession;

import java.io.InputStream;

public interface ICteProvider {

  /**
   * Init method for a provider
   *
   * @param environment cte environment
   * @throws InitializationException should something go wrong during init
   */
  void init( ICteEnvironment environment ) throws InitializationException;

  /**
   * determines if this provider is accessible to a given user
   * @param user user session
   * @return true if this provider is accessible to a given user, false otherwise
   */
  boolean isAccessible( IUserSession user );

  /**
   * Unique id for this provider
   * @return unique id
   */
  String getId();

  /**
   * A small readable name for this provider (ex: "Repository", "Mondrian Files", "Filesystem",.. )
   * @return description
   */
  String getName();

  /**
   * array of folders paths this ICteProvider needs to filter-out
   * @return array of folders paths
   */
  public String[] getBlacklistedFolders();

  /**
   * array of file extensions this ICteProvider needs to filter-out
   * @return array of file extensions
   */
  public String[] getBlacklistedFileExtensions();

  /**
   * Centralized method for all security and file path validations
   *
   * @param path - path to file
   * @return boolean - true if can edit, false otherwise
   */
  boolean canEdit( String path );

  /**
   * Checks to see if a given file is accessible
   *
   * @param path - path to file
   * @return boolean - true if is accessible, false otherwise
   */
  boolean canRead( String path );

  /**
   * returns the content of a file
   *
   * @param path - file path
   * @return the content of a file
   */
  InputStream getFile( String path ) throws Exception;

  /**
   * saves the content onto the file path
   *
   * @param path - file path
   * @param content - file content
   * @return true is properly saved, false otherwise
   */
  boolean saveFile( String path, InputStream content ) throws Exception;

  /**
   * returns a file tree below the provided dir
   *
   * @param dir - dir path
   * @param allowedExtensions - list of allowed file extensions under the tree
   * @param showHiddenFiles - if true then hidden files will be included
   * @return IBasicFile[] - tree under the given dir path
   */
  IBasicFile[] getTree( String dir, String[] allowedExtensions, boolean showHiddenFiles ) throws Exception;

}
