package zofia.nea

import cats.effect.IO
import cats.effect.std.Console
import cats.implicits.*
import dumbo.Dumbo
import dumbo.logging.Implicits.console


object DbMigrations:

  def run(sessionPool: SessionPool): IO[Unit] =
    Dumbo
      .withResourcesIn[IO]("db/migration")
      .withSession(sessionPool)
      .runMigration
      .flatMap(result => Console[IO].println(s"DB migrations completed; ${result.migrationsExecuted} executed"))
