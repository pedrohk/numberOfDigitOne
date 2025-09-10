ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.6"

lazy val root = (project in file("."))
  .settings(
    name := "numberOfDigit-one",
      libraryDependencies ++= Seq(
      "org.typelevel" %% "cats-core" % "2.10.0"
      ), libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.18" % Test
  )