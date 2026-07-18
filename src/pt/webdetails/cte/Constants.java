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

import pt.webdetails.cpf.Util;

public class Constants {

  public static final String PLUGIN_ID = "cte";

  public static final String PLUGIN_EDITOR_PERSPECTIVE_ID = "cte.edit";

  public static final String PLUGIN_WELCOME_FILE = "welcome.txt";
  public static final String PLUGIN_INVALID_PERMISSIONS_FILE = "invalid_permissions.txt";

  public static final String SETTINGS_XPATH_BLACKLISTED_PLUGINS = "blacklist/plugins/id";
  public static final String SETTINGS_XPATH_BLACKLISTED_FOLDERS = "blacklist/folders/path";
  public static final String SETTINGS_XPATH_BLACKLISTED_FILE_EXTENSIONS = "blacklist/files/extension";

  public static final String SEPARATOR = Util.SEPARATOR; // forward slash
  public static final String SEPARATOR_ALT = ":";

  public static final String ENDPOINT_CAN_EDIT = "canEdit";
  public static final String ENDPOINT_CAN_READ = "canRead";
  public static final String ENDPOINT_EDITOR = "edit";
  public static final String ENDPOINT_GET_FILE = "getFile";
  public static final String ENDPOINT_SAVE_FILE = "saveFile";
  public static final String ENDPOINT_TREE_EXPLORE = "tree";
  public static final String ENDPOINT_PROVIDERS = "providers";

  public static final String PARAM_PATH = "path";
  public static final String PARAM_DATA = "data";
  public static final String PARAM_REQUEST = "request";
  public static final String PARAM_DIR = "dir";
  public static final String PARAM_OUTPUT_TYPE = "outputType";
  public static final String PARAM_DASHBOARD_PATH = "dashboardPath";
  public static final String PARAM_FILE_EXTENSIONS = "fileExtensions";
  public static final String PARAM_ACCESS = "access";
  public static final String PARAM_SHOW_HIDDEN_FILES = "showHiddenFiles";
  public static final String PARAM_PROVIDER = "provider";
  public static final String PARAM_ID = "id";
  public static final String PARAM_NAME = "name";
  public static final String PARAM_BYPASS_CACHE = "bypassCache";

}
