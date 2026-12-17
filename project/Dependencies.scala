import sbt._

object Dependencies {

  object Version {
    val cats                    = "2.13.0"
    val catsEffect              = "3.7.1"
    val fs2                     = "3.16.0"
    val circe                   = "0.14.17"
    val amqpClient              = "5.38.0"
    val logback                 = "1.6.10"
    val monix                   = "3.3.0"
    val zio                     = "1.0.18"
    val zioCats                 = "3.2.9.1"
    val scodec                  = "1.3.0"
    val dropwizard              = "4.2.25"
    val kindProjector           = "0.13.4"
    val scalaTest               = "3.2.20"
    val scalaCheck              = "1.20.0"
    val scalaTestPlusScalaCheck = "3.2.20.0"
    val disciplineScalaCheck    = "2.2.0"
    val otel4s                  = "1.2.0"
  }

  object Libraries {
    def circe(artifact: String): ModuleID = "io.circe" %% artifact % Version.circe

    lazy val amqpClient       = "com.rabbitmq"   % "amqp-client"                 % Version.amqpClient
    lazy val catsEffect       = "org.typelevel" %% "cats-effect"                 % Version.catsEffect
    lazy val fs2Core          = "co.fs2"        %% "fs2-core"                    % Version.fs2
    lazy val otel4sCoreTrace  = "org.typelevel" %% "otel4s-core-trace"           % Version.otel4s
    lazy val otel4sSemconv    = "org.typelevel" %% "otel4s-semconv"              % Version.otel4s
    lazy val otel4sSemconvExp = "org.typelevel" %% "otel4s-semconv-experimental" % Version.otel4s
    lazy val otel4sTestkit    = "org.typelevel" %% "otel4s-oteljava-testkit"     % Version.otel4s
    lazy val scodecCats       = "org.scodec"    %% "scodec-cats"                 % Version.scodec

    // Compiler
    lazy val kindProjector = "org.typelevel" % "kind-projector" % Version.kindProjector cross CrossVersion.full

    // Examples
    lazy val logback       = "ch.qos.logback"        % "logback-classic"  % Version.logback
    lazy val monix         = "io.monix"             %% "monix"            % Version.monix
    lazy val zioCore       = "dev.zio"              %% "zio"              % Version.zio
    lazy val zioCats       = "dev.zio"              %% "zio-interop-cats" % Version.zioCats
    lazy val dropwizard    = "io.dropwizard.metrics" % "metrics-core"     % Version.dropwizard
    lazy val dropwizardJmx = "io.dropwizard.metrics" % "metrics-jmx"      % Version.dropwizard

    // Json libraries
    lazy val circeCore    = circe("circe-core")
    lazy val circeGeneric = circe("circe-generic")
    lazy val circeParser  = circe("circe-parser")

    // Scala test libraries
    lazy val scalaTest               = "org.scalatest"     %% "scalatest"            % Version.scalaTest
    lazy val scalaCheck              = "org.scalacheck"    %% "scalacheck"           % Version.scalaCheck
    lazy val scalaTestPlusScalaCheck = "org.scalatestplus" %% "scalacheck-1-19"      % Version.scalaTestPlusScalaCheck
    lazy val disciplineScalaCheck    = "org.typelevel"     %% "discipline-scalatest" % Version.disciplineScalaCheck
    lazy val catsLaws                = "org.typelevel"     %% "cats-laws"            % Version.cats
    lazy val catsKernelLaws          = "org.typelevel"     %% "cats-kernel-laws"     % Version.cats
  }

}
