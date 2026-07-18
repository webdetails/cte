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

import org.apache.commons.lang.StringUtils;
import org.dom4j.Element;
import pt.webdetails.cpf.PluginSettings;
import pt.webdetails.cpf.repository.api.IRWAccess;

import java.util.ArrayList;
import java.util.List;

public class CteSettings extends PluginSettings {

  List<String> blacklistedPlugins;
  List<String> blacklistedFolders;
  List<String> blacklistedFileExtensions;

  public CteSettings( IRWAccess writeAccess ) {
    super( writeAccess );
  }

  public void init(){
    setBlacklistedPlugins( initBlacklistedPlugins() );
    setBlacklistedFolders( initBlacklistedFolders() );
    setBlacklistedFileExtensions( initBlacklistedFileExtensions() );
  }

  @Override
  // overriding to change method access visibility
  public List<Element> getSettingsXmlSection(String section) {
    return super.getSettingsXmlSection( section );
  }

  public List<String> getBlacklistedFolders() {
    return blacklistedFolders;
  }

  protected void setBlacklistedFolders( List<String> blacklistedFolders ) {
    this.blacklistedFolders = blacklistedFolders;
  }

  public List<String> getBlacklistedFileExtensions() {
    return blacklistedFileExtensions;
  }

  protected void setBlacklistedFileExtensions( List<String> blacklistedFileExtension ) {
    this.blacklistedFileExtensions = blacklistedFileExtension;
  }

  public List<String> getBlacklistedPlugins() {
    return blacklistedPlugins;
  }

  protected void setBlacklistedPlugins( List<String> blacklistedPlugins ) {
    this.blacklistedPlugins = blacklistedPlugins;
  }

  protected List<String> initBlacklistedFileExtensions() {

    List<String> blacklistedFileExtensions = new ArrayList<String>();
    List<Element> xmlElements = getSettingsXmlSection( Constants.SETTINGS_XPATH_BLACKLISTED_FILE_EXTENSIONS );

    if ( xmlElements != null ) {

      for ( Element xmlElement : xmlElements ) {

        String value = StringUtils.strip( xmlElement.getTextTrim() );

        if ( StringUtils.isEmpty( value ) ) {
          logger.error( "Invalid empty file extension. Skipping.." );
          continue;
        }

        blacklistedFileExtensions.add( value );
      }
    }

    return blacklistedFileExtensions;
  }

  protected List<String> initBlacklistedFolders() {

    List<String> blacklistedFolders = new ArrayList<String>();
    List<Element> xmlElements = getSettingsXmlSection( Constants.SETTINGS_XPATH_BLACKLISTED_FOLDERS );

    if ( xmlElements != null ) {

      for ( Element xmlElement : xmlElements ) {

        String value = StringUtils.strip( xmlElement.getTextTrim() );

        if ( StringUtils.isEmpty( value ) ) {
          logger.error( "Invalid empty path. Skipping.." );
          continue;
        }

        blacklistedFolders.add( value );
      }
    }

    return blacklistedFolders;
  }

  protected List<String> initBlacklistedPlugins() {

    List<String> blacklistedPlugins = new ArrayList<String>();
    List<Element> xmlElements = getSettingsXmlSection( Constants.SETTINGS_XPATH_BLACKLISTED_PLUGINS );

    if ( xmlElements != null ) {

      for ( Element xmlElement : xmlElements ) {

        String value = StringUtils.strip( xmlElement.getTextTrim() );

        if ( StringUtils.isEmpty( value ) ) {
          logger.error( "Invalid empty plugin id. Skipping.." );
          continue;
        }

        blacklistedPlugins.add( value );
      }
    }

    return blacklistedPlugins;
  }
}
