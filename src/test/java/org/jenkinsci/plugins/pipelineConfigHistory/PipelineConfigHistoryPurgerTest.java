package org.jenkinsci.plugins.pipelineConfigHistory;

import java.nio.file.Files;
import java.nio.file.Path;
import net.sf.json.JSONObject;
import org.jenkinsci.plugins.pipelineConfigHistory.model.PipelineConfigHistoryGlobalConfiguration;
import org.jenkinsci.plugins.workflow.job.WorkflowJob;
import org.junit.Rule;
import org.junit.Test;
import org.jvnet.hudson.test.JenkinsRule;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PipelineConfigHistoryPurgerTest {
  @Rule
  public JenkinsRule jenkinsRule = new JenkinsRule();

  @Test
  public void purgesExpiredRevisionsEvenWhenAnotherJobHasNoHistory() throws Exception {
    JSONObject settings = new JSONObject();
    settings.put("maxHistoryEntries", "");
    settings.put("maxDaysToKeepEntries", "10");
    PipelineConfigHistoryGlobalConfiguration.get().configure(null, settings);

    WorkflowJob unbuilt = jenkinsRule.createProject(WorkflowJob.class, "a-unbuilt");
    WorkflowJob existing = jenkinsRule.createProject(WorkflowJob.class, "b-existing");
    Path root = jenkinsRule.jenkins.getRootDir().toPath().resolve(PipelineConfigHistoryConsts.DEFAULT_HISTORY_DIR);
    Path history = root.resolve(existing.getFullName());
    Path expired = Files.createDirectories(history.resolve("2000-01-01_00-00-00"));
    Path retained = Files.createDirectories(history.resolve("2099-01-01_00-00-00"));
    Files.createFile(expired.resolve(PipelineConfigHistoryConsts.BUILD_XML_FILENAME));
    Files.createFile(retained.resolve(PipelineConfigHistoryConsts.BUILD_XML_FILENAME));

    new PipelineConfigHistoryPurger().doRun();

    assertFalse(Files.exists(root.resolve(unbuilt.getFullName())));
    assertFalse(Files.exists(expired));
    assertTrue(Files.isDirectory(retained));
  }
}
