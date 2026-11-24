package zofia.nea

import cats.effect.{IO, Resource}
import fs2.io.net.Network
import org.typelevel.otel4s.metrics.Meter
import org.typelevel.otel4s.trace.Tracer
import skunk.Session

type SessionPool = Resource[IO, Session[IO]]

object SessionPool:

  def make: Resource[IO, SessionPool] =
    given Tracer[IO] = Tracer.noop[IO]
    given Meter[IO] = Meter.noop[IO]
    Session
      .Builder[IO]
      .withHost("localhost")
      .withPort(5432)
      .withDatabase("nea")
      .withUserAndPassword("postgres", "postgres")
      .pooled(3)