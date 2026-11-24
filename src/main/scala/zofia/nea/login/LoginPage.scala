package zofia.nea.login

import scalatags.Text.all.*

object LoginPage {

  //this is the actual page content for the login page
  //every page has an object like this that has a content thing inside of it that has all the html for that page
  //this one is a lil extra cuz it has a parameter that can change a small part of the page when logging in
  //like it says if theres an incorrect username or password or if theres a missing argument or thingy
  
  def content(maybeMessage: Option[String]= None) = body(
    div(
      id := "body",
      p("this is gonna be a login page i guess"),
      p("for now only the login feature works and theres 1 username password combo that even lets you in"),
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
