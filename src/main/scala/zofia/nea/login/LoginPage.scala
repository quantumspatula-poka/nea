package zofia.nea.login

import scalatags.Text.all.*

object LoginPage {

  def content(maybeMessage: Option[String]= None) = body(
    div(
      id := "body",
      p("this is gonna be a login page i guess"),
      br(),
      maybeMessage.fold(ifEmpty = br())(p(_)),
      form(
        method := "POST",
        label(`for` := "email", "Email:"),
        br(),
        input(`type` := "text", id := "email", name := "email"),
        br(),
        label(`for` := "password", "Password:"),
        br(),
        input(`type` := "password", id := "password", name := "password"),
        br(),
        p("Already have an account?"),
        input(`type` := "submit", value := "Login", action := "/login"),
        br(),
        p("Create an account"),
        input(`type` := "submit", value := "Register")
      )
    )
  )
}
