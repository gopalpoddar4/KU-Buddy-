package `in`.gopalpoddar.kubuddy_app.navigation

import android.net.Uri

object Routes {
    const val SEMESTER_SELECTION = "semester_selection"
    const val HOME = "home"
    const val LIST_WITH_ARGS = "list/{materialType}/{semester}"
    const val PDF_WITH_ARGS = "pdf/{pdfKey}/{pdfName}"
    const val SETTINGS = "settings"

    fun listRoute(materialType: String, semester: String): String {
        return "list/${Uri.encode(materialType)}/${Uri.encode(semester)}"
    }

    fun pdfRoute(pdfKey: String, pdfName: String): String {
        return "pdf/${Uri.encode(pdfKey)}/${Uri.encode(pdfName)}"
    }
}