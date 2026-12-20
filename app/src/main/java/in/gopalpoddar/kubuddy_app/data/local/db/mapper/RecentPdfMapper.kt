package `in`.gopalpoddar.kubuddy_app.data.local.db.mapper

import `in`.gopalpoddar.kubuddy_app.data.local.db.entity.RecentPdfEntity
import `in`.gopalpoddar.kubuddy_app.domain.model.PDFModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

fun mapToPdfEntity(
    pdfData: PDFModel
): RecentPdfEntity{
    return RecentPdfEntity(
        id = pdfData.id,
        name = pdfData.name,
        url = pdfData.url
    )
}

fun mapToPdfDomain(
    data: Flow<List<RecentPdfEntity>>
): Flow<List<PDFModel>>{
    return data
        .map { list->
            list.map {
                PDFModel(
                    id = it.id,
                    name = it.name,
                    url = it.url
                )
            }
        }
}