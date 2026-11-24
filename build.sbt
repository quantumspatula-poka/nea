val DumboVersion = "0.10.2"
val Http4sVersion = "0.23.38"
val CirceVersion = "0.14.14"
val MunitVersion = "1.1.1"
val LogbackVersion = "1.5.18"
val MunitCatsEffectVersion = "2.1.0"
val Http4sScalatagsVersion = "0.25.3"
val SkunkVersion = "1.0.0"

lazy val root = (project in file("."))
  .settings(
    organization := "zofia",
    name := "nea",
    version := "0.0.1-SNAPSHOT",
    scalaVersion := "3.9.0",
    libraryDependencies ++= Seq(
      "dev.rolang"      %% "dumbo"               % DumboVersion,
      "org.http4s"      %% "http4s-ember-server" % Http4sVersion,
      "org.http4s"      %% "http4s-ember-client" % Http4sVersion,
      "org.http4s"      %% "http4s-circe"        % Http4sVersion,
      "org.http4s"      %% "http4s-dsl"          % Http4sVersion,
      "org.http4s"      %% "http4s-scalatags"    % Http4sScalatagsVersion,
      "org.scalameta"   %% "munit"               % MunitVersion           % Test,
      "org.tpolecat"    %% "skunk-core"          % SkunkVersion,
      "org.typelevel"   %% "munit-cats-effect"   % MunitCatsEffectVersion % Test,
      "ch.qos.logback"  %  "logback-classic"     % LogbackVersion         % Runtime,
    ),
    scalacOptions ++= Seq(
      "-deprecation",
      "-unchecked",
      "-Wunused:all",
      "-Wvalue-discard",
      "-Werror"
    ),
    assembly / assemblyMergeStrategy := {
      case "module-info.class" => MergeStrategy.discard
      case x => (assembly / assemblyMergeStrategy).value.apply(x)
    }
  )
