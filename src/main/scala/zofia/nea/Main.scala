package zofia.nea

import cats.effect.IOApp

object Main extends IOApp.Simple:
  
  val run = NeaServer.run
