package zofia.nea.login

import org.http4s.UrlForm

//this is my lil login object which controls most of the login stuff

case class Login(email : String, password : String)

object Login {
  //that thing decodes the form and turns it into a login option which contains the values that were in the form
  def decode(form : UrlForm): Option[Login] = 
      for {
        email <- form.getFirst("email").flatMap(emptyToNone)
        password <- form.getFirst("password").flatMap(emptyToNone)
      } yield Login(email, password)
  
  //this thing makes sure that when a field is empty it returns none instead of just an empty string
  private def emptyToNone: String => Option[String] =
    _.trim match {
      case "" => None
      case v => Some(v)
    }
}
 