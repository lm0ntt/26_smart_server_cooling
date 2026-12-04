scalaVersion := "3.9.0"

lazy val root = (project in file("."))
  .settings(
    name := "26_smart_server_cooling",
    libraryDependencies ++= Seq(
      "org.scalatest" %% "scalatest" % "3.2.19" % Test
    )
  )