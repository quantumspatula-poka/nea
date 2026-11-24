package zofia.nea

import scalatags.Text
import scalatags.Text.all.*

object MainPage {

  //so like this is the main page that is like a lil template thing
  //it takes the fragment thing and just dumps it inside
  //also i dunno if i specified but all this stuff is html 
  //it just looks really weird cuz im using a library called scalatags that lets me write pure scala and it converts it to html automatically
  
  def withMainDiv(fragment: Modifier): Text.TypedTag[String] = {
    html(
      head(
        title := "Nea project",
        script(
          src := "https://cdn.jsdelivr.net/npm/htmx.org@2.0.10/dist/htmx.min.js",
          integrity := "sha384-H5SrcfygHmAuTDZphMHqBJLc3FhssKjG7w/CeCpFReSfwBWDTKpkzPP8c+cLsK+V",
          crossorigin := "anonymous",
          
        )
      ),
      fragment
    )
  }
}
