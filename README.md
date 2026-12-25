Pipeline Config History Plugin
==============================
[![Build Status](https://ci.jenkins.io/buildStatus/icon?job=Plugins/pipeline-config-history-plugin/master)](https://ci.jenkins.io/job/plugins/job/pipeline-config-history-plugin/)
[![Jenkins Plugin](https://img.shields.io/jenkins/plugin/v/pipeline-config-history.svg)](https://plugins.jenkins.io/pipeline-config-history)
[![Issues](https://img.shields.io/github/issues/jenkinsci/pipeline-config-history-plugin)](https://github.com/jenkinsci/pipeline-config-history-plugin/issues)
[![Jenkins Plugin Installs](https://img.shields.io/jenkins/plugin/i/pipeline-config-history.svg?color=blue)](https://plugins.jenkins.io/pipeline-config-history)
[![Contributors](https://img.shields.io/github/contributors/jenkinsci/pipeline-config-history-plugin.svg)](https://github.com/jenkinsci/pipeline-config-history-plugin/graphs/contributors)

This Plugin tracks changes in your pipeline configuration on a build
basis (including replay builds):  
On each completed build built from a pipeline config (including
libraries) which differs from the latest history entry, a new history
entry is created.

## Where to find the history

Open a **Pipeline** job in Jenkins and select **Pipeline Configuration History**
in the left sidebar. For a Multibranch Pipeline, open an individual branch job.
The link appears before the first build. The history is empty until a build
completes and the plugin records its first revision.

The Jenkins dashboard and Freestyle jobs do not have this menu item.

## What the plugin stores

-   The Jenkinsfile (or the pipeline script if you're not using pipeline
    via scm)
-   Globally shared libraries
-   Shared Libraries accessible to the folder your pipeline might be
    included in.

The single configurations are viewable file-by-file with each file being
downloadable.

You can also easily compare pipeline changes between two builds with a
file-wise or all-in-one side-by-side or line-under-line diff view.  
Restoring old configurations however is not possible, since that would
require a modification in your Jenkinsfile and/ or library scm.

------------------------------------------------------------------------

## Configure retention with Jenkins Configuration as Code

With the [Configuration as Code plugin](https://plugins.jenkins.io/configuration-as-code/)
installed, add the following settings to your Jenkins YAML file. If you already
have an `unclassified` section, add the plugin settings under it.

```yaml
unclassified:
  pipelineConfigHistoryGlobalConfiguration:
    maxHistoryEntries: "13"
    maxDaysToKeepEntries: "42"
```

This example limits each job to 13 history entries and removes entries older
than 42 days during periodic cleanup. Set either value to an empty string
(`""`) to clear that limit.

# Pictures

#### Index Page

![](docs/img/index.png)

#### All Diffs In One Page

![](docs/img/all_diffs.png) 

#### Config Revision Overview Page

![](docs/img/revision_file_overview.png)

#### Single File Page

![](docs/img/single_file.png)



------------------------------------------------------------------------

# Changelog

See
[Changelog](https://github.com/jenkinsci/pipeline-config-history-plugin/blob/master/CHANGELOG.md)
on Github.

------------------------------------------------------------------------
# Notes

* This plugin uses *highlight.js* for syntax highlighting (code and diffs). See
    + [github](https://github.com/highlightjs/highlight.js/)
    + [homepage](https://highlightjs.org/)
    
* Development: Make `hpi:run` work with shared libraries
    * install shared library plugin (if not installed already)
    * install git (if you want to use the shared library plugin with git)
