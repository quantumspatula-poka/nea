package zofia.nea

import cats.effect.IO
import cats.syntax.all.*
import org.http4s.*
import org.http4s.dsl.Http4sDsl
import org.http4s.scalatags.*
import zofia.nea.login.{DBCheck, Login, LoginPage}

object NeaRoutes:

  private def emptyToNone: String => Option[String] =
    _.trim match {
      case "" => None
      case v => Some(v)
    }

  def apply(): HttpRoutes[IO] =
    val dsl = new Http4sDsl[IO] {}
    import dsl.*
    HttpRoutes.of[IO] {
      case GET -> Root =>
        MainPage.withMainDiv(IndexPage.content).pure[IO].flatMap(Ok(_))
      case GET -> Root / "login" =>
        MainPage.withMainDiv(LoginPage.content()).pure[IO].flatMap(Ok(_))
      case req@POST -> Root / "login" =>
        req.as[UrlForm].flatMap { form =>
          val maybeLogin = for {
            email <- form.getFirst("email").flatMap(emptyToNone)
            password <- form.getFirst("password").flatMap(emptyToNone)
          } yield Login(email, password)
          maybeLogin.fold(ifEmpty = IO.pure(MainPage.withMainDiv(LoginPage.content(Some("no email or pass"))))) {
            DBCheck.check(_).map {
              case true => MainPage.withMainDiv(HomePage.content)
              case false => MainPage.withMainDiv(LoginPage.content(Some("wrong email and pass")))
            }
          }.flatMap(Ok(_))
        }
      case GET -> Root / "questionnaire" =>
        MainPage.withMainDiv(QuestionnairePage.content).pure[IO].flatMap(Ok(_))
      case GET -> Root / "home" =>
        MainPage.withMainDiv(HomePage.content).pure[IO].flatMap(Ok(_))
      case GET -> Root / "profile" =>
        MainPage.withMainDiv(ProfilePage.content).pure[IO].flatMap(Ok(_))
      case GET -> Root / "browse" =>
        MainPage.withMainDiv(BrowsePage.content).pure[IO].flatMap(Ok(_))
      case GET -> Root / "chat" =>
        MainPage.withMainDiv(ChatPage.content).pure[IO].flatMap(Ok(_))
      case GET -> Root / "settings" =>
        MainPage.withMainDiv(SettingsPage.content).pure[IO].flatMap(Ok(_))
      case GET -> Root / "statistics" =>
        MainPage.withMainDiv(StatisticsPage.content).pure[IO].flatMap(Ok(_))
      case GET -> Root / "register" =>
        MainPage.withMainDiv(RegisterPage.content).pure[IO].flatMap(Ok(_))
    }