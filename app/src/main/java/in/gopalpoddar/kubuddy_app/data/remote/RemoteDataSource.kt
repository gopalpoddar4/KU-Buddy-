package `in`.gopalpoddar.kubuddy_app.data.remote

import com.google.firebase.database.FirebaseDatabase
import `in`.gopalpoddar.kubuddy_app.data.model.ChildModel
import `in`.gopalpoddar.kubuddy_app.data.model.ParentModel
import kotlinx.coroutines.tasks.await

class RemoteDataSource(  private val db: FirebaseDatabase) {

    suspend fun getNotice(): String{
        val snapshot = db.reference
            .child("notice")
            .get()
            .await()

        return snapshot.getValue(String::class.java)?:"No notice"
    }

    suspend fun getStudyMaterial(materialType: String,semester: String): List<ParentModel>{

        val snapshot = db.reference
            .child(materialType)
            .child(semester)
            .get()
            .await()

        val parentList = mutableListOf<ParentModel>()

        for (parentSnapshot in snapshot.children){
            val parentName = parentSnapshot.key?:""
            val childList = mutableListOf<ChildModel>()

            for (childSnapshot in parentSnapshot.children){
                val childName = childSnapshot.key?:""

                val pdfUrl = childSnapshot
                    .child("pdfurl")
                    .getValue(String::class.java)?:""

                childList.add(ChildModel(childName,pdfUrl))
            }
            parentList.add(ParentModel(parentName,childList))
        }

        return parentList
    }
}