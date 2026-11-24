package zofia.nea

import cats.effect.IO
import cats.syntax.all.*
import org.http4s.*
import org.http4s.dsl.Http4sDsl
import org.http4s.scalatags.*
import zofia.nea.login.{DBCheck, Login, LoginPage}

object NeaRoutes:

  //this is where i have all my routes so like get requests and now im adding the post requests for different features too
  //kinda taking a while cuz this might be the most complex way anyones ever done this for their nea but its pretty cool at least :3
  
  def apply(): HttpRoutes[IO] =
    val dsl = new Http4sDsl[IO] {}
    import dsl.*
    HttpRoutes.of[IO] {
      case GET -> Root =>
        MainPage.withMainDiv(IndexPage.content).pure[IO].flatMap(Ok(_))
      case GET -> Root / "login" =>
        //all of my get requests call their respective page object which use the MainPage as their template
        //and it just inserts the stuff found at that individual pages object into it
        MainPage.withMainDiv(LoginPage.content()).pure[IO].flatMap(Ok(_))
      case req@POST -> Root / "login" =>
        //here i have the post request for the login feature
        //first it unpacks the form into an option thing
        //then it maps it onto an IO thingy 
        //and after that i do fold thing to check if the email/password are empty and if theyre not then i check if they match my "database"
        //i say "database" cuz i havent gotten around to implementing the actual database yet but its the next thing on my list okay im working on it
        req.as[UrlForm]
          .map(Login.decode)
          .flatMap { maybeLogin =>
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