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


/**
 * RequireJS configuration file for CTE
 */

(function() {
  if(!requireCfg.map) requireCfg.map = {};
  if(!requireCfg.map['*']) requireCfg.map['*'] = {};
  if(!requireCfg.map['cte']) requireCfg.map['cte'] = {};

  requireCfg.config = requireCfg.config || {};

  var requirePaths = requireCfg.paths,
    requireShims = requireCfg.shim,
    requireConfig = requireCfg.config;

  if(!requireConfig['amd']) {
    requireConfig['amd'] = {};
  }
  if(!requireConfig['amd']['shim']) {
    requireConfig['amd']['shim'] = {};
  }
  var amdShim = requireConfig['amd']['shim'];

  var prefix = '';
  if(typeof CONTEXT_PATH !== 'undefined') { // production

    prefix = requirePaths['cte'] = CONTEXT_PATH + 'api/repos/cte/resources/editor';
  } else if(typeof FULL_QUALIFIED_URL !== 'undefined') { // embedded

    prefix = requirePaths['cte'] = FULL_QUALIFIED_URL + 'api/repos/cte/resources/editor';
  } else { // build
    prefix = requirePaths['cte'] = 'cte';
  }

  //RequireJS css! loader plugin 0.1.8
  requirePaths['cte/lib/require-css/css'] = prefix + '/lib/require-css/css.min';
  requireCfg.map['cte']['css'] = 'cte/lib/require-css/css';

  // RequireJS amd! loader plugin. Wraps non-AMD scripts as AMD modules on the fly,
  // to be used when a shim isn't enough (see plugin prescript and postscript).
  requirePaths['amd'] = prefix + '/lib/require-amd/nonamd';

  //jquery 1.12.4, without globally scoped variables
  requirePaths['cte/lib/jquery'] = prefix + '/lib/jQuery/jquery.min';
  requireShims['cte/lib/jquery'] = {
    exports: '$',
    init: function() {
      return $.noConflict(true);
    }
  };
  //mapping all jquery requests from inside cte to 'cte/lib/jquery'
  requireCfg.map['cte']['jquery'] = 'cte/lib/jquery';

  //bootstrap 3.3.7
  requirePaths['cte/lib/bootstrap'] = prefix + '/lib/bootstrap/js/bootstrap.min';
  amdShim['cte/lib/bootstrap'] = {
    exports: 'jQuery',
    deps: {
      'cte/lib/jquery': 'jQuery'
      //'css!cte/lib/bootstrap/css/bootstrap.min.css': '',
      //'css!cte/lib/bootstrap/css/bootstrap-theme.min.css': ''
    }
  };

  //select2 3.5.0
  requirePaths['cte/select2'] = prefix + '/lib/select2';
  amdShim['cte/select2/select2.min'] = {
    exports: 'jQuery',
    deps: {
      'cte/lib/jquery': 'jQuery',
      'css!cte/select2/select2.min.css': ''
    }
  };

  //ACE 1.2.6
  requirePaths['ace'] = prefix + '/lib/ace/src';

  //ml-modal
  requirePaths['cte/ml-modal'] = prefix + '/ml-modal';
  amdShim['cte/ml-modal/js/ml-modal'] = {
    exports: 'Modal',
    deps: {
      'css!cte/ml-modal/css/ml-modal.css': ''
    }
  };



  //fileTree
  requirePaths['cte/fileTree'] = prefix + '/fileTree';
  amdShim['cte/fileTree/js/jqueryFileTree'] = {
    exports: 'jQuery',
    deps: {
      'cte/lib/jquery': 'jQuery',
      'css!cte/fileTree/css/jqueryFileTree.css': ''
    }
  };
})();
