package com.kaviriteshgupta.artiumacademyassignment.presentation.lessondetail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.kaviriteshgupta.artiumacademyassignment.domain.model.Lesson
import com.kaviriteshgupta.artiumacademyassignment.presentation.lessonlist.LessonsViewModel
import com.kaviriteshgupta.artiumacademyassignment.presentation.practice.PracticeBottomSheet
import com.kaviriteshgupta.artiumacademyassignment.presentation.practice.PracticeViewModel
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.BgColor
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.PrimaryColor
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.PrimaryTextColor
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.SecondaryTextColor
import com.kaviriteshgupta.artiumacademyassignment.utils.sampleLessonNotes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    lesson: Lesson,
    navController: NavController,
    practiceViewModel: PracticeViewModel,
    modifier: Modifier
) {
    var isPlaying by remember { mutableStateOf(false) }
    val showSheet: MutableState<Boolean> = remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BgColor)
            .padding(16.dp)
    ) {
        Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = null,
            tint = PrimaryColor,
            modifier = Modifier.clickable {
                navController.popBackStack()
            })
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = lesson.lessonTitle, color = PrimaryColor,
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Mentor: ${lesson.mentorName}", color = PrimaryTextColor,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(36.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(12.dp))
        ) {
            if (!isPlaying) {
                AsyncImage(
                    model = lesson.videoThumbnailUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(
                        onClick = { isPlaying = true },
                        modifier = Modifier
                            .size(64.dp)
                            .background(PrimaryColor.copy(alpha = 0.8f), RoundedCornerShape(50))
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Play",
                            tint = Color.White,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                }
            } else {
                VideoPlayer(videoUrl = lesson.videoUrl)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Lesson Notes",
            color = PrimaryTextColor,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = lesson.sampleLessonNotes(),
                color = SecondaryTextColor,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                showSheet.value = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonColors(PrimaryColor, Color.White, PrimaryColor, PrimaryColor)
        ) {
            Icon(Icons.Default.CloudUpload, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Submit Practice")
        }

        PracticeBottomSheet(showSheet, practiceViewModel)
    }


}