import sbt.*

object AppDependencies {

  private lazy val bootstrapPlayVersion = "10.10.0"
  private lazy val hmrcMongoVersion     = "2.15.0"
  private lazy val amazonAWSSDKVersion  = "2.55.12"
  private lazy val logbackVersion       = "1.6.8"

  val compile: Seq[ModuleID] = Seq(
    "software.amazon.awssdk"        % "s3"                          % amazonAWSSDKVersion,
    "software.amazon.awssdk"        % "apache-client"               % amazonAWSSDKVersion,
    "software.amazon.awssdk"        % "auth"                        % amazonAWSSDKVersion,
    "uk.gov.hmrc"                  %% "bootstrap-backend-play-30"   % bootstrapPlayVersion,
    "uk.gov.hmrc.mongo"            %% "hmrc-mongo-play-30"          % hmrcMongoVersion,
    "com.fasterxml.jackson.module" %% "jackson-module-scala"        % "2.22.3.1",
    "org.apache.httpcomponents"     % "httpmime"                    % "4.5.14",
    "uk.gov.hmrc.objectstore"      %% "object-store-client-play-30" % "2.5.0"
  )

  val test: Seq[ModuleID] = Seq(
    "org.scalacheck"    %% "scalacheck"              % "1.20.0",
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-test-play-30" % hmrcMongoVersion,
    "uk.gov.hmrc"       %% "bootstrap-test-play-30"  % bootstrapPlayVersion
  ).map(_ % Test)

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )

  def apply(): Seq[ModuleID] = compile ++ test

}
