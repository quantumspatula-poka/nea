package zofia.nea

import cats.effect.*
import com.comcast.ip4s.*
import fs2.io.net.Network
import org.http4s.ember.server.EmberServerBuilder
import org.http4s.implicits.*
import org.http4s.server.Router
import org.http4s.server.middleware.Logger
import org.http4s.server.staticcontent.*
import skunk.*
import skunk.codec.all.*
import skunk.implicits.*

object NeaServer:

  def run: IO[Nothing] = {
    for {
      sessionPool <- SessionPool.make
      _ <- Resource.eval(DbMigrations.run(sessionPool))
      
      _ <- Resource.eval(sessionPool.use{s =>
        for {
          d <- s.unique(sql"select current_date".query(date))
          _ <- IO.println(s"The current date is $d.")
        } yield ()
      })

      //this is the server part thingy which i guess just connects the stuff
      //its just a simple server setup thing i dont know what else to say about it
      httpApp = (
        Router(
          "" -> NeaRoutes(),
          "assets" -> resourceServiceBuilder[IO]("./assets").toRoutes)
        ).orNotFound

      finalHttpApp = Logger.httpApp(true, true)(httpApp)

      _ <-
        EmberServerBuilder.default[IO]
          .withHost(ipv4"0.0.0.0")
          //.withHost(ipv4"192.168.0.24")
          .withPort(port"8080")
          .withHttpApp(finalHttpApp)
          .build
    } yield ()
  }.useForever