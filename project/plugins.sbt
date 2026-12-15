resolvers += Classpaths.sbtPluginReleases
resolvers += "Typesafe Repository" at "https://repo.typesafe.com/typesafe/releases/"

// Resolve scala-xml conflict between sbt-scoverage and sbt-microsites
ThisBuild / libraryDependencySchemes += "org.scala-lang.modules" %% "scala-xml" % VersionScheme.Always

addSbtPlugin("com.github.sbt"   % "sbt-ci-release"  % "1.12.1")
addSbtPlugin("com.github.sbt"   % "sbt-header"      % "5.11.0")
addSbtPlugin("com.47deg"        % "sbt-microsites"  % "1.4.4")
addSbtPlugin("org.scalameta"    % "sbt-mdoc"        % "2.10.0")
addSbtPlugin("org.scalameta"    % "sbt-scalafmt"    % "2.6.2")
addSbtPlugin("org.typelevel"    % "sbt-tpolecat"    % "0.5.7")
addSbtPlugin("com.timushev.sbt" % "sbt-updates"     % "0.7.1")
addSbtPlugin("com.typesafe"     % "sbt-mima-plugin" % "1.2.1")
addSbtPlugin("org.scoverage"    % "sbt-scoverage"   % "2.4.5")
addSbtPlugin("com.eed3si9n"     % "sbt-buildinfo"   % "0.14.0")
