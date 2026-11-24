package zofia.nea

import scalatags.Text.all.*

object ProfilePage {

  val content = body(
    div(
      id := "body",
      p("page for viewing individial profiles (own or others)"),
      p("ill make the stuff be replaced with the user in questions data its just that uh i dont have a database yet so theres nothing to extract ehe"),
      br(),
      p("Menu sidebar thing (yes i know its not a sidebar. it will be eventually"),
      a(href := "/home", button("Home")),
      a(href := "/browse", button("Browse")),
      a(href := "/chat", button("Chat")),
      a(href := "/settings", button("Settings")),
      br(),
      img(src := "assets/images/placeholderpfp.png", alt := "profile picture", width := "100"),
      h3("[First name] [Last name]"),
      p("Member since: [value] "),
      p("Ongoing relationships: [value]"),
      p("Total relationships: [value]"),
      button("Edit profile (only available if users own profile)"),
      a(href := "/chat", button("Reach out (only available if not own profile)")),
      p("Name: [First name] [Last name]"),
      p("Pronouns: [Value]"),
      p("Date of birth: [value]"),
      p("Gender: [value]"),
      p("Accepted genders: [value]"),
      p("Distance (or location): [value]"),
      p("About me:"),
      p("[Insert paragraph]"),
      p("Gallery:"),
      img(src := "assets/images/placeholderImage.png", alt := "image in gallery", width := "500"),
    )
  )
}
