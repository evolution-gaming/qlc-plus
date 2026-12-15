import sbt._

object Dependencies {

  val scalatest = "org.scalatest" %% "scalatest" % "3.2.20"
  val `kind-projector` = "org.typelevel" % "kind-projector" % "0.13.4"
  val `scala-tools` = "com.evolutiongaming" %% "scala-tools" % "3.0.6"
  val `akka-tools-test` = "com.evolutiongaming" %% "akka-tools-test" % "3.0.13"

  object Akka {
    private val version = "2.6.21" // `2.6.21` is last open source version before switch to BSL
    val actor = "com.typesafe.akka" %% "akka-actor" % version
    val testkit = "com.typesafe.akka" %% "akka-testkit" % version
    val stream = "com.typesafe.akka" %% "akka-stream" % version
    val slf4j = "com.typesafe.akka" %% "akka-slf4j" % version
  }

  object AkkaHttp {
    private val version = "10.2.10" // `10.2.10` is last open source version before switch to BSL
    val core = "com.typesafe.akka" %% "akka-http-core" % version
  }

  object Pekko {
    private val version = "1.7.1"
    val actor = "org.apache.pekko" %% "pekko-actor" % version
    val testkit = "org.apache.pekko" %% "pekko-testkit" % version
    val stream = "org.apache.pekko" %% "pekko-stream" % version
    val slf4j = "org.apache.pekko" %% "pekko-slf4j" % version
  }

  object PekkoHttp {
    private val version = "1.4.2"
    val core = "org.apache.pekko" %% "pekko-http-core" % version
  }

  val `pekko-tools-test` = "com.evolution" %% "pekko-extension-tools-test" % "2.2.0"

  object Logback {
    private val version = "1.2.3"
    val core = "ch.qos.logback" % "logback-core" % version
    val classic = "ch.qos.logback" % "logback-classic" % version
  }
}
