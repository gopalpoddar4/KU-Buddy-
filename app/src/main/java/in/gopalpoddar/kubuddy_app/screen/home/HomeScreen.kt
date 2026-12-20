package `in`.gopalpoddar.kubuddy_app.screen.home

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import `in`.gopalpoddar.kubuddy_app.common.ChangeSemester
import `in`.gopalpoddar.kubuddy_app.common.ShareApp
import `in`.gopalpoddar.kubuddy_app.notification.NotificationPermissionScreen
import `in`.gopalpoddar.kubuddy_app.screen.home.sections.HeaderHomeScreen
import `in`.gopalpoddar.kubuddy_app.screen.home.sections.NoticeHomeScreen
import `in`.gopalpoddar.kubuddy_app.screen.home.sections.RecentPdfSection

@Composable
fun HomeScreen(
    goToListScreen:(materialType: String,semester: String)->Unit,
    viewModel: HomeViewModel,
    goToSettings:()-> Unit,
    goToPdfScreen:(String, String)-> Unit
) {

    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val recentPdf by viewModel.recentPdf.collectAsStateWithLifecycle()

    var showShareDialog by remember { mutableStateOf(false) }
    var showChangeSemDialog by remember { mutableStateOf(false) }

    NotificationPermissionScreen()
    if (showShareDialog){
        ShareApp {
            showShareDialog = false
        }
    }

    if (showChangeSemDialog){
        ChangeSemester({showChangeSemDialog=false},{
            viewModel.changeSemesterInLocal(it)
            Toast.makeText(context,"Semester changed!", Toast.LENGTH_SHORT).show()
        })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeaderHomeScreen({
            showShareDialog = true
        }, {
            goToSettings()
        }, {
            showChangeSemDialog = true
        })

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .background(MaterialTheme.colorScheme.background)

        ) {
            //NOTICE CARD
            item {

                NoticeHomeScreen(uiState.notice)
                Spacer(Modifier.height(20.dp))
            }

            //NORMAL TEXT "IMPORTANT SECTION"
            item {

                Text(
                    "Important Section",
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(Modifier.height(16.dp))
            }

            //GRID SECTION
            item {
                GridSection(uiState.semester, goToListScreen = goToListScreen)
            }

            item {
                RecentPdfSection(recentPdf) { id, name ->
                    goToPdfScreen(id, name)
                }
            }
        }
    }

}
@Composable
fun GridSection(semester: String,goToListScreen:(materialType: String,semester: String)->Unit){
    val items = listOf(
        GridItemModel("Notes", Icons.Default.LibraryBooks,"notes"),
        GridItemModel("Syllabus", Icons.Default.MenuBook,"syllabus"),
        GridItemModel("Set Paper", Icons.Default.Book,"set_paper"),
        GridItemModel("Video", Icons.Default.PlayArrow,"videos"),
        GridItemModel("Exam News", Icons.Default.Notifications,"exam_news"),
        GridItemModel("PYQ", Icons.Default.MenuBook,"pyq"),
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .height(230.dp)
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),

    ) {
        items(items.size){
            GridItem(items[it], goToListScreen = goToListScreen, semester)
        }
    }

}

@Composable
fun GridItem(gridItemModel: GridItemModel,goToListScreen:(materialType: String,semester: String)->Unit, semester: String){
    ElevatedCard(
        onClick = {
            goToListScreen(gridItemModel.key, semester)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 6.dp
        ),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icon in a tinted circle
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = gridItemModel.imageVector,
                    contentDescription = gridItemModel.title,
                    modifier = Modifier.size(22.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(Modifier.height(5.dp))

            Text(
                text = gridItemModel.title,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }
}