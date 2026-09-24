package zofia.nea.login

import cats.effect.IO

object DBCheck {
  val check: Login => IO[Boolean] = {
    case Login("a", "b") => IO.pure(true)
    case _ => IO.pure(false)
  }
}
